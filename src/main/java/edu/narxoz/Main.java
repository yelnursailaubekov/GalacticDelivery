package edu.narxoz;

import edu.narxoz.galactic.bodies.Planet;
import edu.narxoz.galactic.bodies.SpaceStation;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.Dispatcher;
import edu.narxoz.galactic.dispatcher.Result;
import edu.narxoz.galactic.drones.HeavyDrone;
import edu.narxoz.galactic.drones.LightDrone;
import edu.narxoz.galactic.task.DeliveryTask;

public class Main {
    public static void main(String[] args) {
        System.out.println("Galactic Demo");

        // Создаем объекты
        Planet earth = new Planet("Earth", 0, 0, "Nitrogen-Oxygen");
        SpaceStation moonStation = new SpaceStation("MoonBase", 30, 40, 1); // Дистанция будет 50 (правило треугольника 3-4-5)

        //дроны
        LightDrone speeder = new LightDrone("L-01", 50.0); // Макс вес 50кг
        HeavyDrone bigGuy = new HeavyDrone("H-99", 500.0); // Макс вес 500кг

        //груз
        Cargo heavyCargo = new Cargo(100.0, "Mining Equipment");

        Dispatcher dispatcher = new Dispatcher();

        //задача
        DeliveryTask task = new DeliveryTask(earth, moonStation, heavyCargo);

        //легкий дрон жасамау керек
        System.out.println("\nLight Drone");
        Result res1 = dispatcher.assignTask(task, speeder);
        System.out.println("Success: " + res1.ok());
        System.out.println("Reason: " + res1.reason());

        //тяж дрон
        System.out.println("\nHeavy Drone");
        Result res2 = dispatcher.assignTask(task, bigGuy);
        System.out.println("Success: " + res2.ok());
        if (res2.ok()) {
            System.out.println("Drone Status: " + bigGuy.getStatus());
            System.out.println("Task State: " + task.getState());

            System.out.println("Estimated Time: " + task.estimateTime() + " mins");
        }

        // --- Сценарий 3: Завершаем задачу ---
        System.out.println("\n--- Completing Task ---");
        Result res3 = dispatcher.completeTask(task);
        System.out.println("Success: " + res3.ok());
        System.out.println("Final Task State: " + task.getState());     // DONE
        System.out.println("Final Drone Status: " + bigGuy.getStatus()); // IDLE
    }
}