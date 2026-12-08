package com.asystresources.demo.common.response;

/**
 * Type de retour identique pour tous les services.
 *
 * @param <T> type des données renvoyées
 */
public class ApiResponse<T> {

    private int status;
    private String message;
    private T data;

    public ApiResponse() {
    }

    public ApiResponse(int status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    /** Réponse 200 avec des données. */
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(200, "Succès", data);
    }

    /** Réponse 404 sans données. */
    public static <T> ApiResponse<T> notFound(String message) {
        return new ApiResponse<>(404, message, null);
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
