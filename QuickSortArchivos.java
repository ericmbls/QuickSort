import java.io.*;
import java.util.*;

public class QuickSortArchivos {
    
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        
        try {
            File directorio = new File("C:/Archivos/");

            if (!directorio.exists() || !directorio.isDirectory()) {
                System.out.println("El directorio C:/Archivos/ no existe.");
                return;
            }

            // lista de archivos
            File[] archivos = directorio.listFiles();
            if (archivos == null || archivos.length == 0) {
                System.out.println("No hay archivos");
                return;
            }

            System.out.println("ARCHIVOS DISPONIBLES:");
            for (int i = 0; i < archivos.length; i++) {
                if (archivos[i].isFile()) {
                    System.out.println((i + 1) + ". " + archivos[i].getName());
                }
            }

            System.out.print("\nSelecciona el número: ");
            int seleccion = Integer.parseInt(reader.readLine());

            if (seleccion < 1 || seleccion > archivos.length) {
                System.out.println("Selección inválida.");
                return;
            }

            File archivoEntrada = archivos[seleccion - 1];
            System.out.println("Archivo seleccionado: " + archivoEntrada.getName());

            // nombre salida
            System.out.print("Nombre del archivo de salida (sin extensión): ");
            String nombreSalida = reader.readLine().trim();

            if (nombreSalida.isEmpty())
                nombreSalida = "ordenado_" + archivoEntrada.getName();
            else
                nombreSalida += ".txt";

            File archivoSalida = new File(directorio, nombreSalida);

            System.out.println("Ordenando archivo...");
            ordenarArchivo(archivoEntrada.getAbsolutePath(), archivoSalida.getAbsolutePath());

            System.out.println("¡Proceso completado!");
            System.out.println("Archivo ordenado guardado como: " + archivoSalida.getAbsolutePath());

        } catch (NumberFormatException e) {
            System.err.println("Error: Debes ingresar un número válido.");
        } catch (IOException e) {
            System.err.println("Error de entrada/salida: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        } finally {
            try { reader.close(); } 
            catch (IOException ignored) {}
        }
    }
    
    // Leer, ordenar y guardar archivo
    public static void ordenarArchivo(String rutaArchivoEntrada, String rutaArchivoSalida) {
        try {
            List<Integer> numeros = leerArchivo(rutaArchivoEntrada);

            if (numeros.isEmpty()) {
                System.out.println("El archivo está vacío o no contiene números válidos.");
                return;
            }

            System.out.println("Números leídos: " + numeros.size());

            int[] array = numeros.stream().mapToInt(i -> i).toArray();

            System.out.println("Array original (primeros 10):");
            for (int i = 0; i < Math.min(10, array.length); i++)
                System.out.print(array[i] + " ");
            System.out.println();

            quickSort(array, 0, array.length - 1);
            guardarArchivo(array, rutaArchivoSalida);

            System.out.println("Array ordenado (primeros 10):");
            for (int i = 0; i < Math.min(10, array.length); i++)
                System.out.print(array[i] + " ");
            System.out.println();

        } catch (IOException e) {
            System.err.println("Error al procesar archivos: " + e.getMessage());
        }
    }
    
    // QuickSort recursivo
    private static void quickSort(int[] array, int inicio, int fin) {
        if (inicio < fin) {
            int pivote = particionar(array, inicio, fin);
            quickSort(array, inicio, pivote - 1);
            quickSort(array, pivote + 1, fin);
        }
    }
    
    // partición del arreglo
    private static int particionar(int[] array, int inicio, int fin) {
        int pivote = array[fin];
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {
            if (array[j] <= pivote) {
                i++;
                intercambiar(array, i, j);
            }
        }

        intercambiar(array, i + 1, fin);
        return i + 1;
    }
    
    // intercambio simple
    private static void intercambiar(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    
    // lectura del archivo
    private static List<Integer> leerArchivo(String rutaArchivo) throws IOException {
        List<Integer> numeros = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(rutaArchivo));
        String linea;
        int contInvalidos = 0;
        int numeroLinea = 0;

        while ((linea = br.readLine()) != null) {
            numeroLinea++;
            linea = linea.trim();

            if (!linea.isEmpty()) {
                try {
                    numeros.add(Integer.parseInt(linea));
                } catch (NumberFormatException e) {
                    contInvalidos++;
                    System.err.println("Número inválido en línea " + numeroLinea + ": '" + linea + "'");
                }
            }
        }
        br.close();

        if (contInvalidos > 0)
            System.out.println("Se ignoraron " + contInvalidos + " líneas inválidas.");

        return numeros;
    }
    
    // guardar archivo
    private static void guardarArchivo(int[] array, String rutaArchivo) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo));

        for (int n : array) {
            bw.write(String.valueOf(n));
            bw.newLine();
        }

        bw.close();
    }
}
