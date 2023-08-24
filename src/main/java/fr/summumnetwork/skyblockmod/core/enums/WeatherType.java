package fr.summumnetwork.skyblockmod.core.enums;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;

public enum WeatherType {

    CLEAR(0, new TranslationTextComponent("weather.skyblockmod.clear")),
    RAINY(1, new TranslationTextComponent("weather.skyblockmod.rainy")),
    THUNDERING(2, new TranslationTextComponent("weather.skyblockmod.thundering")),
    ;

    private final int id;
    private final ITextComponent textComponent;

    WeatherType(int id, ITextComponent textComponent) {
        this.id = id;
        this.textComponent = textComponent;
    }

    public int getId() {
        return id;
    }

    public ITextComponent getTextComponent() {
        return textComponent;
    }

    public static WeatherType getById(int id) {
        for (WeatherType v : values()) {
            if (v.getId() == id) return  v;
        }
        return null;
    }
}
