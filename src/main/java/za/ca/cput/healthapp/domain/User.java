package za.ca.cput.healthapp.domain;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name = "user")
@Getter
@Setter
@NoArgsConstructor(force = true)
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private final String id;
    private final String username;
    private final String email;
    private final String passwordHash;
    private final int age;
    private final String gender;
    private final double height;
    private final double weight;
    private final String themePreference;

    private User(Builder builder) {
        this.id = builder.id;
        this.username = builder.username;
        this.email = builder.email;
        this.passwordHash = builder.passwordHash;
        this.age = builder.age;
        this.gender = builder.gender;
        this.height = builder.height;
        this.weight = builder.weight;
        this.themePreference = builder.themePreference;
    }

    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public double getHeight() { return height; }
    public double getWeight() { return weight; }
    public String getThemePreference() { return themePreference; }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", height=" + height +
                ", weight=" + weight +
                ", themePreference='" + themePreference + '\'' +
                '}';
    }

    public static class Builder {
        private String id;
        private String username;
        private String email;
        private String passwordHash;
        private int age;
        private String gender;
        private double height;
        private double weight;
        private String themePreference;

        public Builder setId(String id) { this.id = id; return this; }
        public Builder setUsername(String username) { this.username = username; return this; }
        public Builder setEmail(String email) { this.email = email; return this; }
        public Builder setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; return this; }
        public Builder setAge(int age) { this.age = age; return this; }
        public Builder setGender(String gender) { this.gender = gender; return this; }
        public Builder setHeight(double height) { this.height = height; return this; }
        public Builder setWeight(double weight) { this.weight = weight; return this; }
        public Builder setThemePreference(String themePreference) { this.themePreference = themePreference; return this; }

        public Builder copy(User user) {
            this.id = user.id;
            this.username = user.username;
            this.email = user.email;
            this.passwordHash = user.passwordHash;
            this.age = user.age;
            this.gender = user.gender;
            this.height = user.height;
            this.weight = user.weight;
            this.themePreference = user.themePreference;
            return this;
        }

        public User build() { return new User(this); }
    }
}
