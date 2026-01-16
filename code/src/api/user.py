from flask import Blueprint, request, jsonify

user_bp = Blueprint('user', __name__)

# Mock database for demonstration
users_db = {
    1: {'name': 'John Doe', 'email': 'john@example.com'},
    2: {'name': 'Jane Doe', 'email': 'jane@example.com'}
}

@user_bp.route('/users/<int:user_id>', methods=['GET'])
def get_user(user_id):
    # Retrieve user info from mock DB
    user = users_db.get(user_id)
    if user:
        return jsonify(user), 200
    return jsonify({'error': 'User not found'}), 404

@user_bp.route('/users', methods=['POST'])
def create_user():
    new_user = request.json
    user_id = max(users_db.keys()) + 1
    users_db[user_id] = new_user
    return jsonify({'id': user_id}), 201

@user_bp.route('/users/<int:user_id>', methods=['DELETE'])
def delete_user(user_id):
    if user_id in users_db:
        del users_db[user_id]
        return jsonify({'message': 'User deleted'}), 200
    return jsonify({'error': 'User not found'}), 404
