import axios from 'axios';
import { Account, Transfer, TransferRequest } from '../types';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Account API
export const accountAPI = {
  getAll: () => api.get<Account[]>('/accounts'),
  getById: (id: number) => api.get<Account>(`/accounts/${id}`),
  create: (account: Omit<Account, 'id' | 'createdOn' | 'modifiedOn'>) => 
    api.post<Account>('/accounts', account),
  update: (id: number, account: Omit<Account, 'id' | 'createdOn' | 'modifiedOn'>) => 
    api.put<Account>(`/accounts/${id}`, account),
  freeze: (id: number) => api.put<Account>(`/accounts/${id}/freeze`),
  unfreeze: (id: number) => api.put<Account>(`/accounts/${id}/unfreeze`),
  delete: (id: number) => api.delete(`/accounts/${id}`),
};

// Transfer API
export const transferAPI = {
  getByAccountId: (accountId: number) => 
    api.get<Transfer[]>(`/transfers/account/${accountId}`),
  getById: (id: number) => api.get<Transfer>(`/transfers/${id}`),
  create: (transferRequest: TransferRequest) => 
    api.post<Transfer>('/transfers', transferRequest),
  getAll: () => api.get<Transfer[]>('/transfers'),
};
