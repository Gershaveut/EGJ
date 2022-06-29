package ru.gappro.egj;

import org.reflections.util.ConfigurationBuilder;
import ru.gappro.egj.entity.Entity;
import ru.gappro.egj.entity.PlayerEntity;
import org.reflections.Reflections;

import java.lang.reflect.Method;
import java.util.Set;

import static org.reflections.scanners.Scanners.*;

public class GameHandler {
    public static PlayerEntity playerEntity;
    public static Entity сurrentEntity;

    public static void startGame(PlayerEntity playerEntity) {
        GameHandler.playerEntity = playerEntity;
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
                        method.invoke(method.getClass());
                    case BATTLE ->
                        method.invoke(method.getClass(), playerEntity);
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
