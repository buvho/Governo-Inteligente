package gov.inteligente.servlet;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.InputStreamReader;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

@WebServlet("/cotacao-euro")
public class CotacaoEuroServlet extends HttpServlet {

    private static final String API_URL = "https://economia.awesomeapi.com.br/json/last/EUR-BRL";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        double cotacao = buscarCotacao();
        response.setContentType("text/plain");
        response.getWriter().write(String.format("%.2f", cotacao));
    }

    private double buscarCotacao() throws IOException {
        URL url = new URL(API_URL);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.setConnectTimeout(5000);
        con.setReadTimeout(5000);

        try (InputStreamReader reader = new InputStreamReader(con.getInputStream())) {
            JsonObject jsonObject = JsonParser.parseReader(reader).getAsJsonObject();
            String bid = jsonObject.getAsJsonObject("EURBRL").get("bid").getAsString();
            return Double.parseDouble(bid);
        }
    }
}

