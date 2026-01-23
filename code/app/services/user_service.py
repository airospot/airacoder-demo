class UserService:
    def get_user(self, user_id):
        # Fetch user from database
        user = db.query(User).filter(User.id == user_id).first()
        return user

    def update_user(self, user_id, user_data):
        # Update user in database
        user = db.query(User).filter(User.id == user_id).first()
        if user:
            for key, value in user_data.items():
                setattr(user, key, value)
            db.commit()
        return user