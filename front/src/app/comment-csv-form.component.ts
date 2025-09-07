import { Component, signal, ChangeDetectionStrategy, inject, computed } from '@angular/core';
import { CommentSentimentService, SentimentAnalysisResult } from './comment-sentiment.service';
import { NgApexchartsModule } from 'ng-apexcharts';
import { ApexOptions } from 'apexcharts';

interface SentimentCount {
  sentiment: string;
  count: number;
}

@Component({
  selector: 'comment-csv-form',
  standalone: true,
  imports: [NgApexchartsModule],
  templateUrl: './comment-csv-form.component.html',
     // No styleUrl, all styles via Tailwind
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class CommentCsvFormComponent {
  file = signal<File | null>(null);
  loading = signal(false);
  result = signal<SentimentAnalysisResult | null>(null);
  activeTab = signal<'tables' | 'charts'>('tables');
  private sentimentService = inject(CommentSentimentService);

  sentimentCounts = computed(() => {
    const sentiments = this.result()?.sentiments ?? [];
    const counts = { GOOD: 0, BAD: 0, NEUTRAL: 0 };
    
    sentiments.forEach(s => {
      if (s.sentiment in counts) {
        counts[s.sentiment as keyof typeof counts]++;
      }
    });

    return [
      { sentiment: 'GOOD', count: counts.GOOD },
      { sentiment: 'BAD', count: counts.BAD },
      { sentiment: 'NEUTRAL', count: counts.NEUTRAL }
    ];
  });

  chartOptions = computed((): ApexOptions => {
    const counts = this.sentimentCounts();
    return {
      series: [{
        name: 'Comments',
        data: counts.map(item => ({
          x: item.sentiment.charAt(0).toUpperCase() + item.sentiment.slice(1).toLowerCase(),
          y: item.count
        }))
      }],
      chart: {
        type: 'bar' as any,
        height: 350,
        toolbar: {
          show: false
        }
      },
      colors: ['#10B981', '#EF4444', '#6B7280'],
      plotOptions: {
        bar: {
          borderRadius: 4,
          horizontal: false,
          columnWidth: '60%'
        }
      },
      dataLabels: {
        enabled: true,
        style: {
          fontSize: '12px',
          fontWeight: 'bold'
        }
      },
      xaxis: {
        type: 'category',
        labels: {
          style: {
            fontSize: '12px',
            fontWeight: 600
          }
        }
      },
      yaxis: {
        title: {
          text: 'Number of Comments'
        }
      },
      title: {
        text: 'Sentiment Distribution',
        align: 'center',
        style: {
          fontSize: '16px',
          fontWeight: 'bold'
        }
      },
      tooltip: {
        y: {
          formatter: (val: number) => `${val} comments`
        }
      }
    };
  });

  pieChartOptions = computed((): ApexOptions => {
    const counts = this.sentimentCounts();
    const total = counts.reduce((sum, item) => sum + item.count, 0);
    
    return {
      series: counts.map(item => item.count),
      chart: {
        type: 'pie',
        height: 350,
        toolbar: {
          show: false
        }
      },
      labels: counts.map(item => item.sentiment.charAt(0).toUpperCase() + item.sentiment.slice(1).toLowerCase()),
      colors: ['#10B981', '#EF4444', '#6B7280'],
      dataLabels: {
        enabled: true,
        formatter: function(val: number, opts: any) {
          const count = opts.w.config.series[opts.seriesIndex];
          return `${count} (${val.toFixed(1)}%)`;
        },
        style: {
          fontSize: '12px',
          fontWeight: 'bold'
        }
      },
      legend: {
        position: 'bottom',
        fontSize: '12px'
      },
      title: {
        text: 'Sentiment Percentage',
        align: 'center',
        style: {
          fontSize: '16px',
          fontWeight: 'bold'
        }
      },
      tooltip: {
        y: {
          formatter: (val: number) => {
            const percentage = total > 0 ? ((val / total) * 100).toFixed(1) : '0';
            return `${val} comments (${percentage}%)`;
          }
        }
      },
      responsive: [{
        breakpoint: 480,
        options: {
          chart: {
            height: 300
          },
          legend: {
            position: 'bottom'
          }
        }
      }]
    };
  });

  onFileChange(event: Event) {
    const input = event.target as HTMLInputElement;
    this.file.set(input.files?.[0] ?? null);
  }

  async onSubmit(event: Event) {
    event.preventDefault();
    if (!this.file()) return;
    this.loading.set(true);
    this.result.set(null);
    try {
      const res = await this.sentimentService.analyzeCsv(this.file()!);
      this.result.set(res ?? null);
    } catch (e) {
      alert('Error processing file');
    } finally {
      this.loading.set(false);
    }
  }

  sentimentClass(sentiment: string) {
    return {
      GOOD: 'text-green-600 font-semibold',
      BAD: 'text-red-600 font-semibold',
      NEUTRAL: 'text-gray-600 font-semibold'
    }[sentiment] || '';
  }

  getBarHeight(count: number): number {
    const maxCount = Math.max(...this.sentimentCounts().map(s => s.count));
    return maxCount > 0 ? (count / maxCount) * 200 + 20 : 20;
  }

  getBarColor(sentiment: string): string {
    const colors = {
      GOOD: 'bg-green-500',
      BAD: 'bg-red-500',
      NEUTRAL: 'bg-gray-500'
    };
    return colors[sentiment as keyof typeof colors] || 'bg-gray-500';
  }

  getStatColor(sentiment: string): string {
    const colors = {
      GOOD: 'text-green-600',
      BAD: 'text-red-600',
      NEUTRAL: 'text-gray-600'
    };
    return colors[sentiment as keyof typeof colors] || 'text-gray-600';
  }

  getStatBgColor(sentiment: string): string {
    const colors = {
      GOOD: 'bg-green-100',
      BAD: 'bg-red-100',
      NEUTRAL: 'bg-gray-100'
    };
    return colors[sentiment as keyof typeof colors] || 'bg-gray-100';
  }

  getSentimentBadgeClass(sentiment: string): string {
    const classes = {
      GOOD: 'bg-green-100 text-green-800',
      BAD: 'bg-red-100 text-red-800',
      NEUTRAL: 'bg-gray-100 text-gray-800'
    };
    return classes[sentiment as keyof typeof classes] || 'bg-gray-100 text-gray-800';
  }
}
