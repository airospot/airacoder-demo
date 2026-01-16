class User:
    def __init__(self, username, email):
        self.username = username
        self.email = email

    def save(self, db_session):
        db_session.add(self)
        db_session.commit()

    @classmethod
    def find_by_username(cls, db_session, username):
        return db_session.query(cls).filter_by(username=username).first()

    @classmethod
    def get_all(cls, db_session):
        return db_session.query(cls).all()

    def __repr__(self):
        return f'<User(username={self.username}, email={self.email})>'
