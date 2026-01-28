# Clarity SDK Performance Issue Reproduction

Demonstrates UI jank during scroll/overscroll in Jetpack Compose when Microsoft Clarity
SDK is enabled.

## Issue

Severe frame drops occur when:
1. Scrolling rapidly through `LazyColumn`
2. Triggering overscroll stretch effect at list edges

## Steps to Reproduce

1. Replace `YOUR_PROJECT_ID` in `MainActivity.kt` with valid Clarity project ID
2. Build and run on physical device
3. Scroll the list rapidly
4. Fling to top/bottom edge to trigger stretch overscroll
5. Observe jank/stuttering

## Environment

- Clarity SDK: 3.8.1
- Compose BOM: 2026.01.00
- Min SDK: 28
- Target SDK: 36
- Devices: Pixel 10 (Android OS: 16), Samsung A55 (Android OS: 15), Xiaomi MI 11 Lite (Android OS: 14)

## Comparison

To verify the issue is Clarity-related:
1. Comment out `initClarity()` call
2. Rebuild and test - scrolling should be smooth
