package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;

/* renamed from: de1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10644de1 extends AbstractC10552d20 {

    /* renamed from: e */
    public static final C13454uq1 f43496e;

    /* renamed from: a */
    public int f43497a;

    /* renamed from: b */
    public int f43498b;

    /* renamed from: c */
    public int f43499c;

    /* renamed from: d */
    public int f43500d;

    static {
        YM0[] ym0Arr = YM0.f18507a;
        f43496e = new C13454uq1(20);
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("x", AbstractC13263th0.m34702W(this.f43497a));
        readableMapBuilder.put("y", AbstractC13263th0.m34702W(this.f43498b));
        readableMapBuilder.put("width", AbstractC13263th0.m34702W(this.f43499c));
        readableMapBuilder.put("height", AbstractC13263th0.m34702W(this.f43500d));
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putMap("layout", createMap);
        createMap2.putInt("target", getViewTag());
        return createMap2;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "topLayout";
    }

    @Override // p000.AbstractC10552d20
    public final void onDispose() {
        f43496e.mo3939a(this);
    }
}
