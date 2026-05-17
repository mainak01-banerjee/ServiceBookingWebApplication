

function countUp(elementId, maxValue, speed, increment) {
    let count = 0;
    const element = document.getElementById(elementId);

    const interval = setInterval(() => {
        element.textContent = count;
        count += increment; // Increment by the specified value
        if (count >= maxValue) {
            element.textContent = maxValue; // Ensure it stops exactly at maxValue
            clearInterval(interval); // Stop the counter
        }
    }, speed);
}

// Initialize counters with adjusted speeds and increments
countUp("experience-counter", 10, 300, 1); // Experience: Count to 10 in 300ms intervals
countUp("customers-counter", 10000, 2, 10); // Customers: Count to 10,000 very fast
countUp("charts-counter", 20000, 1, 10); // Charts: Count to 20,000 even faster








function toggle() {
    const content = document.querySelector(".content");

    content.classList.toggle('active');
}