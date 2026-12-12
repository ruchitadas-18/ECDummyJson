# ECDummyJson
An API test automation framework for the DummyJSON e-commerce API, built with
Java, REST Assured, TestNG and Maven. It covers products, carts and
authentication, and includes API chaining across dependent requests.

## Features
- Modular tests for Products, Carts and API chaining
- Reusable request/response specs (SpecBuilder) and centralized routes
- Token-based authentication handling
- Payload management for POST, PUT and DELETE requests
- Config and property file utilities for environment settings
- Assertions on status codes, headers, response body and JSON schema
- TestNG execution and reporting

## Tech Stack
Java | REST Assured | TestNG | Maven | Jackson/JSON

## Project Structure
- `Modules/` - test classes (Products, Carts, API chaining)
- `ReusedResources/` - payloads, shared methods, routes, specs
- `Token/` - authentication and token handling
- `utils/` - config loader and property utilities
- `src/main/resources` - config and data properties

## Test Coverage
- Products: list, search, get by ID, add, update, delete
- Carts: get carts, add, update, delete
- Chaining: pass response data (IDs, tokens) into later requests
- Negative cases: invalid IDs, bad payloads and unauthorized access

## How to Run
1. Clone the repo: `git clone <repo-url>`
2. Set the base URL in `config.property`
3. Run all tests: `mvn clean test`
4. View the report in `test-output/`

## API Under Test
[DummyJSON](https://dummyjson.com/docs): a free fake REST API for products, carts, users and auth.

## Author
Ruchita Das, QA Automation Engineer
