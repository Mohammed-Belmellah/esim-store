import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { OffersService, EsimOfferDto } from '../offers.service';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
@Component({
  selector: 'app-offers-list',
  templateUrl: './offers-list.component.html',
  standalone: true,
  imports: [CommonModule]
})
export class OffersListComponent implements OnInit {
  offers: EsimOfferDto[] = [];
  country: string = '';

  constructor(private route: ActivatedRoute, private offersService: OffersService , private router: Router) {}
  orderOffer(offer: EsimOfferDto) {
    this.router.navigate(['/orders/commander'], { state: { offer } });
  }

  ngOnInit(): void {
    this.country = this.route.snapshot.paramMap.get('country') || '';
    this.offersService.getOffersByCountry(this.country).subscribe(data => this.offers = data);
  }
}


