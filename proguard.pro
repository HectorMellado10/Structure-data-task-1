-injars target/structure-data-task-1-0.0.1-SNAPSHOT.jar
-libraryjars "C:\Program Files\Microsoft\jdk-11.0.29.7-hotspot\jmods\java.base.jmod"(!**.jar;!module-info.class)
-outjars target/structure-data-task-1-obf.jar

-dontoptimize
-dontshrink
-dontpreverify

-keep public class umg.tarea.structure_data_task_1.App {
    public static void main(java.lang.String[]);
}

-printmapping docs/mapping.txt
