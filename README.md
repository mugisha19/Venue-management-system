# 🏢 Venue Management System

A comprehensive Java-based venue management application designed to streamline venue operations, staff management, and ticketing processes. Built with modern Java Swing UI and distributed architecture using RMI (Remote Method Invocation).

## ✨ Features

### 🔐 **Secure Authentication System**
- Multi-factor authentication with OTP verification
- Role-based access control (Admin, Manager, Ticket Seller)
- Session management with automatic logout
- Secure password handling

### 👥 **User Management**
- Staff authentication and authorization
- Role-based dashboard access
- User session tracking
- Account management features

### 🎫 **Ticketing & Sales**
- Ticket sales management
- Sales dashboard for ticket sellers
- Revenue tracking and reporting
- Customer management

### 📊 **Management Dashboard**
- Administrative controls for managers and admins
- Staff performance monitoring
- Venue analytics and insights
- System configuration management

### 🎨 **Modern UI/UX**
- Clean, professional interface design
- Gradient backgrounds with decorative elements
- Responsive form layouts
- Intuitive navigation

## 🛠️ Technology Stack

- **Language**: Java
- **GUI Framework**: Java Swing
- **Architecture**: Client-Server with RMI
- **Communication**: Remote Method Invocation (RMI)
- **Session Management**: Custom UserSession implementation
- **Security**: Two-factor authentication (2FA)

## 🏗️ Architecture

The system follows a distributed architecture pattern:

- **Client Layer**: Java Swing desktop application
- **Service Layer**: RMI-based remote services
- **Business Logic**: Staff management, authentication, and venue operations
- **Session Management**: Centralized user session handling

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Java RMI Registry
- Network connectivity for distributed components

### Installation
1. Clone the repository
```bash
git clone https://github.com/yourusername/venue-management-system.git
cd venue-management-system
```

2. Compile the Java files
```bash
javac -cp . View/*.java model/*.java service/*.java session/*.java
```

3. Start the RMI Registry
```bash
rmiregistry 5000
```

4. Run the application
```bash
java View.Login
```

## 🔧 Configuration

The system connects to RMI services on:
- **Host**: 127.0.0.1 (localhost)
- **Port**: 5000
- **Service**: "staff"

Configure these settings in the Login class or create a configuration file for deployment.

## 👤 User Roles

### 🎯 **Ticket Seller**
- Access to sales dashboard
- Ticket selling capabilities
- Customer interaction features

### 📈 **Manager**
- Management dashboard access
- Staff oversight capabilities
- Performance monitoring

### 🔑 **Administrator**
- Full system access
- User management
- System configuration

## 🔒 Security Features

- **Two-Factor Authentication**: OTP sent via email
- **Session Management**: Automatic session cleanup
- **Role-Based Access**: Different interfaces per user role
- **Secure Communication**: RMI-based encrypted communication
- **Input Validation**: Comprehensive form validation

## 📱 User Interface

### Login Screen
- Modern gradient design with decorative elements
- Responsive form layout
- Remember me functionality
- Forgot password and account creation links
- Real-time form validation

### Dashboard Views
- Role-specific interfaces
- Clean, professional design
- Intuitive navigation
- Real-time data updates

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

**Built with ❤️ for efficient venue management**
