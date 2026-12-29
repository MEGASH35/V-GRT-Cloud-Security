document.addEventListener("DOMContentLoaded", () => {

    loadFiles();

});

function loadFiles() {

    fetch("CloudFilesServlet")

    .then(response => response.json())

    .then(files => {

        const tbody =
            document.getElementById(
                "fileTableBody"
            );

        if (!tbody) {
            return;
        }

        tbody.innerHTML = "";

        if (files.length === 0) {

            tbody.innerHTML = `

                <tr>
                    <td colspan="3">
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

                <td>${file.id}</td>

                <td>${file.fileName}</td>

                <td>${file.originalName}</td>

            `;

            tbody.appendChild(row);

        });

    })

    .catch(error => {

        console.error(error);

        const tbody =
            document.getElementById(
                "fileTableBody"
            );

        if (tbody) {

            tbody.innerHTML = `

                <tr>
                    <td colspan="3">
                        Error Loading Files
                    </td>
                </tr>

            `;
        }
    });
}