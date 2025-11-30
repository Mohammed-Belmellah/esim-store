import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class OrdersService {
  constructor(private http: HttpClient) {}

  createOrder(order: any) {
    return this.http.post('/api/orders', order, { withCredentials: true });
  }
}
