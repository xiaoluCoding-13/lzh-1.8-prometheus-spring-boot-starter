package com.lzh.prometheus.anno;

import java.lang.annotation.*;

/**
 * @author zhehen.lu
 * @date 2025/8/15 9:42
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD, ElementType.TYPE })
public @interface ExceptionListener {
    /**
     * 出错了找谁
     * @param
     * @return {@link String}
     * @date 2025/8/15 9:42
     * @author zhehen.lu
     */
    String value() default "";
}
