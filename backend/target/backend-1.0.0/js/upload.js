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

    /*==============================
            Browse Button
    ==============================*/

    browseBtn.addEventListener("click", () => {

        fileInput.click();

    });

    /*==============================
            File Selected
    ==============================*/

    fileInput.addEventListener("change", () => {

        if (fileInput.files.length > 0) {

            currentFile = fileInput.files[0];

            showFile(currentFile);

        }

    });

    /*==============================
            Drag Events
    ==============================*/

    ["dragenter", "dragover"].forEach(event => {

        dropArea.addEventListener(event, (e) => {

            e.preventDefault();

            dropArea.classList.add("dragover");

        });

    });

    ["dragleave", "drop"].forEach(event => {

        dropArea.addEventListener(event, () => {

            dropArea.classList.remove("dragover");

        });

    });

    dropArea.addEventListener("drop", (e) => {

        e.preventDefault();

        if (e.dataTransfer.files.length > 0) {

            currentFile = e.dataTransfer.files[0];

            fileInput.files = e.dataTransfer.files;

            showFile(currentFile);

        }

    });

    /*==============================
            Upload Form
    ==============================*/

   uploadForm.addEventListener("submit", (e) => {

    if (!currentFile) {

        e.preventDefault();

        alert("Please select a file.");

        return;
    }

    console.log("Submitting form...");
});

    /*==============================
            Reset Form
    ==============================*/

    uploadForm.addEventListener("reset", () => {

        progressBar.style.width = "0%";
        progressBar.innerHTML = "0%";

        selectedFile.innerHTML = "No file selected";

        fileName.value = "";
        fileSize.value = "";

        currentFile = null;

    });

});

/*====================================
        Display File Details
====================================*/

function showFile(file) {

    document.getElementById("selectedFile").innerHTML = file.name;

    document.getElementById("fileName").value = file.name;

    document.getElementById("fileSize").value =
        formatSize(file.size);

}

/*====================================
        Upload Animation
====================================*/

/*====================================
        Upload Animation
====================================*/

function uploadAnimation() {

    const progressBar =
        document.getElementById("progressBar");

    const encryption =
        document.getElementById("encryption").value;

    let progress = 0;

    progressBar.style.width = "0%";
    progressBar.innerHTML = "0%";

    const timer = setInterval(() => {

        progress++;

        progressBar.style.width =
            progress + "%";

        progressBar.innerHTML =
            progress + "%";
if (progress >= 100) {

    clearInterval(timer);

    const fileName =
        document.getElementById("fileName").value;

    const fileSize =
        document.getElementById("fileSize").value;

    let uploadedFiles =
        JSON.parse(
            localStorage.getItem("uploadedFiles")
        ) || [];
const exists = uploadedFiles.some(
    file => file.fileName.toLowerCase() === fileName.toLowerCase()
);

if (exists) {

    alert(
        "File already exists.\n\nPlease rename the file or delete the existing one."
    );

    return;
}
    uploadedFiles.push({

        fileName: fileName,
        fileSize: fileSize,
        encryption: encryption,
        uploadDate: new Date().toLocaleString()

    });

    localStorage.setItem(
        "uploadedFiles",
        JSON.stringify(uploadedFiles)
    );

    setTimeout(() => {

        alert(
            "File encrypted using " +
            encryption +
            " and uploaded successfully!"
        );

    }, 300);

}

    }, 35);

}

/*====================================
        Format File Size
====================================*/

function formatSize(bytes) {

    if (bytes < 1024)
        return bytes + " Bytes";

    if (bytes < 1048576)
        return (bytes / 1024).toFixed(2) + " KB";

    if (bytes < 1073741824)
        return (bytes / 1048576).toFixed(2) + " MB";

    return (bytes / 1073741824).toFixed(2) + " GB";

}

/*====================================
        Prevent Large Files
====================================*/

document.addEventListener("change", (e) => {

    if (e.target.id === "fileInput") {

        const file = e.target.files[0];

        if (!file)
            return;

        const maxSize = 50 * 1024 * 1024;

        if (file.size > maxSize) {

            alert("Maximum upload size is 50 MB.");

            e.target.value = "";

            document.getElementById("selectedFile").innerHTML =
                "No file selected";

            document.getElementById("fileName").value = "";

            document.getElementById("fileSize").value = "";

        }

    }

});

/*====================================
        Login Protection
====================================*/



/*====================================
        Logout
====================================*/

function logout() {

    if (confirm("Logout from your account?")) {

        sessionStorage.clear();

        window.location.href = "login.html";

    }

}

document.querySelectorAll("a").forEach(link => {

    if (link.textContent.trim() === "Logout") {

        link.addEventListener("click", (e) => {

            e.preventDefault();

            logout();

        });

    }

});

/*====================================
        Console Message
====================================*/

console.log(
    "V-GRT Secure Upload Module Loaded Successfully."
);