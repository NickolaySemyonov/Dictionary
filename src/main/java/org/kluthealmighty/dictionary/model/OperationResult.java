package org.kluthealmighty.dictionary.model;

public class OperationResult<T> {
    private final boolean isSuccess;
    private final T value;
    private final String errorMessage;

    private OperationResult(boolean isSuccess, T value, String errorMessage) {
        this.isSuccess = isSuccess;
        this.value = value;
        this.errorMessage = errorMessage;
    }

    public static <T> OperationResult<T> success(T value) {
        return new OperationResult<>(true, value, null);
    }

    // for void-type operations
    public static <T> OperationResult<T> success() {
        return new OperationResult<>(true, null, null);
    }

    public static <T> OperationResult<T> failure(String errorMessage) {
        return new OperationResult<>(false, null, errorMessage);
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public T getValue() {
        return value;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
