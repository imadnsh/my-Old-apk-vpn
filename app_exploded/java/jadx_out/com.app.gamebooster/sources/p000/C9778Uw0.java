package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* renamed from: Uw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9778Uw0 extends AbstractC10552d20 {

    /* renamed from: a */
    public final C1363UY f15875a;

    /* renamed from: b */
    public final C11240hE1 f15876b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9778Uw0(int i, int i2, C1363UY c1363uy, C11240hE1 c11240hE1) {
        super(i, i2);
        AbstractC10379bz0.m10865q(c1363uy, "mInsets");
        AbstractC10379bz0.m10865q(c11240hE1, "mFrame");
        this.f15875a = c1363uy;
        this.f15876b = c11240hE1;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putMap("insets", C10987fk0.m29534G(this.f15875a));
        AbstractC10379bz0.m10865q(this.f15876b, "rect");
        WritableMap createMap2 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
        createMap2.putDouble("x", AbstractC13263th0.m34702W(r3.f46186a));
        createMap2.putDouble("y", AbstractC13263th0.m34702W(r3.f46187b));
        createMap2.putDouble("width", AbstractC13263th0.m34702W(r3.f46188c));
        createMap2.putDouble("height", AbstractC13263th0.m34702W(r3.f46189d));
        createMap.putMap("frame", createMap2);
        return createMap;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "topInsetsChange";
    }
}
