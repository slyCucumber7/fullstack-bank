package com.example.userservice.common.config.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.filter.OncePerRequestFilter;

public abstract class PathExclusionFilter extends OncePerRequestFilter {

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException{

        // TODO: Remove this later; I temporarily disabled JWT checks
        return true;

//        var uri = request.getRequestURI();
//        /*
//            TODO: Inherit whitelist from application.yml
//         */
//        if(uri.contains("/swagger-ui") || uri.contains("/v3/api-docs") || uri.contains("/test")){
//            return true;
//        }
//        return false;
    }
}
