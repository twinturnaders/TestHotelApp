import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule} from '@angular/common/http';
import {HashLocationStrategy, LocationStrategy} from "@angular/common";
import {WelcomeMessageComponent} from "./WelcomeMessage.component";
import {PresentationTimeComponent} from "./PresentationTime.component";




@NgModule({
  declarations: [
    AppComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    ReactiveFormsModule,
    WelcomeMessageComponent,
    PresentationTimeComponent
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
