import request from "@/utils/request";

export const createProduct = data =>request.post("/api/product/createproduct",data);
