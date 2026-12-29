package p000;

import android.view.View;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: ku2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11834ku2 implements PN0 {

    /* renamed from: a */
    public final /* synthetic */ C8224uF f51230a;

    /* renamed from: b */
    public final /* synthetic */ C7685mb f51231b;

    /* renamed from: c */
    public final /* synthetic */ VD1 f51232c;

    /* renamed from: d */
    public final /* synthetic */ YE1 f51233d;

    /* renamed from: e */
    public final /* synthetic */ View f51234e;

    public C11834ku2(C8224uF c8224uF, C7685mb c7685mb, VD1 vd1, YE1 ye1, View view) {
        this.f51230a = c8224uF;
        this.f51231b = c7685mb;
        this.f51232c = vd1;
        this.f51233d = ye1;
        this.f51234e = view;
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        boolean z;
        InterfaceC7640lu interfaceC7640lu = null;
        switch (AbstractC11345hu2.f46692a[en0.ordinal()]) {
            case 1:
                AbstractC13263th0.m34687G(this.f51230a, null, EnumC1408VG.f16170d, new C11671ju2(this.f51233d, this.f51232c, xn0, this, this.f51234e, null), 1);
                return;
            case 2:
                C7685mb c7685mb = this.f51231b;
                if (c7685mb != null) {
                    C12273ne0 c12273ne0 = (C12273ne0) c7685mb.f52588c;
                    synchronized (c12273ne0.f53351b) {
                        try {
                            synchronized (c12273ne0.f53351b) {
                                z = c12273ne0.f53350a;
                            }
                            if (!z) {
                                ArrayList arrayList = (ArrayList) c12273ne0.f53352c;
                                c12273ne0.f53352c = (ArrayList) c12273ne0.f53353d;
                                c12273ne0.f53353d = arrayList;
                                c12273ne0.f53350a = true;
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    ((InterfaceC8489yF) arrayList.get(i)).resumeWith(Ti2.f14964a);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                VD1 vd1 = this.f51232c;
                synchronized (vd1.f16136d) {
                    if (vd1.f16153u) {
                        vd1.f16153u = false;
                        interfaceC7640lu = vd1.m7617y();
                    }
                }
                if (interfaceC7640lu != null) {
                    ((C7770nu) interfaceC7640lu).resumeWith(Ti2.f14964a);
                    return;
                }
                return;
            case 3:
                VD1 vd12 = this.f51232c;
                synchronized (vd12.f16136d) {
                    vd12.f16153u = true;
                }
                return;
            case 4:
                this.f51232c.m7616x();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
