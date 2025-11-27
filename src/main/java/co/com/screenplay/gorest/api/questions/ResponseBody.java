package co.com.screenplay.gorest.api.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class ResponseBody implements Question<String> {

    public static Question<String> value(String field) {
        return actor -> SerenityRest.lastResponse().path(field).toString();
    }

    @Override
    public String answeredBy(Actor actor) {
        return SerenityRest.lastResponse().body().asString();
    }
}
