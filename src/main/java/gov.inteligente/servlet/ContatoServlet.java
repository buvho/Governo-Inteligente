package gov.inteligente.servlet;

import gov.inteligente.dao.ContactDAO;
import gov.inteligente.model.ContactMessage;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDateTime;

@WebServlet("/contato")
public class ContatoServlet extends HttpServlet {
    private final ContactDAO dao = new ContactDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            String nome = req.getParameter("nome");
            String email = req.getParameter("email");
            String assunto = req.getParameter("assunto");
            String mensagem = req.getParameter("mensagem");

            ContactMessage m = new ContactMessage();
            m.setName(nome);
            m.setEmail(email);
            m.setSubject(assunto);
            m.setMessage(mensagem);
            m.setCreatedAt(LocalDateTime.now());

            dao.save(m);

            // redireciona para página de obrigado
            resp.sendRedirect(req.getContextPath() + "/contato-obrigado.html");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erro ao enviar mensagem");
        }
    }
}
