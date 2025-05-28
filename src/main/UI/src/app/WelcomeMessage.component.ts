import { Component, OnInit } from '@angular/core';
import {HttpClient, HttpResponse,HttpHeaders} from "@angular/common/http";
import { Observable } from 'rxjs';
import {map} from "rxjs/operators";





@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  standalone: true,
  styleUrls: ['./app.component.css']
})
export class WelcomeMessageComponent implements OnInit {
  welcomeMessage = '';

  constructor(private httpClient: HttpClient) {
  }


  ngOnInit() {
    this.httpClient.get('/api/welcome', {responseType: 'text'}).subscribe(message => {
      this.welcomeMessage = message;
    });
  }
}
