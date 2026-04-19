<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Officer" %>
<%@ page import="service.OfficerService" %>
<%@ page import="service.CaseService" %>
<%@ page import="model.Case" %>
<%
    OfficerService officerService = new OfficerService();
    CaseService caseService = new CaseService();
    
    // Simulate assigning via form POST
    String action = request.getParameter("action");
    if("assign".equals(action)) {
        int caseId = Integer.parseInt(request.getParameter("caseId"));
        int offId = Integer.parseInt(request.getParameter("officerId"));
        caseService.assignCase(caseId, offId); // In mock flow, returns true
        response.sendRedirect("assign.jsp?success=true");
        return;
    }

    List<Officer> officers = officerService.getAllOfficers();
    List<Case> cases = caseService.getAllCases();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Case Assignment Queue</title>
    <link rel="stylesheet" href="css/styles.css">
    <script>
        window.onload = function() {
            const urlParams = new URLSearchParams(window.location.search);
            if(urlParams.get('success') === 'true') {
                alert("Case successfully assigned to Officer's Queue!");
            }
        };
    </script>
</head>
<body>
    <div class="bg-orb orb-1"></div>
    <div class="bg-orb orb-2"></div>

    <header>
        <h1>CMS Nexus <span style="font-size:0.5em; color:var(--accent);">ASSIGNMENT QUEUE</span></h1>
        <div><a href="alerts" class="btn btn-outline" style="text-decoration:none;">Public Report System</a></div>
    </header>

    <main class="dashboard-grid">
        <aside class="sidebar glass-panel">
            <h3 style="margin-bottom: 20px; color: var(--text-muted);">COMMAND CENTER</h3>
            <button class="btn btn-outline" style="text-align: left; border: none; color: var(--text-main);" onclick="location.href='index.jsp'">📋 Dashboard Overview</button>
            <button class="btn" style="text-align: left;" onclick="location.href='assign.jsp'">➕ Assign Case Queue</button>
            <button class="btn btn-outline" style="text-align: left; border: none; color: var(--text-main);" onclick="location.href='network.jsp'">🕸️ Criminal Network</button>
        </aside>

        <section class="main-content glass-panel">
            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
                <h2>Active Police Roster & Queue</h2>
            </div>
            
            <form action="assign.jsp" method="POST" style="margin-bottom: 30px; background:rgba(0,0,0,0.2); padding: 20px; border-radius:12px;">
                <input type="hidden" name="action" value="assign">
                <div style="display:flex; gap:20px; align-items:flex-end;">
                    <div class="form-group" style="margin:0; flex:1;">
                        <label>Select Case</label>
                        <select name="caseId" required>
                            <% for(Case c : cases) { %>
                                <option value="<%= c.getId() %>">#<%= c.getId() %> - <%= c.getCrimeType() %> (Pri: <%= c.getPriority() %>)</option>
                            <% } %>
                        </select>
                    </div>
                    <div class="form-group" style="margin:0; flex:1;">
                        <label>Select Officer</label>
                        <select name="officerId" required>
                            <% for(Officer o : officers) { %>
                                <option value="<%= o.getId() %>"><%= o.getRankTitle() %> <%= o.getName() %></option>
                            <% } %>
                        </select>
                    </div>
                    <button type="submit" class="btn btn-danger">Execute Assignment</button>
                </div>
            </form>

            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>Officer ID</th>
                            <th>Name / Rank</th>
                            <th>Active Queue Size</th>
                            <th>Solved Record</th>
                            <th>Performance</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for(Officer o : officers) { %>
                        <tr>
                            <td style="color: var(--text-muted);">OFF-<%= o.getId() %></td>
                            <td style="font-weight: 600;"><%= o.getRankTitle() %> <%= o.getName() %></td>
                            <td><span style="color:var(--accent); font-weight:bold;"><%= o.getAssignedCases() %> Cases</span></td>
                            <td><%= o.getSolvedCases() %> Solved</td>
                            <td>⭐️ <%= o.getPerformanceScore() %>/10</td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </section>
    </main>
</body>
</html>
