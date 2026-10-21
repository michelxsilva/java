package curso.java.introducao;

public class TiposPrimitivos {
    public static void main(String[] args) {

        /*byte	Inteiro	8 bits */ 	byte b = 10;
        /*short	Inteiro	16 bits	*/ short s = 200;
        /*int	Inteiro	32 bits	*/ int i = 1000;
        /*long	Inteiro	64 bits	*/ long l = 100000L;
        /*float	Decimal	32 bits	*/ float f = 5.5f;
        /*double	Decimal	64 bits	*/ double d = 99.90;
        /*char	Caractere	16 bits	*/ char c = 'Z';
        /*boolean	Lógico	1 bit	*/ boolean ok = false;

        /* CASTING */
        int idade = (int) 25.5;
        System.out.println(idade); /* saida 25 */

    }
}
