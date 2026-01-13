// src/services/stock.service.ts
import { apiGet, apiPost } from "./apiClient";

export const getStockMovements = () =>
    apiGet("/stock-movements");

export const addStockMovement = (movement: any) =>
    apiPost("/stock-movements", movement);
