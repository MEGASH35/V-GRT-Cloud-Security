document.addEventListener("DOMContentLoaded", () => {

    loadAuthorizedClients();

});

function loadAuthorizedClients() {

    fetch("AuthorizedClientsServlet")

    .then(response => response.json())

    .then(clients => {

        const tbody =
            document.getElementById(
                "clientTableBody"
            );

        if (!tbody) {
            return;
        }

        tbody.innerHTML = "";

        if (clients.length === 0) {

            tbody.innerHTML = `

                <tr>
                    <td colspan="4">
                        No Authorized Clients
                    </td>
                </tr>

            `;

            return;
        }

        clients.forEach(client => {

            const row =
                document.createElement("tr");

            row.innerHTML = `

                <td>${client.username}</td>

                <td>${client.userEmail}</td>

                <td>${client.fileId}</td>

                <td style="color:#00ff99;">
                    ${client.status}
                </td>

            `;

            tbody.appendChild(row);

        });

    })

    .catch(error => {

        console.error(error);

        const tbody =
            document.getElementById(
                "clientTableBody"
            );

        if (tbody) {

            tbody.innerHTML = `

                <tr>
                    <td colspan="4">
                        Error Loading Clients
                    </td>
                </tr>

            `;
        }

    });
}