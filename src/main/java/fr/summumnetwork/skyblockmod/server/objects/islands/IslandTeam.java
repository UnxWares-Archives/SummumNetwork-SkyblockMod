package fr.summumnetwork.skyblockmod.server.objects.islands;

import fr.summumnetwork.skyblockmod.server.objects.players.PlayerSkyblockProfile;

import java.util.*;

public class IslandTeam {

    private String name;
    private int maxMembers;
    private PlayerSkyblockProfile owner;
    private Map<PlayerSkyblockProfile, Set<Permission>> memberPermissions;
    private List<PlayerSkyblockProfile> members;

    public IslandTeam(int maxMembers, PlayerSkyblockProfile owner) {
        this.name = owner.getOwner().getName() + "'s Island.";
        this.maxMembers = maxMembers;
        this.owner = owner;
        this.members = new ArrayList<>();
        this.memberPermissions = new HashMap<>();
        members.add(owner);
        memberPermissions.put(owner, EnumSet.allOf(Permission.class)); // add all permission to owner
    }

    public String getName() {
        return name;
    }

    public int getMaxMembers() {
        return maxMembers;
    }

    public PlayerSkyblockProfile getOwner() {
        return owner;
    }

    public List<PlayerSkyblockProfile> getMembers() {
        return members;
    }

    public boolean addMember(PlayerSkyblockProfile member) {
        if (members.size() < maxMembers) {
            members.add(member);
            memberPermissions.put(member, EnumSet.noneOf(Permission.class));
            return true;
        } else {
            return false;
        }
    }

    public boolean removeMember(PlayerSkyblockProfile member) {
        if (member.equals(owner)) {
            return false;
        } else {
            members.remove(member);
            memberPermissions.remove(member);
            return true;
        }
    }

    public Set<Permission> getPermissions(Member member) {
        return memberPermissions.getOrDefault(member, Collections.emptySet());
    }

    public void setPermissions(PlayerSkyblockProfile member, Set<Permission> permissions) {
        memberPermissions.put(member, permissions);
    }

    public static class Member {
        private String playerName;

        public Member(String playerName) {
            this.playerName = playerName;
        }

        public String getPlayerName() {
            return playerName;
        }
    }

    public enum Permission {
        ADMIN
    }
}
