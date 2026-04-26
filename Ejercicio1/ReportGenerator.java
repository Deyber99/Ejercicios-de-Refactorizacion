
import java.io.FileWriter;
import java.io.IOException;

public class ReportGenerator {
    public static void main(String[] args) {
        // 1) Obtener datos personales
        User user = new User("Arthur", "Morgan", 35, true);

        // 2) Crear contenido del informe
        String reportContent = MakeReport(user);

        // 3) Guardar en disco
        diskSave(reportContent);

        // 4) Imprimir confirmación
        System.out.println("Reporte generado y guardado.");
    }

    public static String MakeReport(User user) {
        String reportContent = "User Report for: " + user.getFirstName() + " " + user.getLastName() + "\n"
                + "Age: " + user.getAge() + "\n"
                + "Membership: " + (user.hasMembership() ? "Active" : "Inactive");
        return reportContent;
    }

    public static void diskSave(String reportContent) {
        try (FileWriter writer = new FileWriter("user_report.txt")) {
            writer.write(reportContent);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}