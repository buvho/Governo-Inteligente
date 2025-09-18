package gov.inteligente.servlet;

import com.google.gson.Gson;
import gov.inteligente.dao.ServiceDAO;
import gov.inteligente.model.Service;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/consulta")
public class ConsultaServlet extends HttpServlet {
    private final ServiceDAO dao = new ServiceDAO();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String q = req.getParameter("q"); // recebe a pesquisa
        try {
            List<Service> result;
            if (q == null || q.isBlank()) {
                result = dao.findAll();
            } else {
                result = dao.search(q);
            }

            resp.setContentType("application/json; charset=UTF-8");
            resp.getWriter().write(gson.toJson(result));
        } catch (Exception e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("{\"error\":\"Erro no servidor\"}");
            e.printStackTrace();
        }
    }
}