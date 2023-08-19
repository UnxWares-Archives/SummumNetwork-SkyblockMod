package fr.summumnetwork.skyblockmod.server.gameplay.azlink.data;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.annotations.SerializedName;

public class AzlinkEditMoneyResult {

    @SerializedName("old_balance")
    private final double oldBalance;
    @SerializedName("new_balance")
    private final double newBalance;

    public AzlinkEditMoneyResult(double oldBalance, double newBalance) {
        this.oldBalance = oldBalance;
        this.newBalance = newBalance;
    }

    public double getOldBalance() {
        return oldBalance;
    }

    public double getNewBalance() {
        return newBalance;
    }

    public enum MoneyAction {
        ADD("add"),
        REMOVE("remove"),
        SET("set");

        private final String value;

        MoneyAction(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }
}
