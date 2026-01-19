<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>AI Chatbot (RAG)</title>
    <link rel="stylesheet" href="/static/css/chat.css">
</head>
<body>

<div class="container">

    <!-- LEFT PANEL -->
    <div class="sidebar">

        <h3>Conversations</h3>
        <select id="conversationSelect" onchange="switchConversation()">
            <option value="">-- New Conversation --</option>
        </select>

        <button onclick="startConversation()">+ New Chat</button>

        <hr>

        <h3>Knowledge Upload</h3>
        <input type="file" id="fileInput"/>
        <button onclick="uploadFile()">Upload</button>

    </div>

    <!-- RIGHT PANEL -->
    <div class="chat-panel">

        <div id="chatWindow"></div>

        <div class="input-panel">
            <textarea id="userInput" placeholder="Type your message..."></textarea>
            <button onclick="sendMessage()">Send</button>
        </div>

    </div>
</div>
<!-- Include Marked.js from a CDN -->
<script src="https://cdn.jsdelivr.net"></script>
<script src="/static/js/chat.js"></script>
</body>
</html>