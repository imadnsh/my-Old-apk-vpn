package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* renamed from: Kd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9201Kd1 extends AbstractC10552d20 {

    /* renamed from: a */
    public final /* synthetic */ int f8083a;

    /* renamed from: b */
    public final boolean f8084b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9201Kd1(int i, int i2, int i3, boolean z) {
        super(i, i2);
        this.f8083a = i3;
        this.f8084b = z;
    }

    @Override // p000.AbstractC10552d20
    public short getCoalescingKey() {
        switch (this.f8083a) {
            case 0:
                return (short) 0;
            default:
                return super.getCoalescingKey();
        }
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        switch (this.f8083a) {
            case 0:
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                createMap.putBoolean("isCancelled", this.f8084b);
                return createMap;
            default:
                WritableMap createMap2 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
                createMap2.putInt("target", getViewTag());
                createMap2.putBoolean("value", this.f8084b);
                return createMap2;
        }
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        switch (this.f8083a) {
            case 0:
                return "topAnimationFinish";
            default:
                return "topChange";
        }
    }
}
