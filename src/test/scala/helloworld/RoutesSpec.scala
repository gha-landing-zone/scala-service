package helloworld

import cats.effect.unsafe.implicits.global
import org.http4s.{Method, Request, Status, Uri}
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class RoutesSpec extends AnyFlatSpec with Matchers {

  private def get(path: String) =
    Routes.app
      .run(Request[cats.effect.IO](Method.GET, Uri.unsafeFromString(path)))
      .value
      .unsafeRunSync()

  "GET /" should "return 200 with Hello, World!" in {
    val response = get("/").getOrElse(fail("no response"))
    response.status shouldBe Status.Ok
    response.as[String].unsafeRunSync() shouldBe "Hello, World!"
  }

  "GET /health" should "return 200 with status ok" in {
    val response = get("/health").getOrElse(fail("no response"))
    response.status shouldBe Status.Ok
    response.as[String].unsafeRunSync() should include("\"status\":\"ok\"")
  }

  "unknown routes" should "return 404 (no route matched)" in {
    val response = get("/unknown")
    response shouldBe None
  }
}
