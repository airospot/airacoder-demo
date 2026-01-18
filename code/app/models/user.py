class User:
    def __init__(self, user_id, name, email):
        self.user_id = user_id
        self.name = name
        self.email = email

    def save(self):
        # Logic to save user to the database
        pass

    def update_email(self, new_email):
        self.email = new_email
        # Logic to update user email in the database
        pass

    @classmethod
    def get_user_by_id(cls, user_id):
        # Logic to fetch user from database by user_id
        pass

    @classmethod
    def get_all_users(cls):
        # Logic to fetch all users from database
        pass