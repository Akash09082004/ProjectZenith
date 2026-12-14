// --- REGISTER LOGIC ---
const regForm = document.getElementById('regForm');

if (regForm) {
    regForm.addEventListener('submit', async (e) => {
        e.preventDefault();

        const data = {
            fullName: document.getElementById('rName').value,
            email: document.getElementById('rEmail').value,
            password: document.getElementById('rPass').value,
            age: document.getElementById('rAge').value,
            sport: document.getElementById('rSport').value,
            gender: document.getElementById('rGender').value, // <--- NEW GENDER FIELD
            role: "Athlete",
            position: "All Rounder"
        };

        try {
            const res = await fetch('http://localhost:8082/api/auth/register', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(data)
            });

            if (res.ok) {
                const user = await res.json();
                localStorage.setItem("zenithUserId", user.id);
                localStorage.setItem("zenithUserName", user.fullName);
                localStorage.setItem("zenithUserSport", user.sport);

                alert("Account Created! Redirecting...");
                window.location.href = "dashboard.html";
            } else {
                alert("Registration Failed. Try a different email.");
            }
        } catch (err) {
            console.error(err);
            alert("Server Error. Check Backend.");
        }
    });
}

// --- LOGIN LOGIC ---
const loginForm = document.getElementById('loginForm');

if (loginForm) {
    loginForm.addEventListener('submit', async (e) => {
        e.preventDefault();

        const email = document.getElementById('lEmail').value;
        const password = document.getElementById('lPass').value;

        try {
            const res = await fetch('http://localhost:8082/api/auth/register', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ email, password })
            });

            if (res.ok) {
                const user = await res.json();
                localStorage.setItem("zenithUserId", user.id);
                localStorage.setItem("zenithUserName", user.fullName);
                localStorage.setItem("zenithUserSport", user.sport);

                alert("Welcome Back, " + user.fullName);
                window.location.href = "dashboard.html";
            } else {
                alert("Invalid Email or Password");
            }
        } catch (err) {
            console.error(err);
            alert("Server Error. Check Backend.");
        }
    });
}