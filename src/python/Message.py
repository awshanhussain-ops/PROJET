# classe pour representer une ligne de flux en type Message
# par exemple : "alice PLACES c-f-c-f 0:0 none" sera de type
# Message(source="alice", keyword="PLACES", params=["c-f-c-f", "0:0", "none"])

class Message:
    def __init__(self, source: str, keyword: str, params: list[str]):
        self.source = source
        self.keyword = keyword
        self.params = params

    def __eq__(self, other):
        return (
            isinstance(other, Message)
            and self.source == other.source
            and self.keyword == other.keyword
            and self.params == other.params
        )

    def __repr__(self):
        return (
            f"Message(source={self.source!r}, "
            f"keyword={self.keyword!r}, "
            f"params={self.params!r})"
        )

    def to_string(self) -> str:
        return " ".join([self.source, self.keyword] + self.params)

def parse_message(line: str) -> Message | None:
    parts = line.split()
    if len(parts) < 2:
        return None
    source = parts[0]
    keyword = parts[1]
    params = parts[2:]
    return Message(source, keyword, params)
