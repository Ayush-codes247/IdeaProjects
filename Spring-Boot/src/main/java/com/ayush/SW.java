package com.ayush;

import java.util.Objects;

public class SW {
    private Integer id;
    private String name;
    private String techStack;

    public SW(Integer id, String name, String techStack) {
        this.id = id;
        this.name = name;
        this.techStack = techStack;
    }

    public SW() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTechStack() {
        return techStack;
    }

    public void setTechStack(String techStack) {
        this.techStack = techStack;
    }

    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SW sw = (SW) o;
        return Objects.equals(id, sw.id) && Objects.equals(name, sw.name) && Objects.equals(techStack, sw.techStack);
    }

    public int hashCode() {
        return Objects.hash(id, name, techStack);
    }
    @Override
    public String toString() {
        return "SW{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", skills='" + techStack + '\'' +
                '}';
    }
}
