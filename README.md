# Card Game Simulation (Java)  

## Overview

This project implements a simple card game simulation using Java. It demonstrates the use of object-oriented programming and dynamic data structures by building a custom linked list to manage a deck of cards, player hands, and gameplay mechanics.

The program simulates a game with multiple players who draw and play cards based on defined rules until a winner is determined.

## Features

* Custom `Card` class representing playing cards (number and suit)
* Fully implemented dynamic singly linked list (`CardLinkedList`)
* Inner `Node` class for list structure
* Game simulation with:

  * A full deck of 52 cards
  * Multiple players (default: 4)
  * Random card distribution
  * Turn-based gameplay
* Rule-based card play:

  * A card can be played if it matches suit or is one higher/lower in number
* Automatic winner determination based on remaining cards
* Console output of final pile and player hands

## Project Structure

* `Card.java`
  Defines the card object, including comparison and validation logic.

* `CardLinkedList.java`
  Implements a dynamic linked list to store and manipulate cards.

* `CardPlay.java`
  Main program that runs the full card game simulation.

## How to Run

1. Compile all files:

   ```
   javac *.java
   ```
2. Run the game:

   ```
   java CardPlay
   ```

## Design Considerations

The implementation is designed to be flexible and easily extendable:

* Number of players can be modified
* Number of cards dealt can be adjusted
* Deck size and composition can be changed
* Game rules can be updated via `isValidPlay()`

