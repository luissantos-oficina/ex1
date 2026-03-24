
public class Alunos {
    public static void main(String[] args) throws Exception {
        int i = 0;
        String[] nomes = new String[20];
        String[] nomesx = {"Luis", "Paiva"};

        nomes[0] = "";
        nomes[1] = "Tiago Sa";
        nomes[2] = "Rodrigo Arantes";
        /****** maneira fácil com o while */
        /*while (i < nomes.length) {
            if (nomes[i] != null) System.out.println(nomes[i]);                
            i++;            
        }*/
        /** maneira mais correta e direta com o for...each ! */
        for (String aux : nomesx) {
            if ( aux != null) {
                System.out.println(aux);                
            }            
        }

    }
}
