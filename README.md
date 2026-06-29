# 🎬 MovieBookingApp — BookMyShow Clone (JavaFX Desktop App)

A desktop movie ticket booking application built with **Java** and **JavaFX**, inspired by BookMyShow. It allows users to register, log in, browse movies, select a theatre, pick seats, and view a payment summary — all from a clean, multi-screen GUI.

---

## 📸 Features

- 🔐 **User Authentication** — Sign up and log in with username/password
- 🎥 **Movie Selection** — Browse a list of popular Bollywood, Kannada, and Hollywood movies
- 🏟️ **Theatre Selection** — Choose from a list of theatres for the selected movie
- 💺 **Seat Booking** — Interactive seat grid (4 rows × 8 seats) with toggle selection
- 💳 **Payment Summary** — View complete booking details with total amount
- 📋 **Booking History** — View all past bookings tied to the logged-in user
- 💾 **Persistent Storage** — Users and bookings are stored as JSON files (no database required)

---

## 🗂️ Project Structure

```
bookmyshow/
├── build.gradle                        # Gradle build config (JavaFX + Jackson + Shadow)
├── settings.gradle
└── src/
    └── main/
        ├── java/
        │   └── com/example/movieapp/
        │       ├── Main.java                          # Application entry point
        │       ├── controllers/
        │       │   ├── LoginController.java           # Handles login logic
        │       │   ├── SignupController.java          # Handles user registration
        │       │   ├── MovieListController.java       # Displays movie list
        │       │   ├── TheatreSelectionController.java# Displays theatre options
        │       │   ├── SeatBookingController.java     # Interactive seat selection
        │       │   ├── PaymentSummaryController.java  # Booking confirmation screen
        │       │   ├── BookingHistoryController.java  # Past bookings view
        │       │   ├── MovieCell.java                 # Custom ListView cell
        │       │   └── List.java                      # (Stub)
        │       ├── models/
        │       │   ├── Movie.java                     # Movie data model
        │       │   ├── User.java                      # User data model
        │       │   ├── Booking.java                   # Booking data model
        │       │   ├── BookingSession.java             # Singleton in-memory session
        │       │   └── Seat.java                      # Seat data model (stub)
        │       └── utils/
        │           ├── JSONUtils.java                 # Load/save users & bookings from JSON
        │           ├── Session.java                   # Static in-memory session state
        │           ├── SceneController.java           # Scene navigation helper
        │           └── ObjectMapper.java              # (Stub)
        └── resources/
            ├── fxml/
            │   ├── login.fxml
            │   ├── signup.fxml
            │   ├── movie_list.fxml
            │   ├── theatre_selection.fxml
            │   ├── seat_booking.fxml
            │   ├── payment_summary.fxml
            │   └── booking_history.fxml
            ├── data/
            │   ├── users.json                         # Persisted user accounts
            │   ├── bookings.json                      # Persisted booking records
            │   └── movies.json                        # (Reserved for movie data)
            ├── images/                                # App image assets
            └── styles/
                └── style.css                          # Global JavaFX stylesheet
```

---

## 🧱 Tech Stack

| Technology | Purpose |
|---|---|
| **Java 17+** | Core programming language |
| **JavaFX 20** | GUI framework for desktop UI |
| **FXML** | Declarative XML-based UI layouts |
| **Jackson Databind 2.15.2** | JSON serialization/deserialization |
| **Gradle** | Build system |
| **Shadow Plugin** | Fat JAR packaging (`com.github.johnrengelman.shadow`) |

---

## 🔄 Application Flow

```
Login / Signup
     │
     ▼
Movie Selection
     │
     ▼
Theatre Selection
     │
     ▼
Seat Booking (4 rows × 8 seats, ₹150/seat)
     │
     ▼
Payment Summary (shows username, movie, theatre, seats, showtime, total)
     │
     ▼
Booking History (all past bookings for logged-in user)
```

---

## ⚙️ Setup & Running

### Prerequisites

- **Java 17 or higher** installed
- **Gradle** installed (or use the Gradle wrapper if available)

### Run the application

```bash
./gradlew run
```

### Build a fat JAR

```bash
./gradlew shadowJar
```

The output JAR will be at:
```
build/libs/MovieAppDesktop.jar
```

Run the JAR:
```bash
java -jar build/libs/MovieAppDesktop.jar
```

---

## 💾 Data Storage

User and booking data is stored as JSON files in the project directory:

| File | Description |
|---|---|
| `src/main/resources/data/users.json` | Stores registered user accounts |
| `src/main/resources/data/bookings.json` | Stores all booking records |

> **Note:** Data paths are relative to the working directory from which the app is launched. When running via `./gradlew run`, the working directory is the project root, so the paths resolve correctly. When running the JAR directly, ensure you run it from the project root.

### Sample `users.json`

```json
[
  {
    "username": "testuser",
    "password": "testpass",
    "emailOrPhone": "test@example.com"
  }
]
```

---

## 🎭 Available Movies

The app includes a curated list of 20 movies across multiple industries:

**Hollywood:** Inception, The Dark Knight, Interstellar, Avengers: Endgame, Titanic  
**Kannada:** KGF Chapter 1, KGF Chapter 2, Kantara, Ugramm, Lucia, Mungaru Male  
**Hindi:** Sholay, Dangal, 3 Idiots, Lagaan, Baahubali: The Beginning, Baahubali: The Conclusion  
**Tamil:** Enthiran, Baashha, Vikram

## 🏟️ Available Theatres

Single screen theatres: Santosh, Urvashi, Balaji, Nartaki, Plaza, Bhumika, Sri Balaji  
Multiplex: PVR Orion Mall, PVR Phoenix Marketcity, PVR Vega City, PVR Forum Mall, PVR Vaishnavi Sapphire, INOX Garuda Mall

---

## 🧩 Architecture Notes

- **`Session`** — A static utility class that holds the current user's in-progress booking state (selected movie, theatre, showtime, seats) across screen transitions.
- **`BookingSession`** — A Singleton class that stores the most recently confirmed booking in memory.
- **`JSONUtils`** — Handles all file I/O using Jackson's `ObjectMapper`. Reads and writes `users.json` and `bookings.json`.
- **`SceneController`** — A utility for switching JavaFX scenes without duplicating boilerplate `FXMLLoader` code.
- Each screen has a dedicated **FXML layout** and a corresponding **Controller class** following the standard JavaFX MVC pattern.

---

## 🎨 Styling

All UI components are styled using the global JavaFX CSS file at `src/main/resources/styles/style.css`.  
The primary brand color is **`#e1354e`** (BookMyShow red), applied to buttons, labels, and interactive elements.

---

## 🚧 Known Limitations / TODOs

- Passwords are stored in **plain text** in `users.json` — should be hashed (e.g., BCrypt) for production.
- Showtime is **hardcoded** to `7:30 PM` — dynamic showtimes are not yet implemented.
- `movies.json` is **empty** — movie list is currently hardcoded in `MovieListController`.
- No seat availability tracking — all seats are always selectable (no "already booked" state).
- No payment gateway integration — the payment summary is a static confirmation screen.
- The app is **not resizable** (fixed window size).

---

## 👤 Author

Built as a BookMyShow-inspired desktop app project using JavaFX and Gradle.
