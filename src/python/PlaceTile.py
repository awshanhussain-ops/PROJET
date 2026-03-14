from Action import Action
import Message

import Tile
import Meeple

class PlaceTile(Action):

    def __init__(self,tuile:Tile,x:int,y:int,meeple:Meeple):
        super().__init__("place")
        self.tuile = tuile
        self.x = x
        self.y = y
        self.meeple = meeple



    def obtenirMessage(self):
        return "PLACES " + self.tuile.bords + " " + str(self.x) + ":" + str(self.y) + " " + "nomeep" 
    #self.meeple.segment()
     
