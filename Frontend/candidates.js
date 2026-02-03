function loadCandidates() {

    fetch("http://localhost:8080/api/candidate")
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to fetch candidates");
            }
            return response.json();
        })
        .then(data => {
            const list = document.getElementById("candidateList");
            list.innerHTML = "";

            data.forEach(candidate => {
                const li = document.createElement("li");
                li.innerText =
                    "ID: " + candidate.id +
                    " | Name: " + candidate.name +
                    " | Party: " + candidate.party;

                list.appendChild(li);
            });
        })
        .catch(error => {
            alert(error.message);
        });
}
