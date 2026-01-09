
# Mini QA Portfolio — Playwright / REST Assured / k6 / OWASP ZAP / Pact

This repository showcases production-grade QA workflows using **GitHub Actions**:

- **Playwright** UI E2E tests with parallel workers, fixtures, and trace viewer.
- **REST Assured** API tests with JWT and JSON Schema validation.
- **k6** performance test with SLO-aligned **thresholds**.
- **OWASP ZAP** baseline **DAST** scan (Docker), report artifact.
- **Pact (Java)** consumer-driven contract test (generates Pact files as artifacts).

## Structure
- `playwright-e2e/` — minimal UI test and config
- `rest-assured-api/` — Maven project with REST Assured test
- `k6-performance/` — k6 script with thresholds
- `zap-dast/` — ZAP configs and README
- `pact-contracts/` — Maven consumer pact test
- `.github/workflows/` — CI pipelines for each

## Quick start (local)
- Node 18+, Java 17+, Maven 3.9+, Docker.

## CI secrets required
- `ZAP_BASE_URL` — Target base URL for DAST scan (e.g., https://staging.example.com)

## References
- Playwright docs: parallel workers & fixtures
- REST Assured docs
- GitHub Actions workflow syntax
- k6 thresholds & Grafana
- OWASP ZAP automation
- Pact docs (Java)
"# mini-qa-portfolio" 
