package war.exception;

import jakarta.data.exceptions.OptimisticLockingFailureException;
import jakarta.ejb.EJBException;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.ValidationException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Feature;
import jakarta.ws.rs.core.FeatureContext;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jakarta.xml.bind.UnmarshalException;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.List;
import war.model.dto.ErrorMsg;

@Provider
public class GlobalExceptionHandler
    implements ExceptionMapper<Exception>, Feature
{

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
        new DateTimeFormatterBuilder().appendInstant(3).toFormatter();
    private static final List<String> INTERNAL_ERROR_DETAILS = List.of(
        "An internal server error occurred while processing the request"
    );

    @Override
    public boolean configure(FeatureContext context) {
        context.register(
            new ExceptionMapper<ValidationException>() {
                @Override
                public Response toResponse(ValidationException exception) {
                    return GlobalExceptionHandler.this.toResponse(exception);
                }
            }
        );
        context.register(
            new ExceptionMapper<UnmarshalException>() {
                @Override
                public Response toResponse(UnmarshalException exception) {
                    return GlobalExceptionHandler.this.toResponse(exception);
                }
            }
        );
        return true;
    }

    @Override
    public Response toResponse(Exception ex) {
        while (
            ex instanceof EJBException &&
            ex.getCause() instanceof Exception cause &&
            cause != ex
        ) {
            ex = cause;
        }

        if (ex instanceof WebApplicationException httpException) {
            Response original = httpException.getResponse();
            List<String> details;
            if (original.getStatus() >= 500) details = INTERNAL_ERROR_DETAILS;
            else {
                details =
                    httpException instanceof
                        HttpStatusException httpStatusException
                        ? httpStatusException.getDetails()
                        : List.of(
                              httpException.getMessage() == null
                                  ? original.getStatusInfo().getReasonPhrase()
                                  : httpException.getMessage()
                          );
            }
            return response(
                Status.fromStatusCode(original.getStatus()),
                details
            );
        }

        if (ex instanceof ConstraintViolationException violations) {
            List<String> details = violations
                .getConstraintViolations()
                .stream()
                .map(
                    violation ->
                        violation.getPropertyPath() +
                        ": " +
                        violation.getMessage()
                )
                .toList();
            return response(Status.BAD_REQUEST, details);
        }

        if (ex instanceof UnmarshalException e) {
            Throwable linkedCause = e.getLinkedException();
            String message =
                linkedCause != null && linkedCause.getMessage() != null
                    ? linkedCause.getMessage()
                    : e.getMessage();
            return response(
                Status.BAD_REQUEST,
                List.of(
                    message == null || message.isBlank()
                        ? "Invalid XML request body"
                        : message
                )
            );
        }

        if (ex instanceof OptimisticLockingFailureException) {
            return response(
                Status.CONFLICT,
                List.of(
                    "The resource was changed or deleted by another request"
                )
            );
        }
        return internalServerError(ex);
    }

    private static Response internalServerError(Exception exception) {
        return response(Status.INTERNAL_SERVER_ERROR, INTERNAL_ERROR_DETAILS);
    }

    private static Response response(Status status, List<String> details) {
        return Response.status(status)
            .type(MediaType.APPLICATION_XML_TYPE)
            .entity(
                new ErrorMsg(
                    status.getReasonPhrase(),
                    TIMESTAMP_FORMAT.format(Instant.now()),
                    details
                )
            )
            .build();
    }
}
