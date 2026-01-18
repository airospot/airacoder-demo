class User:
    def __init__(self, user_id, email):
        self.user_id = user_id
        self.email = email

    def get_user_info(self):
        return {'user_id': self.user_id, 'email': self.email}

    @classmethod
    def from_dict(cls, data):
        return cls(data['user_id'], data['email'])

    def to_dict(self):
        return {'user_id': self.user_id, 'email': self.email}
