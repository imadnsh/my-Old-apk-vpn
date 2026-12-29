package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OH0 {

    /* renamed from: l */
    public static final /* synthetic */ InterfaceC12711qF0[] f10786l;

    /* renamed from: a */
    public int f10787a;

    /* renamed from: b */
    public final PH0 f10788b;

    /* renamed from: c */
    public final PH0 f10789c;

    /* renamed from: d */
    public final ArrayList f10790d;

    /* renamed from: e */
    public final ArrayList f10791e;

    /* renamed from: f */
    public final ArrayList f10792f;

    /* renamed from: g */
    public final ArrayList f10793g;

    /* renamed from: h */
    public final ArrayList f10794h;

    /* renamed from: i */
    public final ArrayList f10795i;

    /* renamed from: j */
    public final ArrayList f10796j;

    /* renamed from: k */
    public final ArrayList f10797k;

    static {
        L31 l31 = new L31(OH0.class, "_hasSetter", "get_hasSetter()Z", 0);
        JF1 jf1 = IF1.f6249a;
        f10786l = new InterfaceC12711qF0[]{jf1.mo3772f(l31), AbstractC9327Mm1.m4801h(OH0.class, "_hasGetter", "get_hasGetter()Z", 0, jf1)};
    }

    public OH0(int i, int i2, int i3, String str) {
        AbstractC10379bz0.m10865q(str, "name");
        this.f10787a = i;
        Q80 q80 = T80.f14449A;
        AbstractC10379bz0.m10864p(q80, "HAS_SETTER");
        C8343w2 c8343w2 = new C8343w2(q80);
        int i4 = c8343w2.f59473a;
        int i5 = c8343w2.f59475c;
        M80 m80 = M80.f9189b;
        int i6 = c8343w2.f59474b;
        if (i6 != 1 || i5 != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w2, " was passed").toString());
        }
        Q80 q802 = T80.f14490z;
        AbstractC10379bz0.m10864p(q802, "HAS_GETTER");
        C8343w2 c8343w22 = new C8343w2(q802);
        if (c8343w22.f59474b != 1 || c8343w22.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w22, " was passed").toString());
        }
        int i7 = 1 << c8343w22.f59473a;
        PH0 ph0 = new PH0(i2);
        InterfaceC12711qF0[] interfaceC12711qF0Arr = f10786l;
        AbstractC10379bz0.m10865q(interfaceC12711qF0Arr[1], "property");
        m80.mo1513e(this, Integer.valueOf(i7 | ((Number) m80.get(this)).intValue()));
        this.f10788b = ph0;
        AbstractC10379bz0.m10865q(interfaceC12711qF0Arr[0], "property");
        this.f10789c = ((((Number) m80.get(this)).intValue() >>> i4) & ((1 << i6) - 1)) == i5 ? new PH0(i3) : null;
        this.f10790d = new ArrayList(0);
        this.f10791e = new ArrayList(0);
        this.f10792f = new ArrayList(0);
        this.f10793g = new ArrayList(0);
        this.f10794h = new ArrayList(0);
        this.f10795i = new ArrayList(0);
        this.f10796j = new ArrayList(0);
        InterfaceC11036g01.f45334a.getClass();
        List m29273a = C10873f01.m29273a();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29273a, 10));
        Iterator it = m29273a.iterator();
        while (it.hasNext()) {
            ((C11563jD0) ((InterfaceC11036g01) it.next())).getClass();
            arrayList.add(new C12380oD0());
        }
        this.f10797k = arrayList;
    }
}
