# ADR-003: Secure Credential Management

## Status
Accepted

## Context
QVision needs authentication credentials to communicate with an organization's ServiceNow instance. These credentials must be protected to prevent unauthorized access.

## Decision
Store and manage ServiceNow credentials securely on the server side.

- Administrators provide the ServiceNow connection details.
- Credentials are never exposed to the frontend.
- Use encrypted secret storage or a secrets manager in production.
- Use a dedicated ServiceNow integration account with only the permissions required to create and track tickets.

## Alternatives Considered
1. **Store credentials in frontend code:** Rejected because browser code can be inspected by users.
2. **Hardcode credentials in source code:** Rejected because credentials could be exposed through the repository.
3. **Secure server-side storage:** Selected because it protects credentials and centralizes access.

## Consequences
- Credentials are not exposed to browser users or source control.
- Access can be restricted to the integration component.
- Secure storage and credential rotation need to be maintained.