const UserModel = require('../models/UserModel');

class UserService {
    async createUser(userData) {
        const user = new UserModel(userData);
        return await user.save();
    }

    async getUserById(userId) {
        return await UserModel.findById(userId);
    }
}

module.exports = new UserService();
