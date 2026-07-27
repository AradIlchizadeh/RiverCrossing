# River Crossing Puzzle Solver 🌊

This project is an Object-Oriented implementation of the classic "River Crossing" puzzle. The primary goal is to model the problem, define its strict constraints, and solve it utilizing State-Space Search algorithms.

---

## 🛠 Project Architecture

The project is designed with a strong emphasis on Separation of Concerns (SoC) and high scalability. Below is the tree view of the core directories and files (excluding Git and IDE metadata for clarity):

```text
RiverCrossing/
├── Core/                   # Core application logic and configuration
│   ├── Config.java
│   ├── Main.java           # Application Entry Point
│   └── Manager.java        # Problem-solving lifecycle manager
├── Interfaces/             # Contracts and Interfaces
│   ├── IDepthPolicy.java
│   ├── IFactory.java
│   ├── INode.java
│   ├── INodeFormatter.java
│   ├── IPrint.java
│   ├── IRuleChecker.java
│   ├── ISearchAlgorithm.java
│   └── IStateTransition.java
├── Models/                 # Data structures and base models
│   └── Node.java           # Graph/Search tree state modeling
├── Utilities/              # Concrete implementations and tools
│   ├── DepthPolicy.java
│   ├── NodeFormatter.java
│   ├── Print.java
│   ├── RuleChecker.java    # Constraint and rule validation
│   ├── SearchAlgorithm.java
│   └── StateTransition.java
├── .gitignore
└── README.md
```

*   **`Core/`**: Contains the main execution logic, managing the application's lifecycle and dependency configurations.
*   **`Interfaces/`**: Defines contracts for all system components. This ensures loose coupling for search algorithms, rule checkers, and node structures.
*   **`Models/`**: Houses the core data structures, specifically the `Node` class, which encapsulates the current state of the river shores, entity positions, and the boat's location.
*   **`Utilities/`**: Contains the operational implementations for game rules, state transitions, output formatting, and search depth policies.

---

## 🧩 Problem Statement
A group of 8 individuals (Policeman, Thief, Father, Mother, 2 Sons, 2 Daughters) must cross a river using a single boat. 

### Constraints (Rules of the Game)
1.  **Boat Capacity:** The boat can hold a maximum of 2 people per trip.
2.  **Thief Rule:** The Thief cannot be left alone with any family member unless the Policeman is present.
3.  **Mother Rule:** The Mother cannot be left alone with the Sons unless the Father is present.
4.  **Father Rule:** The Father cannot be left alone with the Daughters unless the Mother is present.
5.  **Drivers:** Only the Policeman, Father, and Mother know how to operate the boat.
6.  **Movement:** The boat cannot move empty; someone must drive it.

---

## 🚀 Implementation Phases
The development of this project was divided into two phases:

1.  **Phase 1:** Solving a simplified version of the puzzle (excluding the Policeman and the Thief).
2.  **Phase 2:** Solving the complete puzzle with all 8 characters and applying every strict constraint simultaneously.

---

## 💻 How to Run
This project is configured for immediate execution. Modern IDEs like IntelliJ IDEA (which matches the included `.idea` configurations) will automatically detect the project structure.

To run the project and view the solution:
1. Navigate to `Core/Main.java` within the project tree.
2. Open the `Main` class.
3. Click the **Run** button.

**Upon execution**, the search algorithm is triggered immediately. The step-by-step solution, the movement of entities in each phase, and the final state will be printed cleanly to your IDE's Console.

### Prerequisites
*   Java Development Kit (JDK) 8 or higher.
