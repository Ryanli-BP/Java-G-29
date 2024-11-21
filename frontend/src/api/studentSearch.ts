import axios from 'axios';
import { API_ENDPOINT } from "../config.ts";

export const getStudentInfo = async (studentId: number) => {
    const response = await axios.get(`${API_ENDPOINT}/search-students?id=${studentId}`);
    return response.data;
};
