# Compilation, CI, and Testing

## Java build pipeline
javac turns source into class files; packaging tools collect classes and resources into a JAR. A manifest can identify an entry point. Generated output should normally be rebuilt rather than versioned.

## Automated checks
Continuous integration runs repeatable build and test steps after changes. Unit tests focus on a small component; integration tests check multiple parts working together.

## Text encoding
UTF-8 encodes characters using one or more bytes. Decode data using the encoding specified by its source instead of assuming one byte per character.
