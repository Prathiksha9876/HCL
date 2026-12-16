package com.hcl.hotel_booking_system.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="folio_charges")
public class FolioCharge {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="reservation_id",nullable=false) private Reservation reservation;
 @Column(nullable=false,length=120) private String description;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal amount;
 private LocalDateTime chargedAt;
 @PrePersist void onCreate(){chargedAt=LocalDateTime.now();}
 public Long getId(){return id;} public Reservation getReservation(){return reservation;} public void setReservation(Reservation v){reservation=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;} public LocalDateTime getChargedAt(){return chargedAt;}
}
