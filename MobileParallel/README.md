# Mobile App Parallel Execution Demo

This demo showcases parallel mobile app testing using:
- Selenium Grid 4
- Appium 3
- Java 11
- TestNG

## Prerequisites

1. Java 11 installed
2. Maven installed
3. Appium installed globally: `npm install -g appium@next`
4. Android SDK and emulators set up
5. Two Android emulators running:
   - emulator-5554
   - emulator-5556

## Setup

1. Start Android emulators:
```bash
emulator -avd <emulator1_name> -port 5554
emulator -avd <emulator2_name> -port 5556
```

2. Start the Grid and Appium servers:
```bash
./start-grid.sh
```

3. Run the parallel tests:
```bash
mvn test
```

4. Stop the Grid:
```bash
./stop-grid.sh
```

## Architecture

- **Selenium Grid Hub**: Runs on port 4444
- **Appium Server 1**: Port 4723 (for emulator-5554)
- **Appium Server 2**: Port 4725 (for emulator-5556)
- **Grid Nodes**: Register Appium servers with the hub

## Test Execution

Tests run in parallel across two devices using ThreadLocal drivers. Each test method executes on both devices simultaneously.

## Monitoring

- Grid Console: http://localhost:4444
- View active sessions and node status