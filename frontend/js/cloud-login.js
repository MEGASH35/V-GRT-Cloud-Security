document.addEventListener("DOMContentLoaded", () => {

    const loginForm =
        document.getElementById(
            "cloudLoginForm"
        );

    if (!loginForm) {
        return;
    }

    loginForm.addEventListener(
        "submit",
        function(event) {

            event.preventDefault();

            const username =
                document.getElementById(
                    "username"
                ).value.trim();

            const password =
                document.getElementById(
                    "password"
                ).value.trim();

            if (username === "") {

                alert(
                    "Enter Username"
                );

                return;
            }

            if (password === "") {

                alert(
                    "Enter Password"
                );

                return;
            }

            fetch(
                "CloudLoginServlet",
                {
                    method: "POST",

                    headers: {
                        "Content-Type":
                        "application/x-www-form-urlencoded"
                    },

                    body:
                        "username=" +
                        encodeURIComponent(username)
                        +
                        "&password=" +
                        encodeURIComponent(password)
                }
            )

            .then(response =>
                response.text()
            )

            .then(result => {

                if (
                    result.trim() ===
                    "SUCCESS"
                ) {

                    window.location.href =
                        "cloud-dashboard.html";

                } else {

                    alert(
                        "Invalid Username or Password"
                    );
                }
            })

            .catch(error => {

                console.error(error);

                alert(
                    "Server Error"
                );
            });
        }
    );
});