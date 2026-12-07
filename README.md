# The Soccer League

## Abstract

This program simulates a soccer season with four teams. Each week, the user enters a temperature. If it is above freezing, the program randomly pairs the teams for two games and generates scores. The season ends after three consecutive freezing weeks.

## What I Learned

The `Team` class stores each team's wins, losses, ties, and goals. The `Game` class records each game, while `Scheduler` handles temperatures, matchups, and season results. `SoccerLeagueTest` contains `main()` and starts the program.

I practiced using an array for a fixed number of teams and an `ArrayList` for the games, since the number of games changes each season. I also used private fields, constructors, and getters to organize the classes.

## Concepts Used

- Classes and objects
- Arrays and `ArrayList`
- `Scanner` input
- `if` statements and loops
- Random numbers

## Run

From the project folder:

```bash
javac -d out src/*.java
java -cp out SoccerLeagueTest
```

Enter one temperature in Fahrenheit per week. At 32°F or below, no games are played. After three freezing weeks in a row, the program prints the team statistics, game results, and temperature statistics.
