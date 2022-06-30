package ru.gappro.egj;

import org.reflections.util.ConfigurationBuilder;
import ru.gappro.egj.entity.Entity;
import ru.gappro.egj.entity.Entitys;
import ru.gappro.egj.entity.PlayerEntity;
import org.reflections.Reflections;
import ru.gappro.egj.ui.GameUI;

import java.lang.reflect.Method;
import java.util.Set;

import static org.reflections.scanners.Scanners.*;

public class GameHandler {
    private static PlayerEntity playerEntity;
    private static Entity сurrentEntity;

    public static void startGame(PlayerEntity playerEntity) {
        GameHandler.playerEntity = playerEntity;
        сurrentEntity = spawnEntity();
        step(TypeStep.STEP);
    }

    public static PlayerEntity getPlayerEntity() {
        return playerEntity;
    }

    public static Entity getCurrentEntity() {
        return сurrentEntity;
    }

    private static Entity spawnEntity() {
        Entitys entitys = new Entitys();
        return entitys.getRandomEntity();
    }

    public static void attackPlayer() {

    }

    public static void attackStep() {
        сurrentEntity.removeHealth(playerEntity.getSpecifications().getPower());
        EGJ.ui.logAdd("Нанесёный урон: " + playerEntity.getSpecifications().getPower());
        playerEntity.removeHealth(сurrentEntity.getSpecifications().getPower());
        EGJ.ui.logAdd("Получиный урон: " + сurrentEntity.getSpecifications().getPower());
        step(TypeStep.BATTLE);
    }

    public static void step(TypeStep type) {
        if (сurrentEntity.getHealth() <= 0) {
            EGJ.ui.logAdd("Противник уничтожен: " + сurrentEntity.getName());
            сurrentEntity = spawnEntity();
        }
        if (playerEntity.getHealth() <= 0) {
            System.exit(0);
        }
        try {
            Reflections reflections = new Reflections(new ConfigurationBuilder()
                    .forPackages("ru.gappro.egj")
                    .setScanners(MethodsAnnotated));
            Set<Method> resources = reflections.get(MethodsAnnotated.with(GameStep.class).as(Method.class));
            Method[] stepMethod = resources.toArray(new Method[0]);
            for (Method method : stepMethod) {
                if (method.getAnnotation(GameStep.class).value() == type || method.getAnnotation(GameStep.class).value() == TypeStep.STEP) {
                        method.invoke(method.getClass());
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
