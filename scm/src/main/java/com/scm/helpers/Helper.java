package com.scm.helpers;

import java.security.Principal;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;

public class Helper {

    public static String getEmailOfLoggedInUser(Authentication authentication){



        //How to get the email -- if user is logged in with email and password

        if(authentication instanceof OAuth2AuthenticationToken){
            var oauth2AuthenticationToken = (OAuth2AuthenticationToken)authentication;
            var clientId = oauth2AuthenticationToken.getAuthorizedClientRegistrationId();

            var oauth2User = (OAuth2User) authentication.getPrincipal();
            String username = "";

            if(clientId.equalsIgnoreCase("google")){
                // with google
                System.out.println("USER LOGGED WITH GOOGLE");

                username = oauth2User.getAttribute("email").toString();


            }else if(clientId.equalsIgnoreCase("github")){
                 // with github

                 System.out.println("USER LOGGED WITH GITHUB");

                 username = oauth2User.getAttribute("email") != null ?
                     oauth2User.getAttribute("email").toString() :
                     oauth2User.getAttribute("login").toString()+"@gmail.com";
            } 
            return username;

        }else{
            System.out.println("USER LOGGED WITH LOGIN FORM");
            return authentication.getName();
        }
    }


    public static String getLinkForEmailVerification(String emailToken){
        String link = "http://localhost:8080/auth/verify-email?token=" + emailToken;

        return link;
    }

}
