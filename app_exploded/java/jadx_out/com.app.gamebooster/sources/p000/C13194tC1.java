package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* renamed from: tC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13194tC1 extends AbstractC10552d20 {

    /* renamed from: a */
    public final String f57618a;

    /* renamed from: b */
    public final int f57619b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13194tC1(int i, int i2, String str, int i3) {
        super(i, i2);
        AbstractC10379bz0.m10865q(str, "text");
        this.f57618a = str;
        this.f57619b = i3;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putString("text", this.f57618a);
        createMap.putInt("eventCount", this.f57619b);
        createMap.putInt("target", getViewTag());
        return createMap;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "topChange";
    }
}
