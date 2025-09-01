export interface Account {
  id?: number;
  name: string;
  iban: string;
  status: 'ACTIVE' | 'FROZEN';
  availableAmount: number;
  createdOn?: string;
  modifiedOn?: string;
}

export interface Transfer {
  id?: number;
  accountId: number;
  beneficiaryAccountId: number;
  type: 'CREDIT' | 'DEBIT';
  amount: number;
  createdOn?: string;
  modifiedOn?: string;
}

export interface TransferRequest {
  fromAccountId: number;
  toAccountId: number;
  amount: number;
}
