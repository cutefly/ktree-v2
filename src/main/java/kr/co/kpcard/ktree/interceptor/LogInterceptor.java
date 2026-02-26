package kr.co.kpcard.ktree.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import org.slf4j.MDC;

@Slf4j
@Component
public class LogInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        if (handler instanceof HandlerMethod) {
            String requestURI = request.getRequestURI();
            String method = request.getMethod();
            String clientIp = getClientIp(request);
            MDC.put("client.ip", clientIp);

            request.setAttribute("startTime", System.currentTimeMillis());

            log.info("Request [{}] {} - IP: {}", method, requestURI, clientIp);
        }
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
            ModelAndView modelAndView) throws Exception {
        // Do nothing for now
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
            throws Exception {
        if (handler instanceof HandlerMethod) {
            String requestURI = request.getRequestURI();
            String method = request.getMethod();

            Long startTime = (Long) request.getAttribute("startTime");
            long endTime = System.currentTimeMillis();
            long executionTime = startTime != null ? endTime - startTime : 0;

            if (ex != null) {
                log.error("Response [{}] {} - Error: {} - Execution Time: {}ms", method,
                        requestURI,
                        ex.getMessage(), executionTime);
            } else {
                log.info("Response [{}] {} - Status: {} - Execution Time: {}ms", method,
                        requestURI,
                        response.getStatus(), executionTime);
            }
        }
        MDC.remove("client.ip");
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");

        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
}
