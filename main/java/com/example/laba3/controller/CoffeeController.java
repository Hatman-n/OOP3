package com.example.laba3.controller;

import com.example.laba3.entity.*;
import com.example.laba3.repository.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CoffeeController {
    @Autowired private DrinkRepository drinkRepository;
    @Autowired private CoffeeRepository coffeeRepository;
    @Autowired private TeaRepository teaRepository;
    @Autowired private MilkRepository milkRepository;
    @Autowired private EspressoRepository espressoRepository;
    @Autowired private SyrupRepository syrupRepository;
    @Autowired private TeaTypeRepository teaTypeRepository;
    @Autowired private StrengthRepository strengthRepository;
    @Autowired private OrderRepository orderRepository;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("drinks", drinkRepository.findAll());
        return "index";
    }

    @GetMapping("/coffee/new")
    public String newCoffeeForm(Model model) {
        model.addAttribute("coffee", new Coffee());
        model.addAttribute("milks", milkRepository.findAll());
        model.addAttribute("espressos", espressoRepository.findAll());
        model.addAttribute("syrups", syrupRepository.findAll());
        model.addAttribute("isEdit", false);
        return "coffee-form";
    }

    @PostMapping("/coffee/save")
    public String saveCoffee(@RequestParam(required = false) Long id,
                             @RequestParam String size,
                             @RequestParam String temperature,
                             @RequestParam String place,
                             @RequestParam Long milkId,
                             @RequestParam Long espressoId,
                             @RequestParam(required = false) Long syrupId,
                             RedirectAttributes ra) {
        Milk milk = milkRepository.findById(milkId).orElse(null);
        Espresso espresso = espressoRepository.findById(espressoId).orElse(null);
        Syrup syrup = syrupId != null ? syrupRepository.findById(syrupId).orElse(null) : null;
        
        Coffee coffee;
        if (id != null) {
            coffee = coffeeRepository.findById(id).orElse(new Coffee());
            coffee.setSize(size);
            coffee.setTemperature(temperature);
            coffee.setPlace(place);
            coffee.setMilk(milk);
            coffee.setEspresso(espresso);
            coffee.setSyrup(syrup);
        } else {
            coffee = new Coffee(size, temperature, place, milk, espresso, syrup);
        }
        
        coffeeRepository.save(coffee);
        ra.addFlashAttribute("message", id != null ? "Кофе изменен" : "Кофе добавлен");
        return "redirect:/";
    }

    @GetMapping("/coffee/duplicate/{id}")
    public String duplicateCoffee(@PathVariable Long id, RedirectAttributes ra) {
        Coffee original = coffeeRepository.findById(id).orElse(null);
        if (original != null) {
            Coffee copy = new Coffee(original);
            coffeeRepository.save(copy);
            ra.addFlashAttribute("message", "Кофе дублирован");
        }
        return "redirect:/";
    }

    @GetMapping("/coffee/edit/{id}")
    public String editCoffee(@PathVariable Long id, Model model) {
        Coffee coffee = coffeeRepository.findById(id).orElse(null);
        if (coffee == null) return "redirect:/";
        
        model.addAttribute("coffee", coffee);
        model.addAttribute("milks", milkRepository.findAll());
        model.addAttribute("espressos", espressoRepository.findAll());
        model.addAttribute("syrups", syrupRepository.findAll());
        model.addAttribute("isEdit", true);
        return "coffee-form";
    }

    @GetMapping("/tea/new")
    public String newTeaForm(Model model) {
        model.addAttribute("tea", new Tea());
        model.addAttribute("milks", milkRepository.findAll());
        model.addAttribute("teaTypes", teaTypeRepository.findAll());
        model.addAttribute("strengths", strengthRepository.findAll());
        model.addAttribute("isEdit", false);
        return "tea-form";
    }

    @PostMapping("/tea/save")
    public String saveTea(@RequestParam(required = false) Long id,
                          @RequestParam String size,
                          @RequestParam String temperature,
                          @RequestParam String place,
                          @RequestParam Long teaTypeId,
                          @RequestParam(required = false) Long milkId,
                          @RequestParam Long strengthId,
                          RedirectAttributes ra) {
        TeaType teaType = teaTypeRepository.findById(teaTypeId).orElse(null);
        Milk milk = milkId != null ? milkRepository.findById(milkId).orElse(null) : null;
        Strength strength = strengthRepository.findById(strengthId).orElse(null);
        
        Tea tea;
        if (id != null) {
            tea = teaRepository.findById(id).orElse(new Tea());
            tea.setSize(size);
            tea.setTemperature(temperature);
            tea.setPlace(place);
            tea.setTeaType(teaType);
            tea.setMilk(milk);
            tea.setStrength(strength);
        } else {
            tea = new Tea(size, temperature, place, teaType, milk, strength);
        }
        
        teaRepository.save(tea);
        ra.addFlashAttribute("message", id != null ? "Чай обновлен" : "Чай добавлен");
        return "redirect:/";
    }

    @GetMapping("/tea/duplicate/{id}")
    public String duplicateTea(@PathVariable Long id, RedirectAttributes ra) {
        Tea original = teaRepository.findById(id).orElse(null);
        if (original != null) {
            Tea copy = new Tea(original);
            teaRepository.save(copy);
            ra.addFlashAttribute("message", "Чай дублирован");
        }
        return "redirect:/";
    }

    @GetMapping("/tea/edit/{id}")
    public String editTea(@PathVariable Long id, Model model) {
        Tea tea = teaRepository.findById(id).orElse(null);
        if (tea == null) return "redirect:/";
        
        model.addAttribute("tea", tea);
        model.addAttribute("milks", milkRepository.findAll());
        model.addAttribute("teaTypes", teaTypeRepository.findAll());
        model.addAttribute("strengths", strengthRepository.findAll());
        model.addAttribute("isEdit", true);
        return "tea-form";
    }

    @GetMapping("/drink/delete/{id}")
    public String deleteDrink(@PathVariable Long id, RedirectAttributes ra) {
        drinkRepository.deleteById(id);
        ra.addFlashAttribute("message", "Напиток удален");
        return "redirect:/";
    }

    @GetMapping("/orders")
    public String ordersList(Model model) {
        model.addAttribute("orders", orderRepository.findAll());
        model.addAttribute("allDrinks", drinkRepository.findAll());
        return "orders";
    }

    @PostMapping("/order/create")
    public String createOrder(@RequestParam String customerName,
                              @RequestParam(required = false) String comment,
                              RedirectAttributes ra) {
        Order order = new Order(customerName, comment);
        orderRepository.save(order);
        ra.addFlashAttribute("message", "Заказ N" + order.getId() + " создан");
        return "redirect:/orders";
    }

    @GetMapping("/order/{orderId}/add/{drinkId}")
    public String addDrinkToOrder(@PathVariable Long orderId, 
                                  @PathVariable Long drinkId, 
                                  RedirectAttributes ra) {
        Order order = orderRepository.findById(orderId).orElse(null);
        Drink drink = drinkRepository.findById(drinkId).orElse(null);
        if (order != null && drink != null) {
            order.addDrink(drink);
            orderRepository.save(order);
            ra.addFlashAttribute("message", "Напиток добавлен в заказ N" + orderId);
        }
        return "redirect:/orders";
    }

    @GetMapping("/order/delete/{id}")
    public String deleteOrder(@PathVariable Long id, RedirectAttributes ra) {
        orderRepository.deleteById(id);
        ra.addFlashAttribute("message", "Заказ удален");
        return "redirect:/orders";
    }

    @GetMapping("/order/{id}")
    public String viewOrder(@PathVariable Long id, Model model) {
        Order order = orderRepository.findById(id).orElse(null);
        if (order == null) {
            return "redirect:/orders";
        }
        model.addAttribute("order", order);
        return "order-details";
    }

    @GetMapping("/drink/info/{id}")
    public String drinkInfo(@PathVariable Long id, Model model) {
        Drink drink = drinkRepository.findById(id).orElse(null);
        if (drink != null) {
            model.addAttribute("drinkInfo", drink.getInfo());
            model.addAttribute("drink", drink);
        }
        return "drink-info";
    }
}