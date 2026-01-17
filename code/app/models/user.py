class User:
    def __init__(self, username, email):
        self.username = username
        self.email = email

    def save(self):
        # Logic to save user to the database
        pass

    def update_email(self, new_email):
        self.email = new_email
        # Logic to update email in the database
        pass

    def get_user_info(self):
        return {'username': self.username, 'email': self.email}