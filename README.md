# CSE482 Lab Project — Cucumber BDD (Task 1)

## Setup
- Java 17+
- Maven 3.9+
- Dependencies managed in `pom.xml` (`cucumber-java`, `cucumber-junit-platform-engine`, `junit-platform-suite`, `junit-jupiter`)

## Run Commands
- Reload Maven dependencies and run tests:
  ```bash
  mvn clean test

## Commands for Executing Tests
mvn.cmd test — Runs the suite using the default cucumber.filter.tags rule configured in junit-platform.properties.

mvn.cmd --% test -Dcucumber.filter.tags="@smoke" — Runs only scenarios tagged @smoke, using --% so PowerShell passes the dotted property and @ tag to Maven untouched.

mvn.cmd --% test -Dcucumber.filter.tags="@regression" — Runs only scenarios tagged @regression for a single invocation, bypassing PowerShell argument parsing with --%.

cmd /c "mvn.cmd test ""-Dcucumber.filter.tags=not @negative""" — Runs all scenarios except those tagged @negative, wrapping the command in cmd /c so spaces inside the tag expression are preserved.