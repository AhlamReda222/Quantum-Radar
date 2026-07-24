# QuRadar

A simple, extensible traffic radar violation & fines system built in Java.

## What it does

`QuRadar` receives structured readings (`Observation`) from a physical
radar unit — plate number, date, car type, speed, and seatbelt status —
and checks each reading against a configurable set of business rules
(e.g. speed limits, seatbelt requirement). Any broken rule produces a
`Violation`; if an observation has one or more violations, a `Fine` is
issued for that car.

**Assumption about the physical radar:** the physical unit itself is
assumed to already use a camera + AI/computer-vision model (ANPR —
Automatic Number Plate Recognition / OCR) to read the plate number,
plus a separate speed sensor, and hands QuRadar the finished, structured
data. QuRadar does **not** run any AI/ML model itself — all of its
decision-making is plain, deterministic, rule-based logic.

## Design

The core design pattern used is the **Strategy Pattern**:

- `Rule` is an interface with one job: given an `Observation`, decide
  whether it's violated and return an `Optional<Violation>`.
- Concrete rules (`SpeedLimitRule`, `SeatbeltRule`) each implement `Rule`
  independently.
- `QuRadar` holds a `List<Rule>` that is **injected from outside**
  (via its constructor). It never hardcodes any rule or any rule's
  logic internally.

This means **adding a new rule never requires changing `QuRadar`**:
you just write a new class that implements `Rule`, and pass an instance
of it into the list given to `QuRadar`'s constructor. This satisfies the
Open/Closed Principle (open for extension, closed for modification).

### Class overview

| Class | Responsibility |
|---|---|
| `CarType` | Enum: `PRIVATE`, `TRUCK`, `BUS` |
| `SeatbeltStatus` | Enum: `FASTENED`, `NOT_FASTENED` |
| `Observation` | Holds one radar reading (plate, date, car type, speed, seatbelt status) |
| `Violation` | Holds a broken rule's description and its fee |
| `Rule` | Strategy interface: `getName()`, `check(Observation)` |
| `SpeedLimitRule` | Rule implementation: checks a max speed for a given `CarType` |
| `SeatbeltRule` | Rule implementation: checks the seatbelt is fastened |
| `Fine` | Holds all violations found for one car + computes/prints the total |
| `QuRadar` | Runs observations through the configured rules, tracks fines and violation counts |
| `Main` | Wires everything together and demonstrates the system |

## Rules currently configured (in `Main`)

- Truck speed must not exceed 60
- Private car speed must not exceed 80
- Seatbelt must be fastened (applies to every car type)

Each rule carries its own fee, set when it's constructed:
- Speeding: 300 EGP
- Seatbelt not fastened: 100 EGP

## Public API (on `QuRadar`)

- `Optional<Fine> processObservation(Observation observation)`
  Checks the observation against every rule; if any violation is found,
  builds and stores a `Fine` and returns it.

- `Map<String, Double> getAllPossibleFines()`
  Returns every plate number that has been fined, mapped to its total
  fine amount so far.

- `Map<String, Integer> getViolationCounts()`
  Returns how many times each rule (by name) has been violated across
  all processed observations.

## Example output

For an observation `("ABC1234", PRIVATE, speed=94, seatbelt=NOT_FASTENED)`:

```
Traffic for car ABC1234
Total amount: 400 EGP
Violations:
- Seatbelt not fastned : 100 EGP
- speed of 94 exceeded max allowed 80 : 300 EGP
```

## How to run

```bash
javac quradar/*.java -d out
java -cp out quradar.Main
```

## Extending the system

To add a new rule (e.g. a rule for buses, or a documents-expiry rule):

1. Create a new class implementing `Rule`.
2. Implement `getName()` and `check(Observation)`.
3. Add an instance of it to the `rules` list passed into `new QuRadar(rules)`.

No existing class needs to be modified.
