const express = require("express");
const cors = require("cors");
const pinoHttp = require("pino-http");
const logger = require("./logger");
const houseRoutes = require("./routes/houseRoutes");

const app = express();

app.use(cors());
app.use(express.json());
app.use(
  pinoHttp({
    logger,
    autoLogging: false,
    serializers: {
      req: (request) => ({
        method: request.method,
        url: request.url,
      }),
      res: (response) => ({
        statusCode: response.statusCode,
      }),
    },
  }),
);

app.use((request, response, next) => {
  const startedAt = process.hrtime.bigint();

  response.on("finish", () => {
    const durationMs = Number(process.hrtime.bigint() - startedAt) / 1e6;
    const logData = {
      method: request.method,
      path: request.originalUrl,
      statusCode: response.statusCode,
      durationMs: Number(durationMs.toFixed(2)),
    };

    if (response.statusCode >= 500) {
      request.log.error(logData, "Request failed");
    } else if (response.statusCode >= 400) {
      request.log.warn(logData, "Request rejected");
    } else {
      request.log.info(logData, "Request completed");
    }
  });

  next();
});

app.get("/api/health", (request, response) => {
  response.json({ status: "UP" });
});

app.use("/api/houses", houseRoutes);

app.use((request, response) => {
  response.status(404).json({ message: "Resource not found" });
});

module.exports = app;
