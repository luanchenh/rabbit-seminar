# 🐰 Spring Boot RabbitMQ Demo

A comprehensive demonstration of **RabbitMQ's powerful messaging features** using Spring Boot, showcasing real-world messaging patterns and routing capabilities.

## 🚀 Key RabbitMQ Features Demonstrated

### 1. **Message Routing with Different Patterns**
- **Topic Exchange**: Routes messages based on routing keys with pattern matching
- **Direct Routing**: Exact routing key matching for precise message delivery
- **Multi-Queue Routing**: Single exchange routing to multiple queues

### 2. **Real-time Message Processing**
- Asynchronous message handling
- Concurrent message consumers
- Automatic JSON serialization/deserialization

### 3. **Flexible Message Types**
- Simple text messages
- Complex object messages (User events)
- Notification messages with different channels

## 📋 Prerequisites

- **Java 17** or higher
- **Maven 3.6+**
- **RabbitMQ Server** (see installation guide below)

## 🛠️ RabbitMQ Installation

### Option 1: Using Docker (Recommended)
```bash
# Run RabbitMQ with management plugin
docker run -d --name rabbitmq \
  -p 5672:5672 \
  -p 15672:15672 \
  rabbitmq:3-management

# Access management UI at: http://localhost:15672
# Username: guest, Password: guest
```

### Option 2: Direct Installation
- **Windows**: Download from [RabbitMQ official site](https://www.rabbitmq.com/install-windows.html)
- **macOS**: `brew install rabbitmq`
- **Linux**: `sudo apt-get install rabbitmq-server`

## 🏃‍♂️ Quick Start

1. **Clone and Build**
   ```bash
   git clone <repository-url>
   cd spring-boot-rabbitmq-demo
   mvn clean install
   ```

2. **Start RabbitMQ** (if not using Docker)
   ```bash
   # Start RabbitMQ server
   rabbitmq-server
   ```

3. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```

4. **Test the Demo**
   - Open: http://localhost:8080/api/messages/welcome
   - Send demo messages: http://localhost:8080/api/messages/demo

## 🎯 API Endpoints & Features

### 🌟 **Quick Demo** - See All Features in Action
```bash
GET http://localhost:8080/api/messages/demo
```
**What it demonstrates:**
- ✅ Simple message routing
- ✅ User event processing with different routing keys
- ✅ Multi-channel notifications (Email, SMS)
- ✅ Real-time message consumption and processing

### 📨 **Simple Messages** - Basic Messaging
```bash
POST http://localhost:8080/api/messages/send
Content-Type: application/json

{
  "content": "Hello RabbitMQ!",
  "sender": "TestUser",
  "messageType": "SIMPLE"
}
```

### 👤 **User Events** - Routing Based on Content
```bash
POST http://localhost:8080/api/messages/user
Content-Type: application/json

{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "department": "Engineering",
  "action": "CREATE"
}
```
**Routing Logic:**
- `action: "CREATE"` → Routes to `user.create` routing key
- `action: "UPDATE"` → Routes to `user.update` routing key

### 🔔 **Notifications** - Multi-Channel Messaging
```bash
POST http://localhost:8080/api/messages/notification
Content-Type: application/json

{
  "recipient": "user@example.com",
  "subject": "Welcome!",
  "message": "Your account is ready",
  "notificationType": "EMAIL",
  "priority": "HIGH"
}
```
**Supported Types:** EMAIL, SMS, PUSH

### ⚡ **Bulk Messages** - High Throughput
```bash
POST http://localhost:8080/api/messages/bulk?count=10
```
Sends multiple messages to demonstrate RabbitMQ's performance capabilities.

## 🏗️ Architecture Overview

### Message Flow Diagram
```
📱 REST API → 🏭 Producer Service → 🔄 RabbitMQ Exchange → 📦 Queues → 👂 Consumers
```

### Queue Configuration
- **`demo.queue`**: Simple messages with basic routing
- **`user.queue`**: User events with pattern-based routing  
- **`notification.queue`**: Multi-type notifications

### Exchange & Routing
- **`demo.exchange`**: Direct routing for simple messages
- **`user.exchange`**: Topic routing for complex event patterns

## 📊 Monitoring & Debugging

### View Message Processing
Watch the console logs to see real-time message processing:
```
📨 Received demo message: MessageDto{content='Hello!', sender='TestUser'...}
✅ Successfully processed demo message from: TestUser

👤 Received user message: UserDto{name='John Doe', action='CREATE'...}
🆕 Creating new user: John Doe in department: Engineering
✅ User created successfully: John Doe

🔔 Received notification: NotificationDto{recipient='user@example.com'...}
📧 Sending email to: user@example.com - Subject: Welcome!
✅ Notification sent successfully to: user@example.com
```

### RabbitMQ Management UI
Access http://localhost:15672 to:
- View queue statistics
- Monitor message rates
- Inspect exchange bindings
- Debug routing issues

## 🧪 Testing Scenarios

### 1. **Message Routing Test**
```bash
# Send messages with different routing keys
curl -X POST http://localhost:8080/api/messages/user \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice","email":"alice@test.com","action":"CREATE"}'

curl -X POST http://localhost:8080/api/messages/user \
  -H "Content-Type: application/json" \
  -d '{"name":"Bob","email":"bob@test.com","action":"UPDATE"}'
```

### 2. **Multi-Channel Notifications**
```bash
# Test different notification types
curl -X POST http://localhost:8080/api/messages/notification \
  -H "Content-Type: application/json" \
  -d '{"recipient":"test@email.com","subject":"Test","message":"Email test","notificationType":"EMAIL"}'

curl -X POST http://localhost:8080/api/messages/notification \
  -H "Content-Type: application/json" \
  -d '{"recipient":"+1234567890","subject":"Test","message":"SMS test","notificationType":"SMS"}'
```

### 3. **Performance Test**
```bash
# Send bulk messages to test throughput
curl -X POST "http://localhost:8080/api/messages/bulk?count=50"
```

## 🔧 Configuration

### RabbitMQ Connection Settings
```yaml
spring:
  rabbitmq:
    host: localhost
    port: 5672
    username: guest
    password: guest
    publisher-confirm-type: correlated
    publisher-returns: true
```

### Consumer Settings
```yaml
spring:
  rabbitmq:
    listener:
      simple:
        concurrency: 3
        max-concurrency: 10
        retry:
          enabled: true
          max-attempts: 3
```

## 🎓 Learning Outcomes

After running this demo, you'll understand:

1. **Message Routing**: How RabbitMQ routes messages based on exchanges and routing keys
2. **Decoupling**: How producers and consumers are completely independent
3. **Scalability**: How multiple consumers can process messages concurrently
4. **Reliability**: How RabbitMQ ensures message delivery with retries and persistence
5. **Flexibility**: How the same infrastructure supports different message types

## 🐛 Troubleshooting

### RabbitMQ Connection Issues
```bash
# Check if RabbitMQ is running
sudo systemctl status rabbitmq-server  # Linux
brew services list | grep rabbitmq     # macOS

# Restart RabbitMQ
sudo systemctl restart rabbitmq-server # Linux
brew services restart rabbitmq         # macOS
```

### Application Logs
Enable debug logging for AMQP:
```yaml
logging:
  level:
    org.springframework.amqp: DEBUG
```

## 🚀 Next Steps

1. **Extend the Demo**: Add more message types and routing patterns
2. **Add Persistence**: Implement message persistence and dead letter queues
3. **Monitoring**: Integrate with monitoring tools like Prometheus
4. **Clustering**: Set up RabbitMQ cluster for high availability
5. **Security**: Implement authentication and authorization

## 📚 Additional Resources

- [RabbitMQ Official Documentation](https://www.rabbitmq.com/documentation.html)
- [Spring AMQP Reference](https://docs.spring.io/spring-amqp/docs/current/reference/html/)
- [RabbitMQ Tutorials](https://www.rabbitmq.com/getstarted.html)

---

**🎯 This demo showcases RabbitMQ's core strength: flexible, reliable, and scalable message routing that enables building robust distributed systems.**