# worklog

A tiny command-line time tracker.

## Build

    ./gradlew build

## Usage

    worklog start "writing report" --tags work,urgent
    worklog tag review
    worklog stop
    worklog report
    worklog report --tag work
    worklog export --format csv --out sessions.csv

Sessions are stored in `~/.worklog/sessions.json` by default. Set
`WORKLOG_HOME` to use a different directory.

## Changelog

- 0.2.0 - tags, CSV/JSON export
- 0.1.0 - start/stop/report
