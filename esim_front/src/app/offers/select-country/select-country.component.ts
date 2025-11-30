import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-select-country',
  templateUrl: './select-country.component.html',
  standalone: true,
  imports: [CommonModule, FormsModule]
})
export class SelectCountryComponent {
  countries: string[] = ['France', 'Maroc', 'USA', 'Espagne'];
  selectedCountry: string = this.countries[0];

  constructor(private router: Router) {}

  goToOffers() {
    this.router.navigate(['/offers', this.selectedCountry]);
  }
}
