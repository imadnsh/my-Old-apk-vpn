package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;

/* renamed from: ez1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10870ez1 extends AbstractC10552d20 {

    /* renamed from: a */
    public final float f44545a;

    /* renamed from: b */
    public final float f44546b;

    public C10870ez1(float f, int i, float f2, int i2) {
        super(i, i2);
        this.f44545a = f;
        this.f44546b = f2;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
        readableMapBuilder.put("width", this.f44545a);
        readableMapBuilder.put("height", this.f44546b);
        WritableMap createMap2 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
        createMap2.putMap("contentSize", createMap);
        createMap2.putInt("target", getViewTag());
        return createMap2;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "topContentSizeChange";
    }
}
