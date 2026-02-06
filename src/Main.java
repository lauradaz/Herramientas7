import org.apache.commons.math3.util.CombinatoricsUtils;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

        public static void main(String[] args) {

            long combinaciones = CombinatoricsUtils.binomialCoefficient(5,2);
            System.out.println("5 sobre 2= "+ combinaciones);
        }

}