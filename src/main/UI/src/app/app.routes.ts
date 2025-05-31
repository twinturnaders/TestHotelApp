import { Routes } from '@angular/router';
import { AppComponent } from './app.component';
import { PresentationTimeComponent } from './PresentationTime.component';
import { WelcomeMessageComponent } from './WelcomeMessage.component';

export const appRoutes: Routes = [
  { path: '', component: AppComponent },
  { path: 'welcome', component: WelcomeMessageComponent },
  { path: 'presentation', component: PresentationTimeComponent },
];
