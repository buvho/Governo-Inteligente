package gov.inteligente.servlet;

import gov.inteligente.dao.AgendamentoDAO;
import gov.inteligente.model.Agendamento;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

@WebServlet("/agendamento")
public class AgendamentoServlet extends HttpServlet {
    private final AgendamentoDAO dao = new AgendamentoDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            String nome = req.getParameter("nome");
            String email = req.getParameter("email");
            String servico = req.getParameter("servico");
            String data = req.getParameter("data");

            // novos campos via ViaCEP
            String cep = req.getParameter("cep");
            String endereco = req.getParameter("endereco");
            String cidade = req.getParameter("cidade");
            String uf = req.getParameter("uf");

            Agendamento a = new Agendamento();
            a.setNome(nome);
            a.setEmail(email);
            a.setServico(servico);
            a.setData(LocalDate.parse(data));
            a.setCep(cep);
            a.setEndereco(endereco);
            a.setCidade(cidade);
            a.setUf(uf);

            dao.save(a);

            resp.sendRedirect(req.getContextPath() + "/confirmacao.html?id=" + a.getId());
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erro ao agendar");
        }
    }
}

