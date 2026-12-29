/*=========================================
        LOGIN.JS
   V-GRT Cloud Security System
==========================================*/

document.addEventListener("DOMContentLoaded", function () {

    const loginForm = document.getElementById("loginForm");

    if (!loginForm) {
        console.error("loginForm not found");
        return;
    }

    const username = document.getElementById("email");
    const password = document.getElementById("password");
    const remember = document.getElementById("remember");

    // Load Remembered Username
    const rememberedUser = localStorage.getItem("rememberUser");

    if (rememberedUser) {

        username.value = rememberedUser;

        if (remember) {
            remember.checked = true;
        }
    }

    // Form Validation Only
    loginForm.addEventListener("submit", function (e) {

        const enteredUsername = username.value.trim();
        const enteredPassword = password.value.trim();

        if (enteredUsername === "") {

            e.preventDefault();
            alert("Please enter Username");
            username.focus();
            return;
        }

        if (enteredPassword === "") {

            e.preventDefault();
            alert("Please enter Password");
            password.focus();
            return;
        }

        // Remember Username

        if (remember && remember.checked) {

            localStorage.setItem(
                "rememberUser",
                enteredUsername
            );

        } else {

            localStorage.removeItem(
                "rememberUser"
            );
        }

        // DO NOT show Login Successful here
        // LoginServlet will decide success/failure

    });

    // Show Password While Holding Mouse

    password.addEventListener("mousedown", function () {

        password.type = "text";

    });

    password.addEventListener("mouseup", function () {

        password.type = "password";

    });

    password.addEventListener("mouseleave", function () {

        password.type = "password";

    });

});

// Disable Back Button

window.history.forward();

function noBack() {

    window.history.forward();

}

window.addEventListener("load", function () {

    console.log(
        "Welcome to V-GRT Cloud Security Login"
    );

});