# 👾 Space Invaders

A **Space Invaders** arcade game built in **Java Swing**. Move your ship, shoot the aliens before they reach you, and try to beat your best score across **5 levels** of increasing speed.

This project was made at the **Technological Institute of the Philippines – Quezon City**, S.Y. 2024–2025.

---

## ✨ Features

- **Splash screen** with a loading bar
- **Main menu** with Play, Instructions, and Exit
- **Level select** – choose from **Level 1 to Level 5**; higher levels have faster aliens
- **Colorful aliens** that move side to side and drop lower each time they hit the edge
- **Lives system** – 3 hearts shown on screen
- **Score counter** and **best score** on the main menu
- **Pause and resume** buttons
- **Game Over screen** with Restart, Level Select, and Main Menu options

---

## 🎮 Controls

| Key | Action |
|---|---|
| ⬅️ Left Arrow | Move left |
| ➡️ Right Arrow | Move right |
| Space | Shoot |

---

## 🛠️ Tech Stack

| Category | Technology |
|---|---|
| Language | Java |
| GUI | Java Swing and AWT |
| Concepts Used | Object-oriented programming, `ArrayList` for aliens and bullets, game loop with `Timer`, collision detection |

---

## 📂 Project Structure

```
DSA_SPACE_INVADERS/
├── App.java              # Window, splash screen, main menu, level select
├── SpaceInvaders.java    # Game logic: ship, aliens, bullets, score, lives
└── *.png                 # Game images (ship, aliens, hearts, buttons, background)
```

---

## 🚀 How to Run

1. Install **Java (JDK 17 or newer)**.
2. Click the green **Code** button, then **Download ZIP**, and unzip it.
3. Open a terminal in the project folder and run:
   ```bash
   javac *.java
   java App
   ```

You can also open the folder in **VS Code**, **NetBeans**, or **IntelliJ** and run **`App.java`**.
