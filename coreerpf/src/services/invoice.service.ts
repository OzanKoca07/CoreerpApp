import { apiGet, apiPost, apiPut, apiDelete } from "./apiClient";

export const getInvoices = () => apiGet("/invoices");

export const createInvoice = (body: any) =>
    apiPost("/invoices", body);

export const updateInvoice = (id: number, body: any) =>
    apiPut(`/invoices/${id}`, body);

export const deleteInvoice = (id: number) =>
    apiDelete(`/invoices/${id}`);
