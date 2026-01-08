package com.hackerrank.sample.controller;

import com.hackerrank.sample.model.Model;
import com.hackerrank.sample.service.ModelService;

import java.util.ArrayList;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@RestController
public class ModelController {
    @Autowired
    private ModelService modelService;
 


    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "Default Java 21 Project Home Page";
    }

    @RequestMapping(value = "/model", method = RequestMethod.POST, consumes = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    public void createNewModel(@RequestBody @Valid Model model) {
        /* EN EL SERVICIO LA FUNCIÓN CREATE ESPERA EL OBJETO MODEL*/
      /*llamo al servicio le doy el model que vino en la petición */
        modelService.createModel(model);

    }

    @RequestMapping(value = "/erase", method = RequestMethod.DELETE)
    @ResponseStatus(HttpStatus.OK)
    public void deleteAllModels() {
        /* EN EL SERVICIO LLAMO A LA FUNCIÓN DELETEALLSMODELS */
        modelService.deleteAllModels();

    }

    @RequestMapping(value = "/model/{id}", method = RequestMethod.DELETE)
    @ResponseStatus(HttpStatus.OK)
    public void deleteModelById(@RequestParam Long id) {
        /*EN EL SERVICIO ESTA LA FUNCIÓN DELETEMODELBYID ESPERA EL ID QUE RECIBO COMO PARÁMETRO
        LLAMO A LA FUNCIÓN LE DOY EL ID */
        modelService.deleteModelById(id);
    }

    @RequestMapping(value = "/model", method = RequestMethod.GET)
    @ResponseStatus(HttpStatus.OK)
    public List<Model> getAllModels() {
        /* la lista esta en el servicio la funcion del service devuelve la lista */
        return modelService.getAllModels();
       /*  return List.of();*/
    }

    @RequestMapping(value = "/model/{id}", method = RequestMethod.GET)
    @ResponseStatus(HttpStatus.OK)
    public Model getModelById(Long id) {
        /* EN EL SERVICIO TENGO LA FUNCIÓN OBTENER MODELO POR ID */
        modelService.getModelById(id);
        return null;
    }
}
