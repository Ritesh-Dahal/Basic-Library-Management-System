import java.io.Serializable;
import java.time.LocalDate;

public class DateManagement implements Serializable {
    private LocalDate approvedDate;
    private LocalDate expireDate;

    public DateManagement(LocalDate approvedDate, LocalDate expireDate) {
        this.approvedDate = approvedDate;
        this.expireDate = expireDate;
    }

    public LocalDate getApprovedDate() {
        return approvedDate;
    }

    public void setApprovedDate(LocalDate approvedDate) {
        this.approvedDate = approvedDate;
    }

    public LocalDate getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(LocalDate expireDate) {
        this.expireDate = expireDate;
    }
}
