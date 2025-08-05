/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author habiy
 */
public class UserSession {
    private static Staff currentUser;

    public static Staff getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(Staff user) {
        currentUser = user;
    }

    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    public static void logout() {
        currentUser = null;
    }
}
