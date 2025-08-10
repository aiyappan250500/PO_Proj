package com.example;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import com.fasterxml.jackson.databind.ObjectMapper;

public class TreeServlet extends HttpServlet {
    private static final String DEST = "C:/Users/aiyap/Desktop/server";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, Map<String, String[]>> tree = new LinkedHashMap<>();
        File root = new File(DEST);
        if (root.exists()) {
            for (File year : root.listFiles(File::isDirectory)) {
                Map<String, String[]> vendors = new LinkedHashMap<>();
                for (File vendor : year.listFiles(File::isDirectory)) {
                    vendors.put(vendor.getName(), vendor.list((d, name) -> !new File(d, name).isDirectory()));
                }
                tree.put(year.getName(), vendors);
            }
        }
        resp.setContentType("application/json");
        new ObjectMapper().writeValue(resp.getWriter(), tree);
    }
}
