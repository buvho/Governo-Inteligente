package gov.inteligente.servlet;

import com.google.gson.*;
import gov.inteligente.dao.ExpenseDAO;
import gov.inteligente.model.Expense;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet("/transparencia")
public class TransparenciaServlet extends HttpServlet {
    private final ExpenseDAO dao = new ExpenseDAO();

    // TypeAdapter para LocalDate
    private static class LocalDateAdapter implements JsonSerializer<LocalDate>, JsonDeserializer<LocalDate> {
        private final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;

        @Override
        public JsonElement serialize(LocalDate src, Type typeOfSrc, JsonSerializationContext context) {
            return new JsonPrimitive(src.format(formatter));
        }

        @Override
        public LocalDate deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            return LocalDate.parse(json.getAsString(), formatter);
        }
    }

    private final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
            .create();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            int limit = 10;
            String l = req.getParameter("limit");
            if (l != null) {
                try { limit = Integer.parseInt(l); } catch (Exception ignored) {}
            }

            List<Expense> list = dao.findRecent(limit);

            resp.setContentType("application/json; charset=UTF-8");
            resp.getWriter().write(gson.toJson(list));
        } catch (Exception e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("{\"error\":\"Erro no servidor\"}");
            e.printStackTrace();
        }
    }
}
