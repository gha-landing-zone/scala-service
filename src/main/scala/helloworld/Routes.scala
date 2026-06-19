package helloworld

import cats.effect.IO
import io.circe.generic.auto._
import org.http4s.HttpRoutes
import org.http4s.circe.CirceEntityCodec._
import org.http4s.dsl.io._

final case class HealthResponse(status: String)

/** Builds the application's routes. Kept separate from `Main` so tests
  * (and the shared composite action) can exercise it directly without
  * depending on a bound port or process lifecycle.
  */
object Routes {

  val app: HttpRoutes[IO] = HttpRoutes.of[IO] {
    case GET -> Root =>
      Ok("Hello, World!")

    case GET -> Root / "health" =>
      Ok(HealthResponse(status = "ok"))
  }
}
