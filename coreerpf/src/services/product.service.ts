import { apiGet, apiPost } from "./apiClient";

export const getProducts = () => apiGet("/products");

export const addProduct = (product) => apiPost("/products", product);
