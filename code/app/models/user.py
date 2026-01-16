class User:
    def __init__(self, username: str, email: str):
        self.username = username
        self.email = email

    def get_user_info(self):
        return {
            'username': self.username,
            'email': self.email
        }

    def update_email(self, new_email: str):
        self.email = new_email

    def __str__(self):
        return f'User(username={self.username}, email={self.email})'
