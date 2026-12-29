package corejava;
import java.util.function.Consumer;
public class svpp {
	 static void display(String name) {
		 System.out.println(name);
	 }
	 public static void main(String[] args) {
		Consumer<String> c=svpp::display;
	 }
	

}
