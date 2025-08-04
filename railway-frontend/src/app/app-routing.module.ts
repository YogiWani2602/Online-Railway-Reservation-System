import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { AdminGuard } from './guards/admin.guard';

const routes: Routes = [
  { path: '', redirectTo: '/trains', pathMatch: 'full' },
  { path: 'login', loadChildren: () => import('./components/login/login.module').then(m => m.LoginModule) },
  { path: 'register', loadChildren: () => import('./components/register/register.module').then(m => m.RegisterModule) },
  { path: 'trains', loadChildren: () => import('./components/train-search/train-search.module').then(m => m.TrainSearchModule) },
  { 
    path: 'bookings', 
    loadChildren: () => import('./components/booking-history/booking-history.module').then(m => m.BookingHistoryModule),
    canActivate: [AuthGuard]
  },
  { 
    path: 'admin', 
    loadChildren: () => import('./components/admin-dashboard/admin-dashboard.module').then(m => m.AdminDashboardModule),
    canActivate: [AuthGuard, AdminGuard]
  },
  { 
    path: 'payment', 
    loadChildren: () => import('./components/payment/payment.module').then(m => m.PaymentModule),
    canActivate: [AuthGuard]
  },
  { path: '**', redirectTo: '/trains' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }