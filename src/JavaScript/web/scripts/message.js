export function parseMessage(line) {
  const parts = line.trim().split(/\s+/);

  if (parts.length === 0) return null;

  // Le reflecteur peut ajouter le rang en premier
  if (/^\d+$/.test(parts[0])) {
    parts.shift();
  }

  if (parts.length < 2) return null;

  const [source, keyword, ...params] = parts;
  return { source, keyword, params };
}

export function toString(msg) {
  return [msg.source, msg.keyword, ...msg.params].join(" ");
}