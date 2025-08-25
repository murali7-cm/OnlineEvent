### 1. Title
- Event Management System
- Admin & Participant Panels (Java)
- Technologies: OOP, HashMap, ArrayList, Control Statements, Loops

### 2. Problem Statement
- Need a simple system to manage event registrations
- Admin should manage participants
- Participants should register for available events

### 3. Features Overview
- Admin Panel:
  - Add Participant
  - Delete Participant
  - View Participants
  - View Event Registrations
- Participant Panel:
  - View Events
  - Register / Unregister
  - View My Registrations

### 4. Architecture (OOP)
- Classes:
  - `Participant`: id, name, email, phone, registeredEvents (ArrayList)
  - `Event`: id, name, date, location, capacity, registeredParticipantIds (ArrayList)
  - `EventManagementSystem`: HashMap of participants/events, menus
  - `Main`: entry point, main menu

### 5. Data Structures & Control Flow
- HashMap<String, Participant> (participants)
- HashMap<String, Event> (events)
- ArrayList<String> for event lists
- Control statements: if-else, switch
- Loops: while (menus), for/for-each (list iterations)

### 6. Demo Flow
- Start `Main`
- Choose: Admin or Participant
- Admin:
  - Add/Delete/View participants
  - View registrations per event
- Participant:
  - View events
  - Register by Event ID (1..4)
  - View/Unregister

### 7. Sample Events
- 1: Hackathon (Main Hall, 50)
- 2: Project Expo (Exhibition Center, 40)
- 3: Short Film Making (Auditorium, 30)
- 4: Performathon (Stage Area, 35)

### 8. How to Run
- Compile: `javac *.java`
- Run: `java Main`

### 9. Future Enhancements
- Persist data to file/DB
- Event CRUD (admin)
- Input validation improvements
- Unique email/phone checks

### 10. Q&A
- Questions & next steps
