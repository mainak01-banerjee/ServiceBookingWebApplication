let timeout = 600;

let rashi="";
let rashi_nakshatra="";
let Asc="";
let Name="";
let birthdate=null;

async function fetchLocationSuggestions(query) {
    if (query.length < 4) return;

    clearTimeout(timeout);
    timeout = setTimeout(async () => {
        const response = await fetch(`https://nominatim.openstreetmap.org/search?q=${query}&format=json&limit=5`);
        const locations = await response.json();

        let dropdown = document.getElementById("locationDropdown");
        dropdown.innerHTML = ""; // Clear previous results

        locations.forEach(loc => {
            let option = document.createElement("div");
            option.classList.add("dropdown-item");
            option.textContent = loc.display_name;
            option.dataset.lat = loc.lat;
            option.dataset.lon = loc.lon;

            option.addEventListener("click", function() {
                document.getElementById("locationInput").value = loc.display_name;
                document.getElementById("latitude").value = loc.lat;
                document.getElementById("longitude").value = loc.lon;
                dropdown.innerHTML = ""; // Clear dropdown after selection
            });

            dropdown.appendChild(option);
        });
    }, 500); // Adding a delay to avoid excessive API calls
}

async function submitForm(event) {
    event.preventDefault();
    const form=document.getElementById("kundali-form");
    const kundali=document.getElementById("kundali");
    form.style.display = "none";
    const loader=document.getElementById("loadingBar");
    const svg=document.getElementById("east-svg-container");
    loader.style.display = "block";
    document.getElementById("submitBtn").disabled = true;



    const formData = {
        name: document.getElementById("name").value,
        phone: document.getElementById("phone").value,
        email: document.getElementById("email").value,
        date: document.getElementById("birthdate").value,
        time: document.getElementById("birthtime").value,
        latitude: parseFloat(document.getElementById("latitude").value),
        longitude: parseFloat(document.getElementById("longitude").value)
    };

    Name=formData.name;
    birthdate=formData.date;

    console.log(formData);

    if (!formData.latitude || !formData.longitude || isNaN(parseFloat(formData.latitude)) || isNaN(parseFloat(formData.longitude))) {
        alert("Please select a valid location from the dropdown.");
        form.style.display = "block";
        document.getElementById("loadingBar").style.display = "none";
        document.getElementById("submitBtn").disabled = false;
        return;
    }

    if (!formData.date || !formData.time ||
        !formData.latitude || !formData.longitude ||
        !formData.name.trim() || !formData.phone.trim() || !formData.email.trim()) {
        form.style.display = "flex";
        loader.style.display="none";
        document.getElementById("submitBtn").disabled = false;

        alert("Please enter all details");
        return;
    }




    fetch("/getkundali", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(formData),
    })
        .then(response => response.json())  // Ensure this line is present
        .then(data => {
            console.log("Parsed Data:", data);// Debugging
            console.log(data);
            let planet_details=data.planets;
            console.log(planet_details);
            addPlanets(planet_details);
            addSVG(data)
            form.style.display = "none";

            svg.style.display = "flex";

            kundali.style.display = "flex";
            document.getElementById("hero").style.marginTop="11%";

            loader.style.display = "none";

            form.reset();

            //document.getElementById("svg-container").style.display = "block";

            // Process the data...
        })
        .catch(error => {
            console.error("Error fetching kundali:", error)
        });
}
function addSVG(jsonData) {
    document.getElementById("east-indian").style.display = "flex";

    document.getElementById('east-svg-container').innerHTML = jsonData.Esvg;
    document.getElementById("north-svg-container").innerHTML=jsonData.svg;
}

function addPlanets(planets) {
    // Get the parent div where the planet table will be added
    const planetDetailsDiv = document.getElementById('planet-details');

    if(document.querySelector(".planet-table")){
        return;
    }

    // Create a table element
    const table = document.createElement('table');
    table.classList.add('planet-table'); // Optional: add a class for styling

    // Create the table header
    const headerRow = document.createElement('tr');
    const headers = ['Planet', 'House', 'Nakshatra', 'Longitude', 'House Longitude', 'Pada'];
    headers.forEach(headerText => {
        const th = document.createElement('th');
        th.textContent = headerText;
        headerRow.appendChild(th);
    });
    table.appendChild(headerRow);

    // Iterate through each planet in the planets object
    Object.entries(planets).forEach(([pname, details]) => {

        if(pname==="Moon"){
            rashi=details.house;
            rashi_nakshatra=details.nakshatra;

        }
        if(pname==="ASC"){
            Asc=pname.sign;
        }
        // Create a table row for each planet
        const row = document.createElement('tr');

        // Create and append a cell for each property of the planet
        const pnameCell = document.createElement('td');
        pnameCell.textContent = pname;
        row.appendChild(pnameCell);

        const houseCell = document.createElement('td');
        houseCell.textContent = details.house;
        row.appendChild(houseCell);

        const nakshatraCell = document.createElement('td');
        nakshatraCell.textContent = details.nakshatra;
        row.appendChild(nakshatraCell);

        const longitudeCell = document.createElement('td');
        longitudeCell.textContent = details.longitude.toFixed(2);
        row.appendChild(longitudeCell);

        const houseLongitudeCell = document.createElement('td');
        houseLongitudeCell.textContent = details.house_longitude.toFixed(2);
        row.appendChild(houseLongitudeCell);

        const padaCell = document.createElement('td');
        padaCell.textContent = details.pada;
        row.appendChild(padaCell);

        // Append the row to the table
        table.appendChild(row);
    });

    // Append the table to the parent div
    planetDetailsDiv.appendChild(table);
    setRashi();
}

function setRashi(){
    if (document.querySelector('.details')) {
        return;
    }
    const kundali = document.getElementById("kundali");

// Get the reference elements
    const svgContainer = document.getElementById("svg-container");
    const planetDetails = document.getElementById("planet-details");

// Create a new div for details
    const detailsDiv = document.createElement("div");
    detailsDiv.classList.add("details");


// Add content inside the details div
    detailsDiv.innerHTML = `
    <p><strong>Name:</strong> ${Name}</p>
    <p><strong>Birthday:</strong> ${birthdate}</p>
    <p><strong>Rashi:</strong> ${rashi}</p>
    <p><strong>Rashi Nakshatra:</strong> ${rashi_nakshatra}</p>
`;

// Insert details div between svg-container and planet-details
    kundali.insertBefore(detailsDiv, planetDetails);
}
function toggleKundali(region){
    const northindian=document.getElementById("north-indian");
    const eastindian=document.getElementById("east-indian");
    const northsvg=document.getElementById("north-svg-container");
    const eastsvg=document.getElementById("east-svg-container");

    if(region==="north"){
        if(window.getComputedStyle(northsvg).display==="none" || window.getComputedStyle(northsvg).display==="none"){
            northsvg.style.display="flex";
            northindian.style.display="flex";
            eastsvg.style.display="none";
            eastindian.style.display="none";
        }
        else{
            northsvg.style.display="none";
            northindian.style.display="none";
            eastsvg.style.display="flex";
            eastindian.style.display="flex";
        }
    }
    if(region==="east"){
        if(window.getComputedStyle(eastsvg).display==="none" || window.getComputedStyle(eastsvg).display==="none"){
            northsvg.style.display="none";
            northindian.style.display="none";
            eastsvg.style.display="flex";
            eastindian.style.display="flex";
        }
        else{
            northsvg.style.display="flex";
            northindian.style.display="flex";
            eastsvg.style.display="none";
            eastindian.style.display="none";
        }
    }


}



function back(){
    location.reload();
}


document.getElementById("kundali-form").addEventListener("submit", submitForm);