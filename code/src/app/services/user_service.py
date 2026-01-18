class UserService:
    def __init__(self, db):
        self.db = db

    def get_user_by_id(self, user_id):
        if user_id is None:
            return None
        return self.db.query("SELECT * FROM users WHERE id = %s", (user_id,))

    def create_user(self, user_data):
        sql = "INSERT INTO users (name, email) VALUES (%s, %s) RETURNING id"
        return self.db.execute(sql, (user_data['name'], user_data['email']))

    def update_user(self, user_id, user_data):
        sql = "UPDATE users SET name = %s, email = %s WHERE id = %s"
        return self.db.execute(sql, (user_data['name'], user_data['email'], user_id))

    def delete_user(self, user_id):
        sql = "DELETE FROM users WHERE id = %s"
        return self.db.execute(sql, (user_id,))
