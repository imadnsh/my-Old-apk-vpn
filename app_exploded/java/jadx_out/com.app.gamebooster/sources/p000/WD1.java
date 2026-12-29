package p000;

import android.os.Handler;
import android.os.Looper;
import com.ironsource.C5115lf;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WD1 extends WebSocketListener {

    /* renamed from: a */
    public final String f16807a;

    /* renamed from: b */
    public C9568Qz0 f16808b;

    /* renamed from: c */
    public final Handler f16809c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public final OkHttpClient f16810d;

    /* renamed from: e */
    public boolean f16811e;

    /* renamed from: f */
    public boolean f16812f;

    /* renamed from: g */
    public WebSocket f16813g;

    public WD1(String str, C9568Qz0 c9568Qz0, X81 x81) {
        this.f16807a = str;
        this.f16808b = c9568Qz0;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f16810d = builder.connectTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).readTimeout(0L, TimeUnit.MINUTES).build();
    }

    /* renamed from: a */
    public final void m7887a() {
        if (this.f16811e) {
            throw new IllegalStateException("Can't connect closed client");
        }
        this.f16810d.newWebSocket(new Request.Builder().url(this.f16807a).build(), this);
    }

    /* renamed from: b */
    public final void m7888b() {
        if (this.f16811e) {
            throw new IllegalStateException("Can't reconnect closed client");
        }
        if (!this.f16812f) {
            AbstractC13498v50.m35073s("WD1", "Couldn't connect to \"" + this.f16807a + "\", will silently retry");
            this.f16812f = true;
        }
        this.f16809c.postDelayed(new RunnableC10740eA1(this, 6), 2000L);
    }

    /* renamed from: c */
    public final synchronized void m7889c(String str) {
        WebSocket webSocket = this.f16813g;
        if (webSocket == null) {
            throw new ClosedChannelException();
        }
        webSocket.send(str);
    }

    @Override // okhttp3.WebSocketListener
    public final synchronized void onClosed(WebSocket webSocket, int i, String str) {
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(str, "reason");
        this.f16813g = null;
        if (!this.f16811e) {
            m7888b();
        }
    }

    @Override // okhttp3.WebSocketListener
    public final synchronized void onFailure(WebSocket webSocket, Throwable th, Response response) {
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(th, "t");
        if (this.f16813g != null) {
            AbstractC13498v50.m35063i("WD1", "Error occurred, shutting down websocket connection: Websocket exception", th);
            try {
                WebSocket webSocket2 = this.f16813g;
                if (webSocket2 != null) {
                    webSocket2.close(1000, "End of session");
                }
            } catch (Exception unused) {
            }
            this.f16813g = null;
        }
        if (!this.f16811e) {
            m7888b();
        }
    }

    @Override // okhttp3.WebSocketListener
    public final synchronized void onMessage(WebSocket webSocket, String str) {
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(str, "text");
        C9568Qz0 c9568Qz0 = this.f16808b;
        if (c9568Qz0 != null) {
            c9568Qz0.m6152y(str);
        }
    }

    @Override // okhttp3.WebSocketListener
    public final synchronized void onOpen(WebSocket webSocket, Response response) {
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(response, C5115lf.f35640n);
        this.f16813g = webSocket;
        this.f16812f = false;
    }

    @Override // okhttp3.WebSocketListener
    public final synchronized void onMessage(WebSocket webSocket, ByteString byteString) {
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(byteString, "bytes");
        if (this.f16808b != null) {
            AbstractC13498v50.m35073s("Qz0", "Websocket received message with payload of unexpected type binary");
        }
    }
}
