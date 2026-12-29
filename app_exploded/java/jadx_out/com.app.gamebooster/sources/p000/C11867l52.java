package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* renamed from: l52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11867l52 extends AbstractC10552d20 implements InterfaceC13170t41 {

    /* renamed from: d */
    public static final C13916xh1 f51359d = new C13916xh1();

    /* renamed from: a */
    public final String f51360a;

    /* renamed from: b */
    public final int f51361b;

    /* renamed from: c */
    public final boolean f51362c;

    public C11867l52(String str, int i, int i2, int i3, boolean z) {
        super(i, i2);
        this.f51360a = str;
        this.f51361b = i3;
        this.f51362c = z;
    }

    @Override // p000.AbstractC10552d20
    public final short getCoalescingKey() {
        return (short) ((this.f51361b * 10) + (this.f51362c ? 1 : 0));
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("tabKey", this.f51360a);
        createMap.putBoolean("repeatedSelectionHandledBySpecialEffect", this.f51362c);
        return createMap;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "topNativeFocusChange";
    }

    @Override // p000.InterfaceC13170t41
    /* renamed from: h */
    public final String mo7068h() {
        return "onNativeFocusChange";
    }
}
