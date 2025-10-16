package payload;

import java.time.OffsetDateTime;
import java.util.List;

public class ValidationErrorResponse {
    private String message;
    private int status;
    private OffsetDateTime timestamp;
    private List<FieldErrorDTO> errors;

    public ValidationErrorResponse() {}

    public ValidationErrorResponse(String message, int status, List<FieldErrorDTO> errors) {
        this.message = message;
        this.status = status;
        this.timestamp = OffsetDateTime.now();
        this.errors = errors;
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public OffsetDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(OffsetDateTime timestamp) { this.timestamp = timestamp; }

    public List<FieldErrorDTO> getErrors() { return errors; }
    public void setErrors(List<FieldErrorDTO> errors) { this.errors = errors; }

    public static class FieldErrorDTO {
        private String field;
        private String message;
        public FieldErrorDTO() {}
        public FieldErrorDTO(String field, String message) {
            this.field = field;
            this.message = message;
        }
        public String getField() { return field; }
        public void setField(String field) { this.field = field; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}

