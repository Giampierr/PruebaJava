class Alumno{
  private String nombre;
  private String apellido;
  private int edad;

  public Alumno(String nombre, String apellido, int edad) {
    this.nombre = nombre;
    this.apellido = apellido;
    this.edad = edad;
  }
  public String mostrarDatos(){
    return String.format("Nombre :%s\nApellido :%s\nEdad :%s",nombre,apellido,edad);

  }
}//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
  System.out.println("Hola Git con Java");
  Alumno a=new Alumno("Angelo","Melo",26);
  System.out.println(a.mostrarDatos());
}
