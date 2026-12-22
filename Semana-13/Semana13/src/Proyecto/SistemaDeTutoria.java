package Proyecto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.time.*;
import java.time.format.*;
import java.util.ArrayList;
public class SistemaDeTutoria {

	 // DATOS DE CADA CITA
    static class Cita implements Serializable {
        private static final long serialVersionUID = 1L;

        String alumno, motivo, estado = "PENDIENTE", nota = "";
        LocalDateTime fecha, propuesta;

        Cita(String a, String m, LocalDateTime f) {
            alumno = a;
            motivo = m;
            fecha = f;
        }
    }

    ArrayList<Cita> citas = new ArrayList<>();

    File archivo = new File(
        System.getProperty("user.home"),
        "Tutorias_UNH/citas.dat"
    );

    DateTimeFormatter dia = DateTimeFormatter
        .ofPattern("dd/MM/uuuu")
        .withResolverStyle(ResolverStyle.STRICT);

    DateTimeFormatter hora =
        DateTimeFormatter.ofPattern("HH:mm");

    // COLORES
    Color azul = new Color(23, 59, 112);
    Color celeste = new Color(31, 131, 193);
    Color fondo = new Color(237, 244, 250);

    // VENTANAS
    JFrame[] ventanas = {
        new JFrame("Estudiante - Sistema de Tutorias"),
        new JFrame("Tutor - Sistema de Tutorias")
    };

    JTable[] tablas = new JTable[2];
    DefaultTableModel[] modelos = new DefaultTableModel[2];

    String[][] botones = {
        {
            "Solicitar cita",
            "Aceptar propuesta",
            "Rechazar propuesta"
        },
        {
            "Confirmar cita",
            "Proponer horario",
            "Rechazar cita",
            "Registrar atencion",
            "Ver registro"
        }
    };

    // CREAR LAS INTERFACES
    public SistemaDeTutoria() {

        cargar();

        int ancho = Math.max(
            530,
            (Toolkit.getDefaultToolkit()
                .getScreenSize().width - 40) / 2
        );

        for (int rol = 0; rol < 2; rol++) {

            final int r = rol;
            JFrame v = ventanas[r];

            v.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            v.setLayout(new BorderLayout(6, 6));

            JLabel titulo = new JLabel(
                r == 0 ? "PANEL DEL ESTUDIANTE"
                       : "PANEL DEL TUTOR",
                SwingConstants.CENTER
            );

            titulo.setFont(new Font("Arial", Font.BOLD, 20));
            titulo.setOpaque(true);
            titulo.setBackground(azul);
            titulo.setForeground(Color.WHITE);
            titulo.setPreferredSize(new Dimension(100, 65));

            v.add(titulo, BorderLayout.NORTH);

            modelos[r] = new DefaultTableModel(
                new String[]{
                    "Alumno", "Fecha", "Hora",
                    "Motivo", "Estado", "Propuesta"
                }, 0
            ) {
                public boolean isCellEditable(int f, int c) {
                    return false;
                }
            };

            tablas[r] = new JTable(modelos[r]);
            tablas[r].setRowHeight(30);

            tablas[r].setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
            );

            tablas[r].setSelectionBackground(
                new Color(192, 222, 246)
            );

            tablas[r].getTableHeader().setBackground(azul);
            tablas[r].getTableHeader().setForeground(Color.WHITE);

            v.add(new JScrollPane(tablas[r]), BorderLayout.CENTER);

            JPanel panel = new JPanel(
                new GridLayout(r == 0 ? 1 : 2, 3, 6, 6)
            );

            panel.setBackground(fondo);
            panel.setBorder(
                BorderFactory.createEmptyBorder(6, 6, 6, 6)
            );

            // CREAR LOS BOTONES
            for (int i = 0; i < botones[r].length; i++) {

                final int op = r == 0 ? i : i + 3;

                JButton b = new JButton(botones[r][i]);

                b.setBackground(r == 0 ? celeste : azul);
                b.setForeground(Color.WHITE);
                b.setFocusPainted(false);

                b.addActionListener(e -> accion(op));

                panel.add(b);
            }

            v.add(panel, BorderLayout.SOUTH);

            v.setBounds(
                r == 0 ? 5 : ancho + 15,
                80, ancho, 480
            );
        }

        actualizar();

        for (JFrame v : ventanas) {
            v.setVisible(true);
        }
    }

    // MENSAJES
    void aviso(int rol, String texto) {
        JOptionPane.showMessageDialog(ventanas[rol], texto);
    }

    String pedir(int rol, String texto) {
        return JOptionPane.showInputDialog(ventanas[rol], texto);
    }

    // INGRESAR FECHA Y HORA
    LocalDateTime pedirFecha(int rol) {

        String fecha = pedir(
            rol,
            "Fecha (Dia/Mes/Año). Ejemplo: 05/12/2026"
        );

        if (fecha == null) return null;

        String tiempo = pedir(
            rol,
            "Hora (HH:mm). Ejemplo: 14:30"
        );

        if (tiempo == null) return null;

        try {
            return LocalDateTime.of(
                LocalDate.parse(fecha.trim(), dia),
                LocalTime.parse(tiempo.trim(), hora)
            );

        } catch (DateTimeException e) {
            aviso(rol, "Fecha u hora incorrecta.");
            return null;
        }
    }

    // OBTENER LA CITA SELECCIONADA
    Cita seleccionada(int rol) {

        int fila = tablas[rol].getSelectedRow();

        if (fila < 0) {
            aviso(rol, "Selecciona una cita de la tabla.");
            return null;
        }

        return citas.get(
            tablas[rol].convertRowIndexToModel(fila)
        );
    }

    // BUSQUEDA SECUENCIAL DE HORARIOS
    boolean ocupado(LocalDateTime fecha, Cita actual) {

        for (Cita c : citas) {

            if (c != actual
                && c.estado.equals("CONFIRMADA")
                && fecha.isBefore(c.fecha.plusMinutes(30))
                && c.fecha.isBefore(fecha.plusMinutes(30))) {

                return true;
            }
        }

        return false;
    }

    // SOLICITAR UNA CITA
    void solicitar() {

        String alumno = pedir(0, "Nombre del estudiante:");
        if (alumno == null) return;

        String motivo = pedir(0, "Motivo de la cita:");
        if (motivo == null) return;

        LocalDateTime fecha = pedirFecha(0);
        if (fecha == null) return;

        if (alumno.trim().isEmpty()
            || motivo.trim().isEmpty()
            || !fecha.isAfter(LocalDateTime.now())
            || ocupado(fecha, null)) {

            aviso(0, "Datos incorrectos o horario ocupado.");
            return;
        }

        citas.add(
            new Cita(alumno.trim(), motivo.trim(), fecha)
        );

        actualizar();
        guardar();

        aviso(0, "Solicitud enviada al tutor.");
    }

    // CONTROLAR LOS 8 BOTONES
    void accion(int op) {

        if (op == 0) {
            solicitar();
            return;
        }

        int rol = op < 3 ? 0 : 1;
        Cita c = seleccionada(rol);

        if (c == null) return;

        boolean cambio = false;

        switch (op) {

            case 1: // ACEPTAR PROPUESTA

                if (c.estado.equals("PROPUESTA")
                    && c.propuesta != null
                    && c.propuesta.isAfter(LocalDateTime.now())
                    && !ocupado(c.propuesta, c)) {

                    c.fecha = c.propuesta;
                    c.propuesta = null;
                    c.estado = "CONFIRMADA";

                    cambio = true;
                }
                break;

            case 2: // RECHAZAR PROPUESTA

                if (c.estado.equals("PROPUESTA")) {

                    c.propuesta = null;
                    c.estado = "PENDIENTE";

                    cambio = true;
                }
                break;

            case 3: // CONFIRMAR CITA

                if (c.estado.equals("PENDIENTE")
                    && c.fecha.isAfter(LocalDateTime.now())
                    && !ocupado(c.fecha, c)) {

                    c.estado = "CONFIRMADA";
                    cambio = true;
                }
                break;

            case 4: // PROPONER HORARIO

                if (!c.estado.equals("PENDIENTE")) {
                    aviso(1, "Selecciona una cita pendiente.");
                    return;
                }

                LocalDateTime nueva = pedirFecha(1);

                if (nueva == null) return;

                if (nueva.isAfter(LocalDateTime.now())
                    && !ocupado(nueva, c)) {

                    c.propuesta = nueva;
                    c.estado = "PROPUESTA";

                    cambio = true;
                }
                break;

            case 5: // RECHAZAR CITA

                if (c.estado.equals("PENDIENTE")
                    || c.estado.equals("PROPUESTA")) {

                    c.estado = "RECHAZADA";
                    c.propuesta = null;

                    cambio = true;
                }
                break;

            case 6: // REGISTRAR ATENCION

                if (!c.estado.equals("CONFIRMADA")) {
                    break;
                }

                String nota = pedir(
                    1, "Observaciones de la tutoria:"
                );

                if (nota != null && !nota.trim().isEmpty()) {

                    c.nota = nota.trim();
                    c.estado = "ATENDIDA";

                    cambio = true;
                }
                break;

            case 7: // VER REGISTRO

                aviso(
                    1,
                    "Alumno: " + c.alumno
                    + "\nFecha: " + c.fecha.format(dia)
                    + "\nHora: " + c.fecha.format(hora)
                    + "\nMotivo: " + c.motivo
                    + "\nEstado: " + c.estado
                    + "\nObservaciones: " + c.nota
                );

                return;
        }

        if (cambio) {

            actualizar();
            guardar();

            aviso(rol, "Operacion realizada correctamente.");

        } else {

            aviso(
                rol,
                "No se pudo realizar la operacion con esta cita."
            );
        }
    }

    // ACTUALIZAR LAS DOS TABLAS
    void actualizar() {

        for (DefaultTableModel m : modelos) {
            m.setRowCount(0);
        }

        for (Cita c : citas) {

            Object[] fila = {
                c.alumno,
                c.fecha.format(dia),
                c.fecha.format(hora),
                c.motivo,
                c.estado,
                c.propuesta == null ? "-"
                    : c.propuesta.format(dia)
                    + " " + c.propuesta.format(hora)
            };

            for (DefaultTableModel m : modelos) {
                m.addRow(fila);
            }
        }
    }

    // GUARDAR DATOS EN EL ARCHIVO
    void guardar() {

        File carpeta = archivo.getParentFile();

        if (!carpeta.exists() && !carpeta.mkdirs()) {
            aviso(1, "No se pudo crear la carpeta de datos.");
            return;
        }

        try (ObjectOutputStream salida =
                new ObjectOutputStream(
                    new FileOutputStream(archivo))) {

            salida.writeObject(citas);

        } catch (IOException e) {

            aviso(1, "Error al guardar: " + e.getMessage());
        }
    }

    // CARGAR DATOS AL ABRIR EL PROGRAMA
    @SuppressWarnings("unchecked")
    void cargar() {

        if (!archivo.exists()) return;

        try (ObjectInputStream entrada =
                new ObjectInputStream(
                    new FileInputStream(archivo))) {

            Object datos = entrada.readObject();

            if (!(datos instanceof ArrayList<?>)) {
                throw new IOException("Archivo invalido");
            }

            ArrayList<?> lista = (ArrayList<?>) datos;

            for (Object obj : lista) {
                if (!(obj instanceof Cita)) {
                    throw new IOException("Datos invalidos");
                }
            }

            citas = (ArrayList<Cita>) datos;

        } catch (IOException | ClassNotFoundException e) {

            JOptionPane.showMessageDialog(
                null,
                "Error al recuperar citas: " + e.getMessage()
            );

            throw new IllegalStateException(
                "No se cargaron las citas", e
            );
        }
    }

    // INICIAR PROGRAMA
    public static void main(String[] args) {

        SwingUtilities.invokeLater(
            () -> new SistemaDeTutoria()
        );
    }
}