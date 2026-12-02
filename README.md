# QVision – ServiceNow Integration

## Overview

This project explores a proposed integration between QVision and ServiceNow to simplify the remediation of cryptographic security findings.

QVision identifies cryptographic issues, while ServiceNow helps organizations create, assign and track remediation tickets.

The proposed integration allows users to create ServiceNow tickets directly from QVision without manually copying finding details.

## Problem Statement

Currently, users may need to manually transfer cryptographic findings from QVision into ServiceNow to create remediation tickets.

This integration aims to reduce manual effort and improve remediation tracking.

## Proposed Workflow

1. An analyst identifies a cryptographic finding in QVision.
2. The analyst initiates ticket creation.
3. QVision forwards the finding details to the integration layer.
4. The integration layer communicates with ServiceNow through its REST API.
5. ServiceNow creates the ticket and returns its ticket ID.
6. QVision displays the ticket creation result.

## Architecture

See [Architecture Diagram](docs/diagrams/architecture.png).

## Sequence Diagram

See [Sequence Diagram](docs/diagrams/sequence.png).

## Documentation

- [User Stories](docs/user-stories.md)
- [ADR-001: Integration Architecture](docs/adr/ADR-001-architecture.md)
- [ADR-002: ServiceNow REST API](docs/adr/ADR-002-servicenow-api.md)
- [ADR-003: Credential Management](docs/adr/ADR-003-security.md)

## Scope

This is a documentation-based conceptual prototype. It demonstrates the proposed architecture, workflow, requirements and technical decisions.

No working QVision or ServiceNow integration has been implemented.
