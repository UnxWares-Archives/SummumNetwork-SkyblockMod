package fr.summumnetwork.skyblockmod.server.objects;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

public class AFKLocation {

    private String id;
    private ResourceLocation dimension;
    private Vector3d position;
    private Vector2f rotation;

    public AFKLocation() {
    }

    public AFKLocation(String id, ResourceLocation dimension, Vector3d position, Vector2f rotation) {
        this.id = id;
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
