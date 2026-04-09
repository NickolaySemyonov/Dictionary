package refactored.dictionary;

import refactored.model.OperationResult;

public interface Persistent {
    OperationResult<Void> saveToFile(String fileName);
    OperationResult<Void> readFromFile(String fileName);
}
