# RideShare Backend – README

## Overview
I built a mini Uber-style backend where users and drivers can register, log in with JWT, and manage rides. Users request and complete rides, while drivers view and accept pending ones. The system uses Spring Boot, MongoDB, and secure JWT authentication.

## Tech Stack
- Java 17+
- Spring Boot 3+
- Spring Security + JWT
- MongoDB
- Maven

## Features Implemented

### Authentication
- Register users and drivers
- Login and receive JWT token
- Passwords hashed with BCrypt

### Authorization
- /api/auth/** is public
- All other routes require JWT
- ROLE_USER → request and complete rides
- ROLE_DRIVER → view and accept rides

### Ride Features
Users can:
- Request rides
- View their rides
- Complete rides

Drivers can:
- View pending rides
- Accept rides

### Database
Collections: users, rides

Ride fields:
- id
- userId
- driverId
- pickupLocation
- dropLocation
- status (REQUESTED, ACCEPTED, COMPLETED)
- createdAt

### Error Handling
Global error handler returns JSON with:
error, message, timestamp

## Project Structure
src/main/java/org/rideshare/
controller/
service/
repository/
model/
dto/
exception/
config/

## API Endpoints

Auth:
POST /api/auth/register  
POST /api/auth/login

User:
POST /api/v1/rides  
GET  /api/v1/rides/my  
POST /api/v1/rides/{id}/complete

Driver:
GET  /api/v1/driver/rides/requests  
POST /api/v1/driver/rides/{id}/accept

## JWT Flow
1. User logs in
2. Server returns JWT
3. Client sends Authorization: Bearer <token>
4. JwtFilter validates token
5. Access allowed based on role

## Running the Project
1. Start MongoDB
2. Add application.properties:
   spring.data.mongodb.uri=mongodb://localhost:27017/rideshare  
   jwt.secret=your_secret  
   jwt.expiration=3600000

3. Run: mvn spring-boot:run

## Summary
I built a complete ride-sharing backend with authentication, role-based authorization, ride management, MongoDB storage, and global error handling. It is cleanly structured, secure, and ready for frontend integration.
