package com.hcl.hotel_booking_system.entity;

import com.hcl.hotel_booking_system.enums.ReservationStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="reservations", uniqueConstraints=@UniqueConstraint(name="uk_reservation_confirmation", columnNames="confirmation_number"))
public class Reservation {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="confirmation_number", nullable=false, unique=true, length=30) private String confirmationNumber;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="guest_id", nullable=false) private Guest guest;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="room_type_id", nullable=false) private RoomType roomType;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="rate_plan_id", nullable=false) private RatePlan ratePlan;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="room_id") private Room room;
    @Column(nullable=false) private LocalDate checkInDate;
    @Column(nullable=false) private LocalDate checkOutDate;
    @Column(nullable=false) private Integer adults;
    @Column(nullable=false) private Integer children = 0;
    @Column(nullable=false, precision=12, scale=2) private BigDecimal totalAmount;
    @Enumerated(EnumType.STRING) @Column(nullable=false, length=30) private ReservationStatus status;
    @Column(nullable=false) private LocalDateTime holdExpiresAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @PrePersist void onCreate(){ createdAt=LocalDateTime.now(); updatedAt=createdAt; }
    @PreUpdate void onUpdate(){ updatedAt=LocalDateTime.now(); }
    public Long getId(){return id;} public String getConfirmationNumber(){return confirmationNumber;} public void setConfirmationNumber(String v){confirmationNumber=v;}
    public Guest getGuest(){return guest;} public void setGuest(Guest v){guest=v;}
    public RoomType getRoomType(){return roomType;} public void setRoomType(RoomType v){roomType=v;}
    public RatePlan getRatePlan(){return ratePlan;} public void setRatePlan(RatePlan v){ratePlan=v;}
    public Room getRoom(){return room;} public void setRoom(Room v){room=v;}
    public LocalDate getCheckInDate(){return checkInDate;} public void setCheckInDate(LocalDate v){checkInDate=v;}
    public LocalDate getCheckOutDate(){return checkOutDate;} public void setCheckOutDate(LocalDate v){checkOutDate=v;}
    public Integer getAdults(){return adults;} public void setAdults(Integer v){adults=v;}
    public Integer getChildren(){return children;} public void setChildren(Integer v){children=v;}
    public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal v){totalAmount=v;}
    public ReservationStatus getStatus(){return status;} public void setStatus(ReservationStatus v){status=v;}
    public LocalDateTime getHoldExpiresAt(){return holdExpiresAt;} public void setHoldExpiresAt(LocalDateTime v){holdExpiresAt=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
