package com.example.fithaven;

import com.google.firebase.auth.FirebaseUser;

public class SessionManager {

    private static SessionManager instance;
    private String UserId;
    private String Nickname;

    private boolean IsLogged;
    private SessionManager() {}

    public static SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }

    public String GetCurrentUser()
    {
        return UserId;
    }

    public void SetCurrentUser(String user)
    {
        this.UserId = user;
    }

    public void RemoveCurrentUser()
    {
        this.UserId = null;
    }



    public void setLoggedIn(boolean status) {
        this.IsLogged = status;
    }




}
