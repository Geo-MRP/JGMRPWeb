<!--
Copyright (C) 2026 NickFury001
SPDX-License-Identifier: AGPL-3.0-or-later
-->
# Contributing

Thank you for considering contributing to the JGMRPWeb repository. Contributions are always welcome!

## Reporting Bugs and Feature Requests

If you find a bug or want to suggest a new feature, please [open an issue](https://github.com/Geo-MRP/JGMRPWeb/issues/new/choose).

Before opening a new issue:
- Search existing issues (open and closed) to avoid duplicates.
- Use the provided templates when available.
- Include a clear title, steps to reproduce (for bugs), expected vs actual behavior, and relevant environment details or logs. Remove credentials, tokens, and personal data from logs or screenshots.

Incomplete or duplicate issues may be closed.

> [!IMPORTANT]
> This project is licensed under the **GNU AGPL-3.0-or-later**. By submitting a Pull Request, you agree that your contributions will be distributed under this exact license.

## Setup for contribution

JGMRPWeb uses Maven to make setup straightforward. The project targets Java 27, so install a JDK 27 distribution and Maven before building.

1. Create an issue for the bug you want to fix or the feature that you want to add.
2. Create your own fork on GitHub, then clone your fork.
3. Review the project overview in the [README](README.md).
4. Write your code in your local copy. Create a new feature branch from `develop` for each issue you work on (e.g., `feat/account-page`). Do not commit directly to `master`, which is reserved for releases.
5. Format your code by running `mvn spotless:apply`. This applies the Eclipse formatter profile in `config/formatter.xml`.
6. Run the test suite and Checkstyle by running `mvn clean verify`. Spotless and Checkstyle run during Maven's `validate` phase; fix any reported violations before committing.
7. If the build succeeds, commit your changes to your branch and create a pull request targeting `develop`. Reference the issue in the pull request description when applicable (e.g., `Fixes #123`).

## About Pull Requests

Pull requests must be made to the `develop` branch. The `master` branch is reserved for releases, while `develop` is used for ongoing development.

Add JUnit Jupiter tests for new or changed behavior. Unit tests should not require a running web server, network service, or PostgreSQL instance unless the test is explicitly an integration test. If a database integration test is needed, use a non-production PostgreSQL database and never use production data for local testing.

## Regarding AI-Assisted Contributions

AI-assisted development is welcomed and may be used for research, reverse engineering, code generation, or documentation.

However, contributors are expected to fully understand every line of code they submit. By opening a Pull Request, you confirm that you are able to explain, modify, debug, and maintain the submitted code without relying on the AI that generated it.

When submitting an AI-assisted PR:
* Mention that the code is AI-generated in the pull request description.
* Clearly explain **what the change does, why it is needed**, and **what problem it solves**, using your own words.
* Describe **how you verified the change**, including the test cases used.
* Review generated logging for useful context and an appropriate level; avoid excessive or misleading log messages.
* Comments should document design decisions or implementation details in your own words. Avoid generic AI-generated comments that merely restate what the code already does.
* Be prepared to answer review questions about the implementation. "The AI generated it" is not considered a sufficient explanation.
* Large AI-generated changes without a clear understanding of the implementation are unlikely to be accepted.

If the implementation cannot be reasonably explained during code review, the pull request may be rejected regardless of whether it works.
The quality, correctness, maintainability, and long-term ownership of the submitted code remain the responsibility of the contributor.

## Logging Guidelines

JGMRPWeb is a Spring Boot web service. Use the application's SLF4J logger for production messages rather than writing directly to standard output or error.

### Core Principles

- **Never use** `System.out.println()`, `System.err.println()`, or `e.printStackTrace()` in production code. Use the configured logger so messages can be managed consistently by the application.
- **Use the appropriate log level** for every message:
  - `TRACE` – Extremely detailed debugging, typically disabled in production
  - `DEBUG` – Useful development information, enabled during local troubleshooting
  - `INFO` – Important lifecycle events and successful operations
  - `WARN` – Recoverable issues that do not stop the application
  - `ERROR` – Failures that need investigation or disrupt functionality
- **Include relevant context** when logging web requests, such as the endpoint or a request identifier. Do not log credentials, tokens, or unnecessary personal data.
- **Avoid excessive logging** in performance-critical code paths or tight loops. Log only what provides meaningful diagnostic value.

### Configuration

Use the logging behavior supplied by the application's Spring Boot configuration. Do not assume that file rotation, JSON output, or custom environment-variable log-level settings are available unless they are explicitly configured in the project.
