const API_URL = "http://localhost:8081/api";

function getHeaders() {
    const token = localStorage.getItem("token");
    const companyId = localStorage.getItem("companyId");

    return {
        "Content-Type": "application/json",
        ...(token ? { Authorization: `Bearer ${token}` } : {}),
        ...(companyId ? { "X-Company-Id": companyId } : {})
    };
}


export async function apiGet(url) {
    const res = await fetch(`${API_URL}${url}`, {
        method: "GET",
        headers: getHeaders(),
    });
    if (!res.ok) throw new Error("GET failed: " + res.status);
    return res.json();
}
export async function apiPut(url, body) {
    const res = await fetch(`${API_URL}${url}`, {
        method: "PUT",
        headers: getHeaders(),
        body: JSON.stringify(body),
    });
    if (!res.ok) throw new Error("PUT failed: " + res.status);
    return res.json();
}


export async function apiPost(url, body) {
    const res = await fetch(`${API_URL}${url}`, {
        method: "POST",
        headers: getHeaders(),
        body: JSON.stringify(body),
    });
    if (!res.ok) throw new Error("POST failed: " + res.status);
    return res.json();
}

export async function apiDelete(url) {
    const res = await fetch(`${API_URL}${url}`, {
        method: "DELETE",
        headers: getHeaders(),
    });
    if (!res.ok) throw new Error("DELETE failed: " + res.status);
    return res.json();
}
