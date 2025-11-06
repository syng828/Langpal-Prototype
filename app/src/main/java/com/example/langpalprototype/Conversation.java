package com.example.langpalprototype;
public class Conversation {
    private String partnerName;
    private String lastMessage;
    private int profileImageRes; // drawable resource id

    public Conversation(String partnerName, String lastMessage, int profileImageRes) {
        this.partnerName = partnerName;
        this.lastMessage = lastMessage;
        this.profileImageRes = profileImageRes;
    }

    public String getPartnerName() { return partnerName; }
    public String getLastMessage() { return lastMessage; }
    public int getProfileImageRes() { return profileImageRes; }
}
