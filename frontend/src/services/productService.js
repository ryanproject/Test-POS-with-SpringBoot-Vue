import axios from "axios";

const API_URL = "http://localhost:8080/api/products";

export function getAllProducts() {
	return axios.get(API_URL);
}

export function getProductsByCategory(category) {
	return axios.get(`${API_URL}/category/${category}`);
}
