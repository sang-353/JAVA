package com.sang;
import org.w3c.dom.ls.LSOutput;

import java.util.concurrent.*;

public class ThreadPoolDemo1 {
    public static void main(String[] args) throws Exception {
        // Step 1：配置核心参数
        int corePoolSize = Runtime.getRuntime().availableProcessors() * 2;
        int maximumPoolSize = corePoolSize * 2;
        long keepAliveTime = 60;
        TimeUnit unit = TimeUnit.SECONDS;
        BlockingQueue<Runnable> workQueue = new LinkedBlockingQueue<>(1000);
        /*ThreadFactory threadFactory = new ThreadFactory() {
            @Override
            public Thread newThread(Runnable r) {
                Thread thread = new Thread(r);
                thread.setName("io-task-pool-%d");
                thread.setDaemon(false);
                return thread;
            }
        };*/

        RejectedExecutionHandler handler = new ThreadPoolExecutor.CallerRunsPolicy();

        // Step 2：创建 ThreadPoolExecutor
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                corePoolSize,
                maximumPoolSize,
                keepAliveTime,
                unit,
                workQueue,
                r->{
                    Thread thread = new Thread(r);
                    thread.setName("io-task-pool-%d");
                    thread.setDaemon(true);
                    return thread;
                },
                handler
        );

        // Step 3：提交 Runnable 任务（无返回值）
        for (int i = 0; i < 5; i++) {
            int taskId = i;
            executor.execute(() -> {
                System.out.printf("线程"+" %s 执行 Runnable 任务：taskId=%d%n",
                        Thread.currentThread().getName(), taskId);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        // Step 4：提交 Callable 任务（有返回值）
        Callable<String> callableTask = () -> {
            Thread.sleep(1000);
            return String.format("线程 %s 完成 Callable 任务", Thread.currentThread().getName());
        };
        Future<String> future = executor.submit(callableTask);
        String result = future.get(3, TimeUnit.SECONDS);
        System.out.println("Callable 任务结果：" + result);

        // Step 5：关闭线程池
        shutdownThreadPool(executor);
    }

    // 关闭线程池的工具方法
    private static void shutdownThreadPool(ThreadPoolExecutor executor) {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {
                executor.shutdownNow();
                if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                    System.err.println("线程池关闭失败");
                }
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        System.out.println("线程池已关闭");
    }
}