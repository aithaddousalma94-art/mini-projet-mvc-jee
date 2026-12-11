package ma.estore.gestionstock.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface Commande {
    void executer(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException;
}
