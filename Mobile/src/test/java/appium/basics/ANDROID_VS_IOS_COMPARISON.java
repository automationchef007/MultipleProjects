/**
 * ANDROID vs iOS APPIUM METHODS COMPARISON
 * 
 * ============================================
 * COMMON METHODS (Work on both platforms)
 * ============================================
 * 
 * APP MANAGEMENT:
 * - installApp()                    ✓ Android  ✓ iOS
 * - isAppInstalled()                ✓ Android  ✓ iOS
 * - removeApp()                     ✓ Android  ✓ iOS
 * - activateApp()                   ✓ Android  ✓ iOS
 * - terminateApp()                  ✓ Android  ✓ iOS
 * - queryAppState()                 ✓ Android  ✓ iOS
 * - runAppInBackground()            ✓ Android  ✓ iOS
 * - resetApp()                      ✓ Android  ✓ iOS
 * - closeApp()                      ✓ Android  ✓ iOS
 * - launchApp()                     ✓ Android  ✓ iOS
 * 
 * ELEMENT INTERACTIONS:
 * - click()                         ✓ Android  ✓ iOS
 * - sendKeys()                      ✓ Android  ✓ iOS
 * - clear()                         ✓ Android  ✓ iOS
 * - getText()                       ✓ Android  ✓ iOS
 * - getAttribute()                  ✓ Android  ✓ iOS
 * - isDisplayed()                   ✓ Android  ✓ iOS
 * - isEnabled()                     ✓ Android  ✓ iOS
 * - isSelected()                    ✓ Android  ✓ iOS
 * - getLocation()                   ✓ Android  ✓ iOS
 * - getSize()                       ✓ Android  ✓ iOS
 * 
 * TOUCH GESTURES (W3C Actions):
 * - Tap                             ✓ Android  ✓ iOS
 * - Double Tap                      ✓ Android  ✓ iOS
 * - Long Press                      ✓ Android  ✓ iOS
 * - Swipe (up/down/left/right)      ✓ Android  ✓ iOS
 * - Drag and Drop                   ✓ Android  ✓ iOS
 * - Zoom In/Out                     ✓ Android  ✓ iOS
 * 
 * DEVICE INFO:
 * - getScreenSize()                 ✓ Android  ✓ iOS
 * - getSessionId()                  ✓ Android  ✓ iOS
 * - getContext()                    ✓ Android  ✓ iOS
 * - getDeviceTime()                 ✓ Android  ✓ iOS
 * - getSettings()                   ✓ Android  ✓ iOS
 * - getOrientation()                ✓ Android  ✓ iOS
 * - rotate()                        ✓ Android  ✓ iOS
 * 
 * SCREENSHOTS:
 * - getScreenshotAs()               ✓ Android  ✓ iOS
 * - element.getScreenshotAs()       ✓ Android  ✓ iOS
 * 
 * WAITS:
 * - implicitlyWait()                ✓ Android  ✓ iOS
 * - WebDriverWait                   ✓ Android  ✓ iOS
 * - ExpectedConditions              ✓ Android  ✓ iOS
 * 
 * CONTEXT SWITCHING:
 * - getContextHandles()             ✓ Android  ✓ iOS
 * - getContext()                    ✓ Android  ✓ iOS
 * - context()                       ✓ Android  ✓ iOS
 * 
 * CLIPBOARD:
 * - setClipboardText()              ✓ Android  ✓ iOS
 * - getClipboardText()              ✓ Android  ✓ iOS
 * - setClipboard()                  ✓ Android  ✓ iOS
 * 
 * FILE OPERATIONS:
 * - pushFile()                      ✓ Android  ✓ iOS
 * - pullFile()                      ✓ Android  ✓ iOS
 * - pullFolder()                    ✓ Android  ✓ iOS
 * 
 * ============================================
 * ANDROID-ONLY METHODS
 * ============================================
 * 
 * APP MANAGEMENT:
 * - getCurrentPackage()             ✓ Android  ✗ iOS
 * - currentActivity()               ✓ Android  ✗ iOS
 * 
 * DEVICE INTERACTIONS:
 * - hideKeyboard()                  ✓ Android  ✓ iOS (different implementation)
 * - isKeyboardShown()               ✓ Android  ✗ iOS
 * - pressKey()                      ✓ Android  ✗ iOS (use sendKeys for iOS)
 * - openNotifications()             ✓ Android  ✗ iOS
 * - toggleWifi()                    ✓ Android  ✗ iOS
 * - toggleAirplaneMode()            ✓ Android  ✗ iOS
 * - toggleLocationServices()        ✓ Android  ✗ iOS
 * - getBatteryInfo()                ✓ Android  ✗ iOS
 * 
 * NETWORK:
 * - setConnection()                 ✓ Android  ✗ iOS
 * - getConnection()                 ✓ Android  ✗ iOS
 * 
 * LOCATORS:
 * - androidUIAutomator()            ✓ Android  ✗ iOS
 * - androidDataMatcher()            ✓ Android  ✗ iOS
 * - androidViewTag()                ✓ Android  ✗ iOS
 * 
 * ============================================
 * iOS-ONLY METHODS
 * ============================================
 * 
 * DEVICE INTERACTIONS:
 * - shake()                         ✗ Android  ✓ iOS
 * - performTouchID()                ✗ Android  ✓ iOS
 * - performFaceID()                 ✗ Android  ✓ iOS
 * - setBiometricEnrollment()        ✗ Android  ✓ iOS
 * 
 * LOCATORS:
 * - iOSClassChain()                 ✗ Android  ✓ iOS
 * - iOSNsPredicateString()          ✗ Android  ✓ iOS
 * 
 * ALERTS:
 * - setAutoAcceptAlerts()           ✗ Android  ✓ iOS (capability)
 * - setAutoDismissAlerts()          ✗ Android  ✓ iOS (capability)
 * 
 * SIRI:
 * - activateSiri()                  ✗ Android  ✓ iOS
 * 
 * ============================================
 * MOBILE COMMANDS (Execute Script)
 * ============================================
 * 
 * ANDROID:
 * - mobile: clickGesture            ✓ Android  ✗ iOS
 * - mobile: longClickGesture        ✓ Android  ✗ iOS
 * - mobile: doubleClickGesture      ✓ Android  ✗ iOS
 * - mobile: swipeGesture            ✓ Android  ✗ iOS
 * - mobile: scrollGesture           ✓ Android  ✗ iOS
 * - mobile: dragGesture             ✓ Android  ✗ iOS
 * - mobile: pinchCloseGesture       ✓ Android  ✗ iOS
 * - mobile: pinchOpenGesture        ✓ Android  ✗ iOS
 * - mobile: scroll                  ✓ Android  ✗ iOS
 * - mobile: shell                   ✓ Android  ✗ iOS
 * - mobile: startActivity           ✓ Android  ✗ iOS
 * - mobile: startScreenStreaming    ✓ Android  ✗ iOS
 * - mobile: stopScreenStreaming     ✓ Android  ✗ iOS
 * 
 * iOS:
 * - mobile: tap                     ✗ Android  ✓ iOS
 * - mobile: doubleTap               ✗ Android  ✓ iOS
 * - mobile: touchAndHold            ✗ Android  ✓ iOS
 * - mobile: twoFingerTap            ✗ Android  ✓ iOS
 * - mobile: swipe                   ✗ Android  ✓ iOS
 * - mobile: scroll                  ✗ Android  ✓ iOS
 * - mobile: pinch                   ✗ Android  ✓ iOS
 * - mobile: rotate                  ✗ Android  ✓ iOS
 * - mobile: dragFromToForDuration   ✗ Android  ✓ iOS
 * - mobile: selectPickerWheelValue  ✗ Android  ✓ iOS
 * - mobile: alert                   ✗ Android  ✓ iOS
 * - mobile: setPasteboard           ✗ Android  ✓ iOS
 * - mobile: getPasteboard           ✗ Android  ✓ iOS
 * - mobile: installApp              ✗ Android  ✓ iOS
 * - mobile: removeApp               ✗ Android  ✓ iOS
 * - mobile: launchApp               ✗ Android  ✓ iOS
 * - mobile: terminateApp            ✗ Android  ✓ iOS
 * - mobile: activateApp             ✗ Android  ✓ iOS
 * - mobile: queryAppState           ✗ Android  ✓ iOS
 * - mobile: pressButton             ✗ Android  ✓ iOS
 * - mobile: startPerfRecord         ✗ Android  ✓ iOS
 * - mobile: stopPerfRecord          ✗ Android  ✓ iOS
 * 
 * ============================================
 * RECOMMENDATION
 * ============================================
 * 
 * Use W3C Actions for gestures (works on both platforms)
 * Use common methods wherever possible
 * Create platform-specific classes for Android/iOS only features
 * Use conditional logic for cross-platform tests
 */
