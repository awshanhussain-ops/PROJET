from websocket import WebSocket

class Recorder :
    def __init__(self, addr: str, filename : str) :
        """
        recorder qui permet de se connecter a un serveur websocket, reçoit les messages du flux et les enregistre dans un fichier .log
        :param addr: adresse du serveur websocket par exemple "ws://localhost:8000"
        :type addr: str
        :param filename: nom  du fichier log dans lequel les messages sont enregistrés
        :type filename: str
        """
        self.addr = addr
        self.filename = filename
        self.ws = WebSocket() 

    def start(self):
        # connexion au serveur websocket
        self.ws.connect(self.addr)

        # ouvrir le fichier en mode ecriture et enregistrer les messages recus
        with open(self.filename, 'w', encoding='utf-8') as file:
            while True :
                message = self.ws.recv()
                file.write(message + '\n')
                file.flush()
                print(message)
                
if __name__ == "__main__":
    recorder = Recorder("ws://localhost:8000", "recorder.log")
    recorder.start()