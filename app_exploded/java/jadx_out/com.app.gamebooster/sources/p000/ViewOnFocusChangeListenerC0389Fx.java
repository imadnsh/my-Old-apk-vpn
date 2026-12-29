package p000;

import android.view.View;

/* renamed from: Fx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC0389Fx implements View.OnFocusChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f4652a;

    /* renamed from: b */
    public final /* synthetic */ Object f4653b;

    public /* synthetic */ ViewOnFocusChangeListenerC0389Fx(Object obj, int i) {
        this.f4652a = i;
        this.f4653b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        switch (this.f4652a) {
            case 0:
                C0589Ix c0589Ix = (C0589Ix) this.f4653b;
                c0589Ix.m3711t(c0589Ix.m3712u());
                break;
            case 1:
                C1102QX c1102qx = (C1102QX) this.f4653b;
                c1102qx.f12516l = z;
                c1102qx.m6156q();
                if (!z) {
                    c1102qx.m6055t(false);
                    c1102qx.f12517m = false;
                    break;
                }
                break;
            default:
                C13545vO1 c13545vO1 = (C13545vO1) this.f4653b;
                int i = c13545vO1.f59044m;
                c13545vO1.m35133r(z ? new C12848r52(i, c13545vO1.getId(), 21) : new C12848r52(i, c13545vO1.getId(), 19));
                break;
        }
    }
}
