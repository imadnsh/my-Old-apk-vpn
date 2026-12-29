package p000;

import com.facebook.react.bridge.WritableMap;

/* renamed from: Gw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9023Gw1 extends AbstractC10552d20 {

    /* renamed from: d */
    public static final C13454uq1 f5369d = new C13454uq1(7);

    /* renamed from: a */
    public AbstractC11790kg0 f5370a;

    /* renamed from: b */
    public short f5371b;

    /* renamed from: c */
    public boolean f5372c;

    @Override // p000.AbstractC10552d20
    public final boolean canCoalesce() {
        return true;
    }

    @Override // p000.AbstractC10552d20
    public final short getCoalescingKey() {
        return this.f5371b;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        AbstractC11790kg0 abstractC11790kg0 = this.f5370a;
        AbstractC10379bz0.m10862n(abstractC11790kg0);
        return AbstractC13426uh0.m34971n(abstractC11790kg0);
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        return this.f5372c ? "topGestureHandlerEvent" : "onGestureHandlerEvent";
    }

    @Override // p000.AbstractC10552d20
    public final void onDispose() {
        this.f5370a = null;
        f5369d.mo3939a(this);
    }
}
