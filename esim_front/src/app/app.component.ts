import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, RouterOutlet],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'esim_front';
  isLoggedIn = false;

  constructor(private http: HttpClient) {}

  ngOnInit() {
    // Essaie d'appeler une route protégée pour détecter la connexion
    this.http.get('/api/user/me', { withCredentials: true }).subscribe({
      next: () => this.isLoggedIn = true,
      error: () => this.isLoggedIn = false
    });
    this.isLoggedIn = document.cookie.includes('JSESSIONID');
  }

  loginWithGoogle() {
    window.location.href = 'http://localhost:8084/oauth2/authorization/google';
  }
}
