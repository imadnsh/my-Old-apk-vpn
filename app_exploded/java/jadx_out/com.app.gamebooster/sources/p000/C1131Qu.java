package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.modules.network.NetworkingModule;
import java.net.URL;

/* renamed from: Qu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1131Qu {

    /* renamed from: a */
    public long f12765a;

    /* renamed from: b */
    public int f12766b;

    /* renamed from: c */
    public Object f12767c;

    public C1131Qu(int i, URL url, long j) {
        this.f12766b = i;
        this.f12767c = url;
        this.f12765a = j;
    }

    /* renamed from: a */
    public void m6119a(long j, long j2, boolean z) {
        long nanoTime = System.nanoTime();
        if (!z) {
            C13345u81 c13345u81 = NetworkingModule.Companion;
            long j3 = this.f12765a;
            c13345u81.getClass();
            if (j3 + 100000000 >= nanoTime) {
                return;
            }
        }
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f12767c;
        int i = this.f12766b;
        if (reactApplicationContext != null) {
            WritableArray createArray = Arguments.createArray();
            AbstractC10379bz0.m10864p(createArray, "createArray(...)");
            ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(createArray);
            readableArrayBuilder.add(i);
            readableArrayBuilder.add((int) j);
            readableArrayBuilder.add((int) j2);
            reactApplicationContext.emitDeviceEvent("didSendNetworkData", createArray);
        }
        this.f12765a = nanoTime;
    }
}
