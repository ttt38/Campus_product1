import request from "@/utils/request";

export const getCategories = () => request.get("/api/category/list");