import { useEffect, useState } from "react";
import { apiGet, apiPost } from "../services/apiClient";
import React from "react";

export default function ProductPage() {
    const [products, setProducts] = useState<any[]>([]);
    const [name, setName] = useState("");
    const [sku, setSku] = useState("");
    const [stock, setStock] = useState(0);
    const [error, setError] = useState("");

    async function loadProducts() {
        try {
            const res = await apiGet("/products");
            setProducts(res);
        } catch (e: any) {
            setError(e.message);
        }
    }

    async function createProduct(e: any) {
        e.preventDefault();
        setError("");

        try {
            await apiPost("/products", {
                name,
                sku,
                stock: Number(stock),
            });

            setName("");
            setSku("");
            setStock(0);

            loadProducts();
        } catch (e: any) {
            setError(e.message);
        }
    }

    useEffect(() => {
        loadProducts();
    }, []);

    return (
        <div className="p-6 max-w-2xl mx-auto">
            <h1 className="text-2xl font-bold mb-4">Products</h1>

            {error && <p className="text-red-500 mb-3">{error}</p>}

            {/* CREATE FORM */}
            <form className="space-y-3 mb-6" onSubmit={createProduct}>
                <input
                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                    placeholder="Product name"
                    value={name}
                    onChange={(e) => setName(e.target.value)}
                    required
                />
                <input
                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                    placeholder="SKU"
                    value={sku}
                    onChange={(e) => setSku(e.target.value)}
                    required
                />
                <input
                    className="border rounded px-3 py-2 w-full focus:ring-2 focus:ring-accent outline-none"
                    placeholder="Stock"
                    type="number"
                    value={stock}
                    onChange={(e) => setStock(e.target.value)}
                    required
                />

                <button
                    className="bg-primary text-white px-4 py-2 rounded hover:bg-primary/80 transition"
                    type="submit"
                >
                    Add Product
                </button>
            </form>

            {/* PRODUCT LIST */}
            <h2 className="text-xl font-semibold mb-2">Product List</h2>
            <ul className="space-y-2">
                {products.map((p) => (
                    <li
                        key={p.id}
                        className="border p-3 rounded flex justify-between"
                    >
                        <span>
                            <strong>{p.name}</strong>
                            {" — "}
                            Stock: {p.stock}
                            {" — "}
                            SKU: {p.sku}
                        </span>
                    </li>
                ))}
            </ul>

            {products.length === 0 && (
                <p className="text-gray-500 mt-4">No products yet</p>
            )}
        </div>
    );
}
