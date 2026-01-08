#!/bin/bash

echo "Stopping Mobile Parallel Execution Demo..."

# Kill processes if PID files exist
if [ -f "hub.pid" ]; then
    kill $(cat hub.pid) 2>/dev/null
    rm hub.pid
fi

if [ -f "appium1.pid" ]; then
    kill $(cat appium1.pid) 2>/dev/null
    rm appium1.pid
fi

if [ -f "appium2.pid" ]; then
    kill $(cat appium2.pid) 2>/dev/null
    rm appium2.pid
fi

if [ -f "node1.pid" ]; then
    kill $(cat node1.pid) 2>/dev/null
    rm node1.pid
fi

if [ -f "node2.pid" ]; then
    kill $(cat node2.pid) 2>/dev/null
    rm node2.pid
fi

# Fallback - kill by port
pkill -f "selenium-server"
pkill -f "appium"

echo "All processes stopped."