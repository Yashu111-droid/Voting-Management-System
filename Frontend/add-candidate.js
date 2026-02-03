function addCandidate() {

    const name = document.getElementById("name").value;
    const party = document.getElementById("party").value;

    if (name === "" || party === "") {
        document.getElementById("message").innerText =
            "Please fill all fields";
        return;
    }

    const candidate = {
        name: name,
        party: party
    };

    fetch("http://localhost:8080/api/candidate/add", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(candidate)
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Failed to add candidate");
        }
        return response.text();   // ✅ backend returns STRING
    })
    .then(message => {
        document.getElementById("message").innerText = message;
        document.getElementById("name").value = "";
        document.getElementById("party").value = "";
    })
    .catch(error => {
        document.getElementById("message").innerText = error.message;
    });
}
