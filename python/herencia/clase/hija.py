from padre import Vehiculo  

class Automovil(Vehiculo):
    def __init__(self, fecha_fabricacion, vin_chasis, vin_motor, marca, modelo, precio):
        super().__init__(fecha_fabricacion, vin_chasis, vin_motor)
        self.marca = marca
        self.modelo = modelo
        self.precio = precio

    def get_marcar(self):
        return self.marca

    def get_modelo(self):
        return self.modelo

    def get_precio(self):
        return self.precio

    def mostrar_datos(self):
        print(f"🚗 Automóvil {self.marca} {self.modelo}")
        print(f"  Año de fabricación: {self.get_fecha_fabricacion()}")
        print(f"  VIN Chasis: {self.get_vin_chasis()}")
        print(f"  VIN Motor: {self.get_vin_motor()}")
        print(f"  Precio: ${self.get_precio():,.2f}")


auto = Automovil("2025", "CHS98765FORD", "MOT98765FORD", "ford", "explorer", 170000)
auto.mostrar_datos()
