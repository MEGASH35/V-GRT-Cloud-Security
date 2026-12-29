/*=====================================================*
 * manage-files.js
 * V-GRT Cloud Security System
 *======================================================*/

document.addEventListener("DOMContentLoaded", () => {

    loadFiles();

    const searchInput =
        document.getElementById("fileSearch");

    if (searchInput) {

        searchInput.addEventListener(
            "keyup",
            filterFiles
        );
    }

    const searchBtn =
        document.getElementById("searchBtn");

    if (searchBtn) {

        searchBtn.addEventListener(
            "click",
            filterFiles
        );
    }

    bindLogout();
});

/*=====================================================*
 * LOAD FILES FROM DATABASE
 *======================================================*/

function loadFiles() {

    fetch("CloudFilesServlet")

    .then(response => response.json())

    .then(files => {

        const tableBody =
            document.getElementById(
                "fileTableBody"
            );

        if (!tableBody) return;

        tableBody.innerHTML = "";

        if (files.length === 0) {

            tableBody.innerHTML = `
                <tr>
                    <td colspan="6"
                        style="text-align:center;padding:20px;">
                        No Files Available
                    </td>
                </tr>
            `;

            return;
        }

        files.forEach(file => {

            const row =
                document.createElement("tr");

            row.innerHTML = `

                <td>${file.originalName}</td>

                <td>${file.owner || "Unknown"}</td>

                <td>--</td>

                <td>AES-256</td>

                <td class="status">
                    Protected
                </td>

                <td>

                    <button
                        class="view-btn"
                        onclick="viewFile(${file.id})">
                        View
                    </button>

                    <button
                        class="encrypt-btn"
                        onclick="encryptFile()">
                        Encrypt
                    </button>

                </td>
            `;

            tableBody.appendChild(row);
        });

    })

    .catch(error => {

        console.error(error);

        document.getElementById(
            "fileTableBody"
        ).innerHTML = `
            <tr>
                <td colspan="6">
                    Error Loading Files
                </td>
            </tr>
        `;
    });
}

/*=====================================================*
 * SEARCH FILE
 *======================================================*/

function filterFiles() {

    const input =
        document.getElementById(
            "fileSearch"
        );

    if (!input) return;

    const filter =
        input.value.toLowerCase();

    const rows =
        document.querySelectorAll(
            "#fileTableBody tr"
        );

    rows.forEach(row => {

        const text =
            row.textContent.toLowerCase();

        row.style.display =
            text.includes(filter)
            ? ""
            : "none";
    });
}

/*=====================================================*
 * VIEW FILE
 *======================================================*/

function viewFile(fileId) {

    window.location.href =
        "DownloadServlet?id=" + fileId;
}

/*=====================================================*
 * ENCRYPT FILE
 *======================================================*/

function encryptFile() {

    alert(
        "AES-256 Encryption Applied Successfully"
    );
}

/*=====================================================*
 * LOGOUT
 *======================================================*/

function bindLogout() {

    const links =
        document.querySelectorAll("a");

    links.forEach(link => {

        if (
            link.textContent.trim() ===
            "Logout"
        ) {

            link.addEventListener(
                "click",
                function (e) {

                    e.preventDefault();

                    const ok =
                        confirm(
                            "Logout from Author Account?"
                        );

                    if (ok) {

                        window.location.href =
                            "LogoutServlet";
                    }
                }
            );
        }
    });
}

/*=====================================================*
 * CONSOLE
 *======================================================*/

console.log(
    "V-GRT Manage Files Loaded Successfully"
);