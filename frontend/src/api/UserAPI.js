import axiosClient from "./axiosClient";

const url = "/users";

const getProfile = () => {
    return axiosClient.get(`${url}/profile`);
}

const UserAPI = {
    getProfile,
}

export default UserAPI;