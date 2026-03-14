-- classe pour representer une ligne de flux en type Message 
-- par exemple : "alice PLACES c-f-c-f 0:0 none" sera de type 
-- Message(source = "alice", keyword = "PLACES", params = ["c-f-c-f", "0:0", "none"])

module Message (
    Message(..)
    , parseMessage
    , toString
) where 

-- representation d'un message du protocole
data Message = Message {
    source :: String
    , keyword :: String
    , params :: [String]
 } deriving (Show, Eq)


-- parser une ligne de texte en Message

parseMessage :: String -> Maybe Message
parseMessage line = case words line of 
    (src:key:ps) -> Just (Message src key ps)
    _            -> Nothing 

-- toString permet de reformer du texte (transformer un objet de type Message en string qui est le format de protocole de base)

toString :: Message -> String 
toString (Message src key ps) = unwords (src : key : ps)