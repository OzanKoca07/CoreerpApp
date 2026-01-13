import { Link, Outlet } from "react-router-dom";
import React from "react";

export default function Layout() {
    return (
        <div className="flex bg-slate-100 min-h-screen text-slate-900">
            {/* Sidebar */}
            <aside className="w-64 bg-primary text-white flex flex-col">
                <div className="p-6 border-b border-accent/40">
                    <h1 className="text-2xl font-bold tracking-wide">CORE ERP</h1>
                    <p className="text-accent text-sm">Business Suite</p>
                </div>

                <nav className="flex-1 px-6 py-4 space-y-2">
                    <SideLink to="/dashboard" label="Dashboard" />
                    <SideLink to="/products" label="Products" />
                    <SideLink to="/customers" label="Customers" />
                    <SideLink to="/invoices" label="Invoices" />
                    <SideLink to="/stock" label="Stock" />
                </nav>

                <button
                    className="mx-6 mb-6 py-2 px-4 text-sm bg-red-500 rounded hover:bg-red-600 transition-all"
                    onClick={() => {
                        localStorage.clear();
                        window.location.href = "/login";
                    }}
                >
                    Logout
                </button>
            </aside>

            {/* Main */}
            <div className="flex-1 flex flex-col">
                {/* Top header */}
                <header className="h-14 bg-white border-b px-6 flex items-center justify-end">
                    <p className="text-sm font-medium">Welcome, Admin</p>
                </header>

                {/* Content */}
                <main className="p-6 flex-1">
                    <Outlet />
                </main>
            </div>
        </div>
    );
}

function SideLink({ to, label }) {
    return (
        <Link
            to={to}
            className="block py-2 px-3 rounded hover:bg-white/10 transition-all font-medium"
        >
            {label}
        </Link>
    );
}
