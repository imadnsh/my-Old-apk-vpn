package p000;

import android.graphics.Typeface;

/* renamed from: ju */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7499ju extends AbstractC10216az0 {

    /* renamed from: k */
    public final Typeface f50457k;

    /* renamed from: l */
    public final C13132sr2 f50458l;

    /* renamed from: m */
    public boolean f50459m;

    public C7499ju(C13132sr2 c13132sr2, Typeface typeface) {
        this.f50457k = typeface;
        this.f50458l = c13132sr2;
    }

    @Override // p000.AbstractC10216az0
    /* renamed from: y */
    public final void mo6200y(int i) {
        if (this.f50459m) {
            return;
        }
        C7860oz c7860oz = (C7860oz) this.f50458l.f57279b;
        if (c7860oz.m33119l(this.f50457k)) {
            c7860oz.m33117j(false);
        }
    }

    @Override // p000.AbstractC10216az0
    /* renamed from: z */
    public final void mo6201z(Typeface typeface, boolean z) {
        if (this.f50459m) {
            return;
        }
        C7860oz c7860oz = (C7860oz) this.f50458l.f57279b;
        if (c7860oz.m33119l(typeface)) {
            c7860oz.m33117j(false);
        }
    }
}
