package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5126m4;

/* renamed from: sb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13082sb0 extends AbstractC10552d20 {

    /* renamed from: a */
    public final /* synthetic */ int f57075a;

    /* renamed from: b */
    public final Object f57076b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C13082sb0(int i, int i2, int i3, Object obj) {
        super(i, i2);
        this.f57075a = i3;
        this.f57076b = obj;
    }

    @Override // p000.AbstractC10552d20
    public final short getCoalescingKey() {
        switch (this.f57075a) {
        }
        return (short) 0;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        switch (this.f57075a) {
            case 0:
                WritableMap createMap = Arguments.createMap();
                C13245tb0 c13245tb0 = (C13245tb0) this.f57076b;
                createMap.putInt("target", c13245tb0.f57832g);
                createMap.putInt("parentScrollViewTarget", c13245tb0.f57833h);
                WritableMap createMap2 = Arguments.createMap();
                createMap2.putDouble("x", c13245tb0.f57826a);
                createMap2.putDouble("y", c13245tb0.f57827b);
                createMap2.putDouble("width", c13245tb0.f57828c);
                createMap2.putDouble("height", c13245tb0.f57829d);
                createMap2.putDouble("absoluteX", c13245tb0.f57830e);
                createMap2.putDouble("absoluteY", c13245tb0.f57831f);
                createMap.putMap("layout", createMap2);
                return createMap;
            case 1:
                WritableMap createMap3 = Arguments.createMap();
                C13897xb0 c13897xb0 = (C13897xb0) this.f57076b;
                createMap3.putInt("target", c13897xb0.f60455a);
                WritableMap createMap4 = Arguments.createMap();
                WritableMap createMap5 = Arguments.createMap();
                createMap5.putDouble("x", c13897xb0.f60456b);
                createMap5.putDouble("y", c13897xb0.f60457c);
                createMap5.putInt(C5126m4.i.f35940O, c13897xb0.f60460f);
                createMap4.putMap("start", createMap5);
                WritableMap createMap6 = Arguments.createMap();
                createMap6.putDouble("x", c13897xb0.f60458d);
                createMap6.putDouble("y", c13897xb0.f60459e);
                createMap6.putInt(C5126m4.i.f35940O, c13897xb0.f60461g);
                createMap4.putMap("end", createMap6);
                createMap3.putMap("selection", createMap4);
                return createMap3;
            default:
                WritableMap createMap7 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap7, "createMap(...)");
                createMap7.putString("error", ((Throwable) this.f57076b).getMessage());
                return createMap7;
        }
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        switch (this.f57075a) {
            case 0:
                return "topFocusedInputLayoutChanged";
            case 1:
                return "topFocusedInputSelectionChanged";
            default:
                return "topAnimationFailure";
        }
    }
}
