import { useEffect, useState} from "react";
import React from "react";
import {
    getInvoices,
    createInvoice,
    updateInvoice,
    deleteInvoice,
} from "../services/invoice.service";

export default function InvoicesPage() {
    const [invoices, setInvoices] = useState<any[]>([]);
    const [customerId, setCustomerId] = useState("");
    const [amount, setAmount] = useState("");
    const [status, setStatus] = useState("PENDING");

    const [editId, setEditId] = useState<number | null>(null);
    const [editAmount, setEditAmount] = useState("");
    const [editStatus, setEditStatus] = useState("PENDING");

    async function loadInvoices() {
        const data = await getInvoices();
        setInvoices(data);
    }

    async function addInvoice(e: any) {
        e.preventDefault();
        await createInvoice({
            customerId: Number(customerId),
            amount: Number(amount),
            status,
        });
        setAmount("");
        setCustomerId("");
        loadInvoices();
    }

    async function saveEdit(id: number) {
        await updateInvoice(id, {
            amount: Number(editAmount),
            status: editStatus,
        });
        setEditId(null);
        loadInvoices();
    }

    async function remove(id: number) {
        await deleteInvoice(id);
        loadInvoices();
    }

    useEffect(() => {
        loadInvoices();
    }, []);

    return (
        <div className="p-6">
            <h1 className="text-2xl font-bold mb-4">Invoices</h1>

            {/* Add Form */}
            <form className="flex gap-2 mb-4" onSubmit={addInvoice}>
                <input
                    placeholder="Customer ID"
                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                    value={customerId}
                    onChange={(e) => setCustomerId(e.target.value)}
                />
                <input
                    placeholder="Amount"
                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                    type="number"
                    value={amount}
                    onChange={(e) => setAmount(e.target.value)}
                />
                <select
                    className="border p-2"
                    value={status}
                    onChange={(e) => setStatus(e.target.value)}
                >
                    <option value="PENDING">Pending</option>
                    <option value="PAID">Paid</option>
                </select>

                <button className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition">Add</button>
            </form>

            <h2 className="text-xl mb-3">Invoice List</h2>
            {invoices.map((inv) => (
                <div key={inv.id} className="flex gap-2 border p-2 items-center">
                    {editId === inv.id ? (
                        <>
                            <input
                                className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                                value={editAmount}
                                onChange={(e) => setEditAmount(e.target.value)}
                            />
                            <select
                                className="border p-1"
                                value={editStatus}
                                onChange={(e) => setEditStatus(e.target.value)}
                            >
                                <option value="PENDING">Pending</option>
                                <option value="PAID">Paid</option>
                            </select>

                            <button
                                className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition"
                                onClick={() => saveEdit(inv.id)}
                            >
                                Save
                            </button>
                            <button
                                className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition"
                                onClick={() => setEditId(null)}
                            >
                                Cancel
                            </button>
                        </>
                    ) : (
                        <>
                            <span>
                                Invoice #{inv.id} — Customer: {inv.customerId} — Amount: {inv.amount} — {inv.status}
                            </span>
                            <button
                                className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition"
                                onClick={() => {
                                    setEditId(inv.id);
                                    setEditAmount(inv.amount);
                                    setEditStatus(inv.status);
                                }}
                            >
                                Edit
                            </button>
                            <button
                                className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition"
                                onClick={() => remove(inv.id)}
                            >
                                Delete
                            </button>
                        </>
                    )}
                </div>
            ))}
        </div>
    );
}
