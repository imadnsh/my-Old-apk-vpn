package p000;

import android.graphics.Typeface;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q62 extends AbstractC13100sh0 {

    /* renamed from: k */
    public final /* synthetic */ AbstractC10216az0 f12237k;

    /* renamed from: l */
    public final /* synthetic */ S62 f12238l;

    public Q62(S62 s62, AbstractC10216az0 abstractC10216az0) {
        this.f12238l = s62;
        this.f12237k = abstractC10216az0;
    }

    @Override // p000.AbstractC13100sh0
    /* renamed from: P */
    public final void mo5668P(int i) {
        this.f12238l.f13662n = true;
        this.f12237k.mo6200y(i);
    }

    @Override // p000.AbstractC13100sh0
    /* renamed from: Q */
    public final void mo5669Q(Typeface typeface) {
        S62 s62 = this.f12238l;
        s62.f13664p = Typeface.create(typeface, s62.f13652d);
        s62.f13662n = true;
        this.f12237k.mo6201z(s62.f13664p, false);
    }
}
