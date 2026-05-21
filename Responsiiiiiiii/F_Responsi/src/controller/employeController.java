/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author Lab Informatika
 */
import model.EmployeeDAO;
import model.EmployeeDAOInterface;
import model.EmployeeView;
import View.EmployeeView;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class employeController {
    private final EmployeeView view;
    private final EmployeeDAOInterface dao;
    private List<EmployeeModel> dataList;
    
    public employeControllerr(EmployeeView view){
        this.view = view;
        this.dao = new EmployeeDAO();
        attachListeners();
        loadTable();
    }



            




}
