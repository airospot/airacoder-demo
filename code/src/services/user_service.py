class UserService:
    def __init__(self, db):
        self.db = db

    def get_user(self, user_id):
        user = self.db.query(User).filter(User.id == user_id).first()
        if user is None:
            raise ValueError('User not found')
        return user

    def create_user(self, user_data):
        new_user = User(**user_data)
        self.db.add(new_user)
        self.db.commit()
        return new_user

    def update_user(self, user_id, user_data):
        user = self.get_user(user_id)
        for key, value in user_data.items():
            setattr(user, key, value)
        self.db.commit()
        return user

    def delete_user(self, user_id):
        user = self.get_user(user_id)
        self.db.delete(user)
        self.db.commit()
