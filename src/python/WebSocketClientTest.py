from websocket import *
import Message
import Action

class WebSocketClientTest:



    # Cree un objet WebSocketClient qui a un id , une connexion qui correspond a l'addresse sur le quel le WebSocketClient sera connecté  
    def __init__(self,id : str , connexion : str, role : str):
        self.id = id
        self.connexion = connexion
        self.role = role
        self.reception_flux = []

        self.wsocket = WebSocket()
    
    # connecte le WebSocket affilié a la classe en attribut a un reflecteur donné en parametre
    def connecter(self):
        try:
            self.wsocket.connect("ws://localhost:3000")
            self.wsocket.send(self.id + " ENTERS")
        except Exception:
            return

    # envoie une action au reflecteur sous forme de message par l'attribut connexion
    def envoyer(self,action : Action):
        self.wsocket.send(self.id + " " + action.obtenirMessage())
        print(self.id + " " + action.obtenirMessage())

    # fais recevoir un message au websocket affilié a la classe en attribut et ajoute le message a la liste des messages (attribut reception_flux)
    def recevoir_message(self):
        message = self.wsocket.recv()
        messageobj = Message(message)
        self.reception_flux.append(messageobj)

    # permet au client de se deconnecter du flux
    def deconnecter_du_reflecteur(self):
        self.wsocket.send(self.id + " LEAVES")
        self.wsocket.close()

    

    
