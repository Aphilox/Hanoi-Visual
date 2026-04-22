🗼 Tower of Hanoi Visualizer (Java)
📌 Overview

This project is a visual implementation of the classic Tower of Hanoi problem using Java. It demonstrates recursion by animating the process of moving disks between rods according to the puzzle rules.

The application provides a graphical representation of each move, making it easier to understand how the algorithm works step-by-step.

🎯 Features
📊 Visual representation of rods and disks
🔁 Recursive solution to the Tower of Hanoi problem
⏱️ Step-by-step animation of moves
🎛️ Adjustable number of disks (optional)
▶️ Start / Pause / Reset controls (if implemented)
🧠 Problem Description

The Tower of Hanoi is a mathematical puzzle consisting of:

Three rods
A number of disks of different sizes
Rules:
Only one disk can be moved at a time
A disk can only be placed on top of a larger disk or an empty rod
All disks start on one rod and must be moved to another rod
⚙️ How It Works

The solution uses recursion:

Move n-1 disks from source to auxiliary rod
Move the largest disk to the destination rod
Move the n-1 disks from auxiliary to destination rod
🧮 Algorithm
Hanoi(n, source, auxiliary, destination):
    if n == 1:
        move disk from source to destination
        return
    Hanoi(n-1, source, destination, auxiliary)
    move disk from source to destination
    Hanoi(n-1, auxiliary, source, destination)
🖥️ Technologies Used
Java (Core Java)
Java Swing / JavaFX (for GUI)
🚀 Getting Started
Prerequisites
Java JDK 8 or higher
IDE (e.g., IntelliJ IDEA, Eclipse, or NetBeans)
Installation
Clone the repository:
git clone https://github.com/your-username/hanoi-visualizer.git
Navigate to the project directory:
cd hanoi-visualizer
Compile and run:
javac Main.java
java Main
📂 Project Structure
hanoi-visualizer/
│── src/
│   ├── Main.java
│   ├── TowerPanel.java
│   ├── Disk.java
│   └── HanoiSolver.java
│── README.md
📸 Screenshots

(Add screenshots of your GUI here)

🔧 Future Improvements
Add speed control for animation
Add sound effects
Allow user interaction (manual solving mode)
Export solution steps
🤝 Contributing

Contributions are welcome! Feel free to fork this repo and submit a pull request.