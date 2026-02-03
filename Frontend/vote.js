function castVote() {

    const voteData = {
        voterId: document.getElementById("voterId").value,
        candidateId: document.getElementById("candidateId").value
    };

    fetch("http://localhost:8080/api/votes/cast", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(voteData)
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Vote already cast or invalid data");
        }
        return response.json();
    })
    .then(data => {
        document.getElementById("message").innerText =
            "Vote Cast Successfully!";
    })
    .catch(error => {
        document.getElementById("message").innerText =
            error.message;
    });
}
