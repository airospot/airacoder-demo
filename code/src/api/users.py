from flask import Blueprint, request, jsonify
from models import User

users_bp = Blueprint('users', __name__)

@users_bp.route('/users/<int:user_id>', methods=['GET'])
def get_user(user_id):
    user = User.query.get(user_id)
    if user is not None:
        return jsonify(user.to_dict()), 200
    return jsonify({'error': 'User not found'}), 404

@users_bp.route('/users', methods=['POST'])
def create_user():
    data = request.get_json()
    new_user = User(name=data['name'], email=data['email'])
    new_user.save()
    return jsonify(new_user.to_dict()), 201

@users_bp.route('/users/<int:user_id>', methods=['PUT'])
def update_user(user_id):
    user = User.query.get(user_id)
    if user is not None:
        data = request.get_json()
        user.name = data['name']
        user.email = data['email']
        user.save()
        return jsonify(user.to_dict()), 200
    return jsonify({'error': 'User not found'}), 404

@users_bp.route('/users/<int:user_id>', methods=['DELETE'])
def delete_user(user_id):
    user = User.query.get(user_id)
    if user is not None:
        user.delete()
        return jsonify({'message': 'User deleted'}), 204
    return jsonify({'error': 'User not found'}), 404
