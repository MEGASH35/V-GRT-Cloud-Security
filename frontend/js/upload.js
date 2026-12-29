
/*====================================================
        upload.js
        V-GRT Cloud Security System
=====================================================*/

document.addEventListener("DOMContentLoaded", () => {

    const dropArea = document.getElementById("dropArea");
    const fileInput = document.getElementById("fileInput");
    const browseBtn = document.getElementById("browseBtn");

    const selectedFile = document.getElementById("selectedFile");
    const fileName = document.getElementById("fileName");
    const fileSize = document.getElementById("fileSize");

    const uploadForm = document.getElementById("uploadForm");
    const progressBar = document.getElementById("progressBar");

    let currentFile = null;
    let uploading = false;

    const MAX_SIZE = 50 * 1024 * 1024;

    // Browse button
    browseBtn.addEventListener("click", () => {
        fileInput.click();
    });

    // Validate and display selected file
    function selectFile(file) {

        if (!file) return;

        if (file.size > MAX_SIZE) {
            alert("Maximum upload size is 50 MB.");
            fileInput.value = "";
            currentFile = null;
            selectedFile.textContent = "No file selected";
            fileName.value = "";
            fileSize.value = "";
            return;
        }

        currentFile = file;
        fileInput.files = fileInput.files;

        showFile(file);
    }

    // File selection
    fileInput.addEventListener("change", () => {
        if (fileInput.files.length > 0) {
            selectFile(fileInput.files[0]);
        }
    });

    // Drag and drop
    ["dragenter", "dragover"].forEach(eventName => {
        dropArea.addEventListener(eventName, e => {
            e.preventDefault();
            dropArea.classList.add("dragover");
        });
    });

    ["dragleave", "drop"].forEach(eventName => {
        dropArea.addEventListener(eventName, () => {
            dropArea.classList.remove("dragover");
        });
    });

    dropArea.addEventListener("drop", e => {
        e.preventDefault();

        if (e.dataTransfer.files.length > 0) {

            const file = e.dataTransfer.files[0];

            if (file.size > MAX_SIZE) {
                alert("Maximum upload size is 50 MB.");
                return;
            }

            currentFile = file;

            const transfer = new DataTransfer();
            transfer.items.add(file);
            fileInput.files = transfer.files;

            showFile(file);
        }
    });

    // Upload actual file to Java backend
    uploadForm.addEventListener("submit", e => {

        e.preventDefault();

        if (uploading) return;

        if (!currentFile) {
            alert("Please select a file.");
            return;
        }

        const formData = new FormData(uploadForm);

        // Ensure the file is included even if the input has no name.
        const fileFieldName = fileInput.name || "file";
        formData.set(fileFieldName, currentFile);

        const xhr = new XMLHttpRequest();

        uploading = true;

        const submitButton = uploadForm.querySelector(
            'button[type="submit"], input[type="submit"]'
        );

        if (submitButton) {
            submitButton.disabled = true;
        }

        progressBar.style.width = "0%";
        progressBar.textContent = "0%";

        // Upload progress
        xhr.upload.addEventListener("progress", e => {

            if (e.lengthComputable) {

                const progress = Math.round(
                    (e.loaded / e.total) * 100
                );

                progressBar.style.width = progress + "%";
                progressBar.textContent = progress + "%";
            }
        });

        xhr.onload = () => {

            uploading = false;

            if (submitButton) {
                submitButton.disabled = false;
            }

            if (xhr.status >= 200 && xhr.status < 300) {

                progressBar.style.width = "100%";
                progressBar.textContent = "100%";

                alert("File upload request completed successfully.");

                uploadForm.reset();

            } else {

                alert(
                    "Upload failed. Server response: " +
                    xhr.status
                );
            }
        };

        xhr.onerror = () => {

            uploading = false;

            if (submitButton) {
                submitButton.disabled = false;
            }

            alert("Unable to connect to the server. Please try again.");
        };

        xhr.open("POST", "/UploadServlet", true);

        // Do not manually set Content-Type.
        // XMLHttpRequest sets the multipart boundary automatically.
        xhr.send(formData);
    });

    // Reset form
    uploadForm.addEventListener("reset", () => {

        progressBar.style.width = "0%";
        progressBar.textContent = "0%";

        selectedFile.textContent = "No file selected";

        fileName.value = "";
        fileSize.value = "";

        currentFile = null;
    });

    // Logout
    document.querySelectorAll("a").forEach(link => {

        if (link.textContent.trim() === "Logout") {

            link.addEventListener("click", e => {

                e.preventDefault();

                if (confirm("Logout from your account?")) {
                    window.location.href = "/LogoutServlet";
                }
            });
        }
    });

    console.log("V-GRT Secure Upload Module Loaded Successfully.");

});

// Display file information
function showFile(file) {

    document.getElementById("selectedFile").textContent =
        file.name;

    document.getElementById("fileName").value =
        file.name;

    document.getElementById("fileSize").value =
        formatSize(file.size);
}

// Format file size
function formatSize(bytes) {

    if (bytes < 1024)
        return bytes + " Bytes";

    if (bytes < 1048576)
        return (bytes / 1024).toFixed(2) + " KB";

    if (bytes < 1073741824)
        return (bytes / 1048576).toFixed(2) + " MB";

    return (bytes / 1073741824).toFixed(2) + " GB";
}
