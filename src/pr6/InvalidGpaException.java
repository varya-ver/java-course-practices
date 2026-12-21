package pr6;

// Создаем проверяемое (checked) исключение для нашего варианта
class InvalidGpaException extends Exception { //класс проверяемой ошибки //проверяемый, потом обработаем
    public InvalidGpaException(String message) {
        super(message); //передача текста родительскому классу
    }
}
