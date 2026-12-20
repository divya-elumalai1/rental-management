const express = require("express");
const cors = require("cors");

const app = express();
const port = 3000;

app.use(cors());
app.use(express.json());

const houses = [
  {
    id: 1,
    houseNumber: "101",
    floor: 1,
    configuration: "1BHK",
    occupancyStatus: "OCCUPIED",
    ownerOccupied: false,
  },
  {
    id: 2,
    houseNumber: "102",
    floor: 1,
    configuration: "2BHK",
    occupancyStatus: "VACANT",
    ownerOccupied: false,
  },
  {
    id: 3,
    houseNumber: "201",
    floor: 2,
    configuration: "1BHK",
    occupancyStatus: "OWNER_OCCUPIED",
    ownerOccupied: true,
  },
];

app.get("/api/health", (request, response) => {
  response.json({ status: "UP" });
});

app.get("/api/houses", (request, response) => {
  response.json(houses);
});

app.use((request, response) => {
  response.status(404).json({ message: "Resource not found" });
});

app.listen(port, () => {
  console.log(`Rental Management API running at http://localhost:${port}`);
});
