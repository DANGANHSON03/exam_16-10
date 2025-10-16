<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<%@ page import="com.example.javaexam.entity.Player" %>
<%@ page import="com.example.javaexam.entity.Indexer" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Player Evaluation Management</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px;
        }

        .container {
            max-width: 1200px;
            margin: 0 auto;
            background: white;
            border-radius: 15px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            overflow: hidden;
        }

        .header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 30px;
            text-align: center;
        }

        .header h1 {
            font-size: 2.5em;
            margin-bottom: 10px;
        }

        .content {
            padding: 30px;
        }

        .form-section {
            background: #f8f9fa;
            padding: 25px;
            border-radius: 10px;
            margin-bottom: 30px;
            border: 2px solid #e9ecef;
        }

        .form-section h2 {
            color: #667eea;
            margin-bottom: 20px;
            font-size: 1.5em;
        }

        .form-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
            gap: 15px;
            margin-bottom: 20px;
        }

        .form-group {
            display: flex;
            flex-direction: column;
        }

        .form-group label {
            font-weight: 600;
            margin-bottom: 5px;
            color: #495057;
        }

        .form-group input,
        .form-group select {
            padding: 12px;
            border: 2px solid #dee2e6;
            border-radius: 8px;
            font-size: 14px;
            transition: all 0.3s;
        }

        .form-group input:focus,
        .form-group select:focus {
            outline: none;
            border-color: #667eea;
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
        }

        .button-group {
            display: flex;
            gap: 10px;
            flex-wrap: wrap;
        }

        button {
            padding: 12px 30px;
            border: none;
            border-radius: 8px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.3s;
        }

        .btn-primary {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }

        .btn-primary:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
        }

        .btn-secondary {
            background: #6c757d;
            color: white;
        }

        .btn-secondary:hover {
            background: #5a6268;
            transform: translateY(-2px);
        }

        .table-section {
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            border-radius: 10px;
            overflow: hidden;
            box-shadow: 0 0 20px rgba(0,0,0,0.1);
        }

        thead {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }

        th, td {
            padding: 15px;
            text-align: left;
        }

        th {
            font-weight: 600;
            text-transform: uppercase;
            font-size: 12px;
            letter-spacing: 1px;
        }

        tbody tr {
            border-bottom: 1px solid #e9ecef;
            transition: all 0.3s;
        }

        tbody tr:hover {
            background: #f8f9fa;
            transform: scale(1.01);
        }

        .btn-edit {
            background: #28a745;
            color: white;
            padding: 8px 15px;
            border-radius: 5px;
            text-decoration: none;
            font-size: 12px;
            transition: all 0.3s;
        }

        .btn-edit:hover {
            background: #218838;
            transform: translateY(-2px);
        }

        .btn-delete {
            background: #dc3545;
            color: white;
            padding: 8px 15px;
            border-radius: 5px;
            border: none;
            cursor: pointer;
            font-size: 12px;
            transition: all 0.3s;
        }

        .btn-delete:hover {
            background: #c82333;
            transform: translateY(-2px);
        }

        .message {
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 20px;
            font-weight: 500;
        }

        .message.success {
            background: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }

        .message.error {
            background: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }

        .no-data {
            text-align: center;
            padding: 40px;
            color: #6c757d;
            font-style: italic;
        }
    </style>
</head>
<body>

<div class="container">
    <div class="header">
        <h1>⚽ Player Evaluation Management</h1>
        <p>Manage and evaluate player performance</p>
    </div>

    <div class="content">
        <%-- Hiển thị thông báo --%>
        <%
            String error = (String) request.getAttribute("error");
            String message = request.getParameter("message");
            if (error != null) {
        %>
        <div class="message error"><%= error %></div>
        <% } else if (message != null) { %>
        <div class="message success">
            <% if ("added".equals(message)) { %>✅ Player added successfully!<% } %>
            <% if ("updated".equals(message)) { %>✅ Player updated successfully!<% } %>
        </div>
        <% } %>

        <%-- Lấy dữ liệu từ Servlet --%>
        <%
            List<Player> players = (List<Player>) request.getAttribute("players");
            List<Indexer> indexers = (List<Indexer>) request.getAttribute("indexers");
            Player editPlayer = (Player) request.getAttribute("player");
        %>

        <!-- Form Section -->
        <div class="form-section">
            <h2><%= editPlayer != null ? "✏️ Edit Player" : "➕ Add New Player" %></h2>
            <form method="post" action="players">
                <input type="hidden" name="action" value="<%= editPlayer != null ? "update" : "insert" %>">

                <% if (editPlayer != null) { %>
                <input type="hidden" name="player_id" value="<%= editPlayer.getPlayerId() %>">
                <% } %>

                <div class="form-grid">
                    <div class="form-group">
                        <label for="name">Name *</label>
                        <input type="text" id="name" name="name"
                               value="<%= editPlayer != null ? editPlayer.getName() : "" %>"
                               required>
                    </div>

                    <div class="form-group">
                        <label for="full_name">Full Name *</label>
                        <input type="text" id="full_name" name="full_name"
                               value="<%= editPlayer != null ? editPlayer.getFullName() : "" %>"
                               required>
                    </div>

                    <div class="form-group">
                        <label for="age">Age *</label>
                        <input type="number" id="age" name="age"
                               value="<%= editPlayer != null ? editPlayer.getAge() : "" %>"
                               min="0" max="100" required>
                    </div>

                    <div class="form-group">
                        <label for="index_id">Index *</label>
                        <select id="index_id" name="index_id" required>
                            <option value="">Select index</option>
                            <%
                                if (indexers != null) {
                                    for (Indexer i : indexers) {
                                        String selected = (editPlayer != null && i.getIndexId() == editPlayer.getIndexId())
                                                ? "selected" : "";
                            %>
                            <option value="<%= i.getIndexId() %>" <%= selected %>>
                                <%= i.getName() %> (<%= i.getValueMin() %> - <%= i.getValueMax() %>)
                            </option>
                            <% }} %>
                        </select>
                    </div>
                </div>

                <div class="button-group">
                    <button type="submit" class="btn-primary">
                        <%= editPlayer != null ? "💾 Update Player" : "➕ Add Player" %>
                    </button>
                    <% if (editPlayer != null) { %>
                    <a href="players" style="text-decoration: none;">
                        <button type="button" class="btn-secondary">❌ Cancel</button>
                    </a>
                    <% } %>
                </div>
            </form>
        </div>

        <!-- Table Section -->
        <div class="table-section">
            <h2 style="color: #667eea; margin-bottom: 20px;">📋 Player List</h2>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Full Name</th>
                    <th>Age</th>
                    <th>Index</th>
                    <th>Actions</th>
                </tr>
                </thead>
                <tbody>
                <%
                    if (players != null && !players.isEmpty()) {
                        for (Player p : players) {
                %>
                <tr>
                    <td><%= p.getPlayerId() %></td>
                    <td><%= p.getName() %></td>
                    <td><%= p.getFullName() %></td>
                    <td><%= p.getAge() %></td>
                    <td><%= p.getIndexName() %></td>
                    <td>
                        <a href="players?action=edit&id=<%= p.getPlayerId() %>" class="btn-edit">✏️ Edit</a>
                        <a href="players?action=delete&id=<%= p.getPlayerId() %>"
                           class="btn-delete"
                           onclick="return confirm('Are you sure you want to delete this player?');">
                            🗑️ Delete
                        </a>
                    </td>
                </tr>
                <% }} else { %>
                <tr><td colspan="6" class="no-data">No players found 👆</td></tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>

</body>
</html>
