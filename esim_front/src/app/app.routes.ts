import { Routes } from '@angular/router';
import { SelectCountryComponent } from './offers/select-country/select-country.component';
import { OffersListComponent } from './offers/offers-list/offers-list.component';
import { OrderComponent } from './orders/order/order.component';
import { OrderSuccessComponent } from './orders/order-success/order-success.component';


export const routes: Routes = [
  { path: '', component: SelectCountryComponent },
  { path: 'orders/commander', component: OrderComponent },
  { path: 'orders/success', component: OrderSuccessComponent },
  { path: 'offers/:country', component: OffersListComponent }
];

