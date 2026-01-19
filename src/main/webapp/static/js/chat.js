let currentConversationId = null;
(function loadConversation() {
	fetch('/chat/conversationId')
		.then(res => res.json())
		.then(conversation => {
			conversation.forEach(con => {
				const select = document.getElementById('conversationSelect');
				const option = document.createElement('option');
				option.value = con.id;
				option.text = 'Conversation ' + con.id;
				select.appendChild(option);
			})
		});
})()

function startConversation() {
    fetch('/chat/start', { method: 'POST' })
        .then(res => res.text())
        .then(id => {
            currentConversationId = id;
            addConversation(id);
            clearChat();
        });
}

function addConversation(id) {
    const select = document.getElementById('conversationSelect');
    const option = document.createElement('option');
    option.value = id;
    option.text = 'Conversation ' + id;
    option.selected = true;
    select.appendChild(option);
}

function switchConversation() {
    const select = document.getElementById('conversationSelect');
    currentConversationId = select.value;
    clearChat();

    if (!currentConversationId) return;

    fetch('/chat/history/' + currentConversationId)
        .then(res => res.json())
        .then(messages => {
            messages.forEach(msg => addMessage(msg.role, msg.content));
        });
}

function sendMessage() {
    if (!currentConversationId) {
        alert("Please start a conversation first");
        return;
    }

    const input = document.getElementById('userInput');
    const text = input.value.trim();
    if (!text) return;

    addMessage('user', text);
    input.value = '';

    fetch('/chat/' + currentConversationId, {
        method: 'POST',
        headers: { 'Content-Type': 'text/plain' },
        body: text
    })
    .then(res => res.text())
    .then(reply => {
        addMessage('assistant', reply);
    });
}

function addMessage(role, text) {
    const chatWindow = document.getElementById('chatWindow');
    const div = document.createElement('div');
    div.className = 'message ' + role;
    div.innerText = text;
    chatWindow.appendChild(div);
    chatWindow.scrollTop = chatWindow.scrollHeight;
}

function clearChat() {
    document.getElementById('chatWindow').innerHTML = '';
}

function uploadFile() {
    const fileInput = document.getElementById('fileInput');
    if (!fileInput.files.length) return;

    const formData = new FormData();
    formData.append('file', fileInput.files[0]);

    fetch('/knowledge/upload', {
        method: 'POST',
        body: formData
    })
    .then(() => alert('Upload successful'));
}
