import jakarta.servlet.Filter;
import jakarta.servlet.Filter.chain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServeletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.servlet.http.HttpServletResponse;
public class LoggingFilter implement Filter {
    private final Logger logger=LoggerFactoryr.getLogger(LoggingFilter.class);

    @Override
    public void doFilter(ServletRequest request,ServletResponse response,FilterChain chain)throws IOException, ServeletException{

        logger.info("Request: "+request.getMethod()+ " "+request.getRequestURL());

        chain.doFilter(request,response);

        logger.info("Response: "+response.getStatus());
    }
}