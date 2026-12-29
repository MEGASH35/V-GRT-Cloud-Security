/*=====================================================
        author-dashboard.js
        V-GRT Cloud Security System
======================================================*/

document.addEventListener("DOMContentLoaded", () => {

    /*=========================================
            LOGOUT LINK
    =========================================*/

    const logoutLink =
        document.getElementById("logoutLink");

    if (logoutLink) {

        logoutLink.addEventListener("click", function (e) {

            e.preventDefault();

            authorLogout();

        });

    }

});


/*=====================================================
            LOGOUT
======================================================*/

function authorLogout() {

    const confirmLogout =
        confirm("Do you want to logout?");

    if (confirmLogout) {

        window.location.href =
            "LogoutServlet";

    }

}


/*=====================================================
            FLOAT EFFECT
======================================================*/

setInterval(() => {

    document.querySelectorAll(
        ".card,  .activity-card, .analytics-card"
    ).forEach(card => {

        card.style.transform =
            "translateY(-5px)";

        setTimeout(() => {

            card.style.transform =
                "translateY(0px)";

        }, 600);

    });

}, 5000);


/*=====================================================
            DASHBOARD DATA
======================================================*/

function loadDashboardData() {

    const totalFiles =
        document.getElementById("totalFiles");

    const totalClients =
        document.getElementById("totalClients");

    const totalKeys =
        document.getElementById("totalKeys");

    const securityScore =
        document.getElementById("securityScore");

    if (totalFiles) {
        totalFiles.textContent = "0";
    }

    if (totalClients) {
        totalClients.textContent = "0";
    }

    if (totalKeys) {
        totalKeys.textContent = "0";
    }

    if (securityScore) {
        securityScore.textContent = "0%";
    }

}


/*=====================================================
            CONSOLE
======================================================*/

console.log(
    "V-GRT Author Dashboard Loaded Successfully."
);