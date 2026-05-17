let token = localStorage.getItem("token");
window.onload = function () {
    if (token) {
        window.location.href = "/dashboard";
    }
}
function toggleForm() {
    const loginForm = document.getElementById("loginForm");
    const registerForm = document.getElementById("registerForm");

    const isLoginVisible = loginForm.style.display !== "none";

    loginForm.style.display = isLoginVisible ? "none" : "flex";
    registerForm.style.display = isLoginVisible ? "flex" : "none";

    // clear messages
    document.getElementById("message").textContent = "";
    document.getElementById("rmessage").textContent = "";
}


document.getElementById("loginForm").addEventListener("submit", e => {
    e.preventDefault();
    const username = document.getElementById("username");
    const password = document.getElementById("password");
    const message = document.getElementById("message");

    fetch("/auth/authenticate", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            username: username.value.trim(),
            password: password.value.trim()
        })
    })
        .then(r => {
            return r.json();
        })
        .then(data => {
            localStorage.setItem("token", data.token);
            window.location.href = "/dashboard";
        })
        .catch(err => message.textContent = err.message);
});

document.getElementById("registerForm").addEventListener("submit", e => {
    e.preventDefault();
    const masterUsername = document.getElementById("masterusername");
    const masterPassword = document.getElementById("masterpassword");
    const username = document.getElementById("rusername");
    const password = document.getElementById("rpassword");
    const message = document.getElementById("rmessage");

    fetch("/auth/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            masterUsername: masterUsername.value.trim(),
            masterPassword: masterPassword.value.trim(),
            username: username.value.trim(),
            password: password.value.trim()
        })
    })
        .then(r => {
            return r.json();
        })
        .then(data => {
            localStorage.setItem("token", data.token);
            window.location.href = "/dashboard";
        })
        .catch(err => message.textContent = err.message);
});


