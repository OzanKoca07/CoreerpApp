import React, { useEffect, useState } from "react";
import {
    getCustomers,
    addCustomer,
    deleteCustomer,
    updateCustomer,
} from "../services/customer.service";

export default function CustomerPage() {
    const [customers, setCustomers] = useState<any[]>([]);
    const [name, setName] = useState("");
    const [email, setEmail] = useState("");

    const [editingId, setEditingId] = useState<number | null>(null);
    const [editName, setEditName] = useState("");
    const [editEmail, setEditEmail] = useState("");

    const [error, setError] = useState("");

    async function load() {
        try {
            setCustomers(await getCustomers());
        } catch {
            setError("Failed to fetch customers");
        }
    }

    async function createCustomer(e: any) {
        e.preventDefault();
        setError("");

        await addCustomer({ name, email });
        setName("");
        setEmail("");
        load();
    }

    async function startEdit(c: any) {
        setEditingId(c.id);
        setEditName(c.name);
        setEditEmail(c.email);
    }

    async function saveEdit(e: any) {
        e.preventDefault();
        if (!editingId) return;

        await updateCustomer(editingId, {
            name: editName,
            email: editEmail,
        });

        setEditingId(null);
        load();
    }

    async function remove(id: number) {
        await deleteCustomer(id);
        load();
    }

    useEffect(() => {
        load();
    }, []);

    return (
        <div>
            <h1 className="text-2xl font-bold mb-4">Customers</h1>

            {/* CREATE CUSTOMER */}
            <form onSubmit={createCustomer} className="space-y-3 mb-6">
                <input
                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                    placeholder="Customer name"
                    value={name}
                    onChange={(e) => setName(e.target.value)}
                    required
                />
                <input
                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                    placeholder="Email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    required
                />
                <button className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition">
                    Add Customer
                </button>
            </form>

            {/* LIST */}
            <h2 className="text-xl font-semibold mb-4">Customer List</h2>

            {customers.length === 0 && (
                <p className="text-gray-500">No customers yet</p>
            )}

            <ul className="space-y-2">
                {customers.map((c) => (
                    <li key={c.id} className="border p-3 rounded">
                        {editingId === c.id ? (
                            <>
                                <input
                                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                                    value={editName}
                                    onChange={(e) => setEditName(e.target.value)}
                                />
                                <input
                                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                                    value={editEmail}
                                    onChange={(e) => setEditEmail(e.target.value)}
                                />
                                <button
                                    type="button"
                                    className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition"
                                    onClick={saveEdit}
                                >
                                    Save
                                </button>

                                <button
                                    type="button"
                                    className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition"
                                    onClick={() => setEditingId(null)}
                                >
                                    Cancel
                                </button>

                            </>
                        ) : (
                            <>
                                <strong>{c.name}</strong> — {c.email}
                                <button
                                    className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition"
                                    onClick={() => startEdit(c)}
                                >
                                    Edit
                                </button>
                                <button
                                    className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition"
                                    onClick={() => remove(c.id)}
                                >
                                    Delete
                                </button>
                            </>
                        )}
                    </li>
                ))}
            </ul>
        </div>
    );
}