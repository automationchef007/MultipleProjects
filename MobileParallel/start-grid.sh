#!/bin/bash

echo "Starting Mobile Parallel Execution Demo..."

# Download Selenium Grid 4 if not exists
if [ ! -f "selenium-server-4.38.0.jar" ]; then
    echo "Downloading Selenium Grid 4..."
    curl -L -O https://github.com/SeleniumHQ/selenium/releases/download/selenium-4.38.0/selenium-server-4.38.0.jar
fi

# Start Selenium Grid Hub
echo "Starting Selenium Grid Hub on port 4444..."
java -jar selenium-server-4.38.0.jar hub --port 4444 &
HUB_PID=$!

sleep 5

# Start Appium servers
echo "Starting Appium server 1 on port 4723..."
appium --port 4723 &
APPIUM1_PID=$!

echo "Starting Appium server 2 on port 4725..."
appium --port 4725 &
APPIUM2_PID=$!

sleep 5

# Register nodes with Grid
echo "Registering Node 1..."
java -jar selenium-server-4.38.0.jar node \
    --detect-drivers false \
    --port 5555 \
    --config /Users/achourasia/Downloads/MultipleProjects/MobileParallel/grid-config/node1.json \
    --hub http://localhost:4444 &
NODE1_PID=$!
echo "Node 1 PID: $NODE1_PID"

echo "Registering Node 2..."
java -jar selenium-server-4.38.0.jar node \
    --detect-drivers false \
    --port 5556 \
    --config /Users/achourasia/Downloads/MultipleProjects/MobileParallel/grid-config/node2.json \
    --hub http://localhost:4444 &
NODE2_PID=$!
echo "Node 2 PID: $NODE2_PID"


sleep 10

echo "Grid setup complete!"
echo "Hub: http://localhost:4444"
echo "Node 1: Appium on port 4723"
echo "Node 2: Appium on port 4725"
echo ""
echo "To run tests: mvn test"
echo "To stop: ./stop-grid.sh"

# Save PIDs for cleanup
echo $HUB_PID > hub.pid
echo $APPIUM1_PID > appium1.pid
echo $APPIUM2_PID > appium2.pid
echo $NODE1_PID > node1.pid
echo $NODE2_PID > node2.pid