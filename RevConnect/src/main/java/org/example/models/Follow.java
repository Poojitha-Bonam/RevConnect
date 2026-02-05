package org.example.models;

public class Follow {
    private int followId;
    private int followerId;
    private int followingId;

    public int getFollowId() { return followId; }
    public void setFollowId(int followId) { this.followId = followId; }

    public int getFollowerId() { return followerId; }
    public void setFollowerId(int followerId) { this.followerId = followerId; }

    public int getFollowingId() { return followingId; }
    public void setFollowingId(int followingId) { this.followingId = followingId; }
}
