<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Case" %>
<%@ page import="dao.CaseDAO" %>
<%@ page import="algorithms.Sorting" %>
<%
    CaseDAO dao = new CaseDAO();

    // Handling form submission (Button Action functionality!)
    String action = request.getParameter("action");
    if("add".equals(action)) {
        String type = request.getParameter("type");
        String location = request.getParameter("location");
        int priority = Integer.parseInt(request.getParameter("priority"));
        Case newCase = new Case(0, type, location, new java.sql.Date(System.currentTimeMillis()), "OPEN", priority, 0, "Added via Web UI");
        dao.addCase(newCase);
        response.sendRedirect("index.jsp"); // refresh page
        return;
    }

    List<Case> cases = dao.getAllCases();
    String sortStatus = request.getParameter("sort");
    if ("priority".equals(sortStatus) && cases != null && !cases.isEmpty()) {
        Sorting.quickSortCasesByPriority(cases, 0, cases.size() - 1);
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Crime Management Dashboard</title>
    <link rel="stylesheet" href="css/styles.css">
    <style>
        .modal { display: none; position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(0,0,0,0.5); z-index: 1000; align-items: center; justify-content: center; }
        .modal.active { display: flex; }
        .modal-content { background: #1e1b4b; padding: 30px; border-radius: 12px; width: 400px; border: 1px solid var(--glass-border); }
    </style>
</head>
<body>
    <div class="bg-orb orb-1"></div>
    <div class="bg-orb orb-2"></div>

    <header>
        <h1>CMS Nexus</h1>
        <div>
            <span style="margin-right: 15px; color: var(--text-muted); font-size: 0.9rem;">System Active</span>
            <a href="alerts" class="btn btn-outline" style="text-decoration:none;">Public Report Servlet</a>
        </div>
    </header>

    <main class="dashboard-grid">
        <aside class="sidebar glass-panel">
            <h3 style="margin-bottom: 20px; color: var(--text-muted);">COMMAND CENTER</h3>
            <button class="btn" style="text-align: left;" onclick="location.href='index.jsp'">📋 Dashboard Overview</button>
            <button class="btn btn-outline" style="text-align: left; border: none; color: var(--text-main);" onclick="location.href='assign.jsp'">➕ Assign Case Queue</button>
            <button class="btn btn-outline" style="text-align: left; border: none; color: var(--text-main);" onclick="location.href='network.jsp'">🕸️ Criminal Network</button>
        </aside>

        <section class="main-content glass-panel">
            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
                <h2>Active Case Feed</h2>
                <div>
                    <a href="index.jsp?sort=priority" class="btn" style="padding: 8px 16px; font-size: 0.9rem; text-decoration:none;">Sort by Priority (QuickSort)</a>
                    <button class="btn btn-danger" style="padding: 8px 16px; font-size: 0.9rem;" onclick="document.getElementById('addModal').classList.add('active')">+ New Incident</button>
                </div>
            </div>

            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>Case ID</th>
                            <th>Priority</th>
                            <th>Crime Type</th>
                            <th>Location</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% 
                            if(cases != null && !cases.isEmpty()) {
                                for(Case c : cases) {
                                    String statusClass = c.getStatus().equalsIgnoreCase("OPEN") ? "open" : (c.getStatus().equalsIgnoreCase("CLOSED") ? "closed" : "pending");
                        %>
                        <tr>
                            <td style="color: var(--text-muted);">#<%= c.getId() %></td>
                            <td>
                                <% if(c.getPriority() >= 8) { %>
                                    <span style="color: var(--danger);">🔥 <%= c.getPriority() %>/10</span>
                                <% } else { %>
                                    <%= c.getPriority() %>/10
                                <% } %>
                            </td>
                            <td style="font-weight: 600;"><%= c.getCrimeType() %></td>
                            <td><%= c.getLocation() %></td>
                            <td><span class="status <%= statusClass %>"><%= c.getStatus() %></span></td>
                            <td>
                                <button class="btn-outline" style="padding: 4px 10px; font-size: 0.8rem;" onclick="alert('Investigation process initiated for Case #<%= c.getId() %>')">Investigate</button>
                            </td>
                        </tr>
                        <% 
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="6" style="text-align: center; color: var(--text-muted); padding: 30px;">No active cases found.</td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </section>
    </main>

    <!-- Modal Form for Adding Cases -->
    <div class="modal" id="addModal">
        <div class="modal-content">
            <h2 style="margin-bottom:20px;">Report New Incident</h2>
            <form action="index.jsp" method="POST">
                <input type="hidden" name="action" value="add">
                <div class="form-group">
                    <label>Crime Type</label>
                    <input type="text" name="type" required placeholder="e.g. Vandalism">
                </div>
                <div class="form-group">
                    <label>Location</label>
                    <input type="text" name="location" required placeholder="e.g. Central Park">
                </div>
                <div class="form-group">
                    <label>Priority (1-10)</label>
                    <input type="number" name="priority" min="1" max="10" value="5" required>
                </div>
                <div style="display:flex; justify-content:flex-end; gap:10px;">
                    <button type="button" class="btn btn-outline" onclick="document.getElementById('addModal').classList.remove('active')">Cancel</button>
                    <button type="submit" class="btn btn-danger">Submit Incident</button>
                </div>
            </form>
        </div>
    </div>
</body>
</html>
