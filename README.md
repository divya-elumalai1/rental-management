# Rental Management API

Initial in-memory REST API for the Smart Rental Management System.

## Run locally

```bash
npm install
npm run dev
```

The API runs at `http://localhost:3000`.

## Endpoints

### `GET /api/health`

Returns the API status.

### `GET /api/houses`

Returns the sample rental units. Data is held in memory and resets when the server restarts.
