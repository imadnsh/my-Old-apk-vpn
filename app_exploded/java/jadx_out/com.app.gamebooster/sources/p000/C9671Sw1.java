package p000;

import com.facebook.react.bridge.WritableMap;

/* renamed from: Sw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9671Sw1 extends AbstractC10552d20 {

    /* renamed from: d */
    public static final C13454uq1 f14256d = new C13454uq1(7);

    /* renamed from: a */
    public AbstractC11790kg0 f14257a;

    /* renamed from: b */
    public int f14258b;

    /* renamed from: c */
    public int f14259c;

    @Override // p000.AbstractC10552d20
    public final boolean canCoalesce() {
        return false;
    }

    @Override // p000.AbstractC10552d20
    public final short getCoalescingKey() {
        return (short) 0;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        AbstractC11790kg0 abstractC11790kg0 = this.f14257a;
        AbstractC10379bz0.m10862n(abstractC11790kg0);
        return AbstractC10216az0.m10512h(abstractC11790kg0, this.f14258b, this.f14259c);
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return "onGestureHandlerStateChange";
    }

    @Override // p000.AbstractC10552d20
    public final void onDispose() {
        this.f14257a = null;
        this.f14258b = 0;
        this.f14259c = 0;
        f14256d.mo3939a(this);
    }
}
