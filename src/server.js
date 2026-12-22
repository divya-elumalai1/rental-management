const app = require("./app");

const port = 3000;

app.listen(port, () => {
  console.log(`Rental Management API running at http://localhost:${port}`);
});
