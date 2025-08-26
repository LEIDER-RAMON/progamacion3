/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class Automovil extends Vehiculo {
    private String marca;
    private String modelo;
    private double precio;

    public Automovil(String fechaFabricacion, String vinChasis, String vinMotor,
                     String marca, String modelo, double precio) {
        super(fechaFabricacion, vinChasis, vinMotor);
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
    }

    public void mostrarDatos() {
        System.out.println("Fecha Fabricación: " + getFechaFabricacion());
        System.out.println("VIN Chasis: " + getVinChasis());
        System.out.println("VIN Motor: " + getVinMotor());
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Precio: $" + precio);
    }
}


