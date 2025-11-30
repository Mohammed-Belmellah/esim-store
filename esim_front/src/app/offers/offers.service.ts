import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

// Le DTO doit correspondre à ce que retourne ton backend (tu peux adapter)
export interface EsimOfferDto {
  id: number;
  description: string;
  dataAmount: string;
  validityDays: number;
  price: number;
  country: string;
  codeQR: string;
  operator?:string;
}

@Injectable({
  providedIn: 'root'
})
export class OffersService {
  private apiUrl = 'http://localhost:8084/api/esim-offers/by-country'; // adapte au besoin

  constructor(private http: HttpClient) {}

  getOffersByCountry(country: string): Observable<EsimOfferDto[]> {
    return this.http.get<EsimOfferDto[]>(`${this.apiUrl}?country=${country}`);
  }
}

