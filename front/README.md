# Comment Analysis Dashboard

A modern, professional Angular application that provides comprehensive sentiment analysis of comments using AI-powered backend services. This frontend application offers an intuitive interface for uploading CSV files containing comments and visualizing sentiment analysis results through interactive charts and detailed tables.

## 🚀 Features

### Core Functionality
- **CSV File Upload**: Drag-and-drop interface for uploading comment datasets
- **AI-Powered Analysis**: Integration with backend sentiment analysis API
- **Real-time Processing**: Live feedback during analysis with loading states
- **Professional Dashboard**: Modern, presentation-ready interface

### Data Visualization
- **Interactive Bar Charts**: Visual distribution of sentiment categories (Good, Bad, Neutral)
- **Pie Charts with Percentages**: Proportional view of sentiment distribution
- **Detailed Data Tables**: Complete comment-by-comment analysis results
- **AI-Generated Insights**: Comprehensive feedback with positive highlights, areas of concern, and improvement recommendations

### User Experience
- **Responsive Design**: Optimized for desktop and mobile devices
- **Tab Navigation**: Organized content with "Detailed Tables" and "Visual Analytics" views
- **Professional Styling**: Modern gradient backgrounds, elegant cards, and smooth animations
- **Real-time Stats**: Quick overview cards showing sentiment counts and totals

## 🛠 Technology Stack

- **Framework**: Angular 20.x (Latest)
- **Styling**: Tailwind CSS 4
- **Charts**: ApexCharts with ng-apexcharts
- **HTTP Client**: Angular HTTP Client for API communication
- **Architecture**: Standalone components with Angular Signals
- **Build Tool**: Angular CLI with esbuild

## 📋 Prerequisites

Before running this application, ensure you have:

- **Node.js**: Version 18.x or higher
- **npm**: Version 9.x or higher
- **Angular CLI**: Version 20.x or higher

```bash
npm install -g @angular/cli@latest
```

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd proccess-comments/front
```

### 2. Install Dependencies
```bash
npm install
```

### 3. Environment Configuration
The application is configured to communicate with a backend API at `http://localhost:8080`. 

Environment files are located at:
- `src/environments/environment.ts` (development)
- `src/environments/environment.prod.ts` (production)

### 4. Start Development Server
```bash
npm start
# or
ng serve
```

The application will be available at `http://localhost:4200/`

### 5. Backend Requirements
Ensure your backend API is running on `http://localhost:8080` with the following endpoint available:
- `POST /comments/sentiment/csv` - For CSV file analysis

## 📊 API Integration

The frontend integrates with a sentiment analysis API that expects:

### Request Format
- **Method**: POST
- **Endpoint**: `/comments/sentiment/csv`
- **Content-Type**: `multipart/form-data`
- **Body**: 
  - `file`: CSV file containing comments
  - `fileName`: Name of the uploaded file

### Response Format
```typescript
interface SentimentAnalysisResult {
  sentiments: SentimentResponse[];
  feedback: FeedbackResponse;
  totalComments: number;
}

interface SentimentResponse {
  comment: string;
  sentiment: 'GOOD' | 'BAD' | 'NEUTRAL';
}

interface FeedbackResponse {
  negativeSummary: string;
  positiveSummary: string;
  improvementFeedback: string;
}
```

## 🏗 Project Structure

```
src/
├── app/
│   ├── comment-csv-form.component.ts     # Main form component
│   ├── comment-csv-form.component.html   # Component template
│   ├── comment-sentiment.service.ts      # API service
│   ├── app.ts                           # Root component
│   ├── app.config.ts                    # App configuration
│   └── app.routes.ts                    # Routing configuration
├── environments/
│   ├── environment.ts                   # Development config
│   └── environment.prod.ts              # Production config
└── styles.css                          # Global Tailwind styles
```

## 🎨 UI Components

### Upload Section
- File input with drag-and-drop support
- Processing indicator with animated spinner
- Validation and error handling

### Results Dashboard
- **Stats Overview**: Header with total comments count
- **Quick Stats Cards**: Individual sentiment counts with icons
- **Tab Navigation**: Switch between tables and charts views

### Data Tables
- **Comment Analysis**: Detailed table with sentiment badges
- **AI Insights**: Organized feedback cards with visual hierarchy

### Visual Analytics
- **Bar Chart**: Comparative view of sentiment distribution
- **Pie Chart**: Percentage-based circular visualization
- **Responsive Grid**: Adaptive layout for different screen sizes

## 🛠 Development

### Code Scaffolding
Generate new components:
```bash
ng generate component component-name
```

### Build for Production
```bash
ng build
```
Build artifacts will be stored in the `dist/` directory.

### Running Tests
```bash
ng test
```

### Code Quality
The project includes:
- **Prettier**: Code formatting with Angular HTML parser
- **ESLint**: Code linting and best practices
- **TypeScript Strict Mode**: Enhanced type checking

## 📱 Responsive Design

The application is fully responsive with breakpoints:
- **Mobile**: < 640px
- **Tablet**: 640px - 1024px
- **Desktop**: 1024px - 1280px
- **Large Desktop**: > 1280px

## 🎯 Performance Features

- **Change Detection**: OnPush strategy for optimal performance
- **Lazy Loading**: Optimized component loading
- **Tree Shaking**: Minimized bundle size
- **Signal-based State**: Reactive state management with Angular Signals

## 🔧 Configuration

### Tailwind CSS
Configured with:
- Custom color palette
- Responsive utilities
- Component styles
- Animation utilities

### ApexCharts
Professional charts with:
- Interactive tooltips
- Responsive design
- Custom color schemes
- Animation effects

## 📞 Support

For issues or questions regarding the frontend application:

1. Check the browser console for any errors
2. Verify backend API connectivity
3. Ensure all dependencies are properly installed
4. Check environment configuration

## 🚀 Deployment

For production deployment:

1. Update environment variables in `environment.prod.ts`
2. Build the application: `ng build --configuration production`
3. Deploy the `dist/` folder to your web server
4. Ensure backend API CORS is configured for your domain

---

Built with ❤️ using Angular 20 and Tailwind CSS
