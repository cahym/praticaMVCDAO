package br.ufscar.web.controller;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import br.ufscar.web.dto.EmpregadoDTO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import br.ufscar.web.service.EmpregadoService;

import java.io.IOException;
import java.util.Map;

@WebServlet("/api/empregados")
public class EmpregadoServlet extends HttpServlet {

    private final EmpregadoService service = new EmpregadoService();
    private final Gson gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json;charset=UTF-8");

        try {
            gson.toJson(service.listar(), resp.getWriter());
        } catch (RuntimeException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            gson.toJson(Map.of("erro", "Erro ao consultar empregados."),
                    resp.getWriter());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json;charset=UTF-8");

        try {
            // JSON -> DTO
            EmpregadoDTO entrada =
                    gson.fromJson(req.getReader(), EmpregadoDTO.class);

            // Controller delega o caso de uso ao Service
            service.cadastrar(entrada);

            // 201 - Created
            resp.setStatus(HttpServletResponse.SC_CREATED);
            gson.toJson(
                    Map.of("mensagem", "Empregado incluído."),
                    resp.getWriter()
            );

        } catch (IllegalArgumentException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            gson.toJson(Map.of("erro", e.getMessage()), resp.getWriter());

        } catch (JsonParseException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            gson.toJson(Map.of("erro", "JSON inválido."), resp.getWriter());

        } catch (RuntimeException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            gson.toJson(Map.of("erro", "Erro ao salvar empregado."),
                    resp.getWriter());
        }
    }
}
