package p000;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;

/* renamed from: fI0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10921fI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f44870a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC11247hI0 f44871b;

    public /* synthetic */ C10921fI0(AbstractC11247hI0 abstractC11247hI0, int i) {
        this.f44870a = i;
        this.f44871b = abstractC11247hI0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        int i = this.f44870a;
        AbstractC11247hI0 abstractC11247hI0 = this.f44871b;
        switch (i) {
            case 0:
                return Arrays.asList(abstractC11247hI0.m30016l().mo3719L(GZ1.f5082l), abstractC11247hI0.m30016l().mo3719L(GZ1.f5084n), abstractC11247hI0.m30016l().mo3719L(GZ1.f5085o), abstractC11247hI0.m30016l().mo3719L(GZ1.f5083m));
            default:
                EnumMap enumMap = new EnumMap(EnumC9931Xr1.class);
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                for (EnumC9931Xr1 enumC9931Xr1 : EnumC9931Xr1.values()) {
                    String m32911b = enumC9931Xr1.f18034a.m32911b();
                    if (m32911b == null) {
                        AbstractC11247hI0.m30002a(47);
                        throw null;
                    }
                    KU1 mo2810h = abstractC11247hI0.m30015k(m32911b).mo2810h();
                    if (mo2810h == null) {
                        AbstractC11247hI0.m30002a(48);
                        throw null;
                    }
                    String m32911b2 = enumC9931Xr1.f18035b.m32911b();
                    if (m32911b2 == null) {
                        AbstractC11247hI0.m30002a(47);
                        throw null;
                    }
                    KU1 mo2810h2 = abstractC11247hI0.m30015k(m32911b2).mo2810h();
                    if (mo2810h2 == null) {
                        AbstractC11247hI0.m30002a(48);
                        throw null;
                    }
                    enumMap.put((EnumMap) enumC9931Xr1, (EnumC9931Xr1) mo2810h2);
                    hashMap.put(mo2810h, mo2810h2);
                    hashMap2.put(mo2810h2, mo2810h);
                }
                return new C11084gI0(enumMap, hashMap, hashMap2);
        }
    }
}
