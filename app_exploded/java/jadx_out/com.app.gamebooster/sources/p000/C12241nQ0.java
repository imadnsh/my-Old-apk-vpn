package p000;

/* renamed from: nQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C12241nQ0 extends AbstractC12305no2 {

    /* renamed from: c */
    public static final C12599pd0 f53200c = new C12599pd0(1);

    /* renamed from: a */
    public final WX1 f53201a = new WX1(0);

    /* renamed from: b */
    public boolean f53202b = false;

    @Override // p000.AbstractC12305no2
    public final void onCleared() {
        super.onCleared();
        WX1 wx1 = this.f53201a;
        int i = wx1.f17006c;
        for (int i2 = 0; i2 < i; i2++) {
            C11915lQ0 c11915lQ0 = (C11915lQ0) wx1.m7964e(i2);
            AbstractC11426iQ0 abstractC11426iQ0 = c11915lQ0.f51556l;
            abstractC11426iQ0.cancelLoad();
            abstractC11426iQ0.abandon();
            C12078mQ0 c12078mQ0 = c11915lQ0.f51558n;
            if (c12078mQ0 != null) {
                c11915lQ0.mo6707h(c12078mQ0);
                if (c12078mQ0.f52467c) {
                    c12078mQ0.f52466b.onLoaderReset(c12078mQ0.f52465a);
                }
            }
            abstractC11426iQ0.unregisterListener(c11915lQ0);
            if (c12078mQ0 != null) {
                boolean z = c12078mQ0.f52467c;
            }
            abstractC11426iQ0.reset();
        }
        int i3 = wx1.f17006c;
        Object[] objArr = wx1.f17005b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        wx1.f17006c = 0;
    }
}
