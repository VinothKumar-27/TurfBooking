const API = "http://localhost:8080/slots";

async function getSlots() {

    const response = await fetch(API);
    const data = await response.json();

    let rows = "";

    data.forEach(slot => {

        rows += `
        <tr>
            <td>${slot.customerName}</td>
            <td>${slot.date}</td>
            <td>${slot.time}</td>
            <td>${slot.price}</td>

            <td>
                <button onclick="deleteSlot(${slot.id})">
                    Delete
                </button>
            </td>
        </tr>
        `;
    });

    document.getElementById("slotTable").innerHTML = rows;
}

async function addSlot() {

    const slot = {

        customerName: document.getElementById("name").value,
        date: document.getElementById("date").value,
        time: document.getElementById("time").value,
        price: document.getElementById("price").value
    };

    await fetch(API, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(slot)
    });

    getSlots();
}

async function deleteSlot(id) {

    await fetch(API + "/" + id, {
        method: "DELETE"
    });

    getSlots();
}

getSlots();