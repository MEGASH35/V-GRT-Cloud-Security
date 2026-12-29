/*=========================================
        dashboard.js
   V-GRT Cloud Security Dashboard
==========================================*/

document.addEventListener("DOMContentLoaded", () => {


    /*=====================================
        DISPLAY USER NAME
    =====================================*/

    const fullname =
        sessionStorage.getItem("fullname") || "Client";

    const username =
        sessionStorage.getItem("username") || "Client";

    const user1 = document.getElementById("username");
    const user2 = document.getElementById("welcomeUser");
    const user3 = document.getElementById("displayName");

    if(user1) user1.textContent = fullname;
    if(user2) user2.textContent = username;
    if(user3) user3.textContent = fullname;

    /*=====================================
        DASHBOARD COUNTERS
    =====================================*/

    animateCounter("totalFiles",25);
    animateCounter("encryptedFiles",25);

});

/*=========================================
        COUNTER ANIMATION
==========================================*/

function animateCounter(id,target){

    const element=document.getElementById(id);

    if(!element) return;

    let count=0;

    const speed=40;

    const timer=setInterval(()=>{

        count++;

        element.innerHTML=count;

        if(count>=target){

            clearInterval(timer);

        }

    },speed);

}

/*=========================================
        LOGOUT
==========================================*/

function logout(){

    const confirmLogout=
    confirm("Do you want to logout?");

    if(confirmLogout){

        sessionStorage.clear();

        window.location.href="login.html";

    }

}

/*=========================================
    LOGOUT BUTTON LISTENER
==========================================*/

document.addEventListener("click",function(e){

    const link=e.target.closest("a");

    if(!link) return;

    if(link.textContent.trim()==="Logout"){

        e.preventDefault();

        logout();

    }

});

/*=========================================
        LIVE DATE & TIME
==========================================*/

setInterval(()=>{

    const clock=document.getElementById("liveTime");

    if(clock){

        const now=new Date();

        clock.innerHTML=now.toLocaleString();

    }

},1000);

/*=========================================
        STORAGE BAR ANIMATION
==========================================*/

window.addEventListener("load",()=>{

    const bar=document.querySelector(".progress-bar");

    if(bar){

        bar.style.width="0%";

        setTimeout(()=>{

            bar.style.width="65%";

        },300);

    }

});

/*=========================================
        CARD HOVER SOUND
==========================================*/

const cards=document.querySelectorAll(
".card,.action-card,.security-card,.file-card,.device-card,.status-card"
);

cards.forEach(card=>{

    card.addEventListener("mouseenter",()=>{

        card.style.transform="translateY(-10px) scale(1.03)";

    });

    card.addEventListener("mouseleave",()=>{

        card.style.transform="translateY(0)";

    });

});

/*=========================================
        FLOATING GLOW EFFECT
==========================================*/

setInterval(()=>{

    const particles=document.querySelectorAll(".particles span");

    particles.forEach((particle)=>{

        particle.style.opacity=Math.random();

    });

},1500);

/*=========================================
        RANDOM SECURITY STATUS
==========================================*/

const status=[
    "Protected",
    "Encrypted",
    "Secure",
    "Verified"
];

setInterval(()=>{

    const securityCards=
    document.querySelectorAll(".security-card p");

    securityCards.forEach(card=>{

        card.innerHTML=
        status[Math.floor(Math.random()*status.length)];

    });

},5000);

/*=========================================
        WELCOME MESSAGE
==========================================*/

window.onload=function(){

    console.log(
        "Welcome to V-GRT Cloud Security Dashboard"
    );

};

/*=========================================
        DISABLE BACK AFTER LOGOUT
==========================================*/

history.pushState(null,null,location.href);

window.onpopstate=function(){

    history.go(1);

};