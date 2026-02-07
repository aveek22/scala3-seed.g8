package $package$

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class MainApplicationSpec extends AnyFlatSpec with Matchers:

    "MainApplication" should "have a main method" in {
        // This is a simple test to demonstrate the test structure
        // In a real application, you would test the actual logic
        noException should be thrownBy MainApplication.main(Array.empty)
    }

    it should "print a greeting" in {
        // Example of capturing stdout
        val outCapture = new java.io.ByteArrayOutputStream
        Console.withOut(outCapture) {
            MainApplication.main(Array.empty)
        }
        val output = outCapture.toString.trim
        output shouldBe "Hello, World!"
    }
