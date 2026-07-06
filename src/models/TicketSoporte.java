package models;

public class TicketSoporte implements Comparable<TicketSoporte> {
  private String codigo;
  private String tecnico;
  private int prioridad;

  public TicketSoporte(String codigo, String tecnico, int prioridad) {
    this.codigo = codigo;
    this.tecnico = tecnico;
    this.prioridad = prioridad;
  }

  public String getCodigo() {
    return codigo;
  }

  public void setCodigo(String codigo) {
    this.codigo = codigo;
  }

  public String getTecnico() {
    return tecnico;
  }

  public void setTecnico(String tecnico) {
    this.tecnico = tecnico;
  }

  public int getPrioridad() {
    return prioridad;
  }

  public void setPrioridad(int prioridad) {
    this.prioridad = prioridad;
  }

  @Override
  public String toString() {
    return "TS [" + codigo + ", " + tecnico + ", " + prioridad + "]";
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((codigo == null) ? 0 : codigo.hashCode());
    result = prime * result + prioridad;
    return result;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (obj == null)
      return false;
    if (getClass() != obj.getClass())
      return false;
    TicketSoporte other = (TicketSoporte) obj;
    if (codigo == null) {
      if (other.codigo != null)
        return false;
    } else if (!codigo.equalsIgnoreCase(other.codigo))
      return false;
    if (prioridad != other.prioridad)
      return false;
    return true;
  }

  @Override
  public int compareTo(TicketSoporte o) {
    int compararEdad = Integer.compare(getPrioridad(), o.getPrioridad());
    if (compararEdad == 0) {
      return getTecnico().compareToIgnoreCase(o.getTecnico());
    }
    return 0;
  }

}
