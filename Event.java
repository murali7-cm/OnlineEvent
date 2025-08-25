package event;

import java.util.ArrayList;
import java.util.HashMap;

public class Event {
    private String eventId;
    private String eventName;
    private ArrayList<String> registeredParticipantIds;
    private HashMap<String, String> participantDetails; // participantId -> participantName
    
    public Event(String eventId, String eventName) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.registeredParticipantIds = new ArrayList<>();
        this.participantDetails = new HashMap<>();
    }
    
 
    public String getEventId() {
        return eventId;
    }
    
    public String getEventName() {
        return eventName;
    }
   
    

    
    public boolean registerParticipant(String participantId, String participantName) {
        if (isFull()) {
            return false;
        }
        
        if (!registeredParticipantIds.contains(participantId)) {
            registeredParticipantIds.add(participantId);
            participantDetails.put(participantId, participantName);
            return true;
        }
        return false; 
        }
    
    public boolean unregisterParticipant(String participantId) {
        if (registeredParticipantIds.contains(participantId)) {
            registeredParticipantIds.remove(participantId);
            participantDetails.remove(participantId);
            return true;
        }
        return false;
    }
    
    
    public ArrayList<String> getRegisteredParticipantIds() {
        return new ArrayList<>(registeredParticipantIds);
    }
    
    public HashMap<String, String> getParticipantDetails() {
        return new HashMap<>(participantDetails);
    }
    
    @Override
    public String toString() {
        return "Event ID: " + eventId + 
               ", Name: " + eventName;
               
}

	public boolean isFull() {
		// TODO Auto-generated method stub
		return false;
	}
}

