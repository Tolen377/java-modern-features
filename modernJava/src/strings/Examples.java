package strings;

public class Examples {
    public static void main(String[] args) {

        String jsonStrOld = "{\"menú\": {\n" +
                "  \"id\": \"archivo\",\n" +
                "  \"valor\": \"Archivo\",\n" +
                "  \"ventana emergente\": {\n" +
                "    \"elemento del menú\": [\n" +
                "      {\"valor\": \"Nuevo\", \"onclick\": \"CreateNewDoc()\"},\n" +
                "      {\"valor\": \"Abrir\", \"onclick\": \"OpenDoc()\"},\n" +
                "      {\"value\": \"Cerrar\", \"onclick\": \"CloseDoc()\"}\n" +
                "    ]\n" +
                "  }\n" +
                "}}";

        String jsonStrNew = """
                {"menú": {
                  "id": "archivo",
                  "valor": "Archivo",
                  "ventana emergente": {
                    "elemento del menú": [
                      {"valor": "Nuevo", "onclick": "CreateNewDoc()"},
                      {"valor": "Abrir", "onclick": "OpenDoc()"},
                      {"value": "Cerrar", "onclick": "CloseDoc()"}
                    ]
                  }
                }}
                """;

        System.out.println(jsonStrOld);
        System.out.println("------------------>");
        System.out.println(jsonStrNew);
    }
}
