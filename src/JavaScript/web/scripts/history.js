let ws = null;

const log = document.getElementById("log");
const urlInput = document.getElementById("url");

let messages = [];

function add(line){
    messages.push(line);
    log.textContent += line + "\n";
    log.scrollTop = log.scrollHeight;
}

/* connexion */

document.getElementById("connect").onclick = () => {

    if(ws && ws.readyState === WebSocket.OPEN){
        add("[already connected]");
        return;
    }

    ws = new WebSocket(urlInput.value);

    ws.onopen = () => add("[connected]");
    ws.onclose = () => add("[disconnected]");
    ws.onerror = () => add("[error]");

    ws.onmessage = (e) => {
        add(e.data);
    };
};

/* deconnexion */

document.getElementById("disconnect").onclick = () => {
    if(ws){
        ws.close();
    }
};

/* clear log */

document.getElementById("clear").onclick = () => {
    messages = [];
    log.textContent = "";
};

/* download log */

document.getElementById("download").onclick = () => {

    const content = messages.join("\n");

    const blob = new Blob([content], {type:"text/plain"});

    const a = document.createElement("a");
    a.href = URL.createObjectURL(blob);
    a.download = "carcassonne-log.txt";

    a.click();
};