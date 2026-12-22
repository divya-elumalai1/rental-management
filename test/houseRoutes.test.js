const assert = require("node:assert/strict");
const test = require("node:test");
const request = require("supertest");
const app = require("../src/app");

test("GET /api/health returns an available status", async () => {
  const response = await request(app).get("/api/health");

  assert.equal(response.status, 200);
  assert.deepEqual(response.body, { status: "UP" });
});

test("GET /api/houses returns house summaries without detail data", async () => {
  const response = await request(app).get("/api/houses");

  assert.equal(response.status, 200);
  assert.equal(response.body.length, 11);
  assert.equal(response.body[0].houseNumber, "G1");
  assert.equal("currentTenant" in response.body[0], false);
  assert.equal("waterBill" in response.body[0], false);
});

test("GET /api/houses/:id returns tenant and calculated water details", async () => {
  const response = await request(app).get("/api/houses/1");

  assert.equal(response.status, 200);
  assert.equal(response.body.houseNumber, "G1");
  assert.equal(response.body.currentTenant.name, "Arun Kumar");
  assert.equal(response.body.currentTenant.onboardDate, "2026-01-15");
  assert.equal(response.body.currentTenant.agreementExpiryDate, "2027-01-14");
  assert.equal(response.body.waterBill.consumption, 15);
});

test("GET /api/houses/:id returns null details for a vacant house", async () => {
  const response = await request(app).get("/api/houses/3");

  assert.equal(response.status, 200);
  assert.equal(response.body.houseNumber, "102");
  assert.equal(response.body.currentTenant, null);
  assert.equal(response.body.waterBill.consumption, 0);
});

test("GET /api/houses/:id returns 404 for an unknown house", async () => {
  const response = await request(app).get("/api/houses/999");

  assert.equal(response.status, 404);
  assert.deepEqual(response.body, { message: "House not found" });
});
