from websocket import *
from Message import *

from Reflector import *

from Action import *

class WebSocketClient:



    # Cree un objet WebSocketClient qui a un id , une connexion qui correspond a l'addresse sur le quel le WebSocketClient sera connecté  
    def __init__(self,id : str , connexion : str, role : str):
        self.id = id
        self.connexion = connexion
        self.role = role
        self.reception_flux = []

        self.wsocket = WebSocket()
    
    # connecte le WebSocket affilié a la classe en attribut a un reflecteur donné en parametre
    def connecter(self,reflector:"Reflector"):
        try:
            self.wsocket.connect(reflector.obtenir_adresse())
            self.connexion = reflector.obtenir_adresse()
            self.wsocket.send(self.id + " ENTERS")
        except Exception:
            return

    # envoie une action au reflecteur sous forme de message par l'attribut connexion
    def envoyer(self,action : Action):
        self.wsocket.send(self.id + " " + action.obtenirMessage())

    # fais recevoir un message au websocket affilié a la classe en attribut et ajoute le message a la liste des messages (attribut reception_flux)
    def recevoir_message(self):
        message = self.wsocket.recv()
        messagesplit  = message.split(" ")
        messageobj = Message(src = messagesplit[0] , keyword=messagesplit[1], params=messagesplit[2:])
        self.reception_flux.append(messageobj)

    # permet au client de se deconnecter du flux
    def deconnecter_du_reflecteur(self):
        self.wsocket.send(id + " LEAVES")
        self.wsocket.close()

    # appelée par le reflecteur logique 
    def on_message(self, rang: int, ligne_flux: str):
        msg = parse_message(ligne_flux)
        self.reception_flux.append((rang, msg))
        print(f"[{self.id}] ({rang}) {ligne_flux}")

    

    
