package p000;

import java.util.ArrayList;

/* renamed from: RB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1148RB implements InterfaceC12062mI0 {

    /* renamed from: a */
    public final ArrayList f12937a;

    public AbstractC1148RB(int i) {
        switch (i) {
            case 1:
                this.f12937a = new ArrayList();
                break;
            default:
                this.f12937a = new ArrayList();
                break;
        }
    }

    @Override // p000.InterfaceC12062mI0
    /* renamed from: D */
    public void mo6260D(Object obj) {
        if (obj instanceof String) {
            this.f12937a.add((String) obj);
        }
    }

    @Override // p000.InterfaceC12062mI0
    /* renamed from: E */
    public void mo6261E(C7576kx c7576kx, C12352o41 c12352o41) {
    }

    @Override // p000.InterfaceC12062mI0
    /* renamed from: M */
    public void mo6262M(C7773nx c7773nx) {
    }

    @Override // p000.InterfaceC12062mI0
    /* renamed from: a */
    public void mo6263a() {
        mo6267e((String[]) this.f12937a.toArray(new String[0]));
    }

    /* renamed from: b */
    public boolean m6264b(int i, AbstractC9372Ni0 abstractC9372Ni0, Object obj) {
        ArrayList arrayList = abstractC9372Ni0.f10393a;
        if (arrayList == null) {
            m6265c(i, abstractC9372Ni0, null);
            return true;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = arrayList.get(i2);
            if (obj2 instanceof C1009P7) {
                if (AbstractC10379bz0.m10859k(obj2, obj)) {
                    m6265c(0, abstractC9372Ni0, obj2);
                    return true;
                }
            } else {
                if (!(obj2 instanceof AbstractC9372Ni0)) {
                    throw new IllegalStateException(("Unexpected child source info " + obj2).toString());
                }
                if (m6264b(i, (AbstractC9372Ni0) obj2, obj)) {
                    m6265c(0, abstractC9372Ni0, obj2);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public void m6265c(int i, AbstractC9372Ni0 abstractC9372Ni0, Object obj) {
        this.f12937a.add(new C1213SB(i, null, null));
    }

    /* renamed from: d */
    public void m6266d(int i, Object obj, AbstractC9372Ni0 abstractC9372Ni0, Object obj2) {
        if (AbstractC10379bz0.m10859k(obj, C1472WB.f16785a)) {
            m6265c(i, abstractC9372Ni0, null);
        }
    }

    /* renamed from: e */
    public abstract void mo6267e(String[] strArr);

    @Override // p000.InterfaceC12062mI0
    /* renamed from: t */
    public InterfaceC11899lI0 mo6268t(C7576kx c7576kx) {
        return null;
    }
}
