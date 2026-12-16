package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import util.Util;

@Getter
@ToString
@EqualsAndHashCode
public class Department {
    @Getter
    private static int nextId = 1;
    private String departmentId;
    private String departmentName;

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            departmentId = String.format("D%02d", nextId);
            nextId++;
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }

    /**
     *  Checks that the name contains only English letters and spaces and is not blank.
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null) {
            return false;
        }
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        boolean hasLetter = false;
        for (int i = 0; i < departmentName.length(); i++) {
            char ch = departmentName.charAt(i);
            if (letters.indexOf(ch) != -1) {
                hasLetter = true;
            } else if (ch != ' ') {
                return false;
            }
        }
        return hasLetter;
    }

    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}
