package web;

import dao.CaseDAO;
import model.Case;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet handling Public Safety Alerts.
 * Fetches recent cases and forwards them to a JSP page.
 * Demonstrates Servlets, JSP and JDBC integration as per syllabus requirement.
 */
@WebServlet("/alerts")
public class PublicAlertsServlet extends HttpServlet {
    
    private CaseDAO caseDAO;

    @Override
    public void init() throws ServletException {
        // Initialization in servlet
        caseDAO = new CaseDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Fetch all active cases to display as alerts
            List<Case> cases = caseDAO.getAllCases();
            request.setAttribute("caseList", cases);
            
            // Forward to JSP
            request.getRequestDispatcher("/alerts.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error retrieving alerts.");
        }
    }
}
