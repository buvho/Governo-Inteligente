package gov.inteligente.model;
import java.time.LocalDate;
public class Expense {
    private int id;
    private LocalDate date;
    private String category;
    private String description;
    private double valor;

    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public double getValue() {
        return valor;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
