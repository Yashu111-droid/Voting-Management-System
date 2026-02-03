function registerVoter() {

    const voter = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        age: document.getElementById("age").value
    };

    fetch("http://localhost:8080/api/voters/register", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(voter)
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Registration failed");
        }
        return response.json();
    })
    .then(data => {
        document.getElementById("message").innerText =
            "Voter Registered with ID: " + data.id;
    })
    .catch(error => {
        document.getElementById("message").innerText =
            "Error: " + error.message;
    });
}
