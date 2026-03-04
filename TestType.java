
import java.util.stream.Collectors;
import java.util.Arrays;
import java.lang.reflect.Field;
import org.example.lab4_map2.domain.Inchiriere;
public class TestType {
    public static void main(String[] args) {
        Class<?> classDefinition = Inchiriere.class;
        String tableName = classDefinition.getSimpleName().toLowerCase();
        String columns = Arrays.stream(classDefinition.getDeclaredFields())
                .map(field -> field.getName() + " TEXT")
                .collect(Collectors.joining(", "));
        columns = "id," + columns;
        String query = String.format("CREATE TABLE IF NOT EXISTS %s (%s);", tableName, columns);
        System.out.println("DbRepository Create Table SQL: " + query);
        
        String columnNames = Arrays.stream(classDefinition.getDeclaredFields())
                .map(Field::getName)
                .collect(Collectors.joining(", "));
        columnNames = "id," + columnNames;
        String placeholders = Arrays.stream(classDefinition.getDeclaredFields())
                .map(field -> "?")
                .collect(Collectors.joining(", "));

        String insertQuery = String.format("INSERT INTO %s (%s) VALUES (?,%s);", tableName, columnNames, placeholders);
        System.out.println("DbRepository Insert SQL: " + insertQuery);
    }
}

