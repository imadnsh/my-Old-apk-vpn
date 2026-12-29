package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* renamed from: Kj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9212Kj0 extends AbstractC10552d20 {

    /* renamed from: a */
    public final double f8147a;

    public C9212Kj0(int i, int i2, double d) {
        super(i, i2);
        this.f8147a = d;
    }

    @Override // p000.AbstractC10552d20
    public final short getCoalescingKey() {
        return (short) this.f8147a;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("headerHeight", this.f8147a);
        return createMap;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "topHeaderHeightChange";
    }
}
