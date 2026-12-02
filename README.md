<div align="center">

# 🏢 University Departments Management System

<!-- Animated typing banner -->
<a href="https://git.io/typing-svg"><img src="https://readme-typing-svg.herokuapp.com?font=Fira+Code&size=26&duration=3000&pause=1200&color=00E5FF&center=true&vCenter=true&width=700&lines=🏛️+Departments+Management+System;☕+Pure+Java+%7C+OOP+in+Action;🔗+Inheritance+%2B+Composition+%2B+Polymorphism" alt="Typing SVG" /></a>

<br/>

<!-- Badges -->
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Paradigm-OOP-blue?style=for-the-badge)
![Build](https://img.shields.io/badge/Build-Passing-brightgreen?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)

<br/>

> A console-based Java application that models a university's departments — demonstrating the four pillars of **Object-Oriented Programming** in a clean, extensible design.

</div>

---

## 📋 Table of Contents

- [✨ Features](#-features)
- [🧠 OOP Concepts Demonstrated](#-oop-concepts-demonstrated)
- [📁 Project Structure](#-project-structure)
- [🗺️ Class Diagram](#️-class-diagram)
- [🏷️ Classes Overview](#️-classes-overview)
- [🚀 Getting Started](#-getting-started)
- [📸 Sample Output](#-sample-output)
- [⚠️ Known Issues & Suggested Fixes](#️-known-issues--suggested-fixes)
- [🤝 Contributing](#-contributing)
- [📄 License](#-license)

---

## ✨ Features

| 🚀 Feature | 📝 Description |
| --- | --- |
| 👔 **Department Management** | Create and manage IT & Business departments |
| 📊 **Statistics** | Display performance statistics per department |
| ⏰ **Working Hours** | Each department defines its own start time |
| 🏫 **Multi-Type Support** | Extensible design — add new department types easily |
| 🎥 **Camera Rooms** | Departments can own camera-equipped rooms |

---

## 🧠 OOP Concepts Demonstrated

> This project is a practical showcase of the four pillars of OOP:

### 🔗 IS-A Relationship — Inheritance

```java
public class ITDepartment extends Department { ... }
public class BusinessDepartment extends Department { ... }
```

`ITDepartment` **is a** `Department`. Child classes inherit all fields and methods of the parent and can extend them.

### 📦 HAS-A Relationship — Composition

```java
private CameraRoom cameraRoom;   // Department HAS-A CameraRoom

it.setCameraRoom(cameraRoom);    // wiring the relationship
```

`Department` **has a** `CameraRoom`. One object contains a reference to another object.

### 🎭 Polymorphism

```java
Department dep = new ITDepartment("IT", 3, 10, 20000, 99.5);
dep.showStatistics();   // calls ITDepartment's version at runtime
```

A parent reference points to a child object, and the **overridden** method is executed dynamically.

### 🔄 Method Overriding

```java
@Override
public void showStatistics() {
    System.out.println("Statistics is: " + getItStatistics());
}
```

### 🔒 Encapsulation

All fields are `private` and accessed through **getters & setters**.

### ⚡ Static Methods

```java
Department.countOfDepartments();   // called on the class, not an instance
```

---

## 📁 Project Structure

```javascript
📦 src/
 ├── 📄 Main.java                → Entry point, wires everything together
 ├── 📄 Department.java          → Base (parent) class for all departments
 ├── 📄 ITDepartment.java        → IT dept — extends Department
 ├── 📄 BusinessDepartment.java  → Business dept — extends Department
 └── 📄 CameraRoom.java          → Camera room entity (HAS-A target)
```

---

## 🗺️ Class Diagram

```mermaid
classDiagram
    Department <|-- ITDepartment : extends
    Department <|-- BusinessDepartment : extends
    Department *-- CameraRoom : HAS-A

    class Department {
        -String departmetName
        -int departmentId
        -int countOFEmployee
        -double balanceOfDepatrment
        +double statisticsOfDepartment
        -CameraRoom cameraRoom
        +showStatistics()
        +nameOfMaster()
        +countOfDepartments()$ 
    }

    class ITDepartment {
        -double itStatistics
        +timeToStart()
        +showStatistics()
        +showRoomInfo()
    }

    class BusinessDepartment {
        -double busiessStatistics
        +timeToStart()
        +showStatistics()
    }

    class CameraRoom {
        -int roomNumber
        -String cameraType
        +showCameraRoom()
    }
```

---

## 🏷️ Classes Overview

### 🏛️ `Department` (Parent Class)

The blueprint for every department.

| Method / Field | Description |
| --- | --- |
| `departmetName`, `departmentId` | Identity of the department |
| `countOFEmployee` | Number of employees |
| `balanceOfDepatrment` | Department budget |
| `cameraRoom` | HAS-A relationship field |
| `showStatistics()` | Prints generic statistics (overridden by children) |
| `countOfDepartments()` | **Static** method — prints total count |

### 💻 `ITDepartment` (Child)

```java
ITDepartment it = new ITDepartment(
        "IT Department",
        1,
        20,
        50000,   // balance
        95.5     // IT statistics
);
```

- Starts at **9 PM** ⏰
- Overrides `showStatistics()` to print `itStatistics`

### 💼 `BusinessDepartment` (Child)

- Starts at **8 AM** ⏰
- Overrides `showStatistics()` to print `busiessStatistics`

### 🎥 `CameraRoom`

```java
CameraRoom cameraRoom = new CameraRoom(101, "HD Camera");
```

A simple entity with `roomNumber` and `cameraType`, attached to a department via setter injection.

---

## 🚀 Getting Started

### ✅ Prerequisites

- ☕ Java JDK **8+** installed
- 🛠️ Any IDE (IntelliJ IDEA, Eclipse, VS Code) or plain terminal

### ▶️ Run the Project

```bash
# 1. Clone / download the source files

# 2. Compile all classes
javac *.java

# 3. Run the program
java Main
```

### 🧩 Add a New Department Type (Extensibility Demo)

```java
public class LawDepartment extends Department {
    @Override
    public void showStatistics() {
        System.out.println("Statistics is: 91.0");
    }

    public void timeToStart() {
        System.out.println("10-am");
    }
}
```

✅ No changes to existing code needed — just plug it in!

---

## 📸 Sample Output

```javascript
===== IT DEPARTMENT =====
Statistics is: 95.5
9-pm
First room

===== BUSINESS DEPARTMENT =====
Statistics is: 0.0
8-am

===== STATIC METHOD =====
Two

===== POLYMORPHISM =====
Statistics is: 99.5
```

---

## ⚠️ Known Issues & Suggested Fixes

### 1️⃣ Bug in `BusinessDepartment` constructor ⚠️

The parameter is shadowed by the field, so `busiessStatistics` is never assigned (it stays `0.0` — as seen in the sample output):

```java
// ❌ Current (buggy)
public BusinessDepartment(String departmetName, int departmentId,
                          int countOFEmployee, double balanceOfDepatrment,
                          double busiessStatistic) {
    super(departmetName, departmentId, countOFEmployee, balanceOfDepatrment);
    this.busiessStatistics = busiessStatistics;   // uses the FIELD, not the param!
}

// ✅ Fixed
public BusinessDepartment(String departmetName, int departmentId,
                          int countOFEmployee, double balanceOfDepatrment,
                          double busiessStatistics) {
    super(departmetName, departmentId, countOFEmployee, balanceOfDepatrment);
    this.busiessStatistics = busiessStatistics;   // parameter now matches
}
```

### 2️⃣ Unused import 🧹

```java
import jdk.jshell.EvalException;   // ❌ remove this line
```

### 3️⃣ Empty `showDepartmentInfo()` methods

Consider printing the department's actual data:

```java
public void showDepartmentInfo() {
    System.out.println("Name: " + getDepartmetName());
    System.out.println("ID: " + getDepartmentId());
    System.out.println("Employees: " + getCountOFEmployee());
    System.out.println("Balance: " + getBalanceOfDepatrment());
}
```

### 4️⃣ Typo patrol 📝

Consider renaming for clarity: `departmetName` → `departmentName`, `countOFEmployee` → `countOfEmployees`, `balanceOfDepatrment` → `balanceOfDepartment`.

---

## 🛣️ Roadmap

- [ ] Fix the `BusinessDepartment` constructor bug
- [ ] Implement `showDepartmentInfo()` in all subclasses
- [ ] Add an `ArrayList<Department>` to manage all departments dynamically
- [ ] Replace `countOfDepartments()`'s hardcoded `"Two"` with a real counter
- [ ] Add unit tests (JUnit 5)

---

## 🤝 Contributing

Contributions, issues and feature requests are welcome!
Feel free to check the [issues page](#) or fork the project and open a PR.

1. 🍴 Fork the project
2. 🌿 Create your feature branch: `git checkout -b feature/amazing-feature`
3. 💾 Commit: `git commit -m "Add amazing feature"`
4. 🚀 Push: `git push origin feature/amazing-feature`
5. 🔃 Open a Pull Request

---

## 📄 License

Distributed under the **MIT License**. See `LICENSE` for more information.

---

<div align="center">

<!-- Bottom animated banner -->
<a href="https://git.io/typing-svg"><img src="https://readme-typing-svg.herokuapp.com?font=Fira+Code&size=18&duration=2500&pause=1000&color=7C4DFF&center=true&vCenter=true&width=500&lines=Made+with+☕+and+pure+Java+OOP;⭐+Star+this+repo+if+you+like+it!" alt="Typing SVG" /></a>

</div>
