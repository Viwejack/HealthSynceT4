package za.ca.cput.healthapp.domain;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "food_items")
@Getter
@Setter
@AllArgsConstructor
@Builder
public class FoodItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private final String id;
    private final String name;
    private final double caloriesPerServing;
    private final double carbs;
    private final double protein;
    private final double fat;
    private final double sugar;
    private final ServingSizeType servingSizeType;

    private FoodItem(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.caloriesPerServing = builder.caloriesPerServing;
        this.carbs = builder.carbs;
        this.protein = builder.protein;
        this.fat = builder.fat;
        this.sugar = builder.sugar;
        this.servingSizeType = builder.servingSizeType;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getCaloriesPerServing() { return caloriesPerServing; }
    public double getCarbs() { return carbs; }
    public double getProtein() { return protein; }
    public double getFat() { return fat; }
    public double getSugar() { return sugar; }
    public ServingSizeType getServingSizeType() { return servingSizeType; }

    @Override
    public String toString() {
        return "FoodItem{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", caloriesPerServing=" + caloriesPerServing +
                ", carbs=" + carbs +
                ", protein=" + protein +
                ", fat=" + fat +
                ", sugar=" + sugar +
                ", servingSizeType=" + servingSizeType +
                '}';
    }

    public static class Builder {
        private String id;
        private String name;
        private double caloriesPerServing;
        private double carbs;
        private double protein;
        private double fat;
        private double sugar;
        private ServingSizeType servingSizeType;

        public Builder setId(String id) { this.id = id; return this; }
        public Builder setName(String name) { this.name = name; return this; }
        public Builder setCaloriesPerServing(double caloriesPerServing) { this.caloriesPerServing = caloriesPerServing; return this; }
        public Builder setCarbs(double carbs) { this.carbs = carbs; return this; }
        public Builder setProtein(double protein) { this.protein = protein; return this; }
        public Builder setFat(double fat) { this.fat = fat; return this; }
        public Builder setSugar(double sugar) { this.sugar = sugar; return this; }
        public Builder setServingSizeType(ServingSizeType servingSizeType) { this.servingSizeType = servingSizeType; return this; }

        public Builder copy(FoodItem item) {
            this.id = item.id;
            this.name = item.name;
            this.caloriesPerServing = item.caloriesPerServing;
            this.carbs = item.carbs;
            this.protein = item.protein;
            this.fat = item.fat;
            this.sugar = item.sugar;
            this.servingSizeType = item.servingSizeType;
            return this;
        }

        public FoodItem build() { return new FoodItem(this); }
    }
}
