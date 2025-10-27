# System Overview

- The TradeReporting application is a regulatory reporting platform designed to process financial trades from various
  source systems and deliver them to appropriate regulatory repositories. The flow involves data ingestion,
  standardization, eligibility determination, jurisdiction routing, and final reporting.

##        

## High Level Context

### Core System Components

- **Asset Classes/Source Systems:** The origin of trade data. These systems send data in various proprietary formats.
- **Regulatory Hub:** The central entry point that receives source data and converts it into a standardized XML format
  for further processing.
- **Reporting Platform:** The core processing engine, comprised of several sub-systems:
- **Trade Processor:** Manages the ingestion and initial workflow of trades.
- **Central Eligibility Service:** Determines where and how a trade needs to be reported.
- **Jurisdiction Processor:** Handles the final preparation and validation of trades for a specific regulatory
  jurisdiction.
- **STR Gateway:** The exit point from the Reporting Platform to external repositories.
- **Regulatory Repositories:** External systems maintained by regulators (e.g., MiFID II trade repositories) that
  receive and acknowledge the final reported trades.

## End-to-End Process Flow

### Phase 1: Ingestion & Standardization

- **Flow:** Source Systems → Regulatory Hub
- **Process:** Diverse source systems send trade data to the Regulatory Hub. The Hub's primary function is to transform
  this data into a consistent, standard XML format.

### Phase 2: Initial Processing & Eligibility Check

- **Flow:** Regulatory Hub → Trade Processor → Central Eligibility Service
- The standardized trade message is sent to the Trade Processor.
- The Trade Consumer within the processor consumes the message.
- The Trade Validator performs initial validation checks on the message.
- The Eligibility Requestor then forwards the message to the Central Eligibility Service.

### Phase 3: Routing & Jurisdiction Processing

- The path diverges here based on the trade type, which is determined by the Central Eligibility Service.

#### For Real-Time Trades (RTP):

- The message is first sent to the Jurisdiction Router.
- The router identifies the correct jurisdiction and sends the message to the Jurisdiction Processor.

#### For End-of-Day (EOD) Trades:

- The message is sent directly to the Jurisdiction Processor, bypassing the router.
- **Jurisdiction Processor Activities:** Upon receipt, the Jurisdiction Processor performs critical final checks.
- **Validation:** Ensures the trade complies with all jurisdictional rules.
- **Duplicate Check:** Verifies that the trade has not been reported previously.

### Phase 4: Reporting & Persistence

- **Flow:** Reporting Platform → Regulatory Repositories → Database
- After successful processing, the trade message is sent via the STR Gateway to the appropriate Regulatory Repository (
  DTCC, FINRA, FCA, ESMA, MAS etc).
- The Regulatory Repository sends back a response (e.g., an acknowledgment or rejection).
- This Response is consumed by a Response Processor within the system, which persists the result in the application
  database for audit and reconciliation purposes.


