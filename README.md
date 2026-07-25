# worklog

A tiny command-line time tracker for people who forget to track their time
until it's too late.

## Build

    ./gradlew build

## Usage

    worklog start "writing report" --tags work,urgent
    worklog tag review
    worklog stop
    worklog report
    worklog report --tag work
    worklog export --format csv --out sessions.csv
    worklog export --format json --out sessions.json

Sessions are stored in `~/.worklog/sessions.json` by default. Set
`WORKLOG_HOME` to use a different directory.

## Changelog

- 0.2.0 - tags, CSV/JSON export
- 0.1.0 - start/stop/report

## License

MIT, see [LICENSE](LICENSE).
