package p000;

import com.speedchecker.android.sdk.Public.EDebug;
import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Tw2 {

    /* renamed from: c */
    public static Tw2 f15094c;

    /* renamed from: a */
    public Tx2 f15095a;

    /* renamed from: b */
    public InterfaceC13965xx2 f15096b;

    /* renamed from: a */
    public static Tw2 m7164a() {
        if (f15094c == null) {
            Tw2 tw2 = new Tw2();
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient.Builder retryOnConnectionFailure = builder.connectTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).readTimeout(10L, timeUnit).followRedirects(false).followSslRedirects(false).retryOnConnectionFailure(false);
            TrustManager[] trustManagerArr = {new C12984rw2(0)};
            try {
                SSLContext sSLContext = SSLContext.getInstance("SSL");
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                retryOnConnectionFailure.sslSocketFactory(sSLContext.getSocketFactory(), (X509TrustManager) trustManagerArr[0]);
                retryOnConnectionFailure.hostnameVerifier(new C11514iw2());
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new C12732qP1(21));
            httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
            retryOnConnectionFailure.addInterceptor(httpLoggingInterceptor);
            tw2.f15095a = (Tx2) new Retrofit.Builder().baseUrl("https://probeapilogger.speedcheckerapi.com/").client(retryOnConnectionFailure.build()).addConverterFactory(ScalarsConverterFactory.create()).addConverterFactory(GsonConverterFactory.create()).build().create(Tx2.class);
            tw2.f15096b = (InterfaceC13965xx2) new Retrofit.Builder().baseUrl("http://ip-api.com/").client(retryOnConnectionFailure.build()).addConverterFactory(ScalarsConverterFactory.create()).addConverterFactory(GsonConverterFactory.create()).build().create(InterfaceC13965xx2.class);
            f15094c = tw2;
        }
        return f15094c;
    }
}
