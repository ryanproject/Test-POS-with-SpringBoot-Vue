import { createRouter, createWebHistory } from "vue-router";
import POSView from "../views/POSView.vue";

const routes = [
	{
		path: "/",
		name: "POS",
		component: POSView,
	},
];

export default createRouter({
	history: createWebHistory(),
	routes,
});
