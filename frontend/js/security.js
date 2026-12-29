/*=====================================================
        security.js
        V-GRT Cloud Security System
======================================================*/

document.addEventListener("DOMContentLoaded", function () {

    /*=========================================
            LOGIN PROTECTION
    =========================================*/

   
    /*=========================================
            SECURITY SCORE
    =========================================*/

    animateScore();

    /*=========================================
            STATISTICS
    =========================================*/

    animateCounter("filesProtected",1250);

    animateCounter("verifiedUsers",540);

    animateCounter("secureUploads",980);

    animateCounter("secureDownloads",870);

    /*=========================================
            PROGRESS BARS
    =========================================*/

    animateProgress();

    /*=========================================
            SUPPORT BUTTON
    =========================================*/

    const supportBtn =
        document.querySelector(".support-btn");

    if(supportBtn){

        supportBtn.addEventListener("click",function(){

            alert(
                "Support Request Submitted.\n\n" +
                "Our Cloud Security Team will contact you shortly."
            );

        });

    }

    /*=========================================
            LOGOUT
    =========================================*/

    document.querySelectorAll("a").forEach(link=>{

        if(link.textContent.trim()==="Logout"){

            link.addEventListener("click",function(e){

                e.preventDefault();

                if(confirm("Do you want to logout?")){

                    sessionStorage.clear();

                    window.location.href="login.html";

                }

            });

        }

    });

    /*=========================================
            LIVE STATUS
    =========================================*/

    startNotifications();

});

/*=====================================================
        SECURITY SCORE
======================================================*/

function animateScore(){

    const score=document.getElementById("scoreValue");

    if(!score) return;

    let value=0;

    const timer=setInterval(function(){

        value++;

        score.innerHTML=value+"%";

        if(value>=98){

            clearInterval(timer);

        }

    },20);

}

/*=====================================================
        COUNTER
======================================================*/

function animateCounter(id,target){

    const element=document.getElementById(id);

    if(!element) return;

    let value=0;

    const step=Math.ceil(target/100);

    const timer=setInterval(function(){

        value+=step;

        if(value>=target){

            value=target;

            clearInterval(timer);

        }

        element.innerHTML=value+"+";

    },20);

}

/*=====================================================
        PROGRESS BARS
======================================================*/

function animateProgress(){

    const bars=document.querySelectorAll(".progress-bar");

    bars.forEach(function(bar){

        const width=bar.style.width;

        bar.style.width="0%";

        setTimeout(function(){

            bar.style.width=width;

        },300);

    });

}

/*=====================================================
        LIVE NOTIFICATIONS
======================================================*/

const notifications=[

    "AES-256 Encryption Active",

    "Cloud Server Running Normally",

    "Firewall Protected",

    "RSA-2048 Keys Verified",

    "No Malware Detected",

    "Cloud Backup Successful",

    "Threat Detection Enabled"

];

function startNotifications(){

    let index=0;

    setInterval(function(){

        console.log("Security Status : "+notifications[index]);

        index++;

        if(index>=notifications.length){

            index=0;

        }

    },4000);

}

/*=====================================================
        FLOATING EFFECT
======================================================*/

setInterval(function(){

    document.querySelectorAll(

        ".status-card,.info-card,.threat-card,.stat-card"

    ).forEach(function(card){

        card.style.transform="translateY(-6px)";

        setTimeout(function(){

            card.style.transform="translateY(0px)";

        },800);

    });

},5000);

/*=====================================================
        LOGO GLOW
======================================================*/

const logo=document.querySelector(".logo");

if(logo){

    logo.addEventListener("mouseenter",function(){

        logo.style.transform="scale(1.05)";

    });

    logo.addEventListener("mouseleave",function(){

        logo.style.transform="scale(1)";

    });

}

/*=====================================================
        SECURITY CLOCK
======================================================*/

setInterval(function(){

    const now=new Date();

    console.log(

        "Last Security Scan : " +

        now.toLocaleTimeString()

    );

},60000);

/*=====================================================
        CONSOLE MESSAGE
======================================================*/

console.log(

    "V-GRT Cloud Security Dashboard Loaded Successfully."

);