import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { CommentCsvFormComponent } from './comment-csv-form.component';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, CommentCsvFormComponent],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('comments-analyze');
}
