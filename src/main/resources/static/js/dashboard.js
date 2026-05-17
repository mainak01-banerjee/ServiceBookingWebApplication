function togglePanel(buttonId) {
    const readingpanel = document.getElementById("reading-panel");
    const clientpanel = document.getElementById("client-panel");

    if (buttonId === "reading-panel-button") {
        if (window.getComputedStyle(readingpanel).display === "none") {
            readingpanel.style.display = "flex";
            clientpanel.style.display = "none";
        } else {
            readingpanel.style.display = "none";
            clientpanel.style.display = "none";
        }
    } else if (buttonId === "client-panel-button") {
        if (window.getComputedStyle(clientpanel).display === "none") {
            clientpanel.style.display = "flex";
            readingpanel.style.display = "none";
        } else {
            clientpanel.style.display = "none";
            readingpanel.style.display = "none";
        }
    }
}

function toggleForm(buttontotoggle){
    const readings=document.getElementById("reading-display");
    const form=document.getElementById("addreadingForm");
    const clients=document.getElementById("client-display");
    const addclientform=document.getElementById("addclientForm");
    const searchBar=document.getElementById("client-search-bar");

    if(buttontotoggle==="readings"){
        if(window.getComputedStyle(readings).display==="none"){
            readings.style.display="flex";
            form.style.display = "none";
            searchBar.style.display="none";
        }
        else{
            readings.style.display="none";
            form.display="none";
            searchBar.style.display="none";
        }
    }
    else if(buttontotoggle==="addreadingForm"){
        if(window.getComputedStyle(form).display === "none"){

            form.style.display = "flex";
            readings.style.display = "none";
            searchBar.style.display="none";
        }
        else{
            form.style.display = "none";
            readings.style.display = "none";
            searchBar.style.display="none";
        }
    }
    else if(buttontotoggle==="clients"){
        if(window.getComputedStyle(clients).display === "none"){
            clients.style.display = "flex";
            addclientform.style.display = "none";
            searchBar.style.display="flex";
        }
        else{
            clients.style.display="none";
            addclientform.style.display = "none";
            searchBar.style.display="none";
        }
    }
    else if(buttontotoggle==="addclientForm"){
        if(window.getComputedStyle(addclientform).display === "none"){
            addclientform.style.display = "flex";
            clients.style.display = "none";
            searchBar.style.display="none";
        }
        else{
            clients.style.display="none";
            addclientform.style.display = "none";
            searchBar.style.display="none";
        }
    }
}

async function generateReadings() {
    if(confirm("This will generate Ai-readings on the server?Proceed With Caution!!")){
        const readingspanel = document.getElementById("reading-panel");
        const clientspanel = document.getElementById("client-panel");

        readingspanel.style.display = "none";
        clientspanel.style.display = "none";

        document.querySelectorAll("button").forEach(btn => btn.disabled = true);


        const spinnermessage=document.getElementById("spinner-message");
        const spinner = document.getElementById("loadingSpinner");
        spinner.style.display = "flex";
        spinnermessage.style.display = "flex";
        const username = document.getElementById("username").textContent.trim();
        const password = document.getElementById("password").textContent.trim();

        const body = {
            username: username,
            password: password,
        }


        const uri = "/dashboard/generate-readings";
        try {
            const response = await fetch(uri, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(body)
            });

            const result = await response.json();
            if (response.ok) {
                alert("Readings generated successfully!");
            } else {
                alert(response.status);
            }

        } catch (err) {
            alert("Error occured!");
        }
        finally {
            spinner.style.display = "none";
            spinnermessage.style.display = "none";
            document.querySelectorAll("button").forEach(btn => btn.disabled = false);

        }

    }else {

        

    }
}

function showPayments(id){
    const payments=document.getElementById("payments-"+id);
    if(window.getComputedStyle(payments).display === "none"){
        payments.style.display = "flex";
    }
    else {
        payments.style.display = "none";
    }
}

async function addReading(event) {
    event.preventDefault(); // Prevent form submission

    const sign = document.getElementById("sign").value.trim();
    const flag=document.getElementById("flag").value.trim();
    const general = document.getElementById("general").value.trim();
    const career = document.getElementById("career").value.trim();
    const love = document.getElementById("love").value.trim();
    const finance = document.getElementById("finance").value.trim();
    const username = document.getElementById("username").textContent.trim();
    const password = document.getElementById("password").textContent.trim();
    const form = document.getElementById("add-ReadingForm");

    const body = {
        username: username,
        password: password,
        sign: sign,
        general:general,
        career:career,
        love:love,
        finance:finance,
        flag:flag
    };


    const uri = "/dashboard/add-reading"; // Replace with your server endpoint

    try {
        const response = await fetch(uri, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(body)
        });

        if (response.ok) {
            const result = await response.text();

            form.reset();
            alert("Reading Added Successfully");
            location.reload();
        } else {
            const error = await response.text();
            form.reset();
            alert("Error: " + error);
        }
    } catch (error) {
        console.error("Error adding reading:", error);
        form.reset();
        alert("Failed to add the reading. Please try again.");
    }
}
async function addClient(event) {
    event.preventDefault(); // Prevent form submission

    const name = document.getElementById("name").value.trim();
    const phone = document.getElementById("phone").value.trim();
    const email = document.getElementById("email").value.trim();
    const birthday = document.getElementById("birthday").value.trim();
    const birthtime = document.getElementById("birthtime").value.trim();
    const message = document.getElementById("message").value.trim();
    const transactionId = document.getElementById("transactionId").value.trim();
    const paymentType = document.getElementById("paymentType").value.trim();
    const amount = document.getElementById("amount").value.trim();
    const paymentDate = document.getElementById("paymentDate").value.trim();
    const reasonOfPayment = document.getElementById("reasonOfPayment").value.trim();
    const username = document.getElementById("username").textContent.trim();
    const password = document.getElementById("password").textContent.trim();
    const form = document.getElementById("add-ClientForm");

    const body = {
        username: username,
        password: password,
        name: name,
        phone: phone,
        email: email,
        birthday: birthday,
        birthtime: birthtime,
        message: message,
        payments: [
            {
                transactionId: transactionId,
                paymentType: paymentType,
                amount: amount,
                paymentDate: paymentDate,
                reasonOfPayment: reasonOfPayment
            }
        ]
    };

    console.log("Body being sent: ", body);

    const uri = "/dashboard/add-client"; // Replace with your server endpoint

    try {
        const response = await fetch(uri, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(body)
        });

        const result = await response.text();

        if (response.ok) {
            form.reset();
            alert(result); // Now correctly logging response from the server
            location.reload();
        } else {
            alert("Error: " + result);
        }
    } catch (error) {
        console.error("Error adding Client:", error);
        form.reset();
        alert("Failed to add the Client. Please try again.");
    }
}
async function addPayment(event){
    event.preventDefault();
    const username=document.getElementById("username").textContent.trim()
    const password=document.getElementById("password").textContent.trim();
    const form = document.getElementById("add-PaymentForm");
    const name=document.getElementById("clientname").value.trim();
    const phone =document.getElementById("clientphone").value.trim();
    const transactionId = document.getElementById("paymenttransactionId").value.trim();
    const paymentType = document.getElementById("paymentpaymentType").value.trim();
    const amount = document.getElementById("paymentamount").value.trim();
    const paymentDate = document.getElementById("paymentpaymentDate").value.trim();
    const reasonOfPayment = document.getElementById("paymentreasonOfPayment").value.trim();
    const body = {
        username: username,
        password: password,
        name: name,
        phone: phone,
        payments:[
            {
                transactionId:transactionId,
                paymentType: paymentType,
                amount: amount,
                paymentDate: paymentDate,
                reasonOfPayment: reasonOfPayment
            }
        ]
    };
    console.log(body);

    const uri = "/dashboard/add-client"; // Replace with your server endpoint

    try {
        const response = await fetch(uri, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(body)
        });

        const result = await response.text();

        if (response.ok) {
            form.reset();
            alert(result); // Now correctly logging response from the server
            location.reload();
        } else {
            alert("Error: " + result);
        }
    } catch (error) {
        console.error("Error adding Client:", error);
        form.reset();
        alert("Failed to add the Payment. Please try again.");
    }

}
function addPaymentForm(clientId){
    const clients =document.getElementById("clients");
    clients.style.display = "none";
    let name = document.getElementById("name-"+clientId).textContent.trim();

    let phone = document.getElementById("phone-"+clientId).textContent.trim();

    name=name.substring(6,name.length);
    phone=phone.substring(7,phone.length)
    console.log(name);
    console.log(phone);


    document.getElementById("clientname").setAttribute("value", name);
    document.getElementById("clientphone").setAttribute("value", phone);

    console.log()

    const addpaymentForm =document.getElementById("add-PaymentForm");
    addpaymentForm.style.display='flex';
}
function toggleClients(){
    const clients=document.getElementById("clients");
    const  form=document.getElementById("add-PaymentForm");

    document.getElementById("clientname").setAttribute("value", null);
    document.getElementById("clientphone").setAttribute("value", null);

    form.style.display = "none";
    clients.style.display = "flex";

}
function deleteReading(id) {
    const username = document.getElementById("username").textContent.trim();
    const password = document.getElementById("password").textContent.trim();
    let body={
        id:id,
        username:username,
        password:password,
    }
    if (confirm("Are you sure you want to delete this reading?")) {
        fetch(`/dashboard/delete-reading`, {
            method: 'POST',
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(body),
        })
            .then((response) => {
                if (response.ok) {
                    alert("Reading deleted successfully.");
                    location.reload(); // Reload the page to reflect changes
                } else {
                    alert("Failed to delete reading.");
                    location.reload();
                }
            })
            .catch((error) => {
                console.error("Error deleting reading:", error);
                alert("An error occurred while deleting the reading.");
            });
    }
}
async function deletePayment(pId){
    const username=document.getElementById("username").textContent.trim();
    const password=document.getElementById("password").textContent.trim();
    let body={
        id:pId,
        username:username,
        password:password
    }
    console.log(body);
    if (confirm("Are you sure you want to delete this Payment?")) {
        fetch(`/dashboard/delete-payment`, {
            method: 'POST',
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(body),
        })
            .then((response) => {
                if (response.ok) {
                    alert("Payment deleted successfully.");
                    location.reload();
                }
                else{
                    alert("Error deleting Payment. Please try again.");
                }
            }).catch((error) => {
                alert("Error deleting Payment. Please try again."+ error.message);
        });
    }
}
function deleteClient(id){
    const username = document.getElementById("username").textContent.trim();
    const password = document.getElementById("password").textContent.trim();
    let body={
        id:id,
        username:username,
        password:password,
    }
    if (confirm("Are you sure you want to delete this reading?")) {
        fetch(`/dashboard/delete-client`, {
            method: 'POST',
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(body),
        })
            .then((response) => {
            if (response.ok) {
                alert("Client deleted successfully.");
                location.reload();// Reload the page to reflect changes

            } else {
                alert("Failed to delete Client.");
                location.reload();
            }
        })
            .catch((error) => {
                console.error("Error deleting Client:", error);
                alert("An error occurred while deleting the Client:"+error.message);
            });
    }
}

function expandReading(id) {
    const span = document.getElementById("fullreading-"+id);
    if (window.getComputedStyle(span).display === "none"){
        span.style.display = "block";
        return;
    }
    else {
        span.style.display = "none";
    }



}

function searchClients() {
    var input = document.getElementById("search-input"); // Get the search input
    var filter = input.value.toLowerCase(); // Convert the search value to lowercase
    var clientDivs = document.querySelectorAll(".client"); // Get all client divs
    var noMatchesMessage = document.getElementById("no-matches-message"); // Get the "No matches found" message element

    var found = false; // Flag to track if any client is found

    clientDivs.forEach(function(clientDiv) {

        var id = clientDiv.querySelector(".data-id").textContent.toLowerCase();
        var name = clientDiv.querySelector(".data-name").textContent.toLowerCase();
        var phone = clientDiv.querySelector(".data-phone").textContent.toLowerCase();
        // var email = clientDiv.querySelector(".data-email").textContent ? clientDiv.querySelector(".data-email").textContent.toLowerCase() : ''; // Check if email is null
        var birthday = clientDiv.querySelector(".data-birthday").textContent.toLowerCase();

        // Check if the search term matches any of the data attributes
        if (name.includes(filter) || phone.includes(filter)  || birthday.includes(filter) || id.includes(filter)) {
            clientDiv.style.display = ""; // Show the client if it matches
            found = true; // Mark that a match was found
        } else {
            clientDiv.style.display = "none"; // Hide the client if it doesn't match
        }
    });

    // If no clients were found, show the "No matches found" message
    if (!found) {
        noMatchesMessage.style.display = "block";
    } else {
        noMatchesMessage.style.display = "none";
    }
}





