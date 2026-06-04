package com.example.laba3;

import com.example.laba3.entity.*;
import com.example.laba3.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

//этот файл заполнет базу данных начальными значениями

@SpringBootApplication //Объявление публичного класса
public class Laba3Application {
	@Autowired //пример инкапсуляции (он найдет и внедрит объект в микл)
	private MilkRepository milkRepository;
	@Autowired
	private EspressoRepository espressoRepository;
	@Autowired
	private SyrupRepository syrupRepository;
	@Autowired
	private TeaTypeRepository teaTypeRepository;
	@Autowired
	private StrengthRepository strengthRepository;
	public static void main(String[] args) { //точка входа в программу
		SpringApplication.run(Laba3Application.class, args);
	}//нужно что бы запустить приложение без создания экземпляра

	@Bean
	CommandLineRunner initDatabase() {
		return args -> { //лямда -краткая запись анонимного класса.
			//полиморфизм — мы работаем с интерфейсом, не зная конкретной реализации
			if (milkRepository.count() == 0) {
				milkRepository.save(createMilk("normal"));
				milkRepository.save(createMilk("lactose_free"));
				milkRepository.save(createMilk("almond"));
				milkRepository.save(createMilk("banana"));
			}
	
			if (espressoRepository.count() == 0) {
				espressoRepository.save(createEspresso("single"));
				espressoRepository.save(createEspresso("double"));
			}
			
			if (syrupRepository.count() == 0) {
				syrupRepository.save(createSyrup("raspberry"));
				syrupRepository.save(createSyrup("mint"));
				syrupRepository.save(createSyrup("coconut"));
				syrupRepository.save(createSyrup("strawberry"));
			}
		
			if (teaTypeRepository.count() == 0) {
				teaTypeRepository.save(createTeaType("black"));
				teaTypeRepository.save(createTeaType("green"));
				teaTypeRepository.save(createTeaType("red"));
			}

			if (strengthRepository.count() == 0) {
				strengthRepository.save(createStrength("light"));
				strengthRepository.save(createStrength("strong"));
			}		
			System.out.println("готово");
		};
	}


	//создает объект Milk, устанавливает имя и возвращает
	private Milk createMilk(String name) { 
		Milk m = new Milk(); 
		m.setName(name); 
		return m; 
	}
	
	private Espresso createEspresso(String name) { 
		Espresso e = new Espresso(); 
		e.setName(name); 
		return e; 
	}
	
	private Syrup createSyrup(String name) { 
		Syrup s = new Syrup(); 
		s.setName(name); 
		return s; 
	}
	
	private TeaType createTeaType(String name) { 
		TeaType t = new TeaType(); 
		t.setName(name); 
		return t; 
	}
	
	private Strength createStrength(String name) { 
		Strength s = new Strength(); 
		s.setName(name); 
		return s; 
	}
}

//mvn clean
//mvn spring-boot:run -DskipTests
//http://localhost:8080/