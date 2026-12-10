package web.util;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import configuration.ConfigXML;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/images/*")
public class ImageServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

  @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String requested = request.getPathInfo();
        // Solo caracteres normales: impide pedir archivos de otras carpetas
        if (requested == null || !requested.matches("/[A-Za-z0-9-]+\\.(jpg|jpeg|png)")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        Path image = Paths.get(ConfigXML.getInstance().getImagesPath(), requested.substring(1));
        if (!Files.exists(image)) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        response.setContentType(getServletContext().getMimeType(image.getFileName().toString()));
        response.setContentLengthLong(Files.size(image));
        Files.copy(image, response.getOutputStream());
    }
    
}
