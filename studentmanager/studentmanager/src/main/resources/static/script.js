const api = "http://localhost:8080/api/students";

// ➕ ADD
async function saveStudent() {
    const student = {
        name: document.getElementById("name").value,
        surname: document.getElementById("surname").value,
        age: parseInt(document.getElementById("age").value),
        email: document.getElementById("email").value,
        university: {id: 1}
    };

    await fetch("http://localhost:8080/post", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(student)
    });

    alert("Student added successfully!");
}

// 📋 LOAD ALL
function loadStudents() {
    fetch("http://localhost:8080/showAll")
        .then(response => response.json())
        .then(data => {
            const tableBody = document.getElementById("tableBody");
            tableBody.innerHTML = "";

            data.forEach(student => {
                const row = document.createElement("tr");
                row.innerHTML = `
                    <td>${student.id}</td>
                    <td>${student.name}</td>
                    <td>${student.surname}</td>
                    <td>${student.age}</td>
                    <td>${student.email}</td>
                    <td>${student.university?.name || ""}</td>
                    <td><input type="checkbox" class="student-checkbox" value="${student.id}"></td>
                `;
                tableBody.appendChild(row);
            });
        })
        .catch(error => console.error("Xəta:", error));
}

// ✅ UPDATE / DELETE seçilmişlər
function sendSelected(action) {
    const checkboxes = document.querySelectorAll(".student-checkbox:checked");
    const ids = Array.from(checkboxes).map(cb => cb.value);

    if (ids.length === 0) {
        console.log("Heç nə seçilməyib!");
        return;
    }

    let payload = { ids, action };

    if (action === "update") {
        payload.data = {
            name: document.getElementById("name").value,
            surname: document.getElementById("surname").value,
            age: document.getElementById("age").value,
            email: document.getElementById("email").value,
            university: document.getElementById("university").value
        };
    }

    fetch("http://localhost:8080/delete", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
    })
        .then(() => loadStudents());
}

// 🧹 CLEAR FORM
function resetForm() {
    document.querySelectorAll("input").forEach(i => i.value = "");
}
