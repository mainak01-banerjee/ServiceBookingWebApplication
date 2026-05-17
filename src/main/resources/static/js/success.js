function toggle() {
    const content = document.querySelector(".content");

    content.classList.toggle('active');
}
const copyBtn = document.getElementById("copyBtn");
copyBtn.disabled = true;
function getReciept(){
    const orderId = document.getElementById("orderId").textContent.trim();
    const key = document.getElementById("key").textContent.trim();

    if (!orderId || !key) return;

    const url = `/order/receipt?orderId=${encodeURIComponent(orderId)}&key=${encodeURIComponent(key)}`;

    fetch(url)
        .then(response => {
            if (!response.ok) throw new Error("Failed to fetch PDF");
            return response.blob();
        })
        .then(blob => {
            const link = document.createElement("a");
            link.href = window.URL.createObjectURL(blob);
            link.download = `receipt_${orderId}.pdf`;
            link.click();

            const downarrow = document.getElementById("down-arrow-1");
            downarrow.style.color="#ffb300";

            copyBtn.disabled = false;


        })
        .catch(err => {console.error(err)
        alert("Cannot download receipt at the moment please copy the link and try again in a few hours.");
            copyBtn.disabled = false;
        });

}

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
    id=null;
});


copyBtn.addEventListener("click", () => {
    const link = document.getElementById("receipt-link").textContent.trim();
    const orderId = document.getElementById("orderId").textContent.trim(); // ✅ get orderId here

    navigator.clipboard.writeText(link).then(() => {
        const originalText = copyBtn.innerHTML;

        copyBtn.innerHTML = "✅ Copied!";
        copyBtn.style.backgroundColor = "#d4f7d4";

        const downarrow = document.getElementById("down-arrow-2");
        downarrow.style.color="#ffb300";

        // Enable WhatsApp button
        const whatsappBtn = document.getElementById("whatsappBtn");
        whatsappBtn.classList.remove("deactivate");

        // Prefill WhatsApp text
        const serviceName = document.getElementById("service").textContent.trim();
        const amount = document.getElementById("amount").textContent.trim();
        whatsappBtn.href = `https://wa.me/9563192373?text=Hello,%20I%20have%20booked%20${encodeURIComponent(serviceName)}%20service%20from%20astrosatyaki.in%20with%20OrderID:%20${encodeURIComponent(orderId)}%20payment%20of%20Rs.${encodeURIComponent(amount)}%20successfully%20paid.`;
        whatsappBtn.target = "_blank";

        setTimeout(() => {
            copyBtn.innerHTML = originalText;
            copyBtn.style.backgroundColor = "#f3f3f3";
        }, 1500);
    }).catch(err => {
        console.error("Failed to copy: ", err);
    });
});
