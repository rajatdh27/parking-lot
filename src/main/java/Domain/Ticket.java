package Domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private UUID id;
    private UUID vehicleID;
    private UUID slotID;
    private LocalDateTime entryTime;
    private boolean isActive;

    public Ticket(UUID vehicleID, UUID slotID){
        this.id=UUID.randomUUID();
        this.vehicleID=vehicleID;
        this.slotID=slotID;
        this.entryTime=LocalDateTime.now();
        this.isActive=true;
    }

    public UUID getId() {
        return id;
    }

    public UUID getVehicleID() {
        return vehicleID;
    }

    public UUID getSlotID() {
        return slotID;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public boolean isActive() {
        return isActive;
    }

    public void deactivate(){
        this.isActive=false;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", vehicleID=" + vehicleID +
                ", slotID=" + slotID +
                ", entryTime=" + entryTime +
                ", isActive=" + isActive +
                '}';
    }
}
