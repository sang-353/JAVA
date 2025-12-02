package com.sang.client;

import org.apache.http.HttpResponse;
import org.apache.http.ParseException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.IOException;

public class CookieStoreDemo {
    public static void main(String[] args) throws Exception {
        // 1. 创建 CookieStore 实例（内存级，程序重启后丢失）
        CookieStore cookieStore = new BasicCookieStore();

        // 2. 创建 HttpClient 时绑定 CookieStore
        CloseableHttpClient httpClient = null;
        try {
            httpClient = HttpClients.custom()
                    .setDefaultCookieStore(cookieStore) // 全局绑定 CookieStore
                    .build();

            // 3. 第一次请求：获取服务器返回的 Cookie
            try {
                HttpGet firstRequest = new HttpGet("https://httpbin.org/cookies/set?name=test&value=123");
                HttpResponse firstResponse = httpClient.execute(firstRequest);
                System.out.println("第一次请求响应：" + EntityUtils.toString(firstResponse.getEntity()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
            //firstResponse.close();

            // 4. 查看 CookieStore 中存储的 Cookie
            System.out.println("\nCookieStore 中的 Cookie：");
            cookieStore.getCookies().forEach(cookie ->
                    System.out.printf("名称：%s，值：%s，域名：%s，过期时间：%s%n",
                            cookie.getName(), cookie.getValue(), cookie.getDomain(), cookie.getExpiryDate())
            );

            // 5. 第二次请求：自动携带 Cookie
            try {
                HttpGet secondRequest = new HttpGet("https://httpbin.org/cookies");
                HttpResponse secondResponse = httpClient.execute(secondRequest);
                System.out.println("\n第二次请求响应（自动携带 Cookie）：" + EntityUtils.toString(secondResponse.getEntity()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
            //secondResponse.close();
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }


        // 6. 关闭资源
        httpClient.close();
    }
}