
package com.example.auditlogging.context;

public class UserContext {

    private static final ThreadLocal<String> CURRENT_USER =
            ThreadLocal.withInitial(() -> "SYSTEM");

    public static void setCurrentUser(String username) {
        CURRENT_USER.set(username);
    }

    public static String getCurrentUser() {
        return CURRENT_USER.get();
    }

    public static void clear() {
        CURRENT_USER.remove();
    }
}
