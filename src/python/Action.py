class Action:

    # l'action est représenté par un mot clé + des paramètres
    # par exemple : Action("PLACES", ["c-f-c-f]")
    def __init__(self, keyword: str, params: list[str] = None):
        self.keyword = keyword
        self.params = params

    # transforme l'action en texte
    def obtenirMessage(self):
        return " ".join([self.keyword] + self.params)


    
