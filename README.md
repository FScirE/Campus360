# Campus360

[![Android CI](https://github.com/bth-dipt-pa1469/h25-team17-campus360/actions/workflows/android.yml/badge.svg)](https://github.com/bth-dipt-pa1469/h25-team17-campus360/actions/workflows/android.yml)

## Introduction

Campus 360 is an Android specific app, built for people attending campus, either be it as a student or a lecturer. The apps main focus is to give user's the ability to navigate campus easier. 

<img width="300" style="display: inline-block" alt="Campus360 image 1" src="https://github.com/user-attachments/assets/8ab7b232-ec73-4aeb-91be-a8db47135af3" />
<img width="300" style="display: inline-block" alt="Campus360 image 2" src="https://github.com/user-attachments/assets/af1f1fd1-766b-495e-9b6b-ff4708988912" />
<img width="300" style="display: inline-block" alt="Campus360 image 3" src="https://github.com/user-attachments/assets/0964fa65-5575-420e-8ba5-985b6c5dea30" />
<img width="300" style="display: inline-block" alt="Campus360 image 4" src="https://github.com/user-attachments/assets/9b1b49f8-5dfe-462b-8f6b-d6a6dd3d03ee" />
<img width="300" style="display: inline-block" alt="Campus360 image 5" src="https://github.com/user-attachments/assets/e0d3af0b-7772-441b-b040-66cd5313a713" />

## Architecture Overview

<img width="600" height="600" alt="Context diagram" src="https://github.com/user-attachments/assets/7d6368f0-00e5-447e-9aed-45dfab34d8a8" />
<img width="1550" height="1050" alt="Architecture diagram" src="https://github.com/user-attachments/assets/5f9a639e-73a7-4704-afb5-1c7997344b21" />

## User Stories

| **#** | **As a <type of user>** | **I want/need to <perform a task>**                                | **so that <achieve some goal>**                               | **Acceptance Criteria**                                                                                                                                                                                                                                                                                                                                                                         |
|-------|-------------------------|--------------------------------------------------------------------|---------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| US1   | As a user,              | I want to search for a lecture room by name or number,             | so that I can arrive on time without confusion.               | 1. Users should be able to search for a room in a search bar<br>2. Users should get search suggestions while searching<br>3. When users search for a valid room, visual navigation to that room should initiate.<br>4. Users should not get any results if they search for a room which doesn’t exist.                                                                                          |
| US2   | As a user,              | I want to filter locations based on their type,                    | so that I have an overview of all meeting rooms.              | 1. There should be a specific screen called the map overview.<br>2. Users can see BTH from above with the most relevant houses marked out.<br>3. Users should be able to press on a house to see a list of all rooms associated with it.                                                                                                                                                        |
| US3   | As a user,              | I want visual navigation instructions for a location,              | so that I know in which direction I have to go.               | 1. After having searched for a valid room, users see an image of the closest point they must go to. After that, they can swipe to the right to get the next image. This process should be repeated until they reach the desired room.<br>2. If a user takes a wrong turn, they should be able to swipe backwards to rewind to the last image.                                                   |
| US4   | As a user,              | I want to explore points of interest like the library or cafeteria | so that I can experience campus life.                         | 1. When users have selected a house in the map overview, the app should also show points of interest (not only normal rooms) and highlight these with a different color or icon to make it clear to the user that those are points of interest.<br>2. Users should also be able to search for points of interest when they want visual navigation, the same way they can search for a room.<br> |
| US5   | As a user,              | I want to be able to scan the room QR code,                        | so that I know where on campus I am.                          | 1. When users have searched for a room they want to go to, the app determines where the user currently is by having the user enter the closest room number or scan the qr code outside the room.<br>2. When the user does this the app automatically fetches the room number.                                                                                                                   |
| US6   | As a user,              | I want to see the schedule for a given room,                       | so that I can know if it’s booked or not.                     | 1. (Edited, original: <i>Users should have the option to scan the qr code even if they haven’t searched for a room.</i>) Each room in any of the app's screens should have an extra button that a user can press. In that case, the app should automatically launch the web browser with the URL for timeedit and that room entered. That way, users can see the schedule for the room.         |
| US7   | As a user,              | I want to see a history section of previously visited rooms,       | so that it would be easier to get there a second time.        | 1. Beside the map overview screen and the search/navigation screen, users should have access to one additional screen called history.<br>2. This screen should provide users with a list of all rooms they have previously visited.                                                                                                                                                             |
| US8   | As a user,              | when I search for a room, I want to get a time estimate            | so that I can see how long it would take for me to get there. | 1. When users have searched for a room and determined their current location, the app should calculate how long it will take for the user to walk there, and display the result on the screen.                                                                                                                                                                                                  | 

### Development Status

Track the development status of the app.

Use
[ ] for not implemented
[x] for implemented.

[x] US1

[x] US2

[x] US3

[x] US4

[x] US5

[x] US6

[x] US7

[x] US8

## How to Use

The following terminal commands are tailored for the terminal in Android Studio, and should work in a Linux terminal as well. 
If you are on Windows, then simply skip the "`./`" before each command.

If any of these fail with error: "`ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH.`", 
then follow the instructions from this thread: https://stackoverflow.com/questions/64359564/error-java-home-is-not-set-and-no-java-command-could-be-found-in-your-flutter
(note: JDK 25 is not supported)

### Build

#### Build Debug APK:

```sh 
./gradlew assembleDebug
```
The APK file will be found in <b>./app/build/outputs/apk/debug</b>

### Run

#### Add Virtual Device:
1. Open Device Manager (3rd button on the right navbar)
2. Press the "Add a new device" button in Device Manager
3. Choose a device and follow the steps

#### Run App on Virtual Device:
1. Open Device Manager
2. Start your virtual device
3. Run app (Green play button on top bar)

### Test

```sh
./gradlew test --rerun-tasks
```

And with virtual device running:
```sh
./gradlew cAT --rerun-tasks
```

## License

This project is licensed under the MIT License. See the [LICENSE](./LICENSE) file for details.
