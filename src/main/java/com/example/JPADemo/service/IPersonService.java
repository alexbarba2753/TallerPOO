package com.example.JPADemo.service;

import com.example.JPADemo.model.Person;

import java.util.List;

public interface IPersonService {
    //Método para crear a todas las personas
    public List<Person> getPersons();

    //Método para traer una persona en específico
    public Person findPerson(Long id);

    //Método para guardar personas
    public void savePerson(Person person);

    //Método para eliminar personas
    public void deletePerson(Long id);

    //Método para actualizar personas
    public Person updatePerson(Long id, Person datosNuevos);
}
