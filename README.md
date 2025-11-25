# Campus360

## Introduction

Campus 360 is an Android specific app, built for people attending campus, either be it as a student or a lecturer. The apps main focus is to give user's the ability to navigate campus easier. 

TODO: Add one or more screenshots of the app, when you finalized the UI.

## Architecture Overview
<img width="669" height="551" alt="Skärmbild 2025-11-25 114753" src="https://github.com/user-attachments/assets/6a79a72e-3717-4188-b25d-89abdc5bd9af" />

## User Stories

| **#** | **As a <type of user>** | **I want/need to <perform a task>**                                | **so that <achieve some goal>**                               | **Acceptance Criteria**                                                                                                                                                                                                                    |
|-------|-------------------------|--------------------------------------------------------------------|---------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| US1   | As a user,              | I want to search for a lecture room by name or number,             | so that I can arrive on time without confusion.               | 1. I am on the search screen<br>2. I press the search field<br>3. I search for room J1630<br>4. Visual navigation to room J1630 initiates                                                                                                  |
| US2   | As a user,              | I want to filter locations based on their type,                    | so that I have an overview of all meeting rooms.              | 1. I go to the map overview screen<br>2. I see a map over BTH<br>3. I press the J house<br>4. I see a list of all rooms/points of interests in the J house                                                                                 |
| US3   | As a user,              | I want visual navigation instructions for a location,              | so that I know in which direction I have to go.               | 1. I have searched for room J1630<br>2. I see an image of the first entrance/staircase to go to based on my current location<br>3. I swipe to the next image when I get there<br>4. I can repeat this process until I reach my destination |
| US4   | As a user,              | I want to explore points of interest like the library or cafeteria | so that I can experience campus life.                         | 1. I have selected the J house in the map overview screen<br>2. Apart from seeing rooms in the J house, I see the cafeteria (main POI in the J house)                                                                                      |
| US5   | As a user,              | I want to be able to scan the room QR code,                        | so that I know where on campus I am.                          | 1. I have searched for a room I want to go to<br>2. The app asks me for my current location<br>3. I either scan the QR code of the closest room or enter its room number<br>4. The app continues to visual navigation instructions         |
| US6   | As a user,              | I want to see the schedule for a given room,                       | so that I can know if it’s booked or not.                     | 1. I scan the QR code of a room<br>2. The app launches the web browser, with TimeEdit and the selected room showing                                                                                                                        |
| US7   | As a user,              | I want to see a history section of previously visited rooms,       | so that it would be easier to get there a second time.        | 1. I navigate to the history screen<br>2. I see a list of rooms I have previously visited<br>3. I press on a room<br>4. Visual navigation initiates                                                                                        |
| US8   | As a user,              | when I search for a room, I want to get a time estimate            | so that I can see how long it would take for me to get there. | 1. I search for room J1630<br>2. I enter my current room number, C244<br>3. The app gives a time estimation for walking to J1630 from C244, e.g. 7 minutes                                                                                 | 

### Development Status

Track the development status of the app.

Use
[ ] for not implemented
[x] for implemented.

[ ] US1

[ ] US2

[ ] US3

[ ] US4

[ ] US5

[ ] US6

[ ] US7

[ ] US8

## How to Use

### Build

TODO: Explain how the whole app can be build as an APK.

### Test

```sh
./gradlew test --rerun-tasks
```

### Run

TODO: Explain how to run the app on device or emulator.

## License

TODO: Add license and copyright notice. If you are not sure which license you should chose, have a look at [Choose a License](https://choosealicense.com).
