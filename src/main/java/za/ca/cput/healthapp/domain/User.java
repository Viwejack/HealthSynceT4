package za.ca.cput.healthapp.domain;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name = "user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 80)
    private String username;
    @Column(nullable = false, unique = true, length = 150)
    private String email;
    @Column(nullable = false, length = 128)
    private String passwordHash;

    private Integer age;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private Double height; // cm
    private Double weight; // kg
    private String themePreference; // e.g. light, dark

    protected User() {
        // JPA requires a default constructor
    }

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

    // ---- Computed Method ----
    public Double calculateBmi() {
        if (height == null || weight == null || height <= 0)
            return null;
        double meters = height / 100.0;
        return weight / (meters * meters);
    }

    // ---- Getters ----
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public Integer getAge() { return age; }
    public Gender getGender() { return gender; }
    public Double getHeight() { return height; }
    public Double getWeight() { return weight; }
    public String getThemePreference() { return themePreference; }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                ", height=" + height +
                ", weight=" + weight +
                ", themePreference='" + themePreference + '\'' +
                '}';
    }

    // ---- Builder Pattern ----
    public static class Builder {
        private Long id;
        private String username;
        private String email;
        private String passwordHash;
        private Integer age;
        private Gender gender;
        private Double height;
        private Double weight;
        private String themePreference;

        public Builder setId(Long id) {
            this.id = id;
            return this;
        }

        public Builder setUsername(String username) {
            this.username = username;
            return this;
        }

        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        public Builder setPasswordHash(String passwordHash) {
            this.passwordHash = passwordHash;
            return this;
        }

        public Builder setAge(Integer age) {
            this.age = age;
            return this;
        }

        public Builder setGender(Gender gender) {
            this.gender = gender;
            return this;
        }

        public Builder setHeight(Double height) {
            this.height = height;
            return this;
        }

        public Builder setWeight(Double weight) {
            this.weight = weight;
            return this;
        }

        public Builder setThemePreference(String themePreference) {
            this.themePreference = themePreference;
            return this;
        }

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

        public User build() {
            return new User(this);
        }
    }
}
