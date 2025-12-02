package com.sang.client;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.entity.StringEntity;
import org.apache.http.util.EntityUtils;

public class postJsonDemo {
    public static void main(String[] args) {
        CloseableHttpClient httpClient = null;
        CloseableHttpResponse response = null;

        try {
            // 1. 创建客户端
            httpClient = HttpClients.createDefault();

            // 2. 构建 POST 请求（填公开测试接口：接收 JSON 并返回）
            String url = "https://jsonplaceholder.typicode.com/posts"; // 测试接口，永远可用
            HttpPost httpPost = new HttpPost(url);

            // 3. 设置核心配置（超时，必加）
            RequestConfig requestConfig = RequestConfig.custom()
                    .setConnectTimeout(3000)
                    .setSocketTimeout(8000) // JSON 接口可能处理慢，超时设长一点
                    .build();
            httpPost.setConfig(requestConfig);

            // 4. 准备 JSON 参数（字符串形式，项目中可用药 FastJSON/Jackson 把对象转 JSON）
            String jsonParams = "{" +
                    "\"title\": \"测试 JSON 提交\", " +  // 文章标题
                    "\"body\": \"这是 JSON 格式的内容\", " + // 文章内容
                    "\"userId\": 1" +                   // 用户 ID
                    "}";

            // 5. 包装 JSON 参数：设置编码 UTF-8 + 告诉服务器这是 JSON（必加！）
            StringEntity jsonEntity = new StringEntity(jsonParams, "UTF-8");
            jsonEntity.setContentType("application/json"); // 关键：标记数据格式为 JSON
            httpPost.setEntity(jsonEntity); // 把 JSON 参数传给 POST 请求

            // 6. 设置请求头（Accept 可选，告诉服务器要 JSON 响应）
            httpPost.setHeader("Accept", "application/json");

            // 7. 执行请求
            response = httpClient.execute(httpPost);

            // 8. 处理响应（JSON 接口创建成功返回 201 状态码，HTTP 协议规定）
            int statusCode = response.getStatusLine().getStatusCode();
            System.out.println("请求结果：" + (statusCode == 201 ? "创建成功" : "失败"));
            System.out.println("状态码：" + statusCode); // 预期输出 201

            // 解析响应体（接口会返回你提交的 JSON + 自动生成的 ID）
            String responseBody = EntityUtils.toString(response.getEntity(), "UTF-8");
            System.out.println("接口返回结果：\n" + responseBody);

        } catch (Exception e) {
            System.out.println("POST JSON 请求出错：" + e.getMessage());
            e.printStackTrace();
        } finally {
            // 9. 关闭资源
            try {
                if (response != null) response.close();
                if (httpClient != null) httpClient.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
