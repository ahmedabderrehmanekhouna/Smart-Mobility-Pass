package sn.smp.mobilitypassservice.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class MobilityPass {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    @Enumerated(EnumType.STRING) private PassType passType;
    private LocalDate creationDate;
    private LocalDate expirationDate;
    private BigDecimal price;
    @Enumerated(EnumType.STRING) private PassStatus status;

    protected MobilityPass() {}

    public MobilityPass(Long userId, PassType passType, int validity, BigDecimal price) {
        this.userId = userId;
        this.passType = passType;
        this.creationDate = LocalDate.now();
        this.expirationDate = creationDate.plusDays(validity);
        this.price = price;
        this.status = PassStatus.ACTIVE;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public PassType getPassType() { return passType; }
    public LocalDate getCreationDate() { return creationDate; }
    public LocalDate getExpirationDate() { return expirationDate; }
    public BigDecimal getPrice() { return price; }
    public PassStatus getStatus() { return status; }
    public void setStatus(PassStatus status) { this.status = status; }
}
