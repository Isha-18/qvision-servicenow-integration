# ADR-002: Use ServiceNow REST APIs

## Status
Accepted

## Context
QVision needs to create remediation tickets in an organization's ServiceNow instance using the details of detected cryptographic findings.

## Decision
Use ServiceNow REST APIs to communicate with the external ServiceNow instance.

The integration layer will send an HTTP POST request containing the finding details. ServiceNow will create the ticket and return the generated ticket ID and creation status.

## Alternatives Considered
1. **Manual ticket creation:** Users manually copy finding details into ServiceNow. Rejected because it creates repetitive work.
2. **ServiceNow REST API:** Automate ticket creation through HTTP requests. Selected because it enables direct system-to-system communication.

## Consequences
- Ticket creation can be automated from QVision.
- Users can receive the ServiceNow ticket ID in QVision.
- API failures and unsuccessful responses must be handled.
- The integration depends on ServiceNow API availability and configuration.