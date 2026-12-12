package weekendtest12122026;

public class LambdaExpression {

	public static void main(String[] args) {
		@FunctionalInterface
		interface Greeting {

		    void message();

		}
		        Greeting g = () -> {
		            System.out.println("Welcome to Java Programming!");
		        };
		        g.message();
		    }
		}

