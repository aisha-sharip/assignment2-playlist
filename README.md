
# Assignment 2 – Music Playlist

## Project Description

This Java project demonstrates object-oriented programming through a music playlist management system.

The system allows users to create artists, songs and playlists, play songs, add likes, calculate total duration, move songs, remove songs and find the most played song.

The project demonstrates encapsulation, object relationships, input validation and defensive copying.

## Classes

- **Artist.java** – stores artist information such as name, genre and debut year. Artist objects are immutable.
- **Song.java** – stores song information, duration, plays and likes.
- **Playlist.java** – manages songs using a fixed-size array.
- **Main.java** – demonstrates the main functionality of the program.
- **LabTests.java** – tests normal, boundary and invalid cases.

## OOP Concepts

- Encapsulation
- Immutable objects
- Association
- Aggregation
- Defensive copying
- Input validation
- Method overriding

## UML Class Diagram

![UML Class Diagram](docs/classes.png)

### Object Relationships

**Association (Song and Artist):**

Each Song belongs to one Artist. One Artist can have many songs.

**Aggregation (Playlist and Song):**

A Song can exist independently of a Playlist. Removing a song from a playlist does not destroy the Song object. The same Song object can also belong to multiple playlists.

## How to Compile and Run

Java 17 or newer is required.

Open the terminal in the project directory.

Compile the project:

```bash
javac -d out src/*.java
```

Run the main program:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out LabTests
```

## Main Program Output

The main program demonstrates:

- Creating artists and songs.
- Handling invalid input.
- Creating two playlists with a shared song.
- Playing and liking songs.
- Moving and removing songs.
- Finding the most played song.
- Calculating total playlist duration.
- Demonstrating shared objects.
- Demonstrating defensive copying.

![Main Output 1](docs/screenshots/main_1.png)

![Main Output 2](docs/screenshots/main_2.png)

## Test Results

LabTests includes normal, boundary and invalid test cases. It also checks that getSongs() returns a defensive copy.

- Total tests: 30
- Passed: 30
- Failed: 0

![Test Results 1](docs/screenshots/tests_1.png)

![Test Results 2](docs/screenshots/tests_2.png)

![Test Results 3](docs/screenshots/tests_3.png)

![Test Results 4](docs/screenshots/tests_4.png)

## Encapsulation and Defensive Copy

The getArtist() method can return the original Artist object because Artist is immutable. All its fields are private and final, and it has no setters. Therefore, external code cannot change its fields.

However, getSongs() must return a new array because arrays are mutable. If the method returned the original array, external code could change the internal playlist structure.

The new array contains references to the same Song objects, but changing the returned array does not change the internal playlist array.

## Bug and Fix

During project development, IntelliJ IDEA configuration files were accidentally added to the Git repository.

I fixed this issue by updating the `.gitignore` file and removing these files from Git tracking using `git rm --cached`.

As a result, the current repository contains only the required project files and documentation.

## AI Usage

I used Gemini to help understand the assignment requirements and prepare for the defense, also I use it as a tutor.

## Author

Aisha Sharip

Group: IT-2603

Astana IT University
