package event;

import java.util.ArrayList;
import java.util.List;

public class Participant {
    private String participantId;
    private String name;
    private String email;
    private String phone;
    private String TeamName;
    private ArrayList<String> registeredEvents;
    
    public Participant(String participantId, String name, String email, String phone,String TeamName) {
        this.participantId = participantId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.TeamName=TeamName;
        this.registeredEvents = new ArrayList<>();
    }
    
    public String getParticipantId() {
        return participantId;
    }
    
    public void setParticipantId(String participantId) {
        this.participantId = participantId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getTeamName() {
        return TeamName;
    }
    
    public void setTeamName(String TeamName) {
        this.TeamName = TeamName;
    }
    public ArrayList<String> getRegisteredEvents() {
        return registeredEvents;
    }
    
    // Method to register for an event
    public boolean registerForEvent(String eventName) {
        if (eventName != null && !eventName.trim().isEmpty()) {
            if (!registeredEvents.contains(eventName)) {
                registeredEvents.add(eventName);
                return true;
            }
        }
        return false;
    }
    
    // Method to unregister from an event
    public boolean unregisterFromEvent(String eventName) {
        if (registeredEvents.contains(eventName)) {
            registeredEvents.remove(eventName);
            return true;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "Participant ID: " + participantId + 
               ", Name: " + name + 
               ", Email: " + email + 
               ", Phone: " + phone + 
               ", TeamName: " + TeamName+
               ", Registered Events: " + registeredEvents.size();
    }
}

