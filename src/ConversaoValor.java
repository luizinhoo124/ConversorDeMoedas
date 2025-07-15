import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class ConversaoValor {
    HttpClient client = HttpClient.newHttpClient();
    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("http://foo.com/"))
            .build();
    HttpResponse<String> response;

    Gson gson = new Gson();
    JsonElement resultadoElement;
    JsonObject resultadoObjeto;
    String resultadoConversao;
    String valorConversao;

    public String realizaConversao(String moedaOriginal, String moedaConversao, double valor) {
        String endereco = "https://v6.exchangerate-api.com/v6/b33ecca57930996a7ab0b6f3/pair/" + moedaOriginal + "/" + moedaConversao + "/" + valor;
        try {

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endereco))
                    .build();

            response = client.send(request, HttpResponse.BodyHandlers.ofString());
            resultadoElement = JsonParser.parseString(response.body());
            resultadoObjeto = resultadoElement.getAsJsonObject();

            if (resultadoObjeto.isJsonObject()) {
                resultadoObjeto = resultadoElement.getAsJsonObject();
                valorConversao = resultadoObjeto.get("conversion_result").getAsString();
                resultadoConversao = "Valor " + valor + "[" + moedaOriginal + "] corresponde ao valor final de =>> " + valorConversao + " [" + moedaConversao + "]";
            } else {
                System.out.println("Erro ao criar o objeto");
            }
            return resultadoConversao;
        } catch (Exception e) {
            System.out.println("Houve erro no acesso a API");
            System.out.println(e.toString());
            return "Erro ao converter!";
        }
    }
}
