# Algorithmic Problem Solving

A collection of Java implementations from a Design and Analysis of Algorithms course. Each module focuses on a different optimization, graph, greedy, divide-and-conquer, or dynamic programming problem.

## Repository Layout

```text
algorithmic-problem-solving/
├── BeatThePricingSchemes/
├── MatzoDistribution/
├── PickAYeshiva/
├── SpheresOfInfluence/
├── ThereAndBackAgain/
└── WaterPressure/
```

Each directory is an independent Maven project with its own source, tests, and `pom.xml`.

## Algorithms

### BeatThePricingSchemes

Computes the cheapest way to purchase at least a target quantity given a unit price and a limited set of bundle pricing schemes. The solution uses dynamic programming to minimize total cost and recover the optimal pricing decisions.

### MatzoDistribution

Models warehouse-to-warehouse shipping with per-warehouse and per-road capacity constraints. The problem is solved as a max-flow network to determine the maximum number of packages that can be delivered from source to destination per day.

### PickAYeshiva

Given two rankings for each yeshiva, identifies the minimum set of undominated options that must be considered. The implementation follows a divide-and-conquer approach for pruning dominated candidates efficiently.

### SpheresOfInfluence

Builds a minimum influencer coverage set over a one-dimensional projection of a two-dimensional influence model. The solution is a greedy interval-cover style algorithm that returns the lexicographically sorted IDs of the minimal covering influencers.

### ThereAndBackAgain

Constructs a weighted graph and finds a longest valid round-trip style outcome defined by the assignment. The implementation relies on graph shortest-path machinery and path reconstruction to identify the goal vertex and the two qualifying longest paths.

### WaterPressure

Determines the minimum water level needed so that all pump stations become reachable from one or two input pumps under edge blockage constraints. The solution uses graph connectivity and minimum spanning tree style reasoning to minimize the maximum required blockage threshold.

## Tech Stack

- Java 17
- Maven
- JUnit

## Build And Test

Each assignment can be built independently. Example:

```bash
cd BeatThePricingSchemes
mvn test
```

Repeat the same pattern for the other algorithm modules.

## Author

Jacob Neuer
