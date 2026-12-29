package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.react.modules.websocket.WebSocketModule;
import com.ironsource.C5115lf;
import java.util.Map;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* renamed from: zr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14271zr2 extends WebSocketListener {

    /* renamed from: a */
    public final /* synthetic */ WebSocketModule f62088a;

    /* renamed from: b */
    public final /* synthetic */ int f62089b;

    public C14271zr2(WebSocketModule webSocketModule, int i) {
        this.f62088a = webSocketModule;
        this.f62089b = i;
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosed(WebSocket webSocket, int i, String str) {
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(str, "reason");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("id", this.f62089b);
        readableMapBuilder.put(BackendInternalErrorDeserializer.CODE, i);
        readableMapBuilder.put("reason", str);
        this.f62088a.sendEvent("websocketClosed", createMap);
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosing(WebSocket webSocket, int i, String str) {
        AbstractC10379bz0.m10865q(webSocket, "websocket");
        AbstractC10379bz0.m10865q(str, "reason");
        webSocket.close(i, str);
    }

    @Override // okhttp3.WebSocketListener
    public final void onFailure(WebSocket webSocket, Throwable th, Response response) {
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(th, "t");
        this.f62088a.notifyWebSocketFailed(this.f62089b, th.getMessage());
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, String str) {
        Map map;
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(str, "text");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        int i = this.f62089b;
        createMap.putInt("id", i);
        createMap.putString("type", "text");
        WebSocketModule webSocketModule = this.f62088a;
        map = webSocketModule.contentHandlers;
        if (((InterfaceC14109yr2) map.get(Integer.valueOf(i))) != null) {
            createMap.putString("data", str);
        } else {
            createMap.putString("data", str);
        }
        webSocketModule.sendEvent("websocketMessage", createMap);
    }

    @Override // okhttp3.WebSocketListener
    public final void onOpen(WebSocket webSocket, Response response) {
        Map map;
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(response, C5115lf.f35640n);
        WebSocketModule webSocketModule = this.f62088a;
        map = webSocketModule.webSocketConnections;
        int i = this.f62089b;
        map.put(Integer.valueOf(i), webSocket);
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("id", i);
        readableMapBuilder.put("protocol", response.header("Sec-WebSocket-Protocol", ""));
        webSocketModule.sendEvent("websocketOpen", createMap);
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, ByteString byteString) {
        Map map;
        AbstractC10379bz0.m10865q(webSocket, "webSocket");
        AbstractC10379bz0.m10865q(byteString, "bytes");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        int i = this.f62089b;
        createMap.putInt("id", i);
        createMap.putString("type", "binary");
        WebSocketModule webSocketModule = this.f62088a;
        map = webSocketModule.contentHandlers;
        InterfaceC14109yr2 interfaceC14109yr2 = (InterfaceC14109yr2) map.get(Integer.valueOf(i));
        if (interfaceC14109yr2 != null) {
            byte[] byteArray = byteString.toByteArray();
            BlobModule blobModule = ((C1379Uo) interfaceC14109yr2).f15726a;
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap2);
            readableMapBuilder.put("blobId", blobModule.store(byteArray));
            readableMapBuilder.put("offset", 0);
            readableMapBuilder.put("size", byteArray.length);
            createMap.putMap("data", createMap2);
            createMap.putString("type", "blob");
        } else {
            createMap.putString("data", byteString.base64());
        }
        webSocketModule.sendEvent("websocketMessage", createMap);
    }
}
