import { apiGet, apiPost, apiPut, apiDelete } from "./apiClient";

export const getCustomers = () =>
    apiGet("/customers");

export const addCustomer = (body: any) =>
    apiPost("/customers", body);

export const updateCustomer = (id: number, body: any) =>
    apiPut(`/customers/${id}`, body);

export const deleteCustomer = (id: number) =>
    apiDelete(`/customers/${id}`);
