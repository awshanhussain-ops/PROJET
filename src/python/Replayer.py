from websocket import WebSocket

class Replayer : 
    def __init__(self, filename : str):
        """
        replayer qui relit un fichier .log et rejoue le flux dans l'ordre
        :param filename : nom du fichier log a relire
        :type filename : str
        """
        self.filename = filename

    def replay(self):
        with open(self.filename, 'r', encoding='utf-8') as file:
            rang = 0
            for line in file :
                line.strip()
                #  ignore les lignes vides ou commentaires 
                if not line or line.startswith('#'):
                    continue
                rang += 1
                print(f"[{rang}]{line}")
                
    
if __name__ == "__main__": 
    replayer = Replayer("recorder.log")
    replayer.replay()