import { Injectable, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../environments/environment';

export interface SentimentResponse {
  comment: string;
  sentiment: 'GOOD' | 'BAD' | 'NEUTRAL';
}

export interface FeedbackResponse {
  negativeSummary: string;
  positiveSummary: string;
  improvementFeedback: string;
}

export interface SentimentAnalysisResult {
  sentiments: SentimentResponse[];
  feedback: FeedbackResponse;
  totalComments: number;
}

@Injectable({ providedIn: 'root' })
export class CommentSentimentService {
  private http = signal<HttpClient | null>(null);

  constructor(http: HttpClient) {
    this.http.set(http);
  }

  async analyzeCsv(file: File): Promise<SentimentAnalysisResult | null> {
    if (!this.http()) return null;
    const formData = new FormData();
    formData.append('file', file);
    formData.append('fileName', file.name);
    try {
      return (await this.http()!.post<SentimentAnalysisResult>(`${environment.apiUrl}/comments/sentiment/csv`, formData).toPromise()) ?? null;
    } catch {
      return null;
    }
  }
}
