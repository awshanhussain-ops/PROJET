import asyncio
from websockets.server import serve

import websockets


class Reflector:
    def __init__(self,ip,port):
        self.clients = set()
        self.messages_flux = []
        self.rang = 0
        self.ip = ip
        self.port = port    







    def obtenir_adresse(self):
        return "ws://" + self.ip + ":" + str(self.port) 

    # Ajoute un client et rejoue l'historique
    async def enregistrer_client(self, client:"WebSocketClient"):
        self.clients.add(client)
        print(f"[REFLECTOR] {client.id} connecté ({len(self.clients)} clients)")
        await self.rejouer_flux(client)





    # Retire un client
    async def retirer_client(self, client):
        self.clients.discard(client)
        print(f"[REFLECTOR] Client déconnecté ({len(self.clients)} clients)")

    # Recoit une ligne du protocole (chaine de caractères)
    async def recevoir_action(self, action):
        self.rang += 1
        self.messages_flux.append(action)
        await self.diffuser(self.rang, action)



    async def recevoir(self, source, keyword, params):
        ligne_flux = " ".join([source, keyword] + params)
        await self.recevoir_action(ligne_flux)

    # Diffuse à tous les clients
    async def diffuser(self, rang, ligne_flux):
        for client in list(self.clients):
            try:
                await client.send(f"{rang} {ligne_flux}")
            except Exception as e:
                print(f"[REFLECTOR] Erreur diffusion : {e}")

    # Rejoue l'historique pour un client
    async def rejouer_flux(self, client):
        for i, ligne_flux in enumerate(self.messages_flux, start=1):
            try:
                await client.send(f"{i} {ligne_flux}")
            except Exception as e:
                print(f"[REFLECTOR] Erreur replay : {e}")


reflector = Reflector("localhost",8000)

async def handler(ws):
    await reflector.enregistrer_client(ws)
    try:
        async for msg in ws:
            print(f"[Handler] + {msg}")
            await reflector.recevoir_action(msg)
    except Exception:
        pass
    await reflector.retirer_client(ws)


async def main():
    print("serveur lancé : " + reflector.obtenir_adresse())
    async with serve(handler, reflector.ip, reflector.port) :
        await asyncio.Future()







if __name__ == "__main__":
    asyncio.run(main())
    





