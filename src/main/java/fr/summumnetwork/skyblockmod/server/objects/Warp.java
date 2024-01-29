package fr.summumnetwork.skyblockmod.server.objects;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

public class Warp {

    private String id;
    private String name;
    private ResourceLocation dimension;
    private Vector3d position;
    private Vector2f rotation;

    public Warp() {
    }

    public Warp(String id, String name, ResourceLocation dimension, Vector3d position, Vector2f rotation) {
        this.id = id;
        this.name = name;
        this.dimension = dimension;
        this.position = position;
        this.rotation = rotation;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ResourceLocation getDimension() {
        return dimension;
    }

    public void setDimension(ResourceLocation dimension) {
        this.dimension = dimension;
    }

    public Vector3d getPosition() {
        return position;
    }

    public void setPosition(Vector3d position) {
        this.position = position;
    }

    public Vector2f getRotation() {
        return rotation;
    }

    public void setRotation(Vector2f rotation) {
        this.rotation = rotation;
    }
}
