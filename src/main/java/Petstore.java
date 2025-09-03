import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import org.testng.annotations.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Petstore {

    private static final String BASE_URL = "https://petstore.swagger.io/v2";
    private static final String PET_ENDPOINT = "/pet";
    private Long petId;

    @Test(priority = 1)
    public void petCreate() {
        RestAssured.baseURI = BASE_URL;
        String petJson = CreatePet.PET_JSON_CREATE;
        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(petJson)
                .post(PET_ENDPOINT);
        petId = response.jsonPath().getLong("id");
        System.out.println("Создан питомец с ID: " + petId);
    }

    @Test(priority = 2)
    public void getPetId() {
        Response response = RestAssured.given()
                .get(PET_ENDPOINT + '/' + petId);
        assertEquals(200, response.getStatusCode(), "Не удалось получить питомца по ID, код ответа не 200");
        assertEquals("Bobik", response.jsonPath().getString("name"), "Имя питомца не соответствует");
        assertEquals("available", response.jsonPath().getString("status"), "Статус питомца не 'available'");
        System.out.println("Имя питомца " + response.jsonPath().getString("name") + " ID питомца " + petId);
    }

    @Test(priority = 3)
    public void petUpdate() {
        String updatedPetJson = UpdatePet.PET_JSON_UPDATE;
        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(updatedPetJson)
                .put(PET_ENDPOINT);
        assertEquals(200, response.getStatusCode(), "Не удалось обновить питомца, код ответа не 200");
        assertEquals("Jacky", response.jsonPath().getString("name"), "Обновленное имя питомца не совпадает");
        assertEquals("sold", response.jsonPath().getString("status"), "Обновленный статус питомца не совпадает");
    }

    @Test(priority = 4)
    public void petDelete() {
        Response response = RestAssured.given()
                .delete(PET_ENDPOINT + "/" + petId);
        assertEquals(200, response.getStatusCode(), "Не удалось удалить питомца, код ответа не 200");
        System.out.println("Удален питомец с ID: " + petId);
    }

}
