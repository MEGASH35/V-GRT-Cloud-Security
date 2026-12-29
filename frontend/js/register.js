/*=====================================
        REGISTER.JS
   V-GRT Cloud Security System
======================================*/

const form = document.getElementById("registerForm");

form.addEventListener("submit", function (e) {

    

    // ===============================
    // Get Values
    // ===============================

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

    // ===============================
    // Full Name
    // ===============================

    const nameRegex = /^[A-Za-z ]{3,50}$/;

    if (!nameRegex.test(fullname)) {
        alert("Enter a valid Full Name.");
        return;
    }

    // ===============================
    // Username
    // ===============================

    const userRegex = /^[A-Za-z0-9_]{4,20}$/;

    if (!userRegex.test(username)) {
        alert("Username must contain 4-20 letters, numbers or underscore.");
        return;
    }

    // ===============================
    // Email
    // ===============================

    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!emailRegex.test(email)) {
        alert("Enter a valid Email Address.");
        return;
    }

    // ===============================
    // Mobile Number
    // ===============================

    const mobileRegex = /^[6-9]\d{9}$/;

    if (!mobileRegex.test(mobile)) {
        alert("Enter a valid 10-digit Mobile Number.");
        return;
    }

    // ===============================
    // Password Validation
    // ===============================

    const passwordRegex =
        /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@#$%^&+=!]).{8,}$/;

    if (!passwordRegex.test(password)) {

        alert(
            "Password must contain:\n\n" +
            "• Minimum 8 characters\n" +
            "• One uppercase letter\n" +
            "• One lowercase letter\n" +
            "• One number\n" +
            "• One special character"
        );

        return;
    }

    // ===============================
    // Confirm Password
    // ===============================

    if (password !== confirmPassword) {
        alert("Passwords do not match.");
        return;
    }

    // ===============================
    // Gender
    // ===============================

    if (gender === "") {
        alert("Please select Gender.");
        return;
    }

    // ===============================
    // Date of Birth
    // ===============================

    if (dob === "") {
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

    // ===============================
    // Address
    // ===============================

    if (address.length < 10) {
        alert("Please enter a valid Address.");
        return;
    }

    // ===============================
    // Security Question
    // ===============================

    if (question === "") {
        alert("Please select a Security Question.");
        return;
    }

    // ===============================
    // Security Answer
    // ===============================

    if (answer.length < 3) {
        alert("Please enter a valid Security Answer.");
        return;
    }

    // ===============================
    // Success
    // ===============================

   alert("Registration Successful!");
         form.submit();

    // Save user data in Local Storage (Demo)

    const user = {

        fullname,
        username,
        email,
        mobile,
        password,
        gender,
        dob,
        address,
        question,
        answer

    };

   

});

// ===============================
// Reset Confirmation
// ===============================

form.addEventListener("reset", function () {

    const confirmReset = confirm(
        "Are you sure you want to clear all fields?"
    );

    if (!confirmReset) {
        event.preventDefault();
    }

});

// ===============================
// Show Password
// ===============================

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