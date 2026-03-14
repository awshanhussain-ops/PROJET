

from WebSocketClient import *

from PlaceTile import PlaceTile
from Action import Action

from Meeple import Meeple

from Tile import Tile
from Reflector import *

if __name__ == "__main__":
    

    player = WebSocketClient("ouaisid","blabla","role")
    

    player.connecter(reflector)
    player.envoyer( PlaceTile(Tile("eaa","c-f-c1-f"),0,0, Meeple("color")) )
    

    while True:
        pass
    


    #player.deconnecter_du_reflecteur()

    


