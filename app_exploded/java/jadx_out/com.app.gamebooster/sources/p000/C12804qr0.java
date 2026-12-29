package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.ironsource.C5126m4;

/* renamed from: qr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12804qr0 extends AbstractC10552d20 {

    /* renamed from: a */
    public final int f55798a;

    /* renamed from: b */
    public final String f55799b;

    /* renamed from: c */
    public final String f55800c;

    /* renamed from: d */
    public final int f55801d;

    /* renamed from: e */
    public final int f55802e;

    /* renamed from: f */
    public final int f55803f;

    /* renamed from: g */
    public final int f55804g;

    public /* synthetic */ C12804qr0(int i, int i2, int i3) {
        this(i, i2, i3, null, null, 0, 0, 0, 0);
    }

    @Override // p000.AbstractC10552d20
    public final short getCoalescingKey() {
        return (short) this.f55798a;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        int i = this.f55798a;
        if (i == 1) {
            createMap.putString("error", this.f55799b);
            return createMap;
        }
        if (i == 2) {
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            createMap2.putString("uri", this.f55800c);
            createMap2.putDouble("width", this.f55801d);
            createMap2.putDouble("height", this.f55802e);
            createMap.putMap("source", createMap2);
            return createMap;
        }
        if (i != 5) {
            return createMap;
        }
        int i2 = this.f55803f;
        createMap.putInt(C5126m4.i.f35993u, i2);
        int i3 = this.f55804g;
        createMap.putInt(C5126m4.i.f35975l, i3);
        createMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, i2 / i3);
        return createMap;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return AbstractC11621je0.m31695x(this.f55798a);
    }

    public C12804qr0(int i, int i2, int i3, String str, String str2, int i4, int i5, int i6, int i7) {
        super(i, i2);
        this.f55798a = i3;
        this.f55799b = str;
        this.f55800c = str2;
        this.f55801d = i4;
        this.f55802e = i5;
        this.f55803f = i6;
        this.f55804g = i7;
    }
}
