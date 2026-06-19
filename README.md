# Scala Service

A minimal http4s (Cats Effect) HTTP service used to exercise the shared composite GitHub Action in this organization.

## Endpoints

| Method | Path      | Response                 |
|--------|-----------|---------------------------|
| GET    | `/`       | `Hello, World!`          |
| GET    | `/health` | `{ "status": "ok" }`    |

## Project structure

```
hello_world_scala/
├── src/
│   ├── main/scala/helloworld/
│   │   ├── Routes.scala    # HttpRoutes[IO] — no server start
│   │   └── Main.scala      # IOApp.Simple — binds Ember server
│   └── test/scala/helloworld/
│       └── RoutesSpec.scala
├── project/
│   └── build.properties    # sbt version pin
├── build.sbt
├── .scalafmt.conf
└── .github/workflows/
    └── ci.yml              # Calls your shared composite action
```

`Routes.scala` defines `HttpRoutes[IO]`, http4s's route-set type, with no server or port attached.
`Main.scala` is the only place that builds a real `EmberServerBuilder`, binds a port, and converts
the routes into a full `HttpApp` via `.orNotFound` (which is what produces real 404 responses).

Tests in `RoutesSpec.scala` call `Routes.app` directly and run the resulting `IO` synchronously —
similar in spirit to Express+Supertest or FastAPI+TestClient, no real socket required. One quirk:
since `HttpRoutes[IO]` returns `OptionT`, an unmatched route resolves to `None` rather than a 404
status — the actual 404 response only appears once `.orNotFound` is applied in `Main`.

## Running locally

```bash
sbt run                     # serves on :8080 by default
PORT=3000 sbt run           # custom port
```

## Tests & linting

```bash
sbt test                    # 3 tests
sbt scalafmtCheckAll        # format check
sbt scalafmtAll             # auto-format
```
