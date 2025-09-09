package work2;
/*
Принцип подстановки Барбары Лисков — интерфейс был разделён на 2 отдельных, во избежание ошибок при подстановке
наследника вместо родительского класса
 */
public interface jsonReportGenerator {
    String generateJson();
}
