package com.example.aop;

import com.example.aop.example.bean.IExampleBean;
import com.example.aop.example.model.Plant;
import com.example.aop.example.service.PlantService;
import com.example.aop.example.utils.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import java.util.List;

@SpringBootApplication
public class SpringAopApplication {

//    @Autowired
//    private IExampleBean bean;

    @Autowired
    private PlantService plantService;

    public static void main(String[] args) {
        SpringApplication.run(SpringAopApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onReady(){
        //bean.info();

        UserContext.setUsername("user");

        System.out.println(plantService.getPlantsCount());

        plantService.addPlant(new Plant("Роза","Цветок"));

        System.out.println(plantService.getPlantsCount());

        System.out.println(plantService.getPlantsByType("Цветок"));
        System.out.println(plantService.getPlantByName("Роза"));

        plantService.addPlants(List.of(new Plant("Кукуруза","Трава"),new Plant("Дуб","Дерево")));

        System.out.println(plantService.getPlantsCount());

        System.out.println(plantService.getPlantsByType("Трава"));
        System.out.println(plantService.getPlantByName("Кукуруза"));

    }

}
