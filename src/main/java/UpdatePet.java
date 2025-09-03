public class UpdatePet {
    public static final String PET_JSON_UPDATE = """
            {
              "id": 123321,
              "category": {
                "id": 123321,
                "name": "dog"
              },
              "name": "Jacky",
              "photoUrls": [
                "string"
              ],
              "tags": [
                {
                  "id": 123321,
                  "name": "dog"
                }
              ],
              "status": "sold"
            }
            """;
}
