package com.sang.client;

import org.apache.http.Consts;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.ParseException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * CookieStore 实战 Demo：模拟「登录→访问权限接口」完整流程
 * 核心逻辑：登录接口返回 Session Cookie → CookieStore 存储 → 后续请求自动携带 Cookie → 服务器识别登录状态
 */
public class CookieStoreDemo2 {
    // 模拟「登录接口」：提交用户名密码后，返回 Session Cookie（用 httpbin.org 模拟）
    private static final String LOGIN_API = "https://httpbin.org/post";
    // 模拟「需登录才能访问的接口」：只有携带登录 Cookie 才能返回用户信息（用 httpbin.org 模拟）
    private static final String USER_CENTER_API = "https://httpbin.org/cookies";

    public static void main(String[] args) {
        // 1. 创建 CookieStore 实例（内存级存储，程序运行期间有效）
        // 作用：专门存储本次会话的 Cookie（比如登录后的 Session ID）
        CookieStore cookieStore = new BasicCookieStore();

        // 2. 创建 HttpClient 并绑定 CookieStore
        // 关键：让 HttpClient 知道「用这个 CookieStore 来管理 Cookie」
        try (CloseableHttpClient httpClient = HttpClients.custom()
                .setDefaultCookieStore(cookieStore) // 绑定 CookieStore 到 HttpClient
                .build())
        {

            // -------------------------- 第一步：模拟登录，获取并存储 Cookie --------------------------
            System.out.println("=== 第一步：模拟登录 ===");
            // 创建 POST 请求（登录接口通常用 POST 提交表单）
            HttpPost loginRequest = new HttpPost(LOGIN_API);

            // 构造登录参数（用户名+密码，实际项目中替换为真实参数）
            List<NameValuePair> loginParams = new ArrayList<>();
            loginParams.add(new BasicNameValuePair("username", "my_test_account"));
            loginParams.add(new BasicNameValuePair("password", "my_test_password123"));

            // 设置请求体（表单格式，UTF-8 编码，避免中文乱码）
            loginRequest.setEntity(new UrlEncodedFormEntity(loginParams, Consts.UTF_8));

            // 执行登录请求
            try{
                HttpResponse loginResp = httpClient.execute(loginRequest);
                // 打印登录响应状态（200 表示请求成功）
                System.out.println("登录响应状态码：" + loginResp.getStatusLine().getStatusCode());
                // 打印登录响应内容（httpbin.org 会返回提交的参数和服务器设置的 Cookie）
                String loginRespContent = EntityUtils.toString(loginResp.getEntity(), Consts.UTF_8);
                System.out.println("登录响应内容：\n" + loginRespContent);

                // 关键：登录接口返回的 Set-Cookie 头，会被 CookieStore 自动存储！
                System.out.println("\n=== 登录后，CookieStore 中存储的 Cookie ===");
                cookieStore.getCookies().forEach(cookie -> {
                    System.out.printf("Cookie 名称：%s，值：%s，域名：%s，过期时间：%s%n",
                            cookie.getName(),    // Cookie 名（如 session_id）
                            cookie.getValue(),   // Cookie 值（如 abc123xyz，服务器识别用户的关键）
                            cookie.getDomain(),  // 所属域名（如 httpbin.org，只有访问该域名才会携带）
                            cookie.getExpiryDate() // 过期时间（null 表示会话级 Cookie，关闭程序失效）
                    );
                });
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }

            // -------------------------- 第二步：访问权限接口，自动携带 Cookie --------------------------
            System.out.println("\n=== 第二步：访问个人中心（需登录）===");
            // 创建 GET 请求（访问个人中心）
            HttpGet userCenterRequest = new HttpGet(USER_CENTER_API);

            // 执行请求（无需手动添加 Cookie，HttpClient 会自动从 CookieStore 中读取并携带）
            try{
                HttpResponse userCenterResp = httpClient.execute(userCenterRequest);
                System.out.println("个人中心响应状态码：" + userCenterResp.getStatusLine().getStatusCode());
                String userCenterContent = EntityUtils.toString(userCenterResp.getEntity(), Consts.UTF_8);
                System.out.println("个人中心响应内容（含携带的 Cookie）：\n" + userCenterContent);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}