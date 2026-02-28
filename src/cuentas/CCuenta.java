package cuentas;

/**
 * Clase que representa una cuenta bancaria.
 * Permite realizar operaciones de ingreso, retirada y consulta del saldo.
 */

public class CCuenta {

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the cuenta
     */
    public String getCuenta() {
        return cuenta;
    }

    /**
     * @return the saldo
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * @return the tipoInterés
     */
    public double getTipoInterés() {
        return tipoInterés;
    }

    /**
     * @param tipoInterés the tipoInterés to set
     */
    public void setTipoInterés(double tipoInterés) {
        this.tipoInterés = tipoInterés;
    }

    private String nombre;
    private String cuenta;
    private double saldo;
    private double tipoInterés;
    
    public CCuenta(){
    }
/**
 * Constructor de la clase CCuenta.
 *
 * @param nom Nombre del titular de la cuenta.
 * @param cue Número de la cuenta bancaria.
 * @param sal Saldo inicial de la cuenta.
 * @param tipo Tipo de interes aplicado a la cuenta.
 */
    public CCuenta(String nom, String cue, double sal, double tipo)
    {
        this.nombre=nom;
        this.cuenta=cue;
        this.saldo=sal;
    }
    
/**
 * Devuelve el saldo actual de la cuenta.
 *
 * @return saldo actual.
 */
    
    public double estado()
    {
        return getSaldo();
    }

/**
 * Permite ingresar una cantidad
 *
 * @param cantidad Cantidad a ingresar
 * @throws Exception Si la cantidad es negativa
 */
    
    public void ingresar(double cantidad) throws Exception
    {
        if (cantidad<0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = getSaldo() + cantidad;
    }
    
  /**
 * Permite retirar una cantidad
 * 
 *@param cantidad Cantidad a retirar
 * @throws Exception Si la cantidad es inválida o no hay suficiente saldo
 */  

    public void retirar(double cantidad) throws Exception
    {
        if (cantidad <= 0)
            throw new Exception ("No se puede retirar una cantidad negativa");
        if (estado()< cantidad)
            throw new Exception ("No se hay suficiente saldo");
        saldo = getSaldo() - cantidad;
    }
}
