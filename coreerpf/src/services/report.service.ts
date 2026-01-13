// src/services/report.service.ts
import { apiGet } from "./apiClient";


export const getRevenueStats = () => apiGet("/report/revenue");
export const getDashboard = () =>
    apiGet("/report/dashboard");

export const getTopProducts = () =>
    apiGet("/report/top-products");

export const getLowStock = () =>
    apiGet("/report/low-stock");
