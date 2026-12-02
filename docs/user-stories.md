# User Stories – QVision ServiceNow Integration

## User Story 1: Create a remediation ticket

**As a** QVision security analyst,  
**I want** to create a ServiceNow ticket directly from a cryptographic finding,  
**So that** I can assign and track remediation without manually copying finding details.

### Acceptance Criteria
- The analyst can select a finding from the QVision dashboard.
- The analyst can initiate ticket creation.
- The finding details, severity, and description are included in the ticket.
- QVision displays the ServiceNow ticket ID after successful creation.
- If ticket creation fails, the user receives a meaningful error message.

## User Story 2: Configure ServiceNow integration

**As a** QVision administrator,  
**I want** to configure the organization's ServiceNow connection,  
**So that** QVision can communicate with the correct ServiceNow instance.

### Acceptance Criteria
- The administrator can provide the ServiceNow instance URL and required credentials.
- The connection can be validated.
- Invalid credentials or connection failures are reported clearly.
- Credentials are handled securely and are never exposed in the browser.