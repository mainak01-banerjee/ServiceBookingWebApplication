const modal = document.getElementById('modal');
const overlay = document.getElementById('modalOverlay');
const form = document.getElementById('popupForm');
const closeModalButton = document.getElementById('closeModal');

// Function to show the modal
function showModal() {
    const isSubmitted = localStorage.getItem('formSubmitted');
    if (!isSubmitted) {
        modal.classList.add('active');
        overlay.classList.add('active');
    }
}

// Set a timer to show the modal every 30 seconds
window.onload = () => {
    setTimeout(showModal, 10000); // Show after 10 seconds initially
    setInterval(showModal, 15000); // Repeat every 30 seconds
};

// Close the modal on form submission and save submission status
form.addEventListener('submit', async (e) => {
    e.preventDefault(); // Prevent default submission for testing purposes
    localStorage.setItem('formSubmitted', 'true');
    modal.classList.remove('active');
    overlay.classList.remove('active');
    const nameInput = document.getElementById('name').value.trim();
    const emailInput = document.getElementById('email').value.trim();
    const phoneInput = document.getElementById('phone').value.trim();

    console.log(nameInput);
    console.log(emailInput);
    console.log(phoneInput);

    let data = {
        name: nameInput,
        email: emailInput,
        phone: phoneInput
    };

    console.log(data);
    const uri = "/contact"
    try{
        const response = await fetch(uri, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(data)
        });
        if (response.ok) {
            form.reset();
            alert("Signed In Successfully");

        }
    }catch(err) {
        alert("error occured!");
    }


});

// Close the modal when clicking the Close button
closeModalButton.addEventListener('click', () => {
    modal.classList.remove('active');
    overlay.classList.remove('active');
});

