const express = require("express");
const houses = require("../data/houses");

const router = express.Router();

router.get("/", (request, response) => {
  const summaries = houses.map(({ currentTenant, waterBill, ...house }) => house);
  response.json(summaries);
});

router.get("/:id", (request, response) => {
  const house = houses.find(
    (currentHouse) => currentHouse.id === Number(request.params.id),
  );

  if (!house) {
    response.status(404).json({ message: "House not found" });
    return;
  }

  response.json({
    ...house,
    waterBill: house.waterBill
      ? {
          ...house.waterBill,
          consumption:
            house.waterBill.currentReading - house.waterBill.previousReading,
        }
      : null,
  });
});

module.exports = router;
