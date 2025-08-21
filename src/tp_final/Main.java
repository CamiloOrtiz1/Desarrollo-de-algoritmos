package tp_final;

import java.io.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Variables
        int opcionMenu, grado, cantVacantes, posAlumno, legajo, cantAlumnos;
        float promedioGeneral;
        //Estructuras
        /*El arreglo listaEgresados tiene para almacenar a 500 alumnos, lo que pide el enunciado.
        El arreglo listaRepitentes tiene para almacenar 210 en el caso de que todos los alumnos de todo el coloegio repitan.*/
        Alumno[][] listaAlumnos = new Alumno[7][30];
        Alumno[][] listaIngresantes = new Alumno[7][30];
        Alumno[] listaEgresados = new Alumno[500];
        Alumno[] listaRepitentes = new Alumno[210];
        //Lectura de los archivos
        leerArchivoListaAlumnos(listaAlumnos);
        leerArchivoListaIngresantes(listaIngresantes);
        leerArchivoAlumnosRepitentes(listaRepitentes);

        //Menu para el usuario
        System.out.println("Las siguientes opciones a realizar son:");
        System.out.println("1: Realizar el proceso de pasaje de grado");
        System.out.println("2: Mostrar el promedio general de cada grado");
        System.out.println("3: Mostrar lista ordenada de cierto grado que desee");
        System.out.println("4: Mostrar los alumnos egresados");
        System.out.println("5: Mostrar la cantidad total de vacantes del colegio");
        System.out.println("6: Permitir el alta de un nuevo alumno");
        System.out.println("7: Mostrar en que lugar de la lista está el alumna que desee buscar");
        System.out.println("0: Parar");
        System.out.println("--------------------------------------------------------------------");

        do {
            System.out.println("\r");
            System.out.println("1: Pasaje de grado");
            System.out.println("2: Promedio general");
            System.out.println("3: Lista ordenada de grado");
            System.out.println("4: Alumnos Egresados");
            System.out.println("5: cantidad vacantes");
            System.out.println("6: Alta a nuevo alumno");
            System.out.println("7: Buscar alumno");
            System.out.println("0: Parar");
            System.out.print("Ingrese la opción: ");
            opcionMenu = sc.nextInt();
            System.out.println("\r");
            switch (opcionMenu) {
                case 0:
                    System.out.println("Programa finalizado");
                    System.out.println("\r");
                    break;

                case 1:
                    Alumno[][] nuevaListaAlumnos;
                    nuevaListaAlumnos = pasajeDeGrado(listaAlumnos, listaIngresantes, listaEgresados, listaRepitentes);
                    System.out.println("Pasaje de grado exitoso!");
                    break;

                case 2:
                    for (grado = 0; grado < listaAlumnos.length; grado++) {
                        promedioGeneral = promedioPorGrado(listaAlumnos, grado, 0);
                        cantAlumnos = cantidadAlumnos(listaAlumnos, grado, 0);
                        if (cantAlumnos != 0) {
                            System.out.println("El promedio general de " + (grado + 1) + "° grado es de: " + (promedioGeneral / cantAlumnos));
                        } else {
                            System.out.println("No es posible calcular el promedio de " + grado + "°, porque en esa fila del grado ya no hay más alumnos.");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el grado para ver la lista ordenada: ");
                    grado = sc.nextInt();
                    sc.nextLine();
                    if (grado > 0 && grado < 8) {
                        System.out.println("La lista de " + grado + "° es:");
                        mostrarListaOrdenada(listaAlumnos, grado - 1);
                    } else {
                        System.out.println("Este grado no existe. Vuelva a intentar.");
                    }
                    break;

                case 4:
                    mostrarEgresados(listaAlumnos);
                    break;

                case 5:
                    cantVacantes = cantidadVacantes(listaAlumnos, 0, 0);
                    System.out.println("La cantidad de vacantes totales es de: " + cantVacantes);
                    break;

                case 6:
                    altaNuevoAlumno(listaAlumnos);
                    break;
                case 7:
                    System.out.print("Ingrese el legajo del alumno que desea buscar: ");
                    legajo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese el grado: ");
                    grado = sc.nextInt();
                    System.out.println("\r");
                    if (grado > 0 && grado < 8) {
                        posAlumno = buscarAlumno(listaAlumnos, legajo, grado - 1);
                        if (posAlumno != -1) {
                            System.out.println("El alumno se encuentra en la posición " + (posAlumno + 1) + " del grado " + grado);
                        } else {
                            System.out.println("El alumno no se encuentra en ese grado de la lista.");
                        }
                    } else {
                        System.out.println("No es un grado válido. Intente de nuevo");
                    }
                    break;

                default:
                    System.out.println("Opción invalida.\nIngrese un numero entre 1 y 7");
                    break;
            }
        } while (opcionMenu != 0);
    }

    //MÓDULOS
    /* Este módulo realiza el pasaje de grado, creando una nueva matriz de alumnos con las mismas longitudes.
    Recibe por parámetro la lista actual de los alumnos, la lista de los ingresantes, los egresados, y los repitentes.*/
    public static Alumno[][] pasajeDeGrado(Alumno[][] lista, Alumno[][] listaIngresantes, Alumno[] listaEgresados, Alumno[] listaRepitentes) {
        //Creo la nueva matriz para el siguiente año
        Alumno[][] nuevaListaAlumnos = new Alumno[7][30];
        //Variables acumuladoras
        int alumnosIngresados = 0;
        int alumnosEgresados = 0;

        //Recorro toda la matriz, en este caso por grado
        for (int i = 0; i < lista.length; i++) {
            int j = 0;
            /*Recorro por cada alumno del grado 'i', lo hago con un while para verificar 
            que no haya espacios vacíos*/
            while (j < lista[0].length && lista[i][j] != null) {
                //Guardo al alumno actual
                Alumno alumnoActual = lista[i][j];

                //Verifico que el alumno no esté en la lista de repitentes
                if (esRepitente(alumnoActual, listaRepitentes)) {
                    //Si esto es verdadero permanece en el mismo grado, sino pasa de grado
                    nuevaListaAlumnos[i][j] = alumnoActual;
                } else if (i == lista.length - 1) { //Si está en el ultimo grado pasa a la lista de egresadosy se elimina de la lista original
                    listaEgresados[alumnosEgresados] = alumnoActual;
                    alumnosEgresados++;
                    limpiarLista(lista, i, j);
                } else if (i == 0 && alumnosIngresados < 30 && listaIngresantes[i][alumnosIngresados] != null) {
                    nuevaListaAlumnos[i][j] = listaIngresantes[i][alumnosIngresados];
                    limpiarLista(listaIngresantes, i, alumnosIngresados);
                    alumnosIngresados++;
                } else if ((i > 0 && i < 6) && alumnosIngresados < 3 && listaIngresantes[i][alumnosIngresados] != null) {
                    /*Esto verifica que no esté en primer grado y que solo se puede ingresar hasta 3 nuevos alumnos
                    de la lista de ingresantes. Luego "limpiar" de la lista de ingresantes y es posible agregar al nuevo alumno*/
                    nuevaListaAlumnos[i + 1][j] = listaIngresantes[i][alumnosIngresados];
                    limpiarLista(listaIngresantes, i, alumnosIngresados);
                    alumnosIngresados++;
                    nuevaListaAlumnos[i + 1][j].setGrado(i + 1);
                } else {
                    //Si no es ninguna de las condiciones, el alumno pasa de grado
                    nuevaListaAlumnos[i + 1][j] = alumnoActual;
                    limpiarLista(lista, i, j);
                    nuevaListaAlumnos[i + 1][j].setGrado(i + 1);
                }
                j++;
            }
        }
        return nuevaListaAlumnos;
    }

    //Este módulo privado "limpia" al alumno de la lista anterior.
    private static void limpiarLista(Alumno[][] lista, int fila, int col) {
        if (lista[fila][col] != null) {
            lista[fila][col] = null;
        }
    }

    //Módulo privado para verificar si el alumno actual coincide con el legajo de la lista de Repitentes.
    private static boolean esRepitente(Alumno alumno, Alumno[] listaRepitentes) {
        boolean esRepitente = false;
        int i = 0;
        while (i < listaRepitentes.length && listaRepitentes[i] != null && !esRepitente) {
            if (listaRepitentes[i].equals(alumno)) {
                esRepitente = true;
            }
            i++;
        }
        return esRepitente;
    }

    //Este módulo calcula el promedio general de cada grado, este cálculo se realiza de forma recursiva.
    public static float promedioPorGrado(Alumno[][] lista, int grado, int indiceAlumno) {
        float sumaPromedio = 0;
        //Paso recursivo
        /*Verifico que no esté vacío y no desbordar, luego sumo el promedio. Una vez que termine el paso recursivo, 
        realizo el cálculo del promedio para retornalo*/
        if (indiceAlumno < lista[0].length && lista[grado][indiceAlumno] != null) {
            sumaPromedio += lista[grado][indiceAlumno].getPromedio() + promedioPorGrado(lista, grado, indiceAlumno + 1);
        }
        return sumaPromedio;
    }

    //Módulo auxiliar para saber la cantidad de alumnos de un grado.
    private static int cantidadAlumnos(Alumno[][] lista, int grado, int indice) {
        int cantAlumnos = 0;
        if (indice < lista[0].length && lista[grado][indice] != null) {
            cantAlumnos++;
            cantAlumnos += cantidadAlumnos(lista, grado, indice + 1);
        }
        return cantAlumnos;
    }

    /*Este módulo muestra el apellido y nombre de forma ascendente de los alumnos por grado
      Por ejemplo, si estamos en 2° grado muestra la lista ordenada por apellido de todos los alumnos*/
    public static void mostrarListaOrdenada(Alumno[][] lista, int grado) {
        int i = 0;
        insercion(lista, grado);
        while (i < lista[0].length && lista[grado][i] != null) {
            if (lista[grado][i] != null) {
                System.out.println(lista[grado][i].getApellido() + "; " + lista[grado][i].getNombre());
            }
            i++;
        }
    }

    //Módulo privado para el método de ordenamiento por inserción.
    private static void insercion(Alumno[][] lista, int grado) {
        Alumno temp;
        int i, j;
        for (i = 1; i < lista[0].length; i++) {
            if (lista[grado][i] != null) {
                temp = lista[grado][i];
                j = i;
                if (lista[grado][j] != null && lista[grado][j - 1] != null) {
                    //Utilizo el método compareToIgnoreCase para verificar los apellidos de los alumnos
                    while (j > 0 && temp.getApellido().compareToIgnoreCase(lista[grado][j - 1].getApellido()) < 0) {
                        lista[grado][j] = lista[grado][j - 1];
                        j--;
                    }
                }
                lista[grado][j] = temp;
            }
        }
    }

    //Este módulo es para mostrar la lista de los alumnos egresados ordenados según el promedio, en forma descendente
    public static void mostrarEgresados(Alumno[][] lista) {
        int j = 0, n = lista.length - 1;
        burbujaMejorado(lista, n);
        while (j < lista[0].length && lista[n][j] != null) {
            if (lista[n][j].getPromedio() > 5) {
                System.out.println(lista[n][j].toString());
            }
            j++;
        }
    }

    //Módulo auxiliar para ordenar a los alumnos según el legajo, de forma descendente.
    private static void burbujaMejorado(Alumno[][] lista, int grado) {
        Alumno temp;
        int i = 0, j;
        boolean ordenado = false;

        while (i < lista[0].length - 1 && !ordenado) {
            ordenado = true;
            for (j = 0; j < lista[0].length - i - 1; j++) {
                if (lista[grado][j] != null && lista[grado][j + 1] != null) {
                    if (lista[grado][j].getPromedio() < lista[grado][j + 1].getPromedio()) {
                        ordenado = false;
                        temp = lista[grado][j];
                        lista[grado][j] = lista[grado][j + 1];
                        lista[grado][j + 1] = temp;
                    }
                }
            }
            i++;
        }
    }

    //Módulo para calcular la cantidad de vacantes totales en la matriz. Esto se calcula de forma recursiva.
    public static int cantidadVacantes(Alumno[][] lista, int fila, int col) {
        int cantVacantes = 0;

        //Paso recursivo
        if (col < lista[0].length) {
            //Verifico si la posición está vacía
            if (lista[fila][col] == null) {
                cantVacantes++;
            }
            //En este caso voy verificando en una misma fila y moviendo por columnas
            cantVacantes += cantidadVacantes(lista, fila, col + 1);
        } else if (fila < lista.length - 1) {
            /*Si ya no hay mas columnas, paso a la siguiente fila y reinicio el contador col en 0
            para no desbordar*/
            cantVacantes += cantidadVacantes(lista, fila + 1, 0);
        }
        return cantVacantes;
    }

    //Este módulo pide al usuario los datos del alumno para luego ingresarlo en el grado que le corresponde
    public static void altaNuevoAlumno(Alumno[][] lista) {
        Scanner sc = new Scanner(System.in);
        String apellido, nombre;
        int legajo, grado, j = 0;
        float promedio;
        System.out.println("Ingrese el apellido del alumno nuevo");
        apellido = sc.next();
        System.out.println("Ingrese el nombre");
        nombre = sc.next();
        System.out.println("Ingrese el legajo");
        legajo = sc.nextInt();
        System.out.println("Ingrese el grado");
        grado = sc.nextInt();
        System.out.println("Ingrese el promedio");
        promedio = sc.nextFloat();
        while (j < lista[0].length && lista[grado][j] != null) {
            j++;
        }
        if (lista[grado][j] == null) {
            lista[grado][j] = new Alumno(apellido, nombre, legajo, grado, promedio);
            System.out.println("Alumno ingreado con éxito!");
        } else {
            System.out.println("No es posible guardar al alumno, "
                    + "porque no hay lugares disponibles en el grado.");
        }
    }

    /*Módulo para buscar a un alumno en la lista con su legajo y el grado. 
    Usando la busqueda binaria*/
    public static int buscarAlumno(Alumno[][] lista, int legajo, int grado) {
        insercionBuscarAlumno(lista, grado);
        int posicion = -1, inicio = 0, fin = lista[0].length - 1, medio;
        boolean encontrado = false;

        while (!encontrado && inicio <= fin) {
            medio = (inicio + fin) / 2;
            if (lista[grado][medio] != null) {
                if (lista[grado][medio].getLegajo() == legajo) {
                    encontrado = true;
                    posicion = medio;
                } else if (legajo < lista[grado][medio].getLegajo()) {
                    fin = medio - 1;
                } else {
                    inicio = medio + 1;
                }
            } else {
                fin = medio - 1;
            }
        }
        return posicion;
    }

    //Módulo auxiliar que utiliza el método de ordenamiento por burbuja mejorada, para ordenar los legajos en un cierto grado.
    private static void insercionBuscarAlumno(Alumno[][] lista, int grado) {
        Alumno aux;
        int j;
        for (int i = 1; i < lista[0].length; i++) {
            if (lista[grado][i] != null) {
                aux = lista[grado][i];
                j = i;
                if (lista[grado][j] != null && lista[grado][j - 1] != null) {
                    while (j > 0 && aux.getLegajo() < lista[grado][j - 1].getLegajo()) {
                        lista[grado][j] = lista[grado][j - 1];
                        j--;
                    }
                }
                lista[grado][j] = aux;
            }
        }
    }

    //LECTURA DE LOS ARCHIVOS
    //Módulo privado que lee los datos que están guardados en el archivo de texto ListaAlumnos.txt
    private static void leerArchivoListaAlumnos(Alumno[][] lista) {
        String[] datosAlumno = new String[5];
        String nombreArchivoEntrada = "C:\\Users\\camil\\OneDrive\\Escritorio\\ListaAlumnos.txt";
        String linea = null;

        try {
            FileReader lectorArchivo = new FileReader(nombreArchivoEntrada);
            BufferedReader bufferLectura = new BufferedReader(lectorArchivo);

            while ((linea = bufferLectura.readLine()) != null) {
                datosAlumno = linea.split(";");
                cargarMatriz(datosAlumno, lista);
            }
            bufferLectura.close();
        } catch (FileNotFoundException ex) {
            System.err.println(ex.getMessage() + "\nSignifica que el archivo del "
                    + "que queriamos leer no existe.");
        } catch (IOException ex) {
            System.err.println("Error leyendo o escribiendo en algun archivo.");
        }
    }

    //Módulo privado que lee los datos de los alumnos ingresantes del archivo ListaIngresantes.txt
    private static void leerArchivoListaIngresantes(Alumno[][] lista) {
        String[] datosAlumno = new String[5];
        String nombreArchivoEntrada = "C:\\Users\\camil\\OneDrive\\Escritorio\\ListaIngresantes.txt";
        String linea = null;

        try {
            FileReader lectorArchivo = new FileReader(nombreArchivoEntrada);
            BufferedReader bufferLectura = new BufferedReader(lectorArchivo);

            while ((linea = bufferLectura.readLine()) != null) {
                datosAlumno = linea.split(";");
                cargarMatriz(datosAlumno, lista);
            }
            bufferLectura.close();
        } catch (FileNotFoundException ex) {
            System.err.println(ex.getMessage() + "\nSignifica que el archivo del "
                    + "que queriamos leer no existe.");
        } catch (IOException ex) {
            System.err.println("Error leyendo o escribiendo en algun archivo.");
        }
    }

    //Módulo privado que lee el archivo de los desaprobados 
    private static void leerArchivoAlumnosRepitentes(Alumno[] arr) {
        String archivoEntrada = "C:\\Users\\camil\\OneDrive\\Escritorio\\ListaDesaprobados.txt";
        String linea = null;
        int legajo;

        try {
            FileReader leerArchivo = new FileReader(archivoEntrada);
            BufferedReader bufferLectura = new BufferedReader(leerArchivo);

            while ((linea = bufferLectura.readLine()) != null) {
                legajo = Integer.parseInt(linea);
                cargarArrRepitentes(arr, legajo);
            }
            bufferLectura.close();
        } catch (FileNotFoundException ex) {
            System.err.println(ex.getMessage() + "\nSignifica que el archivo del "
                    + "que queriamos leer no existe. ");
        } catch (IOException ex) {
            System.err.println("Error leyendo o escribiendo en algun archivo.");
        }
    }

    //Módulo que carga la matriz con los datos del alumno, verificando que no desborde y buscando la posición vacía
    private static void cargarMatriz(String[] datosAlumno, Alumno[][] lista) {
        int legajo = Integer.parseInt(datosAlumno[2]);
        int grado = Integer.parseInt(datosAlumno[3]);
        float promedio = Float.parseFloat(datosAlumno[4]);
        int j = 0;
        while (j < lista[0].length && lista[grado - 1][j] != null) {
            j++;
        }
        lista[grado - 1][j] = new Alumno(datosAlumno[0], datosAlumno[1], legajo, grado, promedio);
    }

    //Este módulo privado guarda los legajos de los repitentes en un arreglo.
    private static void cargarArrRepitentes(Alumno[] arr, int legajo) {
        int i = 0;
        while (i < arr.length && arr[i] != null) {
            i++;
        }
        arr[i] = new Alumno(legajo);
    }
}
