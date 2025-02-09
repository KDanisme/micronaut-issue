# Micronaut Issue example repo

## Recreation
run `./gradlew :run` and watch how the resulting stacktrace does not inclue the source in this project and does not point to Application.kt.

this happens only for ReadTimeouts, with ResponseExceptions a stack trace is visible, you can try it out by removing the read-timeout config in the `application.properties` file.
