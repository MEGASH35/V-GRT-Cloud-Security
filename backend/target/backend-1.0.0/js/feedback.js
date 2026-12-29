/*=====================================================
        feedback.js
        V-GRT Cloud Security System
======================================================*/

document.addEventListener("DOMContentLoaded", function () {

    /*=========================================
            LOGIN PROTECTION
    =========================================*/


    /*=========================================
            STAR RATING
    =========================================*/

    const stars = document.querySelectorAll(".star");
    const ratingInput = document.getElementById("rating");

    stars.forEach((star, index) => {

        star.addEventListener("click", function () {

            ratingInput.value = index + 1;

            stars.forEach((s, i) => {

                if (i <= index) {

                    s.classList.add("active");

                } else {

                    s.classList.remove("active");

                }

            });

        });

    });

    /*=========================================
            EMOJI SELECTION
    =========================================*/

    const emojis = document.querySelectorAll(".emoji");
    const emotionInput = document.getElementById("emotion");

    emojis.forEach(emoji => {

        emoji.addEventListener("click", function () {

            emojis.forEach(e => e.classList.remove("active"));

            this.classList.add("active");

            emotionInput.value = this.dataset.value;

        });

    });

    /*=========================================
            FORM SUBMIT
    =========================================*/

    const form = document.getElementById("feedbackForm");

    form.addEventListener("submit", function (e) {

        e.preventDefault();

        const name =
            document.getElementById("name").value.trim();

        const email =
            document.getElementById("email").value.trim();

        const rating =
            ratingInput.value;

        const emotion =
            emotionInput.value;

        const feature =
            document.getElementById("experience").value;

        const message =
            document.getElementById("message").value.trim();

        const agree =
            document.getElementById("agree").checked;

        if (name === "") {

            alert("Please enter your name.");

            return;

        }

        if (email === "") {

            alert("Please enter your email.");

            return;

        }

        if (rating === "0") {

            alert("Please give a star rating.");

            return;

        }

        if (emotion === "") {

            alert("Please select an emoji.");

            return;

        }

        if (feature === "") {

            alert("Please choose a feature.");

            return;

        }

        if (message === "") {

            alert("Please enter your feedback.");

            return;

        }

        if (!agree) {

            alert("Please accept the Privacy Policy.");

            return;

        }

        /*=====================================
                SAVE FEEDBACK
        =====================================*/

        const feedback = {

            name,

            email,

            rating,

            emotion,

            feature,

            message,

            recommend:
                document.querySelector(
                    "input[name='recommend']:checked"
                ).value,

            date:
                new Date().toLocaleString()

        };

        localStorage.setItem(
            "latestFeedback",
            JSON.stringify(feedback)
        );

        /*=====================================
                SHOW SUCCESS
        =====================================*/

        document
            .getElementById("successBox")
            .classList.add("show");

        form.reset();

        ratingInput.value = "0";

        emotionInput.value = "";

        stars.forEach(star =>
            star.classList.remove("active")
        );

        emojis.forEach(emoji =>
            emoji.classList.remove("active")
        );

    });

    /*=========================================
            CLOSE SUCCESS BOX
    =========================================*/

    const closeBtn =
        document.getElementById("closeSuccess");

    if (closeBtn) {

        closeBtn.addEventListener("click", function () {

            document
                .getElementById("successBox")
                .classList.remove("show");

        });

    }

    /*=========================================
            LOGOUT
    =========================================*/

    document.querySelectorAll("a").forEach(link => {

        if (link.textContent.trim() === "Logout") {

            link.addEventListener("click", function (e) {

                e.preventDefault();

                if (confirm("Do you want to logout?")) {

                    sessionStorage.clear();

                    window.location.href = "login.html";

                }

            });

        }

    });

});

/*=====================================================
        FLOATING CARD ANIMATION
======================================================*/

setInterval(function () {

    document.querySelectorAll(

        ".feedback-card,.stat-card,.contact-card"

    ).forEach(function (card) {

        card.style.transform = "translateY(-6px)";

        setTimeout(function () {

            card.style.transform = "translateY(0px)";

        }, 700);

    });

}, 5000);

/*=====================================================
        LOGO HOVER EFFECT
======================================================*/

const logo = document.querySelector(".logo");

if (logo) {

    logo.addEventListener("mouseenter", function () {

        logo.style.transform = "scale(1.05)";

    });

    logo.addEventListener("mouseleave", function () {

        logo.style.transform = "scale(1)";

    });

}

/*=====================================================
        CONSOLE MESSAGE
======================================================*/

console.log(
    "V-GRT Feedback Module Loaded Successfully."
);