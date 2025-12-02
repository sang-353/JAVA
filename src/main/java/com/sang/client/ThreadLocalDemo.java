package com.sang.client;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 运行后可观察到：第二个任务未设置值，却读取到第一个任务的残留数据
 */
public class ThreadLocalDemo {

    // 1. 定义 ThreadLocal（存储 TraceId，全局唯一）
    private static final ThreadLocal<String> TRACE_ID = new ThreadLocal<>();

    public static void main(String[] args) {
        // 2. 创建线程池（核心线程数=1，确保线程复用）
        ExecutorService pool = Executors.newFixedThreadPool(1);

        // 3. 第一个任务：设置 TraceId 但不清理（模拟清理遗漏）
        pool.submit(() -> {
            // 给当前线程的 ThreadLocal 赋值
            TRACE_ID.set("任务1的TraceId-123");
            System.out.println("[" + Thread.currentThread().getName() + "] 第一个任务执行：" + TRACE_ID.get());
            // 故意不调用 remove()，模拟业务中忘记清理的场景
        });

        // 4. 第二个任务：不设置 TraceId，直接获取（验证是否污染）
        pool.submit(() -> {
            String traceId = TRACE_ID.get();
            System.out.println("[" + Thread.currentThread().getName() + "] 第二个任务执行：" + traceId);
            System.out.println("[" + Thread.currentThread().getName() + "] 数据污染发生！第二个任务未设置值，却拿到了上一个任务的残留数据");
            // 此次清理仅对后续任务有效，已无法挽回当前任务的污染
            TRACE_ID.remove();
        });

        // 5. 提交第三个任务（验证清理后是否恢复正常）
        pool.submit(() -> {
            String traceId = TRACE_ID.get();
            System.out.println("[" + Thread.currentThread().getName() + "] 第三个任务执行：" + traceId);
            System.out.println("[" + Thread.currentThread().getName() + "] 第二个任务清理后，后续任务无残留数据");
            TRACE_ID.remove();
        });

        // 关闭线程池（避免程序无法退出）
        pool.shutdown();
    }
}