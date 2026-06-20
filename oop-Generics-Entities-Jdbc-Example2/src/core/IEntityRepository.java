    package core;

    import java.util.List;

    public interface IEntityRepository <T extends IEntity>{

        void add(T entity);
        void delete(T entity);
        void update(T entity);
         List<T> getAll();
    }
