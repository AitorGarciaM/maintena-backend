package com.maintena.maintena_backend.Entities;
import  java.sql.Timestamp;

import com.maintena.maintena_backend.Enums.OrdPriority;
import com.maintena.maintena_backend.Enums.OrdState;
import com.maintena.maintena_backend.Enums.OrdType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Orders {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;
  
  @ManyToOne (fetch = FetchType.LAZY, optional = false)
  @JoinColumn (name = "equipment_id", nullable = false)
  private Equipment equipment;

  @Column (nullable = false)
  private String description;
  @Column (nullable = false)
  private OrdType type;
  @Column (nullable = false)
  private OrdPriority priority;
  @Column (name = "created_at", nullable = false)
  private Timestamp createdAt;
  @Column (nullable = false)
  private OrdState state = OrdState.PENDING;
  @Column (name = "completion_date", nullable = true)
  private Timestamp completionDate;
  @Column (name = "cancelation_date", nullable = true)
  private Timestamp cancelationDate;
  @Column (name = "cancelation_reason", nullable = true)
  private String cancelationReason;

  protected Orders() {

  }

  public Orders(String description, OrdType type, OrdPriority priority) {
    this.description = description;
    this.type = type;
    this.priority = priority;
  }

  @Override
  public String toString() {
    return String.format("Order[id=%s, equipment=%s, description=%s, type=%s, priority=%s, created at=%s, state=%s, completion date=%s, cancelation date=%s, cancelation reason=%s]",
      id, equipment.toString(), description, type, priority, createdAt, state, completionDate, cancelationDate, cancelationReason
    );
  }

  @PrePersist
  protected void onCreate() {
    this.createdAt = new Timestamp(System.currentTimeMillis());
    this.state = OrdState.PENDING;
  }

  // Getters.
  public Long getId() {
    return this.id;
  }

  public Equipment getEquipment() {
    return this.equipment;
  }

  public String getDescription() {
    return this.description;
  }

  public OrdType getType() {
    return this.type;
  }

  public OrdPriority getPriority() {
    return this.priority;
  }

  public Timestamp getCreatedAt() {
    return this.createdAt;
  }

  public OrdState getState() {
    return this.state;
  }

  public Timestamp getCompletionDate() {
    return this.completionDate;
  }

  public Timestamp getCancelationDate() {
    return this.cancelationDate;
  }

  public String getCancelationReason() {
    return this.cancelationReason;
  }

  // Setters.
  public void setEquipment(Equipment equipment) {
    this.equipment = equipment;
  }

  public void setDescription(String description) {
    this.description = description;
  }
  
  public void setType(OrdType type) {
    this.type = type;
  }

  public void setPriority(OrdPriority priority) {
    this.priority = priority;
  }

  public void setState(OrdState state) {
    this.state = state;
  }

  public void setCompletionDate(Timestamp completionDate) {
    this.completionDate = completionDate;
  }

  public void setCancelationDate(Timestamp cancelationDate) {
    this.cancelationDate = cancelationDate;
  }

  public void setCancelationReason(String cancelationReason) {
    this.cancelationReason = cancelationReason;
  }

  public void completeOrder() {
    if(this.completionDate == null) {
      this.completionDate = new Timestamp(System.currentTimeMillis());
    }
  }

  public void cancelOrder(String cancelationReason) {
    if(this.cancelationDate == null) {
      this.cancelationDate = new Timestamp(System.currentTimeMillis());
      this.cancelationReason = cancelationReason;
    }
  }
}
