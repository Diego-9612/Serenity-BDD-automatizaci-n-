package co.com.screenplay.gorest.api.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"co.com.screenplay.gorest.api.stepdefinitions", "co.com.screenplay.gorest.api.hook"},
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        plugin = "pretty",
        tags = ""
)
public class UserRunner {
}
