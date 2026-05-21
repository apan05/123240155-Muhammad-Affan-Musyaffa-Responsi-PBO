/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
import java.util.List;

public interface EmployeeDAOInterface {
    boolean insert(EmployeeModel employee);
    boolean update(EmployeeModel employee);
    boolean delete(int id);
    List<EmployeeModel> getAll();
    EmployeeModel getById(int id);
    
}
