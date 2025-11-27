package co.com.screenplay.gorest.api.tasks;

import co.com.screenplay.gorest.api.models.UserRequest;
import co.com.screenplay.gorest.api.utils.Constants; // Importar Constantes
import net.datafaker.Faker;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.thucydides.model.util.EnvironmentVariables;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CreateUser implements Task {

    private EnvironmentVariables environmentVariables;

    public static CreateUser withRandomData() {
        return instrumented(CreateUser.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String token = EnvironmentSpecificConfiguration.from(environmentVariables)
                .getProperty(Constants.TOKEN_KEY); // Usamos constante

        Faker faker = new Faker();
        String name = faker.name().fullName();
        String email = faker.internet().emailAddress();

        UserRequest userRequest = UserRequest.builder()
                .name(name)
                .email(email)
                .gender("male")
                .status("active")
                .build();

        // Usamos la constante aquí también
        actor.remember(Constants.REMEMBER_EMAIL_KEY, email);

        actor.attemptsTo(
                Post.to("/users")
                        .with(request -> request
                                .header("Authorization", token)
                                .header("Content-Type", "application/json")
                                .body(userRequest)
                        )
        );
    }
}
