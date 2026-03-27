import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { UserService } from '../user.service';
import { User } from '../user.model';

@Component({
  selector: 'app-user',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './user.component.html'
})
export class UserComponent implements OnInit {
  users: User[] = [];

  newUser: User = {
    firstName: '',
    lastName: '',
    email: '',
    note: ''
  };

  editMode = false;
  editId: number | null = null;

  constructor(private userService: UserService) {}

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers(): void {
    this.userService.getUsers().subscribe({
      next: (data: User[]) => {
        this.users = data;
      },
      error: (error: HttpErrorResponse) => {
        console.error('Error loading users', error);
      }
    });
  }

  saveUser(): void {
    if (this.editMode && this.editId !== null) {
      this.userService.updateUser(this.editId, this.newUser).subscribe({
        next: () => {
          this.resetForm();
          this.loadUsers();
        },
        error: (error: HttpErrorResponse) => {
          console.error('Error updating user', error);
        }
      });
    } else {
      this.userService.createUser(this.newUser).subscribe({
        next: () => {
          this.resetForm();
          this.loadUsers();
        },
        error: (error: HttpErrorResponse) => {
          console.error('Error creating user', error);
        }
      });
    }
  }

  editUser(user: User): void {
    this.newUser = { ...user };
    this.editMode = true;
    this.editId = user.id ?? null;
  }

  deleteUser(id: number): void {
    this.userService.deleteUser(id).subscribe({
      next: () => {
        this.loadUsers();
      },
      error: (error: HttpErrorResponse) => {
        console.error('Error deleting user', error);
      }
    });
  }

  resetForm(): void {
    this.newUser = {
      firstName: '',
      lastName: '',
      email: '',
      note: ''
    };
    this.editMode = false;
    this.editId = null;
  }
}
