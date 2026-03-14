import Action
import Message
import WebSocketClient

class OfferTile(Action):
    def __init__(self, tuile:Tile, prochainJoueur:WebSocketClient):
        super()
        self.tuile = tuile

    def obtenirMessage(self):
        return 

