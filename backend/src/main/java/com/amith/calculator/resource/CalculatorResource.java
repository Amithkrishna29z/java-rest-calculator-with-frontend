package com.amith.calculator.resource;

import javax.annotation.processing.Generated;

import com.amith.calculator.model.CalculatorModel;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

/**
 * REST Resource (Controller) for the Calculator.
 * This class handles HTTP requests and maps them to the corresponding methods
 * in the model.
 * Base path: /calculator
 */
@Path("/calculator")
public class CalculatorResource {

    // Instance of the business logic model
    private CalculatorModel model = new CalculatorModel();

    /**
     * Handles addition requests.
     * Endpoint: GET /calculator/add?a={val}&b={val}
     * 
     * @param a first number
     * @param b second number
     * @return result of addition
     */
    @GET
    @Path("/add")
    @Produces(MediaType.TEXT_PLAIN)
    public double add(@QueryParam("a") double a, @QueryParam("b") double b) {
        return model.add(a, b);
    }

    /**
     * Handles subtraction requests.
     * Endpoint: GET /calculator/sub?a={val}&b={val}
     * 
     * @param a first number
     * @param b second number
     * @return result of subtraction
     */
    @GET
    @Path("/sub")
    @Produces(MediaType.TEXT_PLAIN)
    public double sub(@QueryParam("a") double a, @QueryParam("b") double b) {
        return model.sub(a, b);
    }

    /**
     * Handles multiplication requests.
     * Endpoint: GET /calculator/mul?a={val}&b={val}
     * 
     * @param a first number
     * @param b second number
     * @return result of multiplication
     */
    @GET
    @Path("/mul")
    @Produces(MediaType.TEXT_PLAIN)
    public double mul(@QueryParam("a") double a, @QueryParam("b") double b) {
        return model.mul(a, b);
    }

    /**
     * Handles division requests.
     * Endpoint: GET /calculator/div?a={val}&b={val}
     * 
     * @param a first number
     * @param b second number
     * @return result of division
     */
    @GET
    @Path("/div")
    @Produces(MediaType.TEXT_PLAIN)
    public double div(@QueryParam("a") double a, @QueryParam("b") double b) {
        return model.div(a, b);
    }

}
