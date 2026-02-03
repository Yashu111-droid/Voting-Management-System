function declareResults() {

    const requestBody = {
        electionName: "General Election"   // 🔴 MUST MATCH DB VALUE
    };

    fetch("http://localhost:8080/api/election-result/declare", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(requestBody)
    })
    .then(async response => {
        const data = await response.json();

        if (!response.ok) {
            throw new Error(data.messageString || "Failed to declare results");
        }
        return data;
    })
    .then(() => {
        document.getElementById("message").innerText =
            "Results declared successfully";
    })
    .catch(error => {
        document.getElementById("message").innerText =
            "Error: " + error.message;
    });
}


// 🔹 Load Results
function loadResults() {

    fetch("http://localhost:8080/api/election-result")
        .then(response => response.json())
        .then(data => {
            const list = document.getElementById("resultList");
            list.innerHTML = "";

            data.forEach(result => {
                const li = document.createElement("li");
                li.innerText =
                    "Candidate: " + result.candidateName +
                    " | Votes: " + result.voteCount;
                list.appendChild(li);
            });
        })
        .catch(error => {
            document.getElementById("message").innerText =
                "Error loading results";
        });
}
