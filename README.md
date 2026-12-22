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

### `GET /api/houses/:id`

Returns one house with its current tenant, agreement document references and water reading.
Document references are currently `null` because document storage has not been implemented.

## Logging

The API writes structured JSON logs to standard output. Set `LOG_LEVEL` to
`debug`, `info`, `warn`, `error`, or `silent` when starting the API.

## Test

```bash
npm test
```
