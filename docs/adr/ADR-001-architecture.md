# ADR-001: Use an Integration Layer for ServiceNow

## Status
Accepted

## Context
QVision identifies cryptographic findings that need remediation. Users should be able to create ServiceNow tickets directly from these findings.

We need a way for QVision to communicate with ServiceNow without tightly coupling the core application to an external ticketing platform.

## Decision
Introduce a separate integration layer responsible for communicating with ServiceNow.

The integration layer will:
- Receive finding details from QVision.
- Convert them into the format expected by ServiceNow.
- Handle API communication and responses.
- Return the created ticket ID and status to QVision.

## Alternatives Considered
1. **Direct integration:** QVision communicates directly with ServiceNow throughout its application logic. Rejected because it tightly couples QVision to ServiceNow.
2. **Integration layer:** A separate component handles external communication. Selected because it keeps responsibilities separated and allows future integrations with other ticketing platforms.

## Consequences
- QVision remains independent of ServiceNow-specific implementation details.
- External API communication is handled in one place.
- Future ticketing integrations can be added more easily.
- An additional component needs to be maintained.