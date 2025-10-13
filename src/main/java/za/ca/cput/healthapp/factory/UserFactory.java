package za.ca.cput.healthapp.factory;

import za.ca.cput.healthapp.domain.Gender;
import za.ca.cput.healthapp.domain.User;
import za.ca.cput.healthapp.util.Helper;

public class UserFactory {
    public static User createUser(String id, String username, String email, String passwordHash,
                                  int age, String gender, double height, double weight, String themePreference) {

        if (Helper.isNullOrEmpty(id) || Helper.isNullOrEmpty(username) ||
                !Helper.isValidEmail(email) || !Helper.isPasswordHashValid(passwordHash)) {
            return null;
        }

        if (!Helper.isPositiveInt(age) || !Helper.isPositiveNumber(height) || !Helper.isPositiveNumber(weight)) {
            return null;
        }

        return new User.Builder()
                .setId(id)
                .setUsername(username)
                .setEmail(email)
                .setPasswordHash(passwordHash)
                .setAge(age)
                .setGender(gender)
                .setHeight(height)
                .setWeight(weight)
                .setThemePreference(themePreference)
                .build();
    }
}
