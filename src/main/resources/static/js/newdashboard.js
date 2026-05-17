let token=localStorage.getItem("token");

let readings =null;
let clients= null;
let orders= null;
let analytics={
    totalClients:null,
    totalSuccessfulOrders:null,
    totalFailedOrders:null,
    totalRejectedOrders:null,
    totalRevenue:null,
    totalRefundedOrders:null,
    totalOrdersToRefund:null,
    totalAmountRefunded:null,
    totalAmountToRefund:null
}



function toggleSidebar() {

    const sidebar = document.getElementById("side-bar");
    const horbar = document.getElementById("hor-bar");
    const optionDescs = sidebar.querySelectorAll(".options-desc");

    if (sidebar.classList.contains("close")) {
        // Opening sidebar
        sidebar.classList.remove("close");
        horbar.classList.remove("active");
        if(activepanel){

            activepanel.classList.remove("expand")
        }

        optionDescs.forEach(desc => desc.style.display = "inline-block");
    } else {
        // Closing sidebar
        sidebar.classList.add("close");
        horbar.classList.add("active");
        if(activepanel){
            activepanel.classList.add("expand");
        }

        optionDescs.forEach(desc => desc.style.display = "none");

    }




}





let activepanel=null;

 function togglePanel(a){
     const horbar=document.getElementById("hor-bar");
    const readingspanel=document.getElementById("readings-panel");
    const readingspanelbutton=document.getElementById("readings-panel-button");
    const dashpanel=document.getElementById("dashboard-panel");
    const dashpanelbutton=document.getElementById("dashboard-panel-button");
    const clientpanel=document.getElementById("client-panel");
    const clientpanelbutton=document.getElementById("client-panel-button");
    const orderpanel=document.getElementById("order-panel");
    const orderpanelbutton=document.getElementById("order-panel-button");
    const settingpanel=document.getElementById("setting-panel");
    const settingpanelbutton=document.getElementById("setting-panel-button");
    activepanel=null;
    readingspanel.classList.remove("active")
     dashpanel.classList.remove("active");
    clientpanel.classList.remove("active")
     orderpanel.classList.remove("active");
    settingpanel.classList.remove("active");
     document.querySelectorAll(".sidebar-button").forEach(btn => btn.classList.remove("active"));
    if(a==="readings"){
        readingspanel.classList.add("active");
        if(horbar.classList.contains("active")){
            readingspanel.classList.add("expand");
        }
        readingspanelbutton.classList.add("active");
        activepanel=readingspanel;

    }
    if(a==="dashboard"){
        dashpanel.classList.add("active");
        if(horbar.classList.contains("active")){
            dashpanel.classList.add("expand");
        }
        dashpanelbutton.classList.add("active");
        activepanel=dashpanel;
    }
    if(a==="client"){
        clientpanel.classList.add("active");
        if(horbar.classList.contains("active")){
            clientpanel.classList.add("expand");
        }
        clientpanelbutton.classList.add("active");
        activepanel=clientpanel;
    }
    if(a==="order"){
        orderpanel.classList.add("active");
        if(horbar.classList.contains("active")){
            orderpanel.classList.add("expand");
        }
        orderpanelbutton.classList.add("active");
        activepanel=orderpanel;
    }
    if(a==="setting"){
        settingpanel.classList.add("active");
        if(horbar.classList.contains("active")){
            settingpanel.classList.add("expand");
        }
        settingpanelbutton.classList.add("active");
        activepanel=settingpanel;
    }
}
function toggleFullScreen() {
    const fullscreenElement = document.fullscreenElement;
    const btnIcon = document.getElementById("full-screen").querySelector("i");

    if (!fullscreenElement) {
        // Enter fullscreen
        document.documentElement.requestFullscreen().catch(err => {
            console.log(`Error attempting fullscreen: ${err.message}`);
        });
        btnIcon.classList.remove("fa-expand");
        btnIcon.classList.add("fa-compress");
    } else {
        // Exit fullscreen
        document.exitFullscreen();
        btnIcon.classList.remove("fa-compress");
        btnIcon.classList.add("fa-expand");
    }
}
function toggleNightMode() {
    const body = document.body;
    const buttonIcon = document.getElementById("night-mode").querySelector("i");

    body.classList.toggle("dark-mode");

    if (body.classList.contains("dark-mode")) {
        buttonIcon.classList.replace("fa-moon", "fa-sun");
        localStorage.setItem("theme", "dark");
    } else {
        buttonIcon.classList.replace("fa-sun", "fa-moon");
        localStorage.setItem("theme", "light");
    }
}
window.onload = () => {
    const savedTheme = localStorage.getItem("theme");
    const savedColor = localStorage.getItem("themeColor");

    if (savedTheme === "dark") {
        document.body.classList.add("dark-mode");
        document.getElementById("night-mode").querySelector("i")
            .classList.replace("fa-moon", "fa-sun");
    }

    if (savedColor) {
        document.documentElement.style.setProperty("--theme-colour", savedColor);
    }
    if(!token){
        window.location.href = "/login";
        console.log("redirecting ...");
    }else {
        getAnalytics();
    }
};
const notificationBtn = document.getElementById("notification-btn");
const notificationPanel = document.getElementById("notification-panel");


// Toggle dropdown
notificationBtn.addEventListener("click", () => {
    notificationPanel.style.display =
        notificationPanel.style.display === "block" ? "none" : "block";
});

function addNotification(message) {
    const list = document.getElementById("notification-list");
    const countBadge = document.getElementById("notification-count");

    // Add new message to panel
    const li = document.createElement("li");
    li.textContent = message;
    list.appendChild(li);

    // Update counter
    let count = parseInt(countBadge.textContent) || 0;
    count++;
    countBadge.textContent = count;
    countBadge.style.display = "inline-block";
}

function clearNotifications() {
    const list = document.getElementById("notification-list");
    const countBadge = document.getElementById("notification-count");

    list.innerHTML = "";
    countBadge.textContent = "0";
    countBadge.style.display = "none";
}

const themeBtn = document.getElementById("theme-btn");
const themeDropdown = document.getElementById("theme-dropdown");

const pastelColors = [
    "#FFD700", // Gold (bright)
    "#FF6347", // Tomato (bright)
    "#AEC6CF", // Pastel Blue
    "#FFB347", // Pastel Orange
    "#40E0D0", // Turquoise (bright)
    "#B39EB5", // Pastel Purple
    "#1E90FF", // Dodger Blue (bright)
    "#77DD77", // Pastel Green
    "#FF69B4", // Hot Pink (bright)
    "#FF6961", // Pastel Red
    "#32CD32", // Lime Green (bright)
    "#FFD1DC", // Pastel Pink
    "#9370DB", // Medium Purple (bright)
    "#FDFD96", // Pastel Yellow
    "#00CED1", // Dark Turquoise (bright)
    "#CFCFC4", // Pastel Gray
    "#FF8C00", // Dark Orange (bright)
    "#B0E0E6", // Pastel Cyan
    "#20B2AA", // Light Sea Green (bright)
    "#FFE4B5"  // Pastel Peach
];

function setThemeColor(color) {
    document.documentElement.style.setProperty("--theme-colour", color);
    localStorage.setItem("themeColor", color);
}
// Populate dropdown
pastelColors.forEach(color => {
    const btn = document.createElement("button");
    btn.style.backgroundColor = color;
    btn.classList.add("color-option");
    btn.addEventListener("click", () => {
        setThemeColor(color); // saves color in localStorage
        themeDropdown.style.display = "none"; // auto-close
    });

    themeDropdown.appendChild(btn);
});

// Toggle dropdown
themeBtn.addEventListener("click", (e) => {
    e.stopPropagation();
    if (themeDropdown.style.display === "grid") {
        themeDropdown.style.display = "none";
    } else {
        themeDropdown.style.display = "grid"; // only open on click
    }
});


// Close dropdown when clicking outside
document.addEventListener("click", (e) => {
    // Close notification panel if click is outside button and panel
    if (!notificationBtn.contains(e.target) && !notificationPanel.contains(e.target)) {
        notificationPanel.style.display = "none";
    }

    // Also close theme dropdown if click is outside
    if (!themeBtn.contains(e.target) && !themeDropdown.contains(e.target)) {
        themeDropdown.style.display = "none";
    }
});

function settings(){
    togglePanel("setting")
    populateSettings();
}
function populateSettings(){
    const settingspanel=document.getElementById("setting-panel-inside");

    settingspanel.innerHTML="";

    const logoutbutton=document.createElement("button");
    logoutbutton.classList.add("logout-button");
    logoutbutton.textContent="Logout";
    logoutbutton.onclick=logout;

    settingspanel.appendChild(logoutbutton);
}
function logout(){
    localStorage.removeItem("token");
    window.location.href="/login";
}

function getOrders(){
    togglePanel("order");
    if(!token){
        return;
    }

    fetch("/order/get-all-orders",{method:"POST",
        headers:{"Authorization":"Bearer "+token}
    }).then(response => {
        if (response.ok) {
            return response.json();
        }
    }).then(data => {
        if (data.message) {
            addNotification(data.message);
        }
        else {
            orders = data;

            populateOrders();

        }
    })
        .catch(err => {
            console.error(err)
            addNotification(err.message);
        });
}

function searchOrders() {
    const q = document.getElementById("order-search").value.trim().toLowerCase();
    if (!q) {
        populateOrders(); // full list
        return;
    }

    const filtered = orders.filter(o => {
        const safe = v => (v ?? "").toString().toLowerCase();
        return (
            safe(o.orderId).includes(q) ||
            safe(o.services).includes(q) ||
            safe(o.clientName).includes(q) ||
            safe(o.clientPhone).includes(q) ||
            safe(o.clientEmail).includes(q) ||
            safe(o.clientBirthDay).includes(q) ||
            safe(o.orderStatus).includes(q) ||
            safe(o.paymentStatus).includes(q) ||
            safe(o.amount).includes(q) ||
            safe(o.dateCreated).includes(q)||
            safe(o.secretKey).includes(q)// raw ISO string search
        );
    });

    populateOrders(filtered);
}

// render list (accordion style like clients)
function populateOrders(data = orders) {
    const container = document.getElementById("order-panel-inside");
    container.innerHTML = ""; // always clear

    if (!data || data.length === 0) {
        container.innerHTML = "<p>No clients or orders found.</p>";
        return;
    }

    data.forEach(order => {
        const card = document.createElement("div");
        card.className = "order-card";


        // build action buttons only if not completed or rejected
        let actionButtons = "";
        if (order.orderStatus === "ACCEPTED" && order.paymentStatus === "paid") {
            actionButtons = `
                <button title="completed" class="horbar-button" onclick="acceptOrder('${order.orderId}')">
                    <i class="fas fa-check"></i>
                </button>
                <button title="reject" class="horbar-button" onclick="rejectOrder('${order.orderId}')">
                    <i class="fas fa-times"></i>
                </button>
            `;
        }
        else if (order.orderStatus ==="REJECTED"&&order.paymentStatus === "toberefunded") {
            actionButtons = `
                <button title="refunded" class="horbar-button" onclick="RefundOrder('${order.orderId}')">
                    <i class="fas fa-arrows-rotate"></i> <i class="fas fa-dollar-sign"></i>
                </button>
            `;
        }

        card.innerHTML = `
            <div class="order-summary">
                <p><strong>Order ID:</strong> ${order.orderId}</p>
                <p><strong>Client:</strong> ${order.clientName}</p>
                <p><strong>Service:</strong> ${order.services}</p>
                <p><strong>Amount:</strong> Rs. ${order.amount}/-</p>
                <p><strong>Status:</strong> ${order.orderStatus} (${order.paymentStatus})</p>
                <button class="toggle-details">Show Details</button>
                ${actionButtons}
            </div>
            <div class="order-details" style="display:none;">
                <p><strong>Date Created:</strong> ${new Date(order.dateCreated).toLocaleString()}</p>
                <p><strong>Client Email:</strong> ${order.clientEmail ?? "-"}</p>
                <p><strong>Client Phone:</strong> ${order.clientPhone ?? "-"}</p>
                <p><strong>Client Birthday:</strong> ${order.clientBirthDay ?? "-"}</p>
                <p><strong>Secret Key:</strong> ${order.secretKey ?? "-"}</p>
            </div>
        `;

        const btn = card.querySelector(".toggle-details");
        const details = card.querySelector(".order-details");
        btn.addEventListener("click", () => {
            const open = details.style.display === "block";
            details.style.display = open ? "none" : "block";
            btn.textContent = open ? "Show Details" : "Hide Details";
        });

        container.appendChild(card);
    });
}
function RefundOrder(orderId){
    if(!token){
        return;
    }
    let body={
        username:username,
        password:password,
        orderId:orderId,
        changeOrderStatusTo: "REFUNDED"
    }
    fetch("/order/change-order-status", {
        method: "POST",
        headers: { "Content-Type": "application/json","Authorization":"Bearer "+token },
        body: JSON.stringify(body)
    })
        .then(async response => {
            let data;
            try {
                data = await response.json();
            } catch (e) {
                data = { message: await response.text() }; // fallback if backend returns HTML
            }

            if (!response.ok) {
                throw new Error(data.message || "Request failed with " + response.status);
            }

            addNotification(data.message);
            getOrders();
        })
        .catch(err => {
            console.error("acceptOrder error:", err.message);
            addNotification("Error: " + err.message);
        });

}
function acceptOrder(orderId) {
    if(!token){
        return;
    }
    let body={
        username:username,
        password:password,
        orderId:orderId,
        changeOrderStatusTo: "COMPLETED"
    }
    fetch("/order/change-order-status", {
        method: "POST",
        headers: { "Content-Type": "application/json","Authorization":"Bearer "+token },
        body: JSON.stringify(body)
    })
        .then(async response => {
            let data;
            try {
                data = await response.json();
            } catch (e) {
                data = { message: await response.text() }; // fallback if backend returns HTML
            }

            if (!response.ok) {
                throw new Error(data.message || "Request failed with " + response.status);
            }

            addNotification(data.message);
            getOrders();
        })
        .catch(err => {
            console.error("acceptOrder error:", err.message);
            addNotification("Error: " + err.message);
        });

}
function rejectOrder(orderId) {
    if(!token){
        return ;
    }
    let body={
        username:username,
        password:password,
        orderId:orderId,
        changeOrderStatusTo: "REJECTED"
    }
    fetch("/order/change-order-status", {
        method: "POST",
        headers: { "Content-Type": "application/json", "Authorization":"Bearer "+token },
        body: JSON.stringify(body)
    })
        .then(async response => {
            let data;
            try {
                data = await response.json();
            } catch (e) {
                data = { message: await response.text() }; // fallback if backend returns HTML
            }

            if (!response.ok) {
                throw new Error(data.message || "Request failed with " + response.status);
            }

            addNotification(data.message);
            getOrders();
        })
        .catch(err => {
            console.error("acceptOrder error:", err.message);
            addNotification("Error: " + err.message);
        });

}



function getClients(){
    togglePanel("client");
    if(!token){
        return;
    }

    fetch("/get-all-clients",{method:"POST",
        headers:{"Authorization":"Bearer "+token}
    }).then(response => {
        if (response.ok) {
            return response.json();
        }
    }).then(data => {
        if (data.message) {
            addNotification(data.message);
        }
        else {
            clients = data;
            populateClients();
        }
    })
        .catch(err => {
            console.error(err)
            addNotification(err.message);
        });
}

function searchClients() {
    const query = document.getElementById("client-search").value.toLowerCase().trim();
    if (!query) {
        populateClients(clients); // reset to full list
        return;
    }

    const filtered = clients.filter(client => {
        // check client fields
        const clientMatch =
            client.name?.toLowerCase().includes(query) ||
            client.phone?.toLowerCase().includes(query) ||
            client.email?.toLowerCase().includes(query) ||
            client.birthday?.toLowerCase().includes(query) ||
            client.birthtime?.toLowerCase().includes(query) ||
            client.message?.toLowerCase().includes(query);

        // check orders too
        const orderMatch = client.orders?.some(order =>
            order.orderId?.toLowerCase().includes(query) ||
            order.amount?.toString().toLowerCase().includes(query) ||
            order.paymentStatus?.toLowerCase().includes(query) ||
            order.orderStatus?.toLowerCase().includes(query) ||
            order.services?.toLowerCase().includes(query) ||
            new Date(order.dateCreated).toLocaleString().toLowerCase().includes(query)
        );

        return clientMatch || orderMatch;
    });

    populateClients(filtered);
}


function populateClients(data = clients) {
    const container = document.getElementById("client-panel-inside");
    container.innerHTML = ""; // clear old data

    if (!data || data.length === 0) {
        container.innerHTML = "<p>No clients or orders found.</p>";
        return;
    }

    data.forEach(client => {
        const clientDiv = document.createElement("div");
        clientDiv.className = "client-card";

        clientDiv.innerHTML = `
          <p><strong>Name:</strong> ${client.name}</p>
          <p><strong>Phone:</strong> ${client.phone}</p>
          <p><strong>Email:</strong> ${client.email}</p>
          <p><strong>Birthday:</strong> ${client.birthday ?? "-"}</p>
          <p><strong>Birthtime:</strong> ${client.birthtime ?? "-"}</p>
          <p><strong>Message:</strong> ${client.message ?? "-"}</p>
          <button class="toggle-orders">Show Orders (${client.orders.length})</button>
          <div class="orders-list" style="display:none; margin-top:10px;"></div>
        `;

        const ordersList = clientDiv.querySelector(".orders-list");
        if (client.orders && client.orders.length > 0) {
            client.orders.forEach(order => {
                const orderDiv = document.createElement("div");

                orderDiv.innerHTML = `
                  <p><strong>Order ID:</strong> ${order.orderId}</p>
                  <p><strong>Amount:</strong> Rs. ${order.amount}/-</p>
                  <p><strong>Payment Status:</strong> ${order.paymentStatus}</p>
                  <p><strong>Order Status:</strong> ${order.orderStatus}</p>
                  <p><strong>Service:</strong> ${order.services}</p>
                  <p><strong>Date:</strong> ${new Date(order.dateCreated).toLocaleString()}</p>
                `;
                ordersList.appendChild(orderDiv);
            });
        } else {
            ordersList.innerHTML = `<p>No orders found.</p>`;
        }

        const toggleBtn = clientDiv.querySelector(".toggle-orders");
        toggleBtn.addEventListener("click", () => {
            const isVisible = ordersList.style.display === "block";
            ordersList.style.display = isVisible ? "none" : "block";
            toggleBtn.textContent = isVisible
                ? `Show Orders (${client.orders.length})`
                : `Hide Orders (${client.orders.length})`;
        });

        container.appendChild(clientDiv);
    });
}



function getAnalytics(){
    togglePanel("dashboard");
   if(!token){
       return;
   }


    fetch("/get-analytics", {
        method: "POST",
        headers: { "Content-Type": "application/json" , "Authorization":"Bearer "+token}
    })
        .then(response => response.json())  // parse JSON
        .then(data => {
            if (data.message) {
                addNotification(data.message);
            } else {

                analytics.totalRevenue=data.totalRevenue;
                analytics.totalClients=data.totalClients;
                analytics.totalSuccessfulOrders=data.totalSuccessfulOrders;
                analytics.totalFailedOrders=data.totalFailedOrders;
                analytics.totalRejectedOrders=data.totalRejectedOrders;
                analytics.totalRefundedOrders=data.totalRefundedOrders;
                analytics.totalOrdersToRefund=data.totalOrdersToRefund;
                analytics.totalAmountRefunded=data.totalAmountRefunded;
                analytics.totalAmountToRefund=data.totalAmountToRefund;

                populateAnalytics();
            }
        })
        .catch(err => {
            console.error(err)
            addNotification(err.message);
        });

}
function populateAnalytics() {
    const panel = document.getElementById("dashboard-panel-inside");
    panel.innerHTML = ""; // Clear old content

    // A helper function to create one analytics box
    function createAnalyticsBox(labelText, value) {
        const box = document.createElement("div");
        box.classList.add("dashboard-card");

        const label = document.createElement("span");
        label.textContent = labelText + " ";

        const val = document.createElement("span");
        val.classList.add("val");
        if(labelText==="Total Earned" || labelText==="Total Refunded" || labelText==="Total Amount To Refund" ){
            if(value===null){
                value=0.0;
            }
            val.textContent = "Rs."+value+"/-";
        }
        else {
            val.textContent=value;
        }


        box.appendChild(val);
        box.appendChild(label);


        return box;
    }
    // Add all fields
    panel.appendChild(createAnalyticsBox("Total Earned", analytics.totalRevenue));
    panel.appendChild(createAnalyticsBox("Total Amount To Refund", analytics.totalAmountToRefund));
    panel.appendChild(createAnalyticsBox("Total Refunded", analytics.totalAmountRefunded));

    panel.appendChild(createAnalyticsBox("Total Clients", analytics.totalClients));
    panel.appendChild(createAnalyticsBox("Total Orders", analytics.totalSuccessfulOrders));
    panel.appendChild(createAnalyticsBox("Failed Orders", analytics.totalFailedOrders));
    panel.appendChild(createAnalyticsBox("Rejected Orders", analytics.totalRejectedOrders));
    panel.appendChild(createAnalyticsBox("Total Refunded Orders", analytics.totalRefundedOrders));
    panel.appendChild(createAnalyticsBox("Total Orders To Refund", analytics.totalOrdersToRefund));
}
function getReadingPanel(){
    togglePanel("readings");

    if(!token){
        return ;
    }
    fetch("/get-all-readings",{method:"POST",
        headers:{"Authorization":"Bearer "+token}
    }).then(response => {

            return response.json();
    }).then(data => {
        if (data.message) {
            addNotification(data.message);

        }
        else {
            readings = data;

            populateReadings();
        }

    })
        .catch(err => {
            console.error(err)
            addNotification(err.message);
        });
}
function populateReadings() {
    const panel = document.getElementById("readings-panel-inside");
    panel.innerHTML = ""; // clear previous

    if (!readings || readings.length === 0) {
        panel.innerHTML = "<p>No readings available.</p>";
        return;
    }

    readings.forEach(reading => {
        const card = document.createElement("div");
        card.classList.add("reading-card");

        card.innerHTML = `
            <div class="card-details">
             <h2>${reading.sign.toUpperCase()} - ${reading.year}</h2>
            <p><strong>Flag:</strong> ${reading.flag}</p>
            <p><strong>Date:</strong> ${reading.date}</p>

            <details>
              <summary><strong>General</strong></summary>
              <p>${reading.general}</p>
            </details>

            <details>
              <summary><strong>Career</strong></summary>
              <p>${reading.career}</p>
            </details>

            <details>
              <summary><strong>Finance</strong></summary>
              <p>${reading.finance}</p>
            </details>

            <details>
              <summary><strong>Love</strong></summary>
              <p>${reading.love}</p>
            </details>
            </div>
            <div class="card-menu">
                <button class="menu-button">⋮</button>
                <div class="menu-dropdown">
                    <button onclick="deleteReading(${reading.id})">Delete</button>
                </div>
            </div>
            
        `;

        panel.appendChild(card);

        const menuBtn = card.querySelector(".menu-button");
        const dropdown = card.querySelector(".menu-dropdown");

        menuBtn.addEventListener("click", () => {
            dropdown.classList.toggle("show");
        });


        document.addEventListener("click", (e) => {
            if (!menuBtn.contains(e.target) && !dropdown.contains(e.target)) {
                dropdown.classList.remove("show");
            }
        });

    });
}
function showOverlay() {
    document.getElementById("overlay").style.display = "flex";
}

function hideOverlay() {
    document.getElementById("overlay").style.display = "none";
}

function generateReadings() {
    showOverlay(); // block screen with spinner
    if(!token){
        return ;
    }
    fetch("/dashboard/generate-readings", { method: "POST",
        headers:{"Authorization":"Bearer "+token}
    }).then(response => {
            if (!response.ok) throw new Error("Failed to generate readings");
            return response.json();
        })
        .then(data => {
            getReadingPanel();
        })
        .catch(err => {
            console.error(err);
            addNotification(err.message);
        })
        .finally(() => {
            hideOverlay(); // always remove spinner
        });
}
function deleteReading(id){
    if(!token){
        return;
    }
    fetch("/delete-reading",{method:"POST",
    headers:{"Content-Type":"application/json","Authorization":"Bearer "+token}
    }).then(response => {

        return response.json();

    }).then(data => {
        addNotification(data.message);
        getReadingPanel();
    }).catch(err => {
            console.error(err)
            addNotification(err.message);
        });
}


const horBar = document.getElementById("hor-bar");
const sideBar = document.getElementById("side-bar");
const panels = [
    document.getElementById("reading-panel"),
    document.getElementById("client-panel"),
    document.getElementById("order-panel"),
    document.getElementById("setting-panel"),
    document.getElementById("dash-panel"),
    document.getElementById("body")
];

// Listen on the whole window (mobile touch)
window.addEventListener("touchend", (e) => {
    // Only close sidebar if it's currently open
    if (!horBar.classList.contains("active")) {
        // Check if the touch target is NOT inside the sidebar
        if (!sideBar.contains(e.target)) {
            toggleSidebar(); // close the sidebar
        }
    }
});

console.log("!!!DO NOT PASTE ANYTHING HERE YOU MIGHT GET HACKED!!!")



