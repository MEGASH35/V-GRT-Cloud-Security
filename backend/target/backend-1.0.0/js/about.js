/*====================================================
        ABOUT.JS
        V-GRT Cloud Security System
=====================================================*/

document.addEventListener("DOMContentLoaded", function () {

    /*=========================================
            SCROLL REVEAL ANIMATION
    =========================================*/

    const revealElements = document.querySelectorAll(
        ".hero-content, .about-text, .about-image, .feature-card, .step, .member"
    );

    function revealOnScroll() {

        const trigger = window.innerHeight - 120;

        revealElements.forEach(function (element) {

            const top = element.getBoundingClientRect().top;

            if (top < trigger) {

                element.style.opacity = "1";
                element.style.transform = "translateY(0)";

            }

        });

    }

    revealElements.forEach(function (element) {

        element.style.opacity = "0";
        element.style.transform = "translateY(50px)";
        element.style.transition = "0.8s ease";

    });

    revealOnScroll();

    window.addEventListener("scroll", revealOnScroll);

    /*=========================================
            ACTIVE NAVIGATION
    =========================================*/

    const navLinks = document.querySelectorAll(".navbar a");

    navLinks.forEach(function (link) {

        link.addEventListener("click", function () {

            navLinks.forEach(function (item) {

                item.classList.remove("active");

            });

            this.classList.add("active");

        });

    });

});

/*=========================================
        SCROLL PROGRESS BAR
==========================================*/

const progressBar = document.createElement("div");

progressBar.style.position = "fixed";
progressBar.style.top = "0";
progressBar.style.left = "0";
progressBar.style.height = "4px";
progressBar.style.width = "0%";
progressBar.style.background = "#00e5ff";
progressBar.style.boxShadow = "0 0 15px cyan";
progressBar.style.zIndex = "9999";

document.body.appendChild(progressBar);

window.addEventListener("scroll", function () {

    const scrollTop = document.documentElement.scrollTop;

    const scrollHeight =
        document.documentElement.scrollHeight -
        document.documentElement.clientHeight;

    const width = (scrollTop / scrollHeight) * 100;

    progressBar.style.width = width + "%";

});

/*=========================================
        BACK TO TOP BUTTON
==========================================*/

const topButton = document.createElement("button");

topButton.innerHTML = "↑";

topButton.style.position = "fixed";
topButton.style.right = "25px";
topButton.style.bottom = "25px";
topButton.style.width = "50px";
topButton.style.height = "50px";
topButton.style.border = "none";
topButton.style.borderRadius = "50%";
topButton.style.cursor = "pointer";
topButton.style.background = "#00d4ff";
topButton.style.color = "#fff";
topButton.style.fontSize = "22px";
topButton.style.boxShadow = "0 0 20px cyan";
topButton.style.display = "none";
topButton.style.zIndex = "999";

document.body.appendChild(topButton);

window.addEventListener("scroll", function () {

    if (window.scrollY > 300) {

        topButton.style.display = "block";

    } else {

        topButton.style.display = "none";

    }

});

topButton.addEventListener("click", function () {

    window.scrollTo({

        top: 0,

        behavior: "smooth"

    });

});

/*=========================================
        FLOATING ICON EFFECT
==========================================*/

const icons = document.querySelectorAll(

    ".feature-card i, .step i, .member img"

);

icons.forEach(function (icon) {

    icon.addEventListener("mouseenter", function () {

        icon.style.transform = "scale(1.15) rotate(5deg)";
        icon.style.transition = "0.4s";

    });

    icon.addEventListener("mouseleave", function () {

        icon.style.transform = "scale(1) rotate(0deg)";

    });

});

/*=========================================
        HERO TITLE GLOW
==========================================*/

setInterval(function () {

    const title = document.querySelector(".hero h1");

    if (title) {

        title.style.textShadow =
            "0 0 15px cyan, 0 0 30px #00ffff";

        setTimeout(function () {

            title.style.textShadow = "none";

        }, 800);

    }

}, 3000);

/*=========================================
        CONSOLE MESSAGE
==========================================*/

console.log("Welcome to the V-GRT Cloud Security About Page");

/*=========================================
            END
==========================================*/