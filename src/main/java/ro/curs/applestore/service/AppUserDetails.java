package ro.curs.applestore.service;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

public class AppUserDetails extends User {
    private final String fullName;

    public AppUserDetails(String email, String password, boolean enabled,
                          Collection<?extends GrantedAuthority> authorities,
                          String fullName){
        super(email, password, enabled, true, true, true, authorities);
        this.fullName = fullName;
    }
    public String getFullName() {
        return fullName;
    }
}
