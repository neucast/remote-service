package com.tplinkdns.neumannfamily;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

@WebServlet(name = "HelloServlet", urlPatterns = {"/say-hello/*"})
public class HelloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Extract name from path info: /say-hello/{name}
        String pathInfo = req.getPathInfo();
        String name = (pathInfo != null && pathInfo.length() > 1) ? pathInfo.substring(1) : "world";

        // Basic JSON escaping for quotes and backslashes
        String safeName = name
                .replace("\\", "\\\\")
                .replace("\"", "\\\"");

        String json = "{\"message\":\"Hello " + safeName + "!\"}";

        resp.setCharacterEncoding(StandardCharsets.UTF_8.name());
        resp.setContentType("application/json");
        resp.setStatus(HttpServletResponse.SC_OK);

        try (PrintWriter out = resp.getWriter()) {
            out.write(json);
        }
    }
}
