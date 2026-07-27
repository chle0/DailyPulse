# Walkthrough - SQLDelight Plugin Version Fix

The project was failing to sync because the SQLDelight plugin was incorrectly configured to use the Kotlin version (`2.4.10`) instead of its own version.

## Changes Made

### Configuration Updates

#### [MODIFY] [libs.versions.toml](file:///Users/macbook/KMP/DailyPulse/gradle/libs.versions.toml)

Updated the `sqlDelight` plugin definition to use the correct version reference.

```diff
 [plugins]
 ...
-sqlDelight = { id = "app.cash.sqldelight", version.ref = "kotlin" }
+sqlDelight = { id = "app.cash.sqldelight", version.ref = "sqlDelight" }
```

## Verification Results

### Automated Tests
- Executed `gradle_sync` which finished successfully.

> [!TIP]
> While version `2.0.0` is now correctly referenced and syncing, there is a newer stable version of SQLDelight (`2.3.2`) available if you wish to upgrade for better compatibility with newer Kotlin versions.
