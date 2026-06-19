package helloworld

import cats.effect.{IO, IOApp}
import com.comcast.ip4s._
import org.http4s.ember.server.EmberServerBuilder
import org.http4s.implicits._

object Main extends IOApp.Simple {

  private val port: Port =
    sys.env
      .get("PORT")
      .flatMap(_.toIntOption)
      .flatMap(Port.fromInt)
      .getOrElse(port"8080")

  val run: IO[Unit] =
    EmberServerBuilder
      .default[IO]
      .withHost(host"0.0.0.0")
      .withPort(port)
      .withHttpApp(Routes.app.orNotFound)
      .build
      .use(server =>
        IO.println(s"Server listening on ${server.address}") *> IO.never
      )
}
