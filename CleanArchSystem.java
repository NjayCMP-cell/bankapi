import java.util.ArrayList;
import java.util.List;

public class CleanArchSystem {
    static class NotFoundException extends RuntimeException {
        NotFoundException(String message) {
            super(message);
        }

    }
    static class InvalidDataException extends RuntimeException {
        InvalidDataException(String message) {
            super(message);

        }
    }
    static class Repository<T> {
        private List<T> storage = new ArrayList<>();

        void save(T item) {
            storage.add(item);

        }
        T findById(int index) {
            if (index >= storage.size()) {
                throw new NotFoundException("Item not found at index: " + index);
            } else { return storage.get(index);

            }
        }

        List<T> findAll(){
            return storage;
        }

        void validate(String value) {
            if (value == null || value.isEmpty()) {
                throw new InvalidDataException("Value cannot be null or empty");
            }
        }
    }
    public static void main(String[] args) {
        Repository<String> repo = new Repository<>();
        repo.save("Nelson");
        repo.save("Jackson");
        repo.save("Ekene");

        repo.findAll().stream().forEach(System.out::println);

        System.out.println(repo.findById(1));

        try {
            repo.findById(10);
        } catch (NotFoundException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        repo.validate("Nelson");

        try {
            repo.validate("");

        } catch (InvalidDataException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            repo.validate(null);

        }catch (InvalidDataException e) {
            System.out.println("Caught: " + e.getMessage());
        }




        
    }
}
