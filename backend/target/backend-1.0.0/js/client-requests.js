/*=====================================================
        client-requests.js
        V-GRT Cloud Security System
======================================================*/

document.addEventListener("DOMContentLoaded", () => {

    loadRequests();

    animateStats();

    startClock();

    console.log(
        "V-GRT Client Requests Module Loaded Successfully."
    );

});

/*=====================================================
            LOAD REQUESTS
======================================================*/

function loadRequests() {

   fetch("ClientRequestsServlet")

        .then(response => response.json())

        .then(requests => {

            const tbody =
                document.querySelector("#requestTable tbody");

            if (!tbody)
                return;

            tbody.innerHTML = "";

            if (requests.length === 0) {

                tbody.innerHTML =
                    "<tr><td colspan='6'>No Requests Found</td></tr>";

                return;
            }

            requests.forEach(req => {

                const row =
                    document.createElement("tr");

                row.innerHTML = `

                    <td>${req.id}</td>

                    <td>${req.username}</td>

                    <td>${req.userEmail}</td>

                    <td>${req.fileId}</td>

                    <td style="color:${getStatusColor(req.requestStatus)}">
                        ${req.requestStatus}
                    </td>

                    <td>

                        ${
                            req.requestStatus === "Pending"

                            ?

                            `
                            <button
                                class="approve-btn"
                                onclick="approveRequest(${req.id})">

                                Approve

                            </button>

                            <button
                                class="reject-btn"
                                onclick="rejectRequest(${req.id})">

                                Reject

                            </button>
                            `

                            :

                            "-"
                        }

                    </td>

                `;

                tbody.appendChild(row);

            });

        })

        .catch(error => {

            console.error(error);

            alert("Unable to load requests.");

        });

}

/*=====================================================
            APPROVE REQUEST
======================================================*/

function approveRequest(requestId) {

    fetch("ApproveRequestServlet", {

        method: "POST",

        headers: {
            "Content-Type":
            "application/x-www-form-urlencoded"
        },

        body: "requestId=" + requestId

    })

    .then(response => response.text())

    .then(result => {
if (result.trim() === "SUCCESS") {

    alert("Request Approved Successfully");
    window.location.href = "author-dashboard.html";



}

        else {

            alert("Approval Failed");

        }

    })

    .catch(error => {

        console.error(error);

        alert("Server Error");

    });

}

/*=====================================================
            REJECT REQUEST
======================================================*/

function rejectRequest(requestId) {

    fetch("RejectRequestServlet", {

        method: "POST",

        headers: {
            "Content-Type":
            "application/x-www-form-urlencoded"
        },

        body: "requestId=" + requestId

    })

    .then(response => response.text())

    .then(result => {

        if (result.trim() === "SUCCESS") {

            alert("Request Rejected Successfully");

            loadRequests();

        }

        else {

            alert("Reject Failed");

        }

    })

    .catch(error => {

        console.error(error);

        alert("Server Error");

    });

}

/*=====================================================
            STATUS COLOR
======================================================*/

function getStatusColor(status) {

    switch (status) {

        case "Approved":
            return "#00ff99";

        case "Rejected":
            return "#ff5252";

        default:
            return "#ffd700";

    }

}

/*=====================================================
            STATS ANIMATION
======================================================*/

function animateStats() {

    const cards =
        document.querySelectorAll(
            ".stat-card h2"
        );

    cards.forEach(card => {

        const value =
            parseInt(card.innerText);

        if (isNaN(value))
            return;

        let count = 0;

        const speed =
            Math.ceil(value / 50);

        const timer =
            setInterval(() => {

                count += speed;

                if (count >= value) {

                    count = value;

                    clearInterval(timer);

                }

                card.innerText =
                    count;

            }, 30);

    });

}

/*=====================================================
            LOGOUT
======================================================*/

function logoutAuthor() {

    if (confirm("Do you want to logout?")) {

        window.location.href =
            "LogoutServlet";

    }

}

/*=====================================================
            CLOCK
======================================================*/

function startClock() {

    const footer =
        document.querySelector("footer");

    if (!footer)
        return;

    const clock =
        document.createElement("p");

    footer.appendChild(clock);

    setInterval(() => {

        clock.innerText =
            "Server Time : " +
            new Date().toLocaleTimeString();

    }, 1000);

}

/*=====================================================
            CARD GLOW EFFECT
======================================================*/

setInterval(() => {

    document.querySelectorAll(
        ".stat-card, .analytics-card, .security-card, .history-card"
    ).forEach(card => {

        card.style.boxShadow =
            "0 0 25px cyan";

        setTimeout(() => {

            card.style.boxShadow =
                "0 0 15px rgba(0,229,255,.15)";

        }, 700);

    });

}, 4000);