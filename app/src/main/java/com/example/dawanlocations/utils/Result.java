package com.example.dawanlocations.utils;

/**
 * Résultat simple pour transporter soit une donnée, soit une erreur.
 * (On évite ici les libs externes pour rester léger.)
 */
public abstract class Result<T> {

    // Constructeur protégé : on force l'utilisation des sous-classes Success/Error.
    protected Result() {}

    // Cas succès
    public static final class Success<T> extends Result<T> {
        private final T data;

        // Stocke la donnée récupérée.
        public Success(T data) {
            this.data = data;
        }

        // Renvoie la donnée.
        public T getData() {
            return data;
        }
    }

    // Cas erreur
    public static final class Error<T> extends Result<T> {
        private final Throwable error;

        // Stocke l'exception/erreur.
        public Error(Throwable error) {
            this.error = error;
        }

        // Renvoie l'erreur.
        public Throwable getError() {
            return error;
        }
    }
}
