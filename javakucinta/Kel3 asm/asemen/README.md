# Classroom Reservation System

## Overview
The Classroom Reservation System is a JavaFX application designed to facilitate the reservation of classrooms for various activities. It allows users to view classroom availability schedules, reserve rooms, cancel reservations, and receive notifications regarding their reservations.

## Features
- **View Classroom Availability**: Users can check the availability of classrooms for specific dates and times.
- **Reserve Rooms**: Users can reserve classrooms for their activities by selecting the desired room and time slot.
- **Cancel Reservations**: Users can cancel their existing reservations if their plans change.
- **Notifications**: Users receive notifications for successful reservations and cancellations.

## Project Structure
```
classroom-reservation-system
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── module-info.java
│   │   │   ├── com
│   │   │   │   └── classroom
│   │   │   │       ├── Main.java
│   │   │   │       ├── models
│   │   │   │       │   ├── Room.java
│   │   │   │       │   ├── Reservation.java
│   │   │   │       │   ├── User.java
│   │   │   │       │   ├── Lecturer.java
│   │   │   │       │   ├── Student.java
│   │   │   │       │   └── Reservable.java
│   │   │   │       ├── controllers
│   │   │   │       │   ├── RoomController.java
│   │   │   │       │   ├── ReservationController.java
│   │   │   │       │   └── UserController.java
│   │   │   │       └── utils
│   │   │   │           ├── NotificationUtil.java
│   │   │   │           └── ErrorHandler.java
│   │   ├── resources
│   │   │   ├── com
│   │   │   │   └── classroom
│   │   │   │       ├── views
│   │   │   │       │   ├── MainView.fxml
│   │   │   │       │   ├── RoomView.fxml
│   │   │   │       │   ├── ReservationView.fxml
│   │   │   │       │   └── UserView.fxml
│   │   │   │       └── styles
│   │   │   │           └── styles.css
├── diagrams
│   ├── RoomClassDiagram.png
│   ├── ReservationClassDiagram.png
│   └── UserClassDiagram.png
├── pom.xml
└── README.md
```

## Setup Instructions
1. **Clone the Repository**: Clone the project repository to your local machine.
2. **Install Java**: Ensure you have JDK 11 or higher installed on your machine.
3. **Install Maven**: Make sure Maven is installed for dependency management.
4. **Build the Project**: Navigate to the project directory and run `mvn clean install` to build the project.
5. **Run the Application**: Use the command `mvn javafx:run` to start the application.

## Class Diagrams
- **Room Class Diagram**: Located in `diagrams/RoomClassDiagram.png`
- **Reservation Class Diagram**: Located in `diagrams/ReservationClassDiagram.png`
- **User Class Diagram**: Located in `diagrams/UserClassDiagram.png`

## Documentation
For detailed documentation on each class and its relationships, refer to the source code comments within the respective Java files. Each class is designed to encapsulate specific functionalities and adhere to the principles of object-oriented programming.

## Contributing
Contributions are welcome! Please fork the repository and submit a pull request for any enhancements or bug fixes.