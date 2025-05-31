import { Component, OnInit } from '@angular/core';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'presentation-time',
  standalone: true,
  imports: [
    CommonModule,
    RouterModule,
    HttpClientModule
  ],
  templateUrl: './presentationTime.component.html',
  styleUrls: ['./app.component.css']
})
export class PresentationTimeComponent implements OnInit {

  presentationTimes: string[] = [];

  constructor(private httpClient: HttpClient) {}

  ngOnInit() {

    const url = `http://localhost:8080/presentations/times`;

    this.httpClient.get<string[]>(url).subscribe({
      next: (times) => {
        this.presentationTimes = times;
      },
      error: (err) => {
        console.error('Could not load presentation times', err);
      }
    });
  }
}
