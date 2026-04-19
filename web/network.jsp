<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Criminal" %>
<%@ page import="service.CriminalService" %>
<%
    CriminalService service = new CriminalService();
    List<Criminal> criminals = service.getAllCriminals();
    
    String action = request.getParameter("action");
    boolean hasConnection = false;
    boolean checked = false;
    
    if("check".equals(action)) {
        int aId = Integer.parseInt(request.getParameter("idA"));
        int bId = Integer.parseInt(request.getParameter("idB"));
        // Utilizes BFS internally
        hasConnection = service.areCriminalsConnected(aId, bId);
        checked = true;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Criminal Network Graph Visualization</title>
    <link rel="stylesheet" href="css/styles.css">
    <style>
        .graph-ui { background:rgba(0,0,0,0.3); padding:30px; border-radius:12px; text-align:center; }
        .node-check { display:flex; justify-content:center; gap:30px; align-items:flex-end; margin-bottom:20px; }
        .node-circle { width:80px; height:80px; background:rgba(139,92,246,0.3); border:2px solid var(--primary); border-radius:50%; display:flex; align-items:center; justify-content:center; font-weight:bold;}
    </style>
</head>
<body>
    <div class="bg-orb orb-1"></div>
    <div class="bg-orb orb-2"></div>

    <header>
        <h1>CMS Nexus <span style="font-size:0.5em; color:#10b981;">GRAPH ALGORITHMS</span></h1>
        <div><a href="alerts" class="btn btn-outline" style="text-decoration:none;">Public Report System</a></div>
    </header>

    <main class="dashboard-grid">
        <aside class="sidebar glass-panel">
            <h3 style="margin-bottom: 20px; color: var(--text-muted);">COMMAND CENTER</h3>
            <button class="btn btn-outline" style="text-align: left; border: none; color: var(--text-main);" onclick="location.href='index.jsp'">📋 Dashboard Overview</button>
            <button class="btn btn-outline" style="text-align: left; border: none; color: var(--text-main);" onclick="location.href='assign.jsp'">➕ Assign Case Queue</button>
            <button class="btn" style="text-align: left;" onclick="location.href='network.jsp'">🕸️ Criminal Network</button>
        </aside>

        <section class="main-content glass-panel">
            <h2>Criminal Association Graph (BFS Algorithm)</h2>
            <p style="color:var(--text-muted); margin-bottom: 20px;">Utilizes Breadth-First-Search internally to test if a degree of separation exists.</p>
            
            <div class="graph-ui">
                <form action="network.jsp" method="POST" class="node-check">
                    <input type="hidden" name="action" value="check">
                    <div class="form-group" style="margin:0;text-align:left;">
                        <label>Criminal Node A</label>
                        <select name="idA" required>
                            <% for(Criminal c : criminals) { %>
                                <option value="<%= c.getId() %>"><%= c.getName() %> (ID: <%= c.getId() %>)</option>
                            <% } %>
                        </select>
                    </div>
                    <span style="font-size:2rem; font-weight:100; margin-bottom:8px;">↔</span>
                    <div class="form-group" style="margin:0;text-align:left;">
                        <label>Criminal Node B</label>
                        <select name="idB" required>
                            <% for(Criminal c : criminals) { %>
                                <option value="<%= c.getId() %>"><%= c.getName() %> (ID: <%= c.getId() %>)</option>
                            <% } %>
                        </select>
                    </div>
                    <button type="submit" class="btn btn-danger" style="margin-bottom:4px;">Run BFS Filter</button>
                </form>

                <% if (checked) { %>
                    <div style="padding: 20px; border-radius: 8px; background: <%= hasConnection ? "rgba(16,185,129,0.2)" : "rgba(239,68,68,0.2)" %>;">
                        <% if (hasConnection) { %>
                            <h3 style="color:#6ee7b7;">✅ TRUE MATCH: Connection Path Found!</h3>
                            <p style="color:var(--text-muted);">The individuals run in the same network subgraph.</p>
                        <% } else { %>
                            <h3 style="color:#fca5a5;">❌ FALSE: No Network Link Detected.</h3>
                            <p style="color:var(--text-muted);">These nodes are separated by infinite degrees.</p>
                        <% } %>
                    </div>
                <% } %>
            </div>

            <h3 style="margin-top:30px; margin-bottom:15px; color:var(--text-muted);">Entity Roster</h3>
            <div class="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>Node ID</th>
                            <th>Alias</th>
                            <th>Crime History Profile</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for(Criminal c : criminals) { %>
                        <tr>
                            <td style="color: var(--text-muted);">NODE-<%= c.getId() %></td>
                            <td style="font-weight: 600;"><%= c.getName() %></td>
                            <td><%= c.getCrimeHistory() %></td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </section>
    </main>
</body>
</html>
