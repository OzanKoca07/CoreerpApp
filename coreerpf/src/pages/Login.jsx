import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { apiPost } from "../services/apiClient";

function Login() {
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");
    const navigate = useNavigate();

    async function handleSubmit(e) {
        e.preventDefault();
        setError("");

        try {
            const res = await apiPost("/auth/login", { email, password });

            console.log("LOGIN RES =>", res); // Debug

            // ---- TOKENI BURADAN AL! ----
            localStorage.setItem("token", res.accessToken);
            localStorage.setItem("companyId", res.companyId);
            localStorage.setItem("role", res.role);

            navigate("/dashboard");
        } catch (err) {
            setError("Invalid email or password");
        }
    }

    return (
        <div style={{ maxWidth: 400, margin: "50px auto" }}>
            <h2>ERP Login</h2>
            <form onSubmit={handleSubmit}>
                <input
                    type="email"
                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                    placeholder="E-mail"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    required
                    style={{ width: "100%", padding: 8, marginBottom: 10 }}
                />

                <input
                    type="password"
                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                    placeholder="Password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    required
                    style={{ width: "100%", padding: 8, marginBottom: 10 }}
                />

                <button
                    type="submit"
                    className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition"
                    style={{
                        width: "100%",
                        padding: 10,
                        background: "#007bff",
                        color: "white",
                        border: "none",
                    }}
                >
                    Login
                </button>

                {error && <p style={{ color: "red" }}>{error}</p>}
            </form>
        </div>
    );
}

export default Login;
