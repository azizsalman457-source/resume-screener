# HireFilter

HireFilter is a resume screening system where HR enters a job description (required skills), uploads resume text for multiple candidates, and gets an instant **0–100% match score** per candidate with a ranked leaderboard showing **matched** and **missing** skills.

## Tech stack

- **Backend**: Java 17, Spring Boot 3, Maven
- **Frontend**: Next.js 14 (Pages Router), Tailwind CSS, Axios

## DSA concepts used

- **Trie**: fast token lookups for skill matching against resume text.
- **HashMap**: tracks required-skill match presence / frequency.
- **PriorityQueue (Max-Heap)**: ranks candidates by score (highest first).

## Prerequisites

- Java **17**
- Maven **3.9+**
- Node.js **18+** and npm

## Setup

### Backend

```bash
cd backend
mvn spring-boot:run
```

Backend runs on `http://localhost:8080`.

### Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on `http://localhost:3000`.

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/job/create` | Create a job description |
| GET | `/api/job/{id}` | Get a job by id |
| POST | `/api/resume/upload` | Upload a candidate resume (text) |
| GET | `/api/resume/job/{jobId}` | List resumes uploaded for a job |
| GET | `/api/screen/{jobId}` | Screen all candidates for a job |
| GET | `/api/candidates/top/{jobId}` | Get top 5 candidates (by score) |
| GET | `/api/candidate/report/{jobId}/{candidateName}` | Get a single candidate report |

## Screenshots

- Dashboard (placeholder)
- Create Job (placeholder)
- Upload Resumes (placeholder)
- Results Leaderboard (placeholder)

## How scoring works

Let:

- \(T\) = total required skills in the job description
- \(M\) = number of required skills found in the resume text

Score is computed as:

\[
\text{score} = \text{round}\left(\frac{M}{T} \times 100\right)
\]

Matching is done by building a **Trie** from the resume text tokens and checking each required skill (normalized to lowercase). Candidates are ranked using a **max-heap** (PriorityQueue ordered by score descending).

