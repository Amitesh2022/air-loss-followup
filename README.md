# Air Loss Follow-up

Help factory teams track sample compressed-air losses and follow up on out-of-limit estimates.

## Live demo

[Watch the walkthrough](docs/demo.webm). Run both services below to try it locally. There is no hosted version.

## Screenshots

![Air reviews queue](docs/screenshot.png)
![Air review editor](docs/editor.png)

## Main features

- Search by title, team, notes or reference, filter by line type and progress, and sort by date, title, recorded value or work left.
- Create and edit items with unique references and two checked values.
- Review completed evidence and export it as CSV.

## Technology used

Angular, TypeScript, Java 21, Spring Boot, JDBC and H2.

## Installation instructions

Install Node.js 24, Java 21 and Maven. In `backend/`, run `mvn spring-boot:run`. In the project folder run `npm ci`, then `npm run dev`. Open the address printed by the frontend.

## Commercial licensing/contact

Contact [Amitesh2022](https://github.com/Amitesh2022) for commercial licensing.

## Business problem and users

Help factory teams track sample compressed-air losses and follow up on out-of-limit estimates. [Official background](https://greenbestpractice.jrc.ec.europa.eu/print/pdf/node/235).

## Key workflows

Compare estimates taken under the same fictional operating conditions. Note the reason for the follow-up without giving repair instructions. Complete a review only when the estimate is within the internal limit. These sample limits are not equipment specifications. Open Completed reviews to read and export the evidence.

## Framework highlights

Angular uses signals, computed state and a standalone OnPush component.

## Java backend highlights

`GET /api/records` lists and searches records and supports a stage filter. `POST /api/records` creates, `PUT /api/records/{id}` updates, and `GET /api/health` reports service health. The backend checks the completion rule and rejects duplicate references.

## Architecture and state flow

The queue, editor, guide and results have separate hash routes. The frontend calls Spring Boot through the development proxy, displays the saved response and keeps records in H2 through a controller, service and JDBC data layer.

## Accessibility and responsive behaviour

The interface labels fields, shows keyboard focus, announces saves and errors, and stacks the queue on small screens.

## Verification commands

- `npm test`, `npm run lint --if-present` and `npm run build`.
- In `backend/`, run `mvn verify`.

## Structure

- `src/`: interface, state and frontend tests.
- `backend/`: Java API, rules, database and tests.
- `docs/`: screenshots and walkthrough.

## Tradeoffs

This sample uses fictional records in a single workspace without accounts or live integrations.

## Roadmap

Store comparable readings by line and show how loss estimates change after follow-up.
