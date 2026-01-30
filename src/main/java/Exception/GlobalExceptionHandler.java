package Exception;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AccountStatusException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleSecurityException(Exception ex) {
        // Debug: log exception class to understand what's being thrown
        ex.printStackTrace();

        ProblemDetail detail = null;

        if (ex instanceof BadCredentialsException || ex instanceof InternalAuthenticationServiceException) {
            detail = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(401), ex.getMessage());
            detail.setProperty("description", "The email or password is incorrect");
            return detail;
        }

        if (ex instanceof AccountStatusException) {
            detail = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(403), ex.getMessage());
            detail.setProperty("description", "The account is locked");
            return detail;
        }

        if (ex instanceof AccessDeniedException) {
            detail = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(403), ex.getMessage());
            detail.setProperty("description", "You are not authorized to access this resource");
            return detail;
        }

        if (ex instanceof SignatureException) {
            detail = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(401), ex.getMessage());
            detail.setProperty("description", "The JWT signature is invalid");
            return detail;
        }

        if (ex instanceof ExpiredJwtException) {
            detail = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(401), ex.getMessage());
            detail.setProperty("description", "The JWT token has expired");
            return detail;
        }

        if (ex instanceof MethodArgumentNotValidException validEx) {
            String errors = validEx.getBindingResult().getFieldErrors().stream()
                    .map(e -> e.getField() + ": " + e.getDefaultMessage())
                    .collect(Collectors.joining("; "));
            detail = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(400), "Validation failed");
            detail.setProperty("description", errors);
            return detail;
        }

        if (ex instanceof CustomResponseException custom) {
            detail = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(custom.getCode()), custom.getMessage());
            detail.setProperty("description", custom.getMessage());
            return detail;
        }

        // Default case
        detail = ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(500), ex.getMessage());
        detail.setProperty("description", "Unknown internal server error");
        return detail;
    }
}
