# 💬 Spring Boot WebSocket Chat Application

A **Real-Time Chat Application** built using **Spring Boot**, **WebSocket**, **STOMP**, **SockJS**, **HTML**, **CSS**, and **JavaScript**.

This project demonstrates real-time bidirectional communication between clients and the server without refreshing the page.

---

# 📸 Project Preview

<img width="100%" src="https://via.placeholder.com/1200x600.png?text=Spring+Boot+WebSocket+Chat+Application">

---

# 🚀 Features

- 💬 Real-Time Chat
- ⚡ Instant Message Broadcasting
- 🌐 WebSocket Communication
- 🔄 STOMP Messaging Protocol
- 🛡 SockJS Fallback Support
- 🎨 Modern Responsive UI
- 📱 Mobile Friendly
- 🏗 Layered Architecture
- 📦 Spring Boot Project
- 💡 Clean Code Structure

---

# 🛠 Technologies Used

| Technology | Description |
|------------|-------------|
| Java | Programming Language |
| Spring Boot | Backend Framework |
| Spring WebSocket | Real-Time Communication |
| STOMP | Messaging Protocol |
| SockJS | WebSocket Fallback |
| HTML5 | Frontend |
| CSS3 | Styling |
| JavaScript | Client Side |
| Maven | Dependency Management |
| IntelliJ IDEA | IDE |

---

# 📂 Project Structure

```
WebSocketChat
│
├── src
│   │
│   ├── main
│   │
│   ├── java
│   │   │
│   │   └── com.websocket
│   │
│   │       ├── config
│   │       │      WebSocketConfig.java
│   │       │
│   │       ├── controller
│   │       │      ChatController.java
│   │       │
│   │       ├── model
│   │       │      ChatMessage.java
│   │       │
│   │       ├── repository
│   │       │      ChatRepository.java
│   │       │
│   │       ├── service
│   │       │      ChatService.java
│   │       │
│   │       └── WebSocketChatApplication.java
│   │
│   └── resources
│       │
│       ├── static
│       │      index.html
│       │
│       └── application.properties
│
└── pom.xml
```

---

# 🏛 Architecture

```
                     Browser
                        │
                        │
                 SockJS Connection
                        │
                        ▼
               STOMP Messaging
                        │
                        ▼
          WebSocket Endpoint (/chat)
                        │
                        ▼
               ChatController
                        │
                        ▼
                 ChatService
                        │
                        ▼
               ChatRepository
                        │
                        ▼
              Return ChatMessage
                        │
                        ▼
          /topic/messages Broadcast
                        │
                        ▼
              All Connected Clients
```

---

# 🔄 Complete Flow

```
User Opens Browser
        │
        ▼
index.html Loaded
        │
        ▼
SockJS Connects
        │
        ▼
WebSocket Endpoint (/chat)
        │
        ▼
STOMP Connection Established
        │
        ▼
Subscribe
/topic/messages
        │
        ▼
User Types Message
        │
        ▼
Send Button Click
        │
        ▼
stompClient.send()
        │
        ▼
/app/send
        │
        ▼
ChatController
        │
        ▼
ChatService
        │
        ▼
Business Logic
        │
        ▼
ChatRepository
        │
        ▼
Return Message
        │
        ▼
/topic/messages
        │
        ▼
Broadcast Message
        │
        ▼
All Connected Users Receive
```

---

# ⚙ WebSocket Configuration

## Enable Message Broker

```java
@EnableWebSocketMessageBroker
```

Enables WebSocket message handling using STOMP.

---

## Configure Broker

```java
registry.enableSimpleBroker("/topic");
```

Messages sent to **/topic** are broadcast to all subscribers.

---

## Application Prefix

```java
registry.setApplicationDestinationPrefixes("/app");
```

All client messages should start with

```
/app
```

Example

```
/app/send
```

---

## Register Endpoint

```java
registry.addEndpoint("/chat")
.withSockJS();
```

Creates WebSocket endpoint

```
http://localhost:8080/chat
```

SockJS provides fallback when WebSocket is unavailable.

---

# 📦 Model

```java
ChatMessage
```

Fields

```
sender
message
```

Example

```json
{
   "sender":"Bala",
   "message":"Hello"
}
```

---

# 🎮 Controller

Receives messages from clients.

```java
@MessageMapping("/send")
```

Equivalent to

```
POST /send
```

for WebSocket.

Broadcasts using

```java
@SendTo("/topic/messages")
```

---

# ⚙ Service

Contains Business Logic.

Example

```
If message is empty

↓

Replace with

↓

Empty Message
```

---

# 🗄 Repository

Currently simulates database.

```
Save Message

↓

Return Message
```

Can later connect

- MySQL
- PostgreSQL
- MongoDB

---

# 🌍 Frontend

Uses

- HTML
- CSS
- JavaScript
- SockJS
- STOMP

Creates connection

```javascript
let socket = new SockJS("/chat");
```

Creates STOMP

```javascript
let stompClient = Stomp.over(socket);
```

Connect

```javascript
stompClient.connect();
```

Subscribe

```javascript
stompClient.subscribe("/topic/messages");
```

Send

```javascript
stompClient.send("/app/send");
```

---

# 📨 Sample Message

Input

```
Sender

Balamurugan

Message

Hello Everyone
```

JSON

```json
{
   "sender":"Balamurugan",
   "message":"Hello Everyone"
}
```

Output

```
👤 Balamurugan

💬 Hello Everyone
```

---

# 🌐 Endpoints

| Purpose | Endpoint |
|----------|----------|
| WebSocket | /chat |
| Publish | /app/send |
| Subscribe | /topic/messages |

---

# ▶ How to Run

## Clone

```bash
git clone https://github.com/baladev01/WebSocket_Chat_Application.git
```

---

## Open

```
IntelliJ IDEA
```

---

## Run

```
WebSocketChatApplication.java
```

---

## Server

```
http://localhost:8080
```

---

## Open Browser

```
http://localhost:8080
```

Open multiple browser tabs.

Start chatting.

---

# 📦 Maven Dependencies

```xml
<dependencies>

    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>

    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-websocket</artifactId>
    </dependency>

    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>

</dependencies>
```

---

# 🧪 Test

Open

```
Chrome Tab 1
```

Open

```
Chrome Tab 2
```

Send message from Tab 1.

Instantly appears in Tab 2.

---

# 🔥 Future Improvements

- ✅ JWT Authentication
- ✅ Login
- ✅ Registration
- ✅ MySQL Database
- ✅ Chat History
- ✅ Private Chat
- ✅ Group Chat
- ✅ Online Users
- ✅ Emoji Picker
- ✅ File Sharing
- ✅ Read Receipt
- ✅ Typing Indicator
- ✅ User Profile
- ✅ Docker
- ✅ Kubernetes
- ✅ AWS Deployment

---

# 📚 Concepts Covered

- Spring Boot
- WebSocket
- STOMP
- SockJS
- MVC Architecture
- Dependency Injection
- Layered Architecture
- JSON
- JavaScript
- Event Driven Programming
- Real-Time Communication

---

# 👨‍💻 Author

**C. Balamurugan**

Java Full Stack Developer

GitHub

```
https://github.com/baladev01
```

LinkedIn

```
https://linkedin.com/in/balamurugan-webdeveloper
```

---

# ⭐ Support

If you found this project helpful,

⭐ Star this repository

🍴 Fork this repository

📢 Share this repository

---

# ❤️ Thank You

Happy Coding 🚀

Made with ❤️ using Spring Boot + WebSocket + STOMP + SockJS
