class User:
    def __init__(self, username, email):
        self.username = username
        self.email = email

    def get_user_info(self):
        return {'username': self.username, 'email': self.email}

    def update_email(self, new_email):
        self.email = new_email
        # Logic to save to database would be added here

    def __str__(self):
        return f'User(username={self.username}, email={self.email})'