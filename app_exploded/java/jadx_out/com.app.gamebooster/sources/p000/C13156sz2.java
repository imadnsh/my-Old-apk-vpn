package p000;

import com.speedchecker.android.sdk.Public.EDebug;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.json.JSONObject;

/* renamed from: sz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13156sz2 extends WebSocketListener {

    /* renamed from: a */
    public final /* synthetic */ Az2 f57491a;

    public C13156sz2(Az2 az2) {
        this.f57491a = az2;
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosed(WebSocket webSocket, int i, String str) {
        super.onClosed(webSocket, i, str);
        EDebug.m27038l("WS::onClosed(): " + i + " | " + str);
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosing(WebSocket webSocket, int i, String str) {
        super.onClosing(webSocket, i, str);
        EDebug.m27038l("WS::onClosing(): " + i + " | " + str);
    }

    @Override // okhttp3.WebSocketListener
    public final void onFailure(WebSocket webSocket, Throwable th, Response response) {
        super.onFailure(webSocket, th, response);
        EDebug.m27038l("WS::onFailure(): " + th.getMessage() + " | " + response);
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, String str) {
        super.onMessage(webSocket, str);
        try {
            int i = new JSONObject(str).getInt("totalBytesLoaded");
            Az2 az2 = this.f57491a;
            long j = i;
            synchronized (az2) {
                az2.f735d = j;
            }
        } catch (Exception unused) {
            EDebug.m27038l("@ WS::onMessage(String): " + str);
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onOpen(WebSocket webSocket, Response response) {
        super.onOpen(webSocket, response);
        StringBuilder sb = new StringBuilder("WS[");
        Az2 az2 = this.f57491a;
        sb.append(az2.f732a);
        sb.append("]::onOpen(): ");
        sb.append(response);
        EDebug.m27038l(sb.toString());
        EDebug.m27038l("WS[" + az2.f732a + "] is sent: " + az2.f740i.send("{    \"type\": \"connection\",    \"clientID\": \"" + az2.f739h + "\"}"));
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, ByteString byteString) {
        super.onMessage(webSocket, byteString);
        EDebug.m27038l("WS::onMessage(ByteString): " + byteString.toString());
    }
}
