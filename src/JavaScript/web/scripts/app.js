import { parseMessage } from "./message.js";
import { Board } from "./board.js";

window.addEventListener("DOMContentLoaded", () => {
  const log = document.getElementById("log");
  const urlInput = document.getElementById("url");
  const connectBtn = document.getElementById("connect");
  const disconnectBtn = document.getElementById("disconnect");
  const msgInput = document.getElementById("msg");
  const sendBtn = document.getElementById("send");
  const clearBtn = document.getElementById("clear");
  const canvas = document.getElementById("board");

  let ws = null;
  let lines = [];
  let ignoreHistory = true;

  const board = new Board(canvas);
  board.draw();
  window.board = board;

  function add(line) {
    lines.push(line);
    if (lines.length > 200) lines.shift();
    log.textContent = lines.join("\n");
  }

  clearBtn.onclick = () => {
    lines = [];
    log.textContent = "";
    board.clear();
  };

  connectBtn.onclick = () => {
    if (ws && (ws.readyState === WebSocket.OPEN || ws.readyState === WebSocket.CONNECTING)) {
      add("[already connected]");
      return;
    }

    ws = new WebSocket(urlInput.value);

    ws.onopen = () => add("[connected]");
    ws.onclose = () => {
      add("[disconnected]");
      ws = null;
    };
    ws.onerror = () => add("[error]");

    ws.onmessage = (e) => {
      if(ignoreHistory){
        return;
      }
      add(e.data);

      const msg = parseMessage(e.data);
      if (!msg) return;

      if (msg.keyword === "PLACES" && msg.params.length >= 3) {
        const tileId = msg.params[0];
        const pos = msg.params[1];
        const meeple = msg.params[2];
        board.setTile(tileId, pos, meeple);
      }
    };
  };

  disconnectBtn.onclick = () => {
    if (ws) ws.close();
  };

  sendBtn.onclick = () => {
    if (!ws || ws.readyState !== WebSocket.OPEN) {
      add("[not connected]");
      return;
    }

    const msg = msgInput.value.trim();
    if (!msg) return;

    ws.send(msg);
    add("[sent] " + msg);
    msgInput.value = "";
  };

  msgInput.addEventListener("keypress", (e) => {
    if (e.key === "Enter") sendBtn.click();
  });
});

