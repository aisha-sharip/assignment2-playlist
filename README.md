
# Assignment 2 – Music Playlist

## Project Description

This Java project demonstrates object-oriented programming
through a music playlist management system.

The system allows users to create artists, songs and playlists,
play songs, add likes, calculate total duration, move songs,
remove songs and find the most played song.

## Classes

- Artist.java – stores artist information.
- Song.java – stores song information, plays and likes.
- Playlist.java – manages a collection of songs.
- Main.java – demonstrates the functionality of the system.
- LabTests.java – tests the functionality of the classes.

## OOP Concepts

- Encapsulation: private fields and public methods.
- Association: each Song has an Artist.
- Aggregation: a Playlist contains Song objects.
- Shared references: the same Song can belong to multiple playlists.
- Defensive copy: getSongs() returns a new array to protect
  the internal playlist array.
- Input validation: invalid values are handled safely.

## UML Class Diagram

![UML Class Diagram](docs/classes.png)

## How to Run

1. Open the project in IntelliJ IDEA.
2. Make sure a Java SDK is configured.
3. Open src/Main.java.
4. Run the main method.
5. Open src/LabTests.java to run the tests.

## Test Results

- Normal cases: 12
- Boundary cases: 8
- Invalid cases: 8
- Object relationships: 1
- Defensive copy: 1

Total tests: 30
Passed: 30
Failed: 0

## Main Program Screenshots

![Main Output 1](docs/screenshots/main_1.png)
![Main Output 2](docs/screenshots/main_2.png)

## Test Screenshots

![Normal Cases](docs/screenshots/tests_1.png)
![Boundary Cases](docs/screenshots/tests_2.png)
![Invalid Cases](docs/screenshots/tests_3.png)
![Test Summary](docs/screenshots/tests_4.png)
