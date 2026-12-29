package p000;

import com.facebook.react.bridge.WritableMap;

/* renamed from: Tw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9725Tw1 extends AbstractC10552d20 {

    /* renamed from: c */
    public static final C13454uq1 f15091c = new C13454uq1(7);

    /* renamed from: a */
    public WritableMap f15092a;

    /* renamed from: b */
    public short f15093b;

    @Override // p000.AbstractC10552d20
    public final boolean canCoalesce() {
        return true;
    }

    @Override // p000.AbstractC10552d20
    public final short getCoalescingKey() {
        return this.f15093b;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        return this.f15092a;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "onGestureHandlerEvent";
    }

    @Override // p000.AbstractC10552d20
    public final void onDispose() {
        this.f15092a = null;
        f15091c.mo3939a(this);
    }
}
