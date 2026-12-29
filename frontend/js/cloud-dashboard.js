document.addEventListener("DOMContentLoaded", () => {

    loadFileCount();

    loadClientCount();

});

/* =========================
   FILE COUNT
========================= */

function loadFileCount() {

    fetch("CloudDashboardServlet?action=fileCount")

    .then(response => response.text())

    .then(count => {

        document.getElementById(
            "fileCount"
        ).innerText = count;

    })

    .catch(error => {

        console.error(error);

    });
}

/* =========================
   CLIENT COUNT
========================= */

function loadClientCount() {

    fetch(
        "CloudDashboardServlet?action=clientCount"
    )

    .then(response => response.text())

    .then(count => {

        document.getElementById(
            "clientCount"
        ).innerText = count;

    })

    .catch(error => {

        console.error(error);

    });
}