package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: sN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13054sN1 extends AbstractC10552d20 {

    /* renamed from: k */
    public static final C13454uq1 f56943k = new C13454uq1(3);

    /* renamed from: a */
    public float f56944a;

    /* renamed from: b */
    public float f56945b;

    /* renamed from: c */
    public float f56946c;

    /* renamed from: d */
    public float f56947d;

    /* renamed from: e */
    public int f56948e;

    /* renamed from: f */
    public int f56949f;

    /* renamed from: g */
    public int f56950g;

    /* renamed from: h */
    public int f56951h;

    /* renamed from: i */
    public EnumC13543vN1 f56952i;

    /* renamed from: j */
    public long f56953j;

    @Override // p000.AbstractC10552d20
    public final boolean canCoalesce() {
        return this.f56952i == EnumC13543vN1.f59026d;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("top", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        readableMapBuilder.put("bottom", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        readableMapBuilder.put("left", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        readableMapBuilder.put("right", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        WritableMap createMap2 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
        readableMapBuilder2.put("x", AbstractC13263th0.m34702W(this.f56944a));
        readableMapBuilder2.put("y", AbstractC13263th0.m34702W(this.f56945b));
        WritableMap createMap3 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap3, "createMap(...)");
        ReadableMapBuilder readableMapBuilder3 = new ReadableMapBuilder(createMap3);
        readableMapBuilder3.put("width", AbstractC13263th0.m34702W(this.f56948e));
        readableMapBuilder3.put("height", AbstractC13263th0.m34702W(this.f56949f));
        WritableMap createMap4 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap4, "createMap(...)");
        ReadableMapBuilder readableMapBuilder4 = new ReadableMapBuilder(createMap4);
        readableMapBuilder4.put("width", AbstractC13263th0.m34702W(this.f56950g));
        readableMapBuilder4.put("height", AbstractC13263th0.m34702W(this.f56951h));
        WritableMap createMap5 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap5, "createMap(...)");
        ReadableMapBuilder readableMapBuilder5 = new ReadableMapBuilder(createMap5);
        readableMapBuilder5.put("x", AbstractC13263th0.m34702W(this.f56946c));
        readableMapBuilder5.put("y", AbstractC13263th0.m34702W(this.f56947d));
        WritableMap createMap6 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap6, "createMap(...)");
        createMap6.putMap("contentInset", createMap);
        createMap6.putMap("contentOffset", createMap2);
        createMap6.putMap("contentSize", createMap3);
        createMap6.putMap("layoutMeasurement", createMap4);
        createMap6.putMap("velocity", createMap5);
        createMap6.putInt("target", getViewTag());
        createMap6.putDouble("timestamp", this.f56953j);
        createMap6.putBoolean("responderIgnoreScroll", true);
        return createMap6;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        C13750wg1 c13750wg1 = EnumC13543vN1.f59023a;
        EnumC13543vN1 enumC13543vN1 = this.f56952i;
        R81.m6236m(enumC13543vN1);
        c13750wg1.getClass();
        return C13750wg1.m35493g(enumC13543vN1);
    }

    @Override // p000.AbstractC10552d20
    public final void onDispose() {
        try {
            f56943k.mo3939a(this);
        } catch (IllegalStateException e) {
            ReactSoftExceptionLogger.logSoftException("sN1", e);
        }
    }
}
