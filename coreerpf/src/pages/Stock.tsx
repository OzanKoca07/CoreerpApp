import { useEffect, useState } from "react";
import { getStockMovements, addStockMovement } from "../services/stock.service";
import React from "react";
export default function StockPage() {
    const [history, setHistory] = useState<any[]>([]);
    const [productId, setProductId] = useState("");
    const [quantity, setQuantity] = useState("");
    const [type, setType] = useState("IN");
    const [error, setError] = useState("");

    async function load() {
        try {
            const res = await getStockMovements();
            setHistory(res);
        } catch (e: any) {
            setError(e.message);
        }
    }

    async function submit(e: any) {
        e.preventDefault();
        setError("");

        try {
            await addStockMovement({
                productId: Number(productId),
                quantity: Number(quantity),
                type,   // "IN" veya "OUT"
            });
            setProductId("");
            setQuantity("");
            setType("IN");
            load();
        } catch (e: any) {
            setError(e.message);
        }
    }

    useEffect(() => {
        load();
    }, []);

    return (
        <div className="p-6 max-w-2xl mx-auto">
            <h1 className="text-2xl font-bold mb-4">Stock Movements</h1>

            {error && <p className="text-red-500">{error}</p>}

            <form onSubmit={submit} className="flex gap-2 mb-6">
                <input
                    placeholder="Product ID"
                    value={productId}
                    onChange={(e) => setProductId(e.target.value)}
                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                />
                <input
                    placeholder="Qty"
                    value={quantity}
                    onChange={(e) => setQuantity(e.target.value)}
                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                />
                <select
                    value={type}
                    onChange={(e) => setType(e.target.value)}
                    className="border px-2 py-1"
                >
                    <option value="IN">Stock In</option>
                    <option value="OUT">Stock Out</option>
                </select>
                <button
                    type="submit"
                    className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition"
                >
                    Save
                </button>
            </form>

            <h2 className="text-xl font-semibold">History</h2>
            <ul className="space-y-2 mt-2">
                {history.map(h => (
                    <li key={h.id} className="border p-2 rounded">
                        #{h.id} — Prod:{h.productId} — Qty:{h.quantity} — Type:{h.type}
                    </li>
                ))}
            </ul>

            {history.length === 0 && <p>No history yet</p>}
        </div>
    );
}
