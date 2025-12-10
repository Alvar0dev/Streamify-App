package com.example.myapplication;

import java.io.Serializable;
import java.util.Objects;

public class Platform implements Serializable {
    private final String id;
    private final String name;
    private final int logoResId;

    public Platform(String id, String name, int logoResId) {
        this.id = id;
        this.name = name;
        this.logoResId = logoResId;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getLogoResId() {
        return logoResId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Platform platform = (Platform) o;
        return logoResId == platform.logoResId &&
                id.equals(platform.id) &&
                name.equals(platform.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, logoResId);
    }
}
