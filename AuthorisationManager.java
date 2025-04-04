//Centralised authorisation manager for the application
//pe79 Princess Chriscent Eshun
public class AuthorisationManager {
    private DBManager dbManager;

    public AuthorisationManager(DBManager dbManager) {
        this.dbManager = dbManager;
    }

    public boolean isAuthorised(String username, String requiredRole) {
        String actualRole = dbManager.getUserRole(username);
        return actualRole != null && actualRole.equalsIgnoreCase(requiredRole);
    }

    public boolean isAnyOf(String username, String... allowedRoles) {
        String actualRole = dbManager.getUserRole(username);
        if (actualRole == null) return false;
        for (String role : allowedRoles) {
            if (actualRole.equalsIgnoreCase(role)) return true;
        }
        return false;
    }
}
