package fr.summumnetwork.skyblockmod.common.commands;

import com.google.common.collect.Lists;

import javax.annotation.Nullable;
import java.util.ArrayList;

public enum CommandParameters {

    STRING(Lists.newArrayList("string")),
    INT(Lists.newArrayList("int")),
    FLOAT(Lists.newArrayList("float")),
    PLAYER(Lists.newArrayList("player"));

    ArrayList<String> choices;

    CommandParameters(ArrayList<String> choices) {
        this.choices = choices;
    }

    public ArrayList<String> getChoices() {
        return choices;
    }
}
