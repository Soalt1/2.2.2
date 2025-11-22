//package web.controller;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ResponseBody;
//
//import javax.servlet.http.HttpServletRequest;
//
//@Controller
//public class DebugController {
//
//    @GetMapping("/debug")
//    @ResponseBody
//    public String debug(HttpServletRequest request) {
//        StringBuilder sb = new StringBuilder();
//        sb.append("=== DEBUG INFO ===<br>");
//        sb.append("Context Path: ").append(request.getContextPath()).append("<br>");
//        sb.append("Servlet Path: ").append(request.getServletPath()).append("<br>");
//        sb.append("Request URI: ").append(request.getRequestURI()).append("<br>");
//        sb.append("Server: ").append(request.getServerName()).append(":").append(request.getServerPort()).append("<br>");
//        return sb.toString();
//    }
//}