package $package$.service

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers
import org.scalamock.scalatest.MockFactory

// Example service trait for demonstration
trait GreetingService:
    def greet(name: String): String

class DefaultGreetingService extends GreetingService:
    override def greet(name: String): String = s"Hello, \$name!"

// Example class that uses the service
class GreetingController(greetingService: GreetingService):
    def welcomeUser(name: String): String =
        greetingService.greet(name)

// Test demonstrating mocking
class GreetingControllerSpec extends AnyFlatSpec with Matchers with MockFactory:

    "GreetingController" should "use the greeting service" in {
        val mockService = mock[GreetingService]
        
        // Setup expectation
        (mockService.greet _).expects("Alice").returning("Hi, Alice!")
        
        val controller = GreetingController(mockService)
        val result = controller.welcomeUser("Alice")
        
        result shouldBe "Hi, Alice!"
    }

    "DefaultGreetingService" should "format greeting correctly" in {
        val service = DefaultGreetingService()
        service.greet("Bob") shouldBe "Hello, Bob!"
    }
