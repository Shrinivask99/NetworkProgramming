package BasicExamples;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class GetIPaddressofhostname {

	public static void main(String[] args) {
		
		String hostname = args[0];		
		//InetAddress class - Get IP address of hostname
		
		try {
			InetAddress ipAddr = InetAddress.getByName(hostname);
			System.out.println("Ip Address of "+hostname+" :: "+ipAddr.getHostAddress());
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
