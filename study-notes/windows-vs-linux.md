# Windows vs Linux

Windows and Linux can both support Java development, Git, and graphical applications. The main differences a developer notices are command-line conventions, file paths, package management, and permissions.

- Windows often uses drive letters and backslashes in paths; Linux uses a single-root path tree with forward slashes.
- Linux tools are usually installed through a distribution package manager; Windows applications are often installed with an installer or a package manager such as winget.
- File permissions are central to Linux. Executable scripts may need an explicit executable bit.

Projects should avoid platform-specific assumptions where possible. Build tools and relative paths make the same project easier to run on either system.
