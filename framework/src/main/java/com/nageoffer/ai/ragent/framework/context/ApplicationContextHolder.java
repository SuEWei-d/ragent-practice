package com.nageoffer.ai.ragent.framework.context;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.lang.annotation.Annotation;
import java.util.Map;

/**
 * 在非 Spring 类里取 Bean
 * 实现 ApplicationContextAware，static 持有容器对外暴露静态 getBean/getBeansOfType
 */
@Component
public class ApplicationContextHolder implements ApplicationContextAware {

    // 静态持有容器
    private static ApplicationContext CONTEXT;

    /**
     * 容器初始化时调用
     * @param applicationContext
     * @throws BeansException
     */
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        // 启动时 Spring 自动注入容器
        ApplicationContextHolder.CONTEXT = applicationContext;
    }

    /**
     * 获取 Bean
     * 静态方法，去任何地方都能调
     * @param clazz
     * @return
     * @param <T>
     */
    public static <T> T getBean(Class<T> clazz){
        return CONTEXT.getBean(clazz);
    }

    /**
     * 根据类型获取同类型的 Bean
     * 拿某类型的所有 Bean （注册表模式会用）
     * @param <T>
     */
    public static <T> Map<String, T> getBeansOfType(Class<T> clazz){
        return CONTEXT.getBeansOfType(clazz);
    }

    /**
     * 查找 Bean 上的注解
     * @param beanName
     * @param annotationType
     * @return
     * @param <A>
     */
    public static <A extends Annotation> A findAnnotationOnBean(String beanName, Class<A> annotationType){
        return CONTEXT.findAnnotationOnBean(beanName, annotationType);
    }

    /**
     * 获取 ApplicationContext
     * @return
     */
    public static ApplicationContext getInstance() {
        return CONTEXT;
    }

}
