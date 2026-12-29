package controller;

import java.io.IOException;
import java.util.List;

import dao.FileDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.FileInfo;

@WebServlet("/FileListServlet")
public class FileListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        FileDAO dao = new FileDAO();
        List<FileInfo> files = dao.getAllFiles();

        StringBuilder json = new StringBuilder("[");
        boolean first = true;

        for (FileInfo file : files) {

            if (!first) {
                json.append(",");
            }

            json.append("{");
            json.append("\"id\":").append(file.getId()).append(",");
            json.append("\"fileName\":\"").append(file.getFileName()).append("\",");
            json.append("\"fileType\":\"File\",");
            json.append("\"fileSize\":0");
            json.append("}");

            first = false;
        }

        json.append("]");

        response.getWriter().print(json.toString());
    }
}