
/*=====================================
        REGISTER.JS
   V-GRT Cloud Security System
======================================*/

document.addEventListener("DOMContentLoaded", () => {

    const form = document.getElementById("registerForm");

    if (!form) return;

    form.addEventListener("submit", function (e) {

        // Stop submission until validation succeeds
        e.preventDefault();

        const fullname = document.getElementById("fullname").value.trim();
        const username = document.getElementById("username").value.trim();
        const email = document.getElementById("email").value.trim();
        const mobile = document.getElementById("mobile").value.trim();
        const password = document.getElementById("password").value;
        const confirmPassword = document.getElementById("confirmPassword").value;
        const gender = document.getElementById("gender").value;
        const dob = document.getElementById("dob").value;
        const address = document.getElementById("address").value.trim();
        const question = document.getElementById("question").value;
        const answer = document.getElementById("answer").value.trim();

        if (!/^[A-Za-z ]{3,50}$/.test(fullname)) {
            alert("Enter a valid Full Name.");
            return;
        }

        if (!/^[A-Za-z0-9_]{4,20}$/.test(username)) {
            alert("Username must contain 4-20 letters, numbers or underscore.");
            return;
        }

        if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
            alert("Enter a valid Email Address.");
            return;
        }

        if (!/^[6-9]\d{9}$/.test(mobile)) {
            alert("Enter a valid 10-digit Mobile Number.");
            return;
        }

        const passwordRegex =
            /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@#$%^&+=!]).{8,}$/;

        if (!passwordRegex.test(password)) {
            alert(
                "Password must contain:\n" +
                "Minimum 8 characters\n" +
                "One uppercase letter\n" +
                "One lowercase letter\n" +
                "One number\n" +
                "One special character"
            );
            return;
        }

        if (password !== confirmPassword) {
            alert("Passwords do not match.");
            return;
        }

        if (!gender) {
            alert("Please select Gender.");
            return;
        }

        if (!dob) {
            alert("Select Date of Birth.");
            return;
        }

        const birthDate = new Date(dob);
        const today = new Date();

        let age = today.getFullYear() - birthDate.getFullYear();

        const month = today.getMonth() - birthDate.getMonth();

        if (
            month < 0 ||
            (month === 0 && today.getDate() < birthDate.getDate())
        ) {
            age--;
        }

        if (age < 18) {
            alert("User must be at least 18 years old.");
            return;
        }

        if (address.length < 10) {
            alert("Please enter a valid Address.");
            return;
        }

        if (!question) {
            alert("Please select a Security Question.");
            return;
        }

        if (answer.length < 3) {
            alert("Please enter a valid Security Answer.");
            return;
        }

        // Submit actual form data to RegisterServlet
        HTMLFormElement.prototype.submit.call(form);
    });

    // Reset confirmation
    form.addEventListener("reset", function (e) {

        const confirmReset = confirm(
            "Are you sure you want to clear all fields?"
        );

        if (!confirmReset) {
            e.preventDefault();
        }
    });

    // Show password while focused
    const password = document.getElementById("password");
    const confirmPassword = document.getElementById("confirmPassword");

    password.addEventListener("focus", () => {
        password.type = "text";
    });

    password.addEventListener("blur", () => {
        password.type = "password";
    });

    confirmPassword.addEventListener("focus", () => {
        confirmPassword.type = "text";
    });

    confirmPassword.addEventListener("blur", () => {
        confirmPassword.type = "password";
    });

});

console.log("V-GRT Registration Module Loaded Successfully.");
