package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: nl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7758nl {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53432b = AtomicIntegerFieldUpdater.newUpdater(C7758nl.class, "notCompletedCount$volatile");

    /* renamed from: a */
    public final InterfaceC8235uQ[] f53433a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public C7758nl(InterfaceC8235uQ[] interfaceC8235uQArr) {
        this.f53433a = interfaceC8235uQArr;
        this.notCompletedCount$volatile = interfaceC8235uQArr.length;
    }

    /* renamed from: a */
    public final Object m32808a(P32 p32) {
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(p32));
        c7770nu.m32863t();
        ZA0[] za0Arr = this.f53433a;
        int length = za0Arr.length;
        C7629ll[] c7629llArr = new C7629ll[length];
        for (int i = 0; i < length; i++) {
            ZA0 za0 = za0Arr[i];
            ((C12209nB0) za0).start();
            C7629ll c7629ll = new C7629ll(this, c7770nu);
            c7629ll.f51778f = AbstractC13426uh0.m34938B(za0, true, c7629ll);
            c7629llArr[i] = c7629ll;
        }
        C7695ml c7695ml = new C7695ml(c7629llArr);
        for (int i2 = 0; i2 < length; i2++) {
            C7629ll c7629ll2 = c7629llArr[i2];
            c7629ll2.getClass();
            C7629ll.f51776h.set(c7629ll2, c7695ml);
        }
        if (C7770nu.f53601g.get(c7770nu) instanceof InterfaceC13674w91) {
            c7770nu.m32866w(c7695ml);
        } else {
            c7695ml.m32526b();
        }
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }
}
