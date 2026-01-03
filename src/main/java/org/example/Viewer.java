package org.example;

import java.util.Objects;

public class Viewer extends Person {
    private int age;

    public Viewer(String name, int age) {
        super(name);
        this.age = age;
    }

    public int getAge() { return age; }

    @Override
    public void introduce() {
        System.out.println("I am a viewer named " + getName() + ", I am " + age + " years old.");
    }

    @Override
    public String toString() {
        return "Viewer{name='" + getName() + "', age=" + age + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Viewer viewer)) return false;
        return age == viewer.age && Objects.equals(getName(), viewer.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), age);
    }
}
