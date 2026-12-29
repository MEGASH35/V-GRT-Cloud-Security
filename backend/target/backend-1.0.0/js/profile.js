/*=====================================================
        PROFILE.JS
        V-GRT Cloud Security System
======================================================*/

document.addEventListener("DOMContentLoaded", () => {

    /*=========================================
            LOGIN PROTECTION
    =========================================*/

   
    }

    /*=========================================
            LOAD PROFILE DATA
    =========================================*/

    loadProfile();

    /*=========================================
            BUTTON EVENTS
    =========================================*/

    const editBtn =
        document.getElementById("editProfile");

    const passwordBtn =
        document.getElementById("changePassword");

    const downloadBtn =
        document.getElementById("downloadProfile");

    const logoutBtn =
        document.getElementById("logoutBtn");

    const photoBtn =
        document.getElementById("changePhoto");

    if (editBtn) {

        editBtn.addEventListener(
            "click",
            editProfile
        );

    }

    if (passwordBtn) {

        passwordBtn.addEventListener(
            "click",
            changePassword
        );

    }

    if (downloadBtn) {

        downloadBtn.addEventListener(
            "click",
            downloadProfile
        );

    }

    if (logoutBtn) {

        logoutBtn.addEventListener(
            "click",
            logout
        );

    }

    if (photoBtn) {

        photoBtn.addEventListener(
            "click",
            changePhoto
        );

    }

});

/*=====================================================
        LOAD PROFILE
======================================================*/

function loadProfile() {

    const profile =
        JSON.parse(
            localStorage.getItem("clientProfile")
        );

    if (!profile) return;

    setValue("clientName", profile.name);
    setValue("fullName", profile.name);
    setValue("email", profile.email);
    setValue("mobile", profile.mobile);
    setValue("country", profile.country);
    setValue("city", profile.city);
    setValue("address", profile.address);

}

function setValue(id, value) {

    const element =
        document.getElementById(id);

    if (!element) return;

    if (
        element.tagName === "INPUT"
    ) {

        element.value = value;

    } else {

        element.textContent = value;

    }

}

/*=====================================================
        EDIT PROFILE
======================================================*/

function editProfile() {

    const fullName =
        document.getElementById("fullName");

    const mobile =
        document.getElementById("mobile");

    const country =
        document.getElementById("country");

    const city =
        document.getElementById("city");

    const address =
        document.getElementById("address");

    const isReadonly =
        fullName.hasAttribute("readonly");

    if (isReadonly) {

        fullName.removeAttribute("readonly");
        mobile.removeAttribute("readonly");
        country.removeAttribute("readonly");
        city.removeAttribute("readonly");
        address.removeAttribute("readonly");

        alert(
            "Edit Mode Enabled.\n\nYou can now update your profile."
        );

    } else {

        const profile = {

            name: fullName.value,
            email:
                document.getElementById("email").value,
            mobile: mobile.value,
            country: country.value,
            city: city.value,
            address: address.value

        };

        localStorage.setItem(
            "clientProfile",
            JSON.stringify(profile)
        );

        fullName.setAttribute(
            "readonly",
            true
        );

        mobile.setAttribute(
            "readonly",
            true
        );

        country.setAttribute(
            "readonly",
            true
        );

        city.setAttribute(
            "readonly",
            true
        );

        address.setAttribute(
            "readonly",
            true
        );

        document.getElementById(
            "clientName"
        ).textContent = profile.name;

        alert(
            "Profile Updated Successfully."
        );

    }

}

/*=====================================================
        CHANGE PASSWORD
======================================================*/

function changePassword() {

    const currentPassword =
        prompt("Enter Current Password");

    if (!currentPassword) return;

    const newPassword =
        prompt("Enter New Password");

    if (!newPassword) return;

    if (newPassword.length < 6) {

        alert(
            "Password must contain at least 6 characters."
        );

        return;

    }

    localStorage.setItem(
        "clientPassword",
        newPassword
    );

    alert(
        "Password Changed Successfully."
    );

}

/*=====================================================
        DOWNLOAD PROFILE
======================================================*/

function downloadProfile() {

    const name =
        document.getElementById("fullName").value;

    const email =
        document.getElementById("email").value;

    const mobile =
        document.getElementById("mobile").value;

    const country =
        document.getElementById("country").value;

    const city =
        document.getElementById("city").value;

    const text =

`V-GRT CLOUD SECURITY PROFILE

Name      : ${name}
Email     : ${email}
Mobile    : ${mobile}
Country   : ${country}
City      : ${city}

Generated : ${new Date().toLocaleString()}

Status    : Verified Client

Java Based Cloud Security System
`;

    const blob =
        new Blob(
            [text],
            { type: "text/plain" }
        );

    const url =
        URL.createObjectURL(blob);

    const link =
        document.createElement("a");

    link.href = url;

    link.download =
        "Client_Profile.txt";

    document.body.appendChild(link);

    link.click();

    document.body.removeChild(link);

    URL.revokeObjectURL(url);

    alert(
        "Profile Downloaded Successfully."
    );

}

/*=====================================================
        CHANGE PHOTO
======================================================*/

function changePhoto() {

    alert(
        "Profile photo upload feature will be connected with Java Backend."
    );

}

/*=====================================================
        LOGOUT
======================================================*/

function logout() {

    const confirmLogout =
        confirm(
            "Do you want to logout?"
        );

    if (!confirmLogout) return;

    sessionStorage.clear();

    alert(
        "Logged Out Successfully."
    );

    window.location.href =
        "login.html";

}

/*=====================================================
        FLOATING ANIMATION
======================================================*/

setInterval(() => {

    document.querySelectorAll(

        ".profile-card,.cloud-box,.security-box,.stat-box"

    ).forEach(card => {

        card.style.transform =
            "translateY(-5px)";

        setTimeout(() => {

            card.style.transform =
                "translateY(0px)";

        }, 700);

    });

}, 5000);

/*=====================================================
        LOGO EFFECT
======================================================*/

const logo =
    document.querySelector(".logo");

if (logo) {

    logo.addEventListener(
        "mouseenter",
        () => {

            logo.style.transform =
                "scale(1.05)";

        }
    );

    logo.addEventListener(
        "mouseleave",
        () => {

            logo.style.transform =
                "scale(1)";

        }
    );

}

/*=====================================================
        CONSOLE MESSAGE
======================================================*/

console.log(
    "V-GRT Profile Module Loaded Successfully."
);