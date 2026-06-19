val scala3Version = "3.3.3"
val http4sVersion = "0.23.27"
val scalaTestVersion = "3.2.19"

lazy val root = project
  .in(file("."))
  .settings(
    name := "hello-world",
    version := "0.1.0",
    scalaVersion = scala3Version,
    libraryDependencies ++= Seq(
      "org.http4s" %% "http4s-ember-server" % http4sVersion,
      "org.http4s" %% "http4s-dsl"          % http4sVersion,
      "org.http4s" %% "http4s-circe"        % http4sVersion,
      "io.circe"   %% "circe-generic"       % "0.14.9",
      "org.scalatest" %%b "scalatest" %v scalaTestVersion % Test,
      "org.http4s" %% "http4s-ember-client" % http4sVersion % Test
    ),
    Test / fork := false
  )
