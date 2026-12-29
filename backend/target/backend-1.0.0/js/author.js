/*=====================================================
        author.js
        V-GRT Cloud Security System
======================================================*/

document.addEventListener("DOMContentLoaded", () => {

    /*=========================================
            REMEMBER AUTHOR ID
    =========================================*/

    const savedAuthor = localStorage.getItem("authorRemember");

    if (savedAuthor) {
        const authorId = document.getElementById("authorId");

        if (authorId) {
            authorId.value = savedAuthor;
        }

        const remember = document.getElementById("rememberMe");

        if (remember) {
            remember.checked = true;
        }
    }

    /*=========================================
            PASSWORD TOGGLE
    =========================================*/

    const passwordField = document.getElementById("authorPassword");
    const togglePassword = document.getElementById("togglePassword");

    if (togglePassword && passwordField) {

        togglePassword.addEventListener("click", () => {

            if (passwordField.type === "password") {

                passwordField.type = "text";
                togglePassword.classList.replace("fa-eye", "fa-eye-slash");

            } else {

                passwordField.type = "password";
                togglePassword.classList.replace("fa-eye-slash", "fa-eye");

            }

        });

    }

    /*=========================================
            REMEMBER AUTHOR ID ONLY
            (Backend handles login)
    =========================================*/

    const form = document.getElementById("authorLoginForm");

    if (form) {

        form.addEventListener("submit", () => {

            const remember =
                document.getElementById("rememberMe");

            const authorId =
                document.getElementById("authorId");

            if (remember && authorId) {

                if (remember.checked) {

                    localStorage.setItem(
                        "authorRemember",
                        authorId.value.trim()
                    );

                } else {

                    localStorage.removeItem(
                        "authorRemember"
                    );

                }

            }

            // DO NOT use preventDefault().
            // Allow the form to submit to LoginServlet.

        });

    }

});

/*=====================================================
            LOGOUT
======================================================*/

function authorLogout() {

    if (confirm("Logout from Author Account?")) {

        window.location.href =
            "LogoutServlet";

    }

}

/*=====================================================
            REMOVE FRONTEND LOGIN CHECK
======================================================*/

// Backend AuthFilter and HttpSession
// already verify login.
// Do NOT use sessionStorage.

function checkAuthorLogin() {

    // Intentionally left empty.

}

/*=====================================================
            APPROVE REQUEST
======================================================*/

function approveRequest(fileName) {

    alert("Request approved for: " + fileName);

}

/*=====================================================
            LOGO EFFECT
======================================================*/

const logo = document.querySelector(".logo");

if (logo) {

    logo.addEventListener("mouseenter", () => {

        logo.style.transform = "scale(1.05)";

    });

    logo.addEventListener("mouseleave", () => {

        logo.style.transform = "scale(1)";

    });

}

console.log("Author Module Loaded Successfully");