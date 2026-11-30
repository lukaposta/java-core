package gradetracker;

public interface Repository<T> {
    void save(T item);

    T findById(int id);
}
