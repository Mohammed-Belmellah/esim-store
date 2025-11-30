import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { SelectCountryComponent } from './select-country/select-country.component';
import { OffersListComponent } from './offers-list/offers-list.component';
import { OffersRoutingModule } from './offers-routing.module';

@NgModule({
  declarations: [
    SelectCountryComponent,
    OffersListComponent
  ],
  imports: [
    CommonModule,     // nécessaire pour *ngFor
    FormsModule,      // nécessaire pour [(ngModel)]
    OffersRoutingModule
  ]
})
export class OffersModule { }
