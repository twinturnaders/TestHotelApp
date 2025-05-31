import { Component, OnInit } from '@angular/core';
import {
  HttpClient,
  HttpClientModule
} from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'welcome-message',
  standalone: true,
  imports: [
    CommonModule,
    HttpClientModule,
    RouterModule
  ],
  templateUrl: './welcomeMessage.component.html',
  styleUrls: ['app.component.css']
})
export class WelcomeMessageComponent implements OnInit {
  welcomeMessage = 'Loading…';

  constructor(private http: HttpClient) {}

  ngOnInit() {

    const lang = navigator.language.startsWith('fr') ? 'fr' : 'en';

    this.http
      .get<string[]>(`http://localhost:8080/api/welcome`, {
        params: { lang }
      })
      .subscribe({
        next: msgs => {
          this.welcomeMessage = msgs[0] || '…';
        },
        error: err => {
          console.error('Welcome API error', err);
          this.welcomeMessage = 'No greeting for you.';
        }
      });
  }
}
