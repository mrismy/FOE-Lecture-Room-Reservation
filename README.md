# FoE Room Reservation System

The **FoE Room Reservation System** is a comprehensive full-stack solution for managing and booking lecture halls and seminar rooms at the Faculty of Engineering. It consists of a modern, responsive frontend and a robust backend API.

## Project Structure

This monorepo contains two main applications:

- **[Frontend](./FoE-Frontend-main)** (`FoE-Frontend-main`): A React + TypeScript web application built with Vite and Tailwind CSS.
- **[Backend](./FoE-Backend-main)** (`FoE-Backend-main`): A Spring Boot (Java) REST API facilitating data persistence, authentication, and business logic.

## Key Features

- **Full Stack Architecture**: Separated frontend and backend for scalability.
- **Secure Authentication**: Google OAuth integration with JWT-based session management.
- **Room Management**: Admin capabilities to create, update, and delete room resources.
- **Booking System**: Real-time checking availability and booking capabilities for users.
- **Role-Based Access**: Distinct features for Staff, and Admins.
