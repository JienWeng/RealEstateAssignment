<p align="center"><img src="docs/banner.svg" alt="Real Estate Booking System" width="100%"></p>

<p align="center">
![Java](https://img.shields.io/badge/Java-8+-ED8B00?style=flat-square&logo=openjdk&logoColor=white) ![UI](https://img.shields.io/badge/UI-Swing_+_console-5382a1?style=flat-square) ![storage](https://img.shields.io/badge/storage-text_files-64748b?style=flat-square) ![status](https://img.shields.io/badge/status-archived-6b7280?style=flat-square) ![year](https://img.shields.io/badge/year-2023-0ea5e9?style=flat-square)
</p>

> **Archived coursework.** Kept public as a record of my undergraduate work at UTAR. It is read-only and no longer maintained.

## Overview

A small property-booking system written in Java for an object-oriented programming assignment. Agents register and manage houses, clients book 30-minute viewing slots, and agents can modify, cancel or suggest alternative bookings. All data is stored in plain text files, so it runs with nothing but a JDK.

## What it does

| Role | Actions |
|---|---|
| **Everyone** | Log in, register a new user, exit |
| **Agent** | Display agents, register an agent, update an agent's property |
| **Booking desk** | Assist a client with property registration, modify a booking, suggest alternatives, cancel a booking |
| **House view** | A Swing window (`House`) showing house types and availability |

## Design

```mermaid
classDiagram
    class User {
        <<abstract>>
        name
        ic
        phone
        email
        password
        status
    }
    User <|-- Client
    MainMenu --> User : login / register
    MainMenu --> PropertyProgram : agent menu
    PropertyProgram --> Agent
    PropertyProgram --> PropertyRegistration : bookings
    PropertyRegistration --> House : availability
    PropertyRegistration ..> TextFiles : read / write
    class TextFiles {
        users.txt
        agents.txt
        timeslot.txt
        client_timeslot.txt
        house_availability.txt
    }
```

OOP ideas it practises: an abstract `User` base class with inheritance (`Client extends User`), encapsulation through getters and setters, and a Swing `JFrame` subclass for the house view.

## Run it

```bash
javac -d bin src/*.java
java -cp bin MainMenu
```

Run from the repository root so the program finds `users.txt` and the files in `src/`.

## Project structure

```
src/
  MainMenu.java              entry point: login, register, exit
  User.java / Client.java    user model (abstract base + client)
  Agent.java                 agent model
  PropertyProgram.java       agent menu
  PropertyRegistration.java  booking menu (register, modify, suggest, cancel)
  House.java                 Swing window for house availability
  *.txt                      sample data (time slots, availability, agents)
users.txt                    sample login accounts
```

## Notes

- The sample accounts in `users.txt` are **fake demo data**. Passwords are stored in plain text, which is fine for a classroom exercise and never acceptable in a real system.
- Commit history was squashed when the repository was made public.
