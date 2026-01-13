import { useEffect, useState } from "react";
import { getDashboard, getTopProducts, getLowStock } from "../services/report.service";
import React from "react";
import { Bar, Pie } from "react-chartjs-2";
import {
    Chart as ChartJS,
    CategoryScale,
    LinearScale,
    BarElement,
    ArcElement,
    Tooltip,
    Legend
} from "chart.js";

ChartJS.register(CategoryScale, LinearScale, BarElement, ArcElement, Tooltip, Legend);

export default function DashboardPage() {
    const [stats, setStats] = useState<any>(null);
    const [top, setTop] = useState<any[]>([]);
    const [low, setLow] = useState<any[]>([]);
    const [error, setError] = useState("");

    async function load() {
        try {
            const s = await getDashboard();
            const t = await getTopProducts();
            const l = await getLowStock();
            setStats(s);
            setTop(t);
            setLow(l);
        } catch (e: any) {
            setError(e.message);
        }
    }

    useEffect(() => {
        load();
    }, []);

    // 🔥 artık backend totalSold döndürüyor!
    const barData = {
        labels: top.map((p) => p.name),
        datasets: [
            {
                label: "Units Sold",
                data: top.map((p) => Number(p.totalSold) || 0),
                backgroundColor: "rgba(59, 130, 246, 0.7)",
            },
        ],
    };

    const barOptions = {
        responsive: true,
        maintainAspectRatio: false,
        scales: {
            y: {
                beginAtZero: true,
                suggestedMax: Math.max(...top.map((p) => Number(p.totalSold))) + 2,
            },
        },
        plugins: {
            legend: { display: false },
        },
    };

    const pieData = {
        labels: low.map((p) => p.name),
        datasets: [
            {
                label: "Stock Remaining",
                data: low.map((p) => Number(p.stock)),
                backgroundColor: ["#ef4444", "#f97316", "#eab308", "#22c55e", "#3b82f6", "#8b5cf6"],
            },
        ],
    };


    return (
        <div className="p-6 space-y-6">
            <h1 className="text-2xl font-bold mb-4">Dashboard</h1>

            {stats && (
                <div className="grid grid-cols-2 md:grid-cols-3 lg:grid-cols-6 gap-4 mb-6">
                    <StatCard label="Products" value={stats.productCount} />
                    <StatCard label="Customers" value={stats.customerCount} />
                    <StatCard label="Invoices" value={stats.invoiceCount} />
                    <StatCard label="Total Stock" value={stats.totalStock} />
                    <StatCard label="Revenue" value={`$${stats.totalRevenue}`} />
                    <StatCard label="Movements" value={stats.movementCount} />
                </div>
            )}


            <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
                {top.length > 0 && (
                    <div className="bg-white shadow rounded p-4 w-full max-w-xl">
                        <h2 className="font-semibold mb-2 text-center">Top Selling Products</h2>
                        <div className="h-60 w-full">
                            <Bar data={barData} options={barOptions} />
                        </div>
                    </div>
                )}

                {low.length > 0 && (
                    <div className="bg-white shadow rounded p-4 w-full max-w-xs">
                        <h2 className="font-semibold mb-2 text-center">Low Stock Breakdown</h2>
                        <div className="h-56 w-full flex justify-center items-center">
                            <Pie
                                data={pieData}
                                options={{
                                    maintainAspectRatio: false,
                                    plugins: { legend: { position: "bottom" } },
                                }}
                            />
                        </div>
                    </div>
                )}

            </div>
        </div>
    );
}
function StatCard({ label, value }) {
    return (
        <div className="bg-white p-4 rounded-lg shadow hover:shadow-md transition">
            <p className="text-xs text-slate-500">{label}</p>
            <h2 className="text-xl font-bold mt-1 text-primary">{value}</h2>
        </div>
    );
}

