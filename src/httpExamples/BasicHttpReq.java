package httpExamples;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpResponse;
import org.apache.http.HttpStatus;
import org.apache.http.HttpVersion;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.CloseableHttpResponse;
//import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicHttpResponse;

public class BasicHttpReq {

	public static void main(String[] args) throws URISyntaxException {

		//CloseableHttpClient HttpCli = HttpClients.createDefault();

		URI uri = new URIBuilder()
				.setScheme("http")
				.setHost("www.google.com")
				.setPath("/search")
				.setParameter("q", "httpclient")
				.setParameter("btnG", "Google Search")
				.setParameter("aq", "f")
				.setParameter("oq", "")
				.build();

		HttpGet httpget = new HttpGet(uri);

		System.out.println(httpget.getURI());

		HttpResponse response = new BasicHttpResponse(HttpVersion.HTTP_1_1, HttpStatus.SC_OK, "OK");

		response.addHeader("Set-Cookie",
				"c1=a; path=/; domain=localhost");
		response.addHeader("Set-Cookie",
				"c2=b; path=\"/\", c3=c; domain=\"localhost\"");

		System.out.println(response.getProtocolVersion());
		System.out.println(response.getStatusLine().getStatusCode());
		System.out.println(response.getStatusLine().getReasonPhrase());
		System.out.println(response.getStatusLine().toString());
		System.out.println(response.getLastHeader("Set-Cookie").toString());

		Header[] hs = response.getHeaders("Set-Cookie");
		System.out.println(hs.length);

		for (Header header : hs) {
			System.out.println(header);
		}

		System.out.println();
		HeaderIterator it = response.headerIterator();//     .headerIterator("Set-Cookie");
		while (it.hasNext()) {
			System.out.println(it.next());
		}


		//HttpGet HGet = new HttpGet("http://www.btc-e.com/tapi");//("http://localhost");

		/*try {
			CloseableHttpResponse Hres = HttpCli.execute(httpget);
			System.out.println("HttpResponse -> "+ Hres);
		} catch (ClientProtocolException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}*/

	}

}
