# Spring Integration Learning

## What is Spring Integration?

- Spring Integration is a framework for "building message driven architectures" in Spring.
- It helps integrate different systems like HTTP, JMS, Kafka, Message Queues, File, Email using Enterprise Integration
  patterns.

## Key Concepts

- **Message**: Data Object passed between components.
- **Message Channel**: Pathway that messages travel through.
- **Message Endpoint**: Component that processes or route messages.
- **Message Flow**: Source -> Channel -> Endpoint -> Channel -> Target.

## Why Spring Integration

- Decouples producers and consumers.
- Simplifies complex system communication.
- Encourages scalability and modularity.

## Core Components

| Component | purpose                                                                        |
|-----------|--------------------------------------------------------------------------------|
| Message   | Contains payload (actual data) and headers                                     |
| Channel   | Connects components (Direct Channel / Queue Channel)                           |
| Endpoint  | Entry or exit point for messages (ServiceActivator, Transformer and Filter etc |
| Adapters  | Bridges between SI and external systems (JMS, HTTP, File, Kafka etc)           |
| Gateways  | Entry points to send or receive messages in a spring bean like way             |

## How It Works

- **Message Channel**  Acts as the pipeline connecting sender and receiver.
- **Integration flow** Defines a message path - receive -> transform -> hande
- **Transformer** Converts message data
- **Handle or Processor** process the message or sends message to output.

## Next Steps
- **Understanding the Message channels in depth** like Direct Queue, Publisher-Subscribes, Executor Channels.
- **Using Service Activators and Transformers** in real use cases.
- **Creating an HTTP based integration flow** (REST input/output)

## Stage 1 : Fundamentals and Core Concepts
**Goal:** Understand how spring integration works and why its used.

- Understanding Enterprise Integration Patterns.
- Message-driven architecture basics.
- Core Components 1. Message 2. Message Channel 3. Message Endpoint 4. IntegrationFlo
- Configuration Approaches  1. XML based  2. Java DSL  3. Spring boot Autoconfiguration

## Stage 2 : Message Channels & Endpoints
**Goal:** Learn different types of channels and message flow behavior.

### Channel Types

- Direct Channel (point to point/ Synchronous)
- QueueChannel (buffered, asynchronous)
- PublishSubscribe Channel
- ExecutorChannel
### Endpoints
- Service Activator
- Transformer
- Filter
- Router
- Splitter / Aggregator

## Stage 3: Adapters and Gateways
**Goal:** Learn how to connect with external systems using adapters

### Inbound Adapters : Receive Messages
- HTTP Inbound Gateway
- File/ FTP Inbound
- JMS / Kafka Inbound

### Outbound Adapters: Send Messages
- Http Outbound Gateway
- File Writers, Mail, Kafka

### Gateways: Bridge between spring beans and message flows.


## Stage 4: Enterprise Integration Patterns (EIPs)
**Goal** Understand and implement major EIPs using Spring Integration.

### Patterns to Learn
- Message Channel
- Message Router
- Message Filter
- Message Transformer
- Splitter / Aggregator
- Service Activator
- Message Store / Channel Adapter

## Stage 5: Error Handling, Retry and Transactions
**Goal** Learn robust design for production grade integrations

- Error Channels (errorChannel / defaultErrorChannel)
- Retry Policies and Recover strategies.
- Message Store Persistence.
- Transaction message flows
- Dead Letter Queue.

## Stage 6: Spring Integration with Other Spring Modules.
**Goal**: Integrate with other spring ecosystem components.

- Spring boot auto configuration
- Spring Batch Integration
- Spring Cloud Stream (for scalable messaging)
- Integration with 
    - Kafka (spring-integration-kafka)
    - JMS / RabbitMQ
    - RSocket
    - Database / JDBC adapters
  
## Stage 7 : Advanced Topics
**Goal** Master Production level integration design and optimization

- Dynamic flow registration
- Conditional Routing
- Message correlation strategies.
- Monitoring and Metrics with Micrometers and Actuator.
- Performance tuning (thread pools, channels, queues)
- Testing Integration flows.



## Hands on Tasks

1. Create a simple "Hello World" Integration flow.
2. Send a message to a channel and log it.
3. Experiment with DirectChannel and QueueChannel.
4. Build a flow that filters and routes messages
5. Create a custom transformer
6. Use Splitter/aggregator for batch message processing.
7. Integration with a JMS or Kafka Producer / Consumer.
8.  Read files from  a folder and send contents to a queue.
9. Create a content based router (route JSONs by type)
10. Implement a batch aggregator.
11. Use message filters with conditions.
12. Implement custom error flow
13. Add retry logic with exponential backoff
14. Build transactional file -> DB integration.
15. Use Spring Cloud Stream to build event driven pipelines
16. Connect Spring batch job to Spring Integration flow
17. Create a Kafka Integration pipeline.
18. Implement dynamic flow creation at runtime.
19. Add metrics and logging interceptors.
20. Write integration tests for message flows.