import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { EsimOfferDto } from '../../offers/offers.service';
import { HttpClient } from '@angular/common/http';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-order',
  templateUrl: './order.component.html',
  standalone: true,
  imports: [CommonModule],
})
export class OrderComponent {
  offer: EsimOfferDto | undefined;

  constructor(private router: Router, private http: HttpClient) {
    const nav = this.router.getCurrentNavigation();
    this.offer = nav?.extras.state?.['offer'];
  }
validerCommande() {
  if (!this.offer) return;

  this.http.post('/api/orders', {
    esimOfferid: this.offer.id,
    quantity: 1
  }, { withCredentials: true }).subscribe({
    next: (data) => {
      this.router.navigate(['/orders/success'], { state: { order: data , offer: this.offer} });
    },
    error: (err) => {
      if (err.status === 401 || err.status === 403) {
        if (confirm("Vous devez être connecté pour commander. Se connecter avec Google ?")) {
          window.location.href = 'http://localhost:8084/oauth2/authorization/google';
        }
      } else {
        alert('Erreur: ' + err.message);
      }
    }
  });
}

}


