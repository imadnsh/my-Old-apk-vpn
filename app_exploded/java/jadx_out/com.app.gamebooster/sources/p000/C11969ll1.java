package p000;

import com.facebook.react.bridge.WritableMap;

/* renamed from: ll1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11969ll1 extends AbstractC11790kg0 {

    /* renamed from: e */
    public final float f51784e;

    /* renamed from: f */
    public final float f51785f;

    /* renamed from: g */
    public final float f51786g;

    /* renamed from: h */
    public final float f51787h;

    /* renamed from: i */
    public final float f51788i;

    /* renamed from: j */
    public final float f51789j;

    /* renamed from: k */
    public final float f51790k;

    /* renamed from: l */
    public final float f51791l;

    /* renamed from: m */
    public final K12 f51792m;

    public C11969ll1(C11806kl1 c11806kl1) {
        super(c11806kl1);
        this.f51784e = c11806kl1.f50218s;
        this.f51785f = c11806kl1.f50219t;
        this.f51786g = c11806kl1.m31721o();
        this.f51787h = c11806kl1.m31722p();
        this.f51788i = (c11806kl1.f51129g0 - c11806kl1.f51125c0) + c11806kl1.f51127e0;
        this.f51789j = (c11806kl1.f51130h0 - c11806kl1.f51126d0) + c11806kl1.f51128f0;
        this.f51790k = c11806kl1.f51108L;
        this.f51791l = c11806kl1.f51109M;
        this.f51792m = c11806kl1.f51136n0;
    }

    @Override // p000.AbstractC11790kg0
    /* renamed from: a */
    public final void mo1191a(WritableMap writableMap) {
        super.mo1191a(writableMap);
        writableMap.putDouble("x", AbstractC13263th0.m34702W(this.f51784e));
        writableMap.putDouble("y", AbstractC13263th0.m34702W(this.f51785f));
        writableMap.putDouble("absoluteX", AbstractC13263th0.m34702W(this.f51786g));
        writableMap.putDouble("absoluteY", AbstractC13263th0.m34702W(this.f51787h));
        writableMap.putDouble("translationX", AbstractC13263th0.m34702W(this.f51788i));
        writableMap.putDouble("translationY", AbstractC13263th0.m34702W(this.f51789j));
        writableMap.putDouble("velocityX", AbstractC13263th0.m34702W(this.f51790k));
        writableMap.putDouble("velocityY", AbstractC13263th0.m34702W(this.f51791l));
        K12 k12 = this.f51792m;
        if (k12.f7560e == -1.0d) {
            return;
        }
        writableMap.putMap("stylusData", k12.m3947a());
    }
}
