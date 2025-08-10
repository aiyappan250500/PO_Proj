package com.example;

import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class UploadServlet extends HttpServlet {
    private static final String DESTINATION_PATH = "C:/Users/aiyap/Desktop/server";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!ServletFileUpload.isMultipartContent(request)) {
            response.getWriter().println("Error: Form must has enctype=multipart/form-data.");
            return;
        }
        DiskFileItemFactory factory = new DiskFileItemFactory();
        ServletFileUpload upload = new ServletFileUpload(factory);
        try {
            List<FileItem> formItems = upload.parseRequest(request);
            for (FileItem item : formItems) {
                if (!item.isFormField()) {
                    String fileName = new File(item.getName()).getName();
                    String[] parts = fileName.split("-");
                    if (parts.length < 2) continue;
                    String year = parts[0].replaceAll(".*(\\d{4})$", "$1");
                    String vendor = parts[1].split("\\.")[0];
                    File yearDir = new File(DESTINATION_PATH, year);
                    File vendorDir = new File(yearDir, vendor);
                    vendorDir.mkdirs();
                    File storeFile = new File(vendorDir, fileName);
                    item.write(storeFile);
                }
            }
            response.getWriter().println("Upload has been done successfully!");
        } catch (Exception ex) {
            response.getWriter().println("There was an error: " + ex.getMessage());
        }
    }
}
