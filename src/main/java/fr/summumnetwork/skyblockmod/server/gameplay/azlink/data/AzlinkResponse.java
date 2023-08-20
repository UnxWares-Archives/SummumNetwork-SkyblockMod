package fr.summumnetwork.skyblockmod.server.gameplay.azlink.data;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;

import java.util.List;
import java.util.Map;

public class AzlinkResponse {

    private final Map<String, List<String>> commands;
    private final List<AzlinkUserInfo> users;

    public AzlinkResponse(Map<String, List<String>> commands) {
        this.commands = Maps.newHashMap();
        this.users = Lists.newArrayList();
        this.commands.putAll(commands);
    }

    public Map<String, List<String>> getCommands() {
        return this.commands;
    }

    public List<AzlinkUserInfo> getUsers() {
        return users;
    }

    public static class AzlinkUserInfo {

        private final int id;
        private final String name;
        private double money;

        public AzlinkUserInfo(int id, String name, double money) {
            this.id = id;
            this.name = name;
            this.money = money;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public void setMoney(double money) {
            this.money = money;
        }

        public double getMoney() {
            return money;
        }
    }
}
