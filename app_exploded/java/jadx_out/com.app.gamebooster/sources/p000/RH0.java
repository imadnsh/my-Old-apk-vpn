package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RH0 {

    /* renamed from: a */
    public int f13012a;

    /* renamed from: b */
    public AbstractC6490eM f13013b;

    /* renamed from: c */
    public final ArrayList f13014c = new ArrayList(0);

    /* renamed from: d */
    public RH0 f13015d;

    /* renamed from: e */
    public RH0 f13016e;

    /* renamed from: f */
    public LH0 f13017f;

    /* renamed from: g */
    public final ArrayList f13018g;

    public RH0(int i) {
        this.f13012a = i;
        InterfaceC11036g01.f45334a.getClass();
        List m29273a = C10873f01.m29273a();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29273a, 10));
        Iterator it = m29273a.iterator();
        while (it.hasNext()) {
            ((C11563jD0) ((InterfaceC11036g01) it.next())).getClass();
            arrayList.add(new LD0());
        }
        this.f13018g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!RH0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.metadata.KmType");
        RH0 rh0 = (RH0) obj;
        if (this.f13012a != rh0.f13012a) {
            return false;
        }
        AbstractC6490eM abstractC6490eM = this.f13013b;
        if (abstractC6490eM == null) {
            AbstractC10379bz0.m10851d0("classifier");
            throw null;
        }
        AbstractC6490eM abstractC6490eM2 = rh0.f13013b;
        if (abstractC6490eM2 != null) {
            return abstractC6490eM.equals(abstractC6490eM2) && AbstractC10379bz0.m10859k(this.f13014c, rh0.f13014c) && AbstractC10379bz0.m10859k(this.f13016e, rh0.f13016e) && AbstractC10379bz0.m10859k(this.f13015d, rh0.f13015d) && AbstractC10379bz0.m10859k(this.f13017f, rh0.f13017f) && AbstractC10379bz0.m10859k(this.f13018g, rh0.f13018g);
        }
        AbstractC10379bz0.m10851d0("classifier");
        throw null;
    }

    public final int hashCode() {
        int i = this.f13012a * 31;
        AbstractC6490eM abstractC6490eM = this.f13013b;
        if (abstractC6490eM != null) {
            return this.f13014c.hashCode() + ((abstractC6490eM.hashCode() + i) * 31);
        }
        AbstractC10379bz0.m10851d0("classifier");
        throw null;
    }
}
