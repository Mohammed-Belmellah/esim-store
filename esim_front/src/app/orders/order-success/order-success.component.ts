import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';


@Component({
  selector: 'app-order-success',
  imports: [CommonModule ],
  templateUrl: './order-success.component.html',
  styleUrl: './order-success.component.css',
  standalone: true // ← ajoute standalone si c'est le cas chez toi
})
export class OrderSuccessComponent {
  order: any;
  offer: any;

  constructor(private router: Router) {
    const nav = this.router.getCurrentNavigation();
    this.order = nav?.extras.state?.['order'];
    this.offer = nav?.extras.state?.['offer'];
    console.log(this.order, this.offer);
  }
encode(value: string): string {
    return encodeURIComponent(value);
  }
}
