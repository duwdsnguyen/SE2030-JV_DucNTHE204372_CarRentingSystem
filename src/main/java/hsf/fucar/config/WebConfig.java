package hsf.fucar.config;

import hsf.fucar.entity.account.Account;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new RoleInterceptor("Admin")).addPathPatterns("/admin/**");
        registry.addInterceptor(new RoleInterceptor("Customer")).addPathPatterns("/customer/**");
    }

    private record RoleInterceptor(String role) implements HandlerInterceptor {
        @Override
        public boolean preHandle(HttpServletRequest request,
                                 HttpServletResponse response,
                                 Object handler) throws Exception {
            Account account = (Account) request.getSession().getAttribute("account");
            if (account != null && role.equalsIgnoreCase(account.getRole())) {
                return true;
            }

            response.sendRedirect(request.getContextPath() + "/auth/login");
            return false;
        }
    }
}
