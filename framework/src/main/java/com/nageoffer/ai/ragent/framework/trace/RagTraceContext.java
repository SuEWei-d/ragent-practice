package com.nageoffer.ai.ragent.framework.trace;

import com.alibaba.ttl.TransmittableThreadLocal;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * RAG Trace 上下文
 * 使用 TTL 在异步线程池中透传 traceId 与节点栈
 */
public final class RagTraceContext {

    // 链路追踪ID
    private static final TransmittableThreadLocal<String> TRACE_ID = new TransmittableThreadLocal<>();

    // 任务ID
    private static final TransmittableThreadLocal<String> TASK_ID = new TransmittableThreadLocal<>();

    /**
     * 节点栈：记录"当前在调用链的哪一层"，用 Deque 当栈用
     */
    private static final TransmittableThreadLocal<Deque<String>> NODE_STACK = new TransmittableThreadLocal<>(){

        /**
         * 创建子线程时，复制父线程的栈
         * 父线程 -> 子线程的 NODE_STACK 必须深拷贝
         * 默认 copy() 返回父值引用，并发子任务会共用一个 Deque
         * 互相 push/pop 时父子节点 ID 串挂，trace 层级紊乱
         */
        @Override
        public Deque<String> copy(Deque<String> parentValue){
            // 关键：深拷贝一个新的 Deque，而不是直接用父线程的引用
            return parentValue == null ? null : new ArrayDeque<>(parentValue);
        }
    };

    private RagTraceContext() {}

    /**
     * 获取链路追踪ID
     * @return
     */
    public static String getTraceId() {
        return TRACE_ID.get();
    }

    /**
     * 设置链路追踪ID
     * @param traceId
     */
    public static void setTraceId(String traceId) {
        TRACE_ID.set(traceId);
    }

    /**
     * 获取任务ID
     * @return
     */
    public static String getTaskId() {
        return TASK_ID.get();
    }

    /**
     * 设置任务ID
     * @param taskId
     */
    public static void setTaskId(String taskId) {
        TASK_ID.set(taskId);
    }

    /**
     * 获取栈深度
     * @return
     */
    public static int depth() {
        Deque<String> stack = NODE_STACK.get();
        return stack == null ? 0 : stack.size();
    }

    /**
     * 压栈: 进入一个节点：入栈
     * @param nodeId
     */
    public static void pushNode(String nodeId){
        Deque<String> stack = NODE_STACK.get();
        if (stack == null) {
            // 创建栈
            stack = new ArrayDeque<>();
            NODE_STACK.set(stack);
        }
        stack.push(nodeId);
    }

    /**
     * 出栈: 离开一个节点：出栈
     */
    public static void popNode(){
        Deque<String> stack = NODE_STACK.get();
        if (stack == null || stack.isEmpty()) {
            return;
        }
        stack.pop();
        if (stack.isEmpty()) {
            // 栈为空，则移除栈
            NODE_STACK.remove();
        }
    }

    /**
     * 获取当前节点ID
     * @return
     */
    public static String currentNodeId() {
        Deque<String> stack = NODE_STACK.get();
        // 栈为空，则返回 null
        return stack == null ? null : stack.peek(); // peek() 获取栈顶元素，不删除栈顶元素
    }

    /**
     * 清空
     */
    public static void clear() {
       TRACE_ID.remove();
       TASK_ID.remove();
       NODE_STACK.remove();
    }


}
