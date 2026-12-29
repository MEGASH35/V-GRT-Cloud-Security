/*=====================================================
        download.js
        V-GRT Cloud Security System
=====================================================*/

document.addEventListener("DOMContentLoaded", function () {

    loadFiles();

    document.querySelectorAll("a").forEach(link => {

        if (link.textContent.trim() === "Logout") {

            link.addEventListener("click", function (e) {

                e.preventDefault();

                logout();

            });

        }

    });

});

/*=====================================================
        LOAD FILES FROM SERVER
=====================================================*/

function loadFiles() {

    fetch("FileListServlet")

        .then(response => response.json())

        .then(files => {

            const tableBody =
                document.querySelector("#fileTable tbody");

            tableBody.innerHTML = "";

            if (files.length === 0) {

                tableBody.innerHTML =
                    "<tr><td colspan='7'>No Files Uploaded</td></tr>";

                return;
            }

            files.forEach(file => {

                const row = document.createElement("tr");

                row.innerHTML = `

                    <td>${file.fileName}</td>

                    <td>${file.fileType || "Unknown"}</td>

                    <td>${formatSize(file.fileSize)}</td>

                    <td>AES-256</td>

                   <td id="status-${file.id}">
    <span class="pending-badge">
        Waiting Approval
    </span>
<<td id="key-${file.id}">
    -
</td>

<td id="action-${file.id}">

    <button
        class="request-btn"
        onclick="requestAccess(${file.id}, this)">

        <i class="fa-solid fa-key"></i>

        Request Access

    </button>

</td>
                `;

                tableBody.appendChild(row);
                checkApprovalStatus(file.id);

            });

        })

        .catch(error => {

            console.error(error);

            alert("Unable to load uploaded files.");

        });

}/*=====================================================
        CHECK APPROVAL STATUS
=====================================================*/



function checkApprovalStatus(fileId) {

    fetch("CheckApprovalServlet?fileId=" + fileId)

    .then(response => response.text())

    .then(status => {

        if (status.trim() === "APPROVED") {
            fetch(
    "GetSecurityKeyServlet?fileId=" +
    fileId
)

.then(response => response.text())

.then(key => {

    document.getElementById(
        "key-" + fileId
    ).innerHTML = key;

});

            const statusCell =
                document.getElementById(
                    "status-" + fileId
                );

            const actionCell =
                document.getElementById(
                    "action-" + fileId
                );

            if (statusCell) {

                statusCell.innerHTML =

                    '<span class="approved-badge">' +
                    'Approved' +
                    '</span>';
            }

            if (actionCell) {

   actionCell.innerHTML =

    `<button
        class="download-btn"
        onclick="downloadFile(${fileId})">

        <i class="fa-solid fa-download"></i>
        Download
    </button>

    <button
        class="delete-btn"
        onclick="deleteFile(${fileId})">

        <i class="fa-solid fa-trash"></i>
        Delete
    </button>`;
}
        }

    })

    .catch(error => {

        console.error(
            "Approval Check Error:",
            error
        );

    });

}

/*=====================================================
        REQUEST ACCESS
=====================================================*/

function requestAccess(fileId, button) {

    fetch("RequestAccessServlet", {

        method: "POST",

        headers: {
            "Content-Type":
            "application/x-www-form-urlencoded"
        },

        body: "fileId=" + fileId

    })

    .then(response => response.text())

    .then(result => {

        if (result.trim() === "SUCCESS") {

            alert("Access request sent successfully.");

            button.disabled = true;

            button.innerHTML =
                '<i class="fa-solid fa-check"></i> Request Sent';

        }

        else {

            alert("Request failed.");

        }

    })

    .catch(error => {

        console.error(error);

        alert("Server error.");

    });

}



/*=====================================================
        DOWNLOAD FILE
=====================================================*/

function downloadFile(fileId) {

    const securityKey =
        prompt("Enter Security Key");

    if (!securityKey)
        return;

    fetch("VerifyKeyServlet", {

        method: "POST",

        headers: {
            "Content-Type":
            "application/x-www-form-urlencoded"
        },

        body:
            "fileId=" + fileId +
            "&securityKey=" +
            encodeURIComponent(securityKey)

    })

    .then(response => response.text())

    .then(result => {

        if (result.trim() === "VALID") {

            alert(
                "Security Key Verified Successfully"
            );

            window.location.href =
                "DownloadServlet?id=" + fileId;

        }

        else {

            alert(
                "Invalid Security Key"
            );

        }

    })

    .catch(error => {

        console.error(error);

        alert(
            "Verification Failed"
        );

    });

}/*=====================================================
        DELETE APPROVED REQUEST
=====================================================*/

function deleteFile(fileId) {

    if (!confirm("Are you sure you want to permanently delete this file?")) {
        return;
    }

    fetch("DeleteFileServlet", {

        method: "POST",

        headers: {
            "Content-Type":
            "application/x-www-form-urlencoded"
        },

        body: "id=" + fileId

    })

    .then(() => {

        alert("File deleted successfully");

        loadFiles(); // reload table

    })

    .catch(error => {

        console.error(error);

        alert("Delete failed");

    });
}
/*=====================================================
        FORMAT FILE SIZE
=====================================================*/

function formatSize(bytes) {

    if (bytes == null)
        return "-";

    if (bytes < 1024)
        return bytes + " Bytes";

    if (bytes < 1024 * 1024)
        return (bytes / 1024).toFixed(2) + " KB";

    if (bytes < 1024 * 1024 * 1024)
        return (bytes / (1024 * 1024)).toFixed(2) + " MB";

    return (bytes / (1024 * 1024 * 1024)).toFixed(2) + " GB";

}

/*=====================================================
        LOGOUT
=====================================================*/

function logout() {

    if (confirm("Logout?")) {

        window.location.href = "login.html";

    }

}

console.log("Download Module Loaded Successfully.");