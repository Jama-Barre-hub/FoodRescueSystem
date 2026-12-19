# Food Rescue System

BICS 1304 Object-Oriented Programming, Semester 1 2026/2027, Group 5
Author: Jama Barre Adan (2516191). Assigned class: **User**

Food Rescue System is a proposed campus application that helps cafeteria operators and event organisers share surplus food with students. Donors create food listings, recipients request food, and each transaction records its status until collection is confirmed.

## Repository contents

| Folder | Contents |
| --- | --- |
| `demo1-uml-and-classes/` | Practical Demo 1: the `User` class, its console demo `UserDemo`, the group UML diagram and the submitted report |
| `demo2-javafx-gui/` | Practical Demo 2: the JavaFX class `UserProfileView`, the `User` class, the editable Draw.io UML diagram and the report |
| `docs/briefings/` | The assignment briefings for both demos |

## Practical Demo 1: UML and Java classes

The group model has five classes: User, Donor, Recipient, FoodListing and Transaction. Donor and Recipient extend User.

- `User.java`: three private attributes (userId, name, email), one constructor, three getters and two setters. `userId` is `final` and has no setter.
- `UserDemo.java`: creates a User, prints its details, updates the name and email, and shows that the ID is unchanged.

Run: compile both files and run `UserDemo`.

## Practical Demo 2: JavaFX GUI

`UserProfileView` extends `javafx.application.Application` and manages a list of `User` objects (aggregation, 1 to 0..*). The screen can:

- register a user (with checks for empty fields, duplicate IDs and invalid emails)
- show all users in a table
- select a user and update the name and email (the ID field is locked, because `userId` is read-only)
- clear the form

### UML class diagram (relationships)

![Demo 2 UML class diagram](demo2-javafx-gui/uml/Food%20Rescue%20System%20-%20Demo%202%20UML.svg)

- **Inheritance:** `UserProfileView` extends `Application`, and `Donor` and `Recipient` extend `User`.
- **Aggregation (1 to 0..\*):** one `UserProfileView` manages zero or more `User` objects.

The editable version is `demo2-javafx-gui/uml/Food Rescue System - Demo 2.drawio`; open it at app.diagrams.net.

### How to run (NetBeans, Maven JavaFX project)

1. Put `User.java` and `UserProfileView.java` in the package `com.mycompany.testfx`.
2. In `pom.xml`, set `<mainClass>com.mycompany.testfx.UserProfileView</mainClass>`.
3. Run the project (F6).

## AI use

Claude (Anthropic) was used to check the work against the briefings, to explain and fix NetBeans errors, and to produce a first version of `UserProfileView` and the Demo 2 diagram. Details are in the AI Usage Disclosure of the Demo 2 report.
