package com.sang.client;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.apache.http.client.config.RequestConfig;

public class getdemo {
    public static void main(String[] args) {
        // 核心六步：简化版（保留必选步骤，去掉复杂配置，只留超时和核心逻辑）
        CloseableHttpClient httpClient = null;
        CloseableHttpResponse response = null;

        try {
            // 1. 创建客户端（相当于打开浏览器，极简版：用默认配置）
            httpClient = HttpClients.createDefault();

            // 2. 构建 GET 请求（填公开测试接口 URL，返回用户信息 JSON）
            String url = "https://jsonplaceholder.typicode.com/users/1"; // 全球可用测试接口
            HttpGet httpGet = new HttpGet(url);

            // 3. 设置关键配置（超时：避免卡死，项目必加）
            RequestConfig requestConfig = RequestConfig.custom()
                    .setConnectTimeout(3000)  // 3秒连不上服务器报错
                    .setSocketTimeout(5000)   // 5秒没拿到响应数据报错
                    .build();
            httpGet.setConfig(requestConfig);

            // 4. 执行请求（点回车，获取响应）
            response = httpClient.execute(httpGet);

            // 5. 处理响应（读状态码 + 响应内容）
            int statusCode = response.getStatusLine().getStatusCode();
            System.out.println("请求结果：" + (statusCode == 200 ? "成功" : "失败"));
            System.out.println("状态码：" + statusCode);

            // 解析响应体（JSON 字符串，不用手动处理 IO）
            String responseBody = EntityUtils.toString(response.getEntity(), "UTF-8");
            String responseHeader = response.getFirstHeader("Content-Type").getValue();
            System.out.println(responseHeader);
            System.out.println("接口返回的用户信息：\n" + responseBody);

        } catch (Exception e) {
            // 6. 异常处理（网络问题、超时都会触发）
            System.out.println("请求出错：" + e.getMessage());
            e.printStackTrace();
        } finally {
            // 关闭资源（避免内存泄漏，必做）
            try {
                if (response != null) response.close();
                if (httpClient != null) httpClient.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}