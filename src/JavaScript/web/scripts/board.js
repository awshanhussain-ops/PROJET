const tileImageMap = {
  "f-f-f-f:A": "Base_Game_C3_Tile_A.png",
  "r-f-f-f:A": "Base_Game_C3_Tile_B.png",
  "c1-c1-c1-c1": "Base_Game_C3_Tile_C.png",
  "c1-c1-c1-f": "Base_Game_C3_Tile_D.png",
  "c1-c1-f-f": "Base_Game_C3_Tile_E.png",
  "c1-f-c2-f": "Base_Game_C3_Tile_F.png",
  "c1-r-f-r": "Base_Game_C3_Tile_G.png",
  "r-f-r-f": "Base_Game_C3_Tile_H.png",
  "r-r-f-f": "Base_Game_C3_Tile_I.png",
  "r-r-r-f": "Base_Game_C3_Tile_J.png",
  "r-r-r-r": "Base_Game_C3_Tile_K.png",
  "c1-f-f-f": "Base_Game_C3_Tile_L.png",
  "c1-c1-r-f": "Base_Game_C3_Tile_M.png",
  "c1-r-r-f": "Base_Game_C3_Tile_N.png",
  "c1-f-r-f": "Base_Game_C3_Tile_O.png",
  "f-f-f-f": "Base_Game_C3_Tile_P.png",
  "c1-c1-f-r": "Base_Game_C3_Tile_Q.png",
  "c1-r-f-f": "Base_Game_C3_Tile_R.png",
  "c1-r-r-r": "Base_Game_C3_Tile_S.png",
  "c1-r-r-f": "Base_Game_C3_Tile_T.png",
  "c1-f-r-r": "Base_Game_C3_Tile_U.png",
  "f-r-f-r": "Base_Game_C3_Tile_V.png",
  "r-f-f-r": "Base_Game_C3_Tile_W.png",
  "monastery": "Base_Game_C3_Tile_X.png"
};

export class Board {
  constructor(canvas) {
    this.canvas = canvas;
    this.ctx = canvas.getContext("2d");
    this.tiles = new Map();
    this.imageCache = new Map();

    this.tileSize = 72;
    this.offsetX = 0;
    this.offsetY = 0;
    this.margin = 20;
  }

  clear() {
    this.tiles.clear();
    this.draw();
  }

  setTile(tileId, pos, meeple = "none") {
    this.tiles.set(pos, { id: tileId, meeple });
    this.draw();
  }

  parsePosition(pos) {
    const [x, y] = pos.split(":").map(Number);
    return { x, y };
  }

  getBounds() {
    if (this.tiles.size === 0) {
      return { minX: 0, maxX: 0, minY: 0, maxY: 0 };
    }

    let minX = Infinity;
    let maxX = -Infinity;
    let minY = Infinity;
    let maxY = -Infinity;

    for (const pos of this.tiles.keys()) {
      const { x, y } = this.parsePosition(pos);
      minX = Math.min(minX, x);
      maxX = Math.max(maxX, x);
      minY = Math.min(minY, y);
      maxY = Math.max(maxY, y);
    }

    return { minX, maxX, minY, maxY };
  }

  updateLayout() {
    const { minX, maxX, minY, maxY } = this.getBounds();

    const cols = maxX - minX + 1;
    const rows = maxY - minY + 1;

    const availableWidth = this.canvas.width - 2 * this.margin;
    const availableHeight = this.canvas.height - 2 * this.margin;

    const sizeX = Math.floor(availableWidth / cols);
    const sizeY = Math.floor(availableHeight / rows);

    // borne minimale et maximale pour rester lisible
    this.tileSize = Math.max(32, Math.min(72, sizeX, sizeY));

    const boardWidth = cols * this.tileSize;
    const boardHeight = rows * this.tileSize;

    this.offsetX = Math.floor((this.canvas.width - boardWidth) / 2);
    this.offsetY = Math.floor((this.canvas.height - boardHeight) / 2);

    this.minX = minX;
    this.maxX = maxX;
    this.minY = minY;
    this.maxY = maxY;
  }

  gridToPixel(x, y) {
    return {
      px: this.offsetX + (x - this.minX) * this.tileSize,
      py: this.offsetY + (this.maxY - y) * this.tileSize
    };
  }

  getTileImage(tileId) {
    if (this.imageCache.has(tileId)) {
      return this.imageCache.get(tileId);
    }

    const filename = tileImageMap[tileId];
    if (!filename) return null;

    const img = new Image();
    img.src = `../assets/tiles/${filename}`;
    img.onload = () => this.draw();

    this.imageCache.set(tileId, img);
    return img;
  }

  drawGrid() {
    const ctx = this.ctx;
    const { minX, maxX, minY, maxY } = this;

    ctx.save();
    ctx.strokeStyle = "#dddddd";
    ctx.lineWidth = 1;

    for (let x = minX; x <= maxX; x++) {
      for (let y = minY; y <= maxY; y++) {
        const { px, py } = this.gridToPixel(x, y);
        ctx.strokeRect(px, py, this.tileSize, this.tileSize);
      }
    }

    ctx.restore();
  }

  drawTile(x, y, tile) {
    const ctx = this.ctx;
    const { px, py } = this.gridToPixel(x, y);
    const s = this.tileSize;

    ctx.save();

    const img = this.getTileImage(tile.id);

    if (img && img.complete) {
      ctx.drawImage(img, px, py, s, s);
    } else {
      ctx.fillStyle = "white";
      ctx.fillRect(px, py, s, s);

      ctx.strokeStyle = "black";
      ctx.lineWidth = 2;
      ctx.strokeRect(px, py, s, s);

      ctx.font = "12px monospace";
      ctx.fillStyle = "black";
      ctx.fillText(tile.id, px + 6, py + 18);
    }

    if (tile.meeple && tile.meeple !== "none") {
      ctx.fillStyle = "red";
      ctx.beginPath();
      ctx.arc(px + s / 2, py + s / 2, 5, 0, 2 * Math.PI);
      ctx.fill();
    }

    ctx.restore();
  }

  draw() {
    this.updateLayout();

    this.ctx.clearRect(0, 0, this.canvas.width, this.canvas.height);
    this.drawGrid();

    for (const [pos, tile] of this.tiles.entries()) {
      const { x, y } = this.parsePosition(pos);
      this.drawTile(x, y, tile);
    }
  }
}