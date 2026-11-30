# CS193-Final-Project
Movie Recommendation Program that takes in User Preferences, compares them to a list of movies, and recommends movies that fit the user's inputs. 

## The Problem

Many people spend way too much time trying to find a decent movie to watch instead of just enjoying a movie. This Java program hopes to tackle this problem by taking in user preferences as inputs, comparing them to highly rated movies in its list, and recommending a list of good movies that first match the user's preferences. These preferences include: Genre, Length, and Language. 
* [View my Eisenhower Matrix Planning PDF](OliviaMathew.Eisenhower%20Matrix%20(1).pdf)


## How It Works

* **Reads Inputs:** Reads the user's desired movie lengths, genre, and language directly from the terminal
* **Reads the List:** Opens the "movie.txt" file and checks each movie sequentially. 
* **Checks against the Preferences:** Compares current movie details to the user's preferences.
* **Print or move on:** If the movie fits all 3 criteria, the movie is printed. If the movie does not fit all three, it prints nothing.
* **Repeat:** Moves to the next movie line and does the same thing; stops when it reaches the end of the file. 

![System diagram](SystemDiagram.png)

## Tech Stack

- **Language:** Java
- **Packages:** 'java.io.File', 'java.io.FileNotFoundException'
- **Storing Data:** CSV file, and GitHub
- **Pulling Data:** Not using an external source for data; instead, comparing user preferences to the local movie.txt file.

## Setup

Follow these steps to get the Movie Recommender engine running on your computer locally. 

```bash
git clone (https://github.com/oliviamathew/CS193-Final-Project.git)
cd CS193-Final-Project
javac MovieEngine.java
```
## Play
```bash
java MovieEngine
```
Answer the three questions; please check spelling! 
And wait for the movies to be generated for you!

If we don't have a movie that matches all three of your preferences, we will give you movies that match at least two!
Run it from inside the project folder, because it reads movie.txt from there. It works fully offline.

## Usage

## Example: User wants: medium-length English Horror Movie

```bash
java MovieEngine 120 Horror English
```

**Output**
```text
Showing matching movies:
Obsession - 1 hr 49 mins | English | Horror
```
