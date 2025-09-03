public class CreatePet {
    public static final String PET_JSON_CREATE = """
            {
              "id": 123321,
              "category": {
                "id": 123321,
                "name": "dog"
              },
              "name": "Bobik",
              "photoUrls": [
                "string"
              ],
              "tags": [
                {
                  "id": 123321,
                  "name": "dog"
                }
              ],
              "status": "available"
            }
            """;
}
