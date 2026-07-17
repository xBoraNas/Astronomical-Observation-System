# Astronomical Observation System 🌌

A Java-based simulation system designed to model an astronomical observatory that tracks, manages, and analyzes various celestial bodies over multiple simulation years. This project demonstrates core Object-Oriented Programming (OOP) concepts, collection management, stream APIs, and state-driven object behaviors.

This repository includes **complete system code, comprehensive technical documentation, and full UML architectural diagrams** detailing the system behavior before testing[cite: 1].

## 🚀 Key Features

* **Dynamic Simulation Loop:** Simulates yearly celestial changes (`updateYear()`), processing visibility decay and updating risk tracking in a single pass[cite: 2].
* **Visibility Degradation:** Objects with `elliptical` or `irregular` orbits experience a visibility decay of 5 points each year (floored at 0) due to cosmic parameters[cite: 3].
* **Automated Obsolescence Tracking:** Automatically identifies and removes obsolete celestial bodies from active observation if their visibility score stays strictly below 20 for 3 consecutive years[cite: 2, 3].
* **Risk Management Evaluation:** Irregular-orbit bodies initially flagged as risky can safely clear their risk status if their visibility consecutively drops for 5 straight years, modeling stabilization[cite: 3].
* **Analytical Queries:** Built-in metrics to instantly compute average system visibility, identify the overall most visible body, filter high-risk entities, and locate the highest-visibility risk threat[cite: 2].

## 📊 Documentation & Visuals

The project architecture is fully documented to showcase its design patterns and computational logic[cite: 1]:
* **Architecture Diagram:** Includes a comprehensive UML Class Diagram detailing attributes, methods, types, and class interactions between `Astronomical` and `CelestialBody`[cite: 1].
* **Technical Report:** A formal documentation file (`ObservatoryDocumentation.docx`) is included, describing the exercise description, method behaviors, and system requirements in detail[cite: 1].

## 📦 Project Structure & Package Architecture

The system is organized under the `astronomical` package and consists of the following core classes:

* **`CelestialBody`**: Encapsulates properties of a single space object (name, category, visibility score, orbit type, history tracking, etc.) along with its internal state mutation logic[cite: 3].
* **`Astronomical`**: The system manager class that handles registered bodies, advances the global `yearCounter`, and executes filtering/analytical procedures via Java Streams and loops[cite: 2].
* **`Main`**: The simulation runner initialized with sample test cases (including stable planets, elliptical comets, and irregular asteroids) to preview the console runtime.

---

## 🛠️ Requirements & Installation

* **Language:** Java 8 or higher (Uses Java Streams[cite: 2])
* **IDE Support:** NetBeans, IntelliJ IDEA, Eclipse, or any text editor with JDK setup.

### 1. Clone the repository
```bash
git clone [https://github.com/YOUR_USERNAME/Astronomical-Observation-System.git](https://github.com/YOUR_USERNAME/Astronomical-Observation-System.git)
cd Astronomical-Observation-System
