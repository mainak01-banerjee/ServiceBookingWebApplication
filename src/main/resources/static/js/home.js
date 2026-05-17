


document.addEventListener("DOMContentLoaded", () => {
    const slider = document.getElementById('slider');
    const prev = document.getElementById('prev');
    const next = document.getElementById('next');

    const cardWidth = 270; // 300px card + 20px gap

    function scrollNext() {
        const maxScrollLeft = slider.scrollWidth - slider.clientWidth;

        if (Math.ceil(slider.scrollLeft + 1) >= maxScrollLeft) {
            // Loop back to start
            slider.scrollTo({ left: 0, behavior: 'smooth' });
        } else {
            slider.scrollBy({ left: cardWidth, behavior: 'smooth' });
        }
    }

    next.addEventListener('click', scrollNext);

    prev.addEventListener('click', () => {
        slider.scrollBy({ left: -cardWidth, behavior: 'smooth' });
    });

    // Auto-scroll setup
    let autoScroll;

    function startAutoScroll() {
        autoScroll = setInterval(scrollNext, 2000); // scroll every 2 seconds
    }

    function pauseAutoScroll() {
        clearInterval(autoScroll);
    }

    function resumeAutoScroll() {
        startAutoScroll();
    }

    // Pause on hover (even if hovering child elements)
    slider.addEventListener('mouseover', pauseAutoScroll);
    slider.addEventListener('mouseout', resumeAutoScroll);

    // Start auto scroll
    startAutoScroll();
});



let lastScrollY = window.pageYOffset;
let ticking = false;

function toggle() {
    const content = document.querySelector(".content");

    content.classList.toggle('active');
}

function smoothScrollEffect() {
    const scrolled = lastScrollY;
    const element = document.querySelector(".hero-text");
    const spline = document.querySelector("spline-viewer");
    const container =document.querySelector(".container");

    const elements = [element, spline].filter(Boolean); // remove nulls

    elements.forEach((e) => {
        const speed = 1.4;
        const yPos = -(scrolled * speed);
        e.style.transform = `translateY(${ -yPos / 2 }px)`;
    });

    ticking = false;
}

window.addEventListener('scroll', () => {
    lastScrollY = window.pageYOffset;

    if (!ticking) {
        requestAnimationFrame(smoothScrollEffect);
        ticking = true;
    }
});
document.addEventListener("DOMContentLoaded", () => {
    const animatedElements = document.querySelectorAll(".scroll-animate");
    const house=document.querySelectorAll(".house");

    const observer = new IntersectionObserver(
        (entries, observer) => {
            entries.forEach(entry => {
                if (entry.isIntersecting) {
                    entry.target.classList.add("animate-up");
                } else {
                    entry.target.classList.remove("animate-up");
                }
            });
        },
        {
            threshold: 0.5, // Adjust how much must be visible
        }
    );

    [...animatedElements, ...house].forEach(el => observer.observe(el));
});

function kundali(){
    window.location.href='/kundali';
}

const modal = document.getElementById('modal');
const overlay = document.getElementById('modalOverlay');
const form = document.getElementById('popup-Form');
const closeModalButton = document.getElementById('closeModal');
let id=null
// Function to show the modal
function createOrder(sid) {
        id=sid;
        modal.classList.add('active');
        overlay.classList.add('active');
        document.getElementById("spline-veiwer").style.display="none";
}

form.addEventListener('submit',  (e) => {
    e.preventDefault();

    const formData = new FormData(form);

    const name = formData.get("name");
    const email = formData.get("email");
    const phone = formData.get("phone");
    const birthday=formData.get("birthday");
    const sId=id;
    if(sId===null || birthday===null||phone===null||name===null){
        return;
    }
    if (!/^\d{10}$/.test(phone)) {
        alert("Please enter a valid 10-digit phone number");
        return;
    }


    let body ={
        name:name,
        email:email,
        phone:phone,
        birthday:birthday,
        serviceId:sId
    }


    fetch('/order/create', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(body)
    })
        .then(response => {
            if (response.ok) {   // shorthand for status 200–299
                return response.json();
            } else {
                throw new Error("Order creation failed with status " + response.status);
            }
        })
        .then(order => {
            if (!order || !order.id) {
                throw new Error("Invalid order response from server");
            }

            const options = {
                key: "rzp_live_RRhgpjQ73fBERz",
                amount: order.amount,
                currency: order.currency,
                name: "Astro Satyaki",
                image: "https://astrosatyaki.in/favicon.ico",
                description: order.notes?.[0] || "",
                order_id: order.id,
                callback_url: "/order/payment-callback",
                prefill: {
                    name: name.trim(),
                    email: email.trim(),
                    contact: '+91' + phone.trim()
                }
            };

            const rzp1 = new Razorpay(options);
            form.reset();
            modal.classList.remove('active');
            overlay.classList.remove('active');
            document.getElementById("spline-veiwer").style.display="none";
            id=null;
            rzp1.open();
        })
        .catch(error => {
            console.error("Order creation failed:", error);
            modal.classList.remove('active');
            overlay.classList.remove('active');
            id=null;
            alert("Something went wrong. Please try again.");
        });

});

closeModalButton.addEventListener('click', () => {
    modal.classList.remove('active');
    overlay.classList.remove('active');
    document.getElementById("spline-veiwer").style.display="";
    id=null;
});