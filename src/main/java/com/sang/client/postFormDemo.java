package com.sang.client;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

import java.util.ArrayList;
import java.util.List;

public class postFormDemo {
    public static void main(String[] args) {
        CloseableHttpClient httpClient = null;
        CloseableHttpResponse response = null;

        try {
            // 1. 创建客户端（相当于打开浏览器）
            httpClient = HttpClients.createDefault();

            // 2. 构建 POST 请求（填公开测试接口：接收表单参数并返回）
            String url = "https://httpbin.org/post"; // 测试接口
            HttpPost httpPost = new HttpPost(url);

            // 3. 设置核心配置（超时，必加）
            RequestConfig requestConfig = RequestConfig.custom()
                    .setConnectTimeout(3000)  // 3秒连不上服务器报错
                    .setSocketTimeout(5000)   // 5秒没拿到响应报错
                    .build();
            httpPost.setConfig(requestConfig);

            // 4. 准备表单参数（key-value 形式，比如用户名、密码、年龄）
            List<BasicNameValuePair> formParams = new ArrayList<>();
            formParams.add(new BasicNameValuePair("username", "testUser")); // 用户名
            formParams.add(new BasicNameValuePair("password", "123456"));   // 密码
            formParams.add(new BasicNameValuePair("age", "25"));            // 年龄（注意：表单参数都是字符串类型）

            // 5. 包装表单参数：设置编码为 UTF-8（避免中文乱码，必加！）
            UrlEncodedFormEntity formEntity = new UrlEncodedFormEntity(formParams, "UTF-8");
            httpPost.setEntity(formEntity); // 把表单参数传给 POST 请求

            // 6. 设置请求头：告诉服务器“我发的是表单数据”（必加！）
            httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
            httpPost.setHeader("Accept", "application/json"); // 告诉服务器“我要 JSON 格式的响应”

            // 7. 执行请求（点提交按钮，获取响应）
            response = httpClient.execute(httpPost);

            // 8. 处理响应
            int statusCode = response.getStatusLine().getStatusCode();
            System.out.println("请求结果：" + (statusCode == 200 ? "成功" : "失败"));
            System.out.println("状态码：" + statusCode);

            // 解析响应体（测试接口会返回你传的表单参数，验证是否成功）
            String responseBody = EntityUtils.toString(response.getEntity(), "UTF-8");
            System.out.println("接口返回结果：\n" + responseBody);

        } catch (Exception e) {
            System.out.println("POST 表单请求出错：" + e.getMessage());
            e.printStackTrace();
        } finally {
            // 9. 关闭资源（避免内存泄漏）
            try {
                if (response != null) response.close();
                if (httpClient != null) httpClient.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
