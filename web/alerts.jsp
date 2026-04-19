<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Case" %>
<!DOCTYPE html>
<html>
<head>
    <title>Public Safety Alerts</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f4; }
        h2 { color: #d9534f; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; background: white; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #333; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
    </style>
</head>
<body>

    <h2>Public Safety Alerts - Active Cases in your Area</h2>
    <p>Please stay vigilant and report any suspicious activity.</p>

    <table>
        <tr>
            <th>Alert ID</th>
            <th>Crime Type</th>
            <th>Location</th>
            <th>Date Reported</th>
            <th>Status</th>
            <th>Description</th>
        </tr>
        <% 
            List<Case> caseList = (List<Case>) request.getAttribute("caseList");
            if (caseList != null && !caseList.isEmpty()) {
                for(Case c : caseList) {
        %>
        <tr>
            <td><%= c.getId() %></td>
            <td><strong><%= c.getCrimeType() %></strong></td>
            <td><%= c.getLocation() %></td>
            <td><%= c.getDateReported() %></td>
            <td><%= c.getStatus() %></td>
            <td><%= c.getDescription() %></td>
        </tr>
        <% 
                }
            } else { 
        %>
        <tr>
            <td colspan="6" style="text-align: center;">No active alerts at this time.</td>
        </tr>
        <% } %>
    </table>

</body>
</html>
