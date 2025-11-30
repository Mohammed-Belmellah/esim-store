import { ApplicationConfig, provideZoneChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';
import { importProvidersFrom } from '@angular/core';  // <-- Ajoute cette ligne !
import { HttpClientModule } from '@angular/common/http'; // <-- Et celle-là !

import { routes } from './app.routes';

export const appConfig: ApplicationConfig = {
  providers: [
    provideZoneChangeDetection({ eventCoalescing: true }),
    provideRouter(routes),
    importProvidersFrom(HttpClientModule)   // <-- Ajoute cette ligne !
  ]
};
