package ru.gappro.egj;

import javassist.compiler.ast.Member;
import org.reflections.scanners.SubTypesScanner;
import org.reflections.util.ConfigurationBuilder;
import org.reflections.util.FilterBuilder;
import ru.gappro.egj.entity.PlayerEntity;
import ru.gappro.egj.entity.Specifications;
import org.reflections.Reflections;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Set;

import static org.reflections.scanners.Scanners.*;

public class GameHandler {
    public static PlayerEntity player_entity;

    public static void startGame(String name, Specifications specifications) {
        player_entity = new PlayerEntity(name, specifications);
        step();
    }

    public static void step() {
        try {
            Reflections reflections = new Reflections(new ConfigurationBuilder()
                    .forPackages("ru.gappro.egj")
                    .setScanners(MethodsAnnotated));
            Set<Method> resources = reflections.get(MethodsAnnotated.with(GameStep.class).as(Method.class));
            Method[] stepMethod = resources.toArray(new Method[0]);
            for (Method method : stepMethod) {
                switch (method.getAnnotation(GameStep.class).value()) {
                    case STEP ->
                        method.invoke(null);
                    case BATTLE ->
                        method.invoke(method.getClass(), player_entity);
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
