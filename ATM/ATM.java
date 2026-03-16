import java.io.IOException;

public class ATM {

	public static void main(String[] args) throws IOException {
		OptionMenu opt=new OptionMenu();
		introduction();
		opt.MainMenu();
	}

	public static void introduction() {
		System.out.println("Welcome to the ATM Project!");
	}
}