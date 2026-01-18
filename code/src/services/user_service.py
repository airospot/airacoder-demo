class UserService:
    def get_user(self, user_id):
        # Fetching user from the database
        return db.query(User).filter(User.id == user_id).first()

    def update_user(self, user_id, data):
        # Updating user details in the database
        user = self.get_user(user_id)
        if user:
            for key, value in data.items():
                setattr(user, key, value)
            db.commit()
        return user