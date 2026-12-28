# Interactive Golf Simulation

A command-line Java golf game that simulates an 18-hole round. Players make club selections based on the distance remaining, and the game uses randomized shot distances to update each hole and track scores.

## Features

- 18 holes, each 300 yards and par 4 (total par 72)
- Six club options with distinct simulated distance ranges
- Randomized shot distances using Java's Random class
- Distance-to-hole and stroke tracking
- Automatic final putt within five yards
- Total strokes and score relative to par at the end of the round

## Getting started

Requirements: a Java Development Kit (JDK), version 21 or newer recommended.

Clone or download this repository, open a terminal in the project folder, and run:

```bash
mkdir -p out
javac -d out src/*.java
java -cp out GolfGame
```

Enter a club name when prompted: `Putter`, `Wedge`, `7 iron`, `5 iron`, `3 wood`, or `Driver`. Continue selecting clubs until all 18 holes are complete.

## Club distance ranges

| Club | Simulated distance (yards) |
| --- | ---: |
| Putter | 1–10 |
| Wedge | 10–50 |
| 7 iron | 20–100 |
| 5 iron | 30–150 |
| 3 wood | 40–250 |
| Driver | 100–300 |

These are simplified simulation parameters, not real-world distance recommendations.

## Project structure

| File | Responsibility |
| --- | --- |
| `src/GolfGame.java` | Main game loop, player input, hole progression and final scoring |
| `src/GolfHole.java` | Stores hole number, remaining distance, par and stroke count |
| `src/GolfClub.java` | Configures club-specific ranges and generates randomized shots |

## Skills demonstrated

Java, object-oriented programming, encapsulation, conditional logic, loops, user input, random number generation and simulation.

## Limitations and future improvements

The current game uses identical holes and simplified distance-based shot mechanics. In the future, it could be extended with varied hole lengths, club usage statistics, scorecards, or a graphical interface.

## Author

Ansley Alexander
