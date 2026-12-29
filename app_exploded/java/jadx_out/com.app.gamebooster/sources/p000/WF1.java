package p000;

import com.adapty.internal.crossplatform.SerializationExclusionStrategy;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WF1 implements InterfaceC12770qf2 {

    /* renamed from: a */
    public final C11437iV1 f16820a;

    /* renamed from: b */
    public final H60 f16821b;

    /* renamed from: c */
    public final M20 f16822c;

    /* renamed from: d */
    public final C13679wB0 f16823d;

    /* renamed from: e */
    public final List f16824e;

    public WF1(C11437iV1 c11437iV1, H60 h60, M20 m20, C13679wB0 c13679wB0, List list) {
        this.f16820a = c11437iV1;
        this.f16821b = h60;
        this.f16822c = m20;
        this.f16823d = c13679wB0;
        this.f16824e = list;
    }

    /* renamed from: a */
    public static void m7891a(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + NF1.m4910c(field) + " and " + NF1.m4910c(field2) + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("duplicate-fields"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0193 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b5  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.UF1 m7892b(p000.C9696Ti0 r29, p000.Rg2 r30, java.lang.Class r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.WF1.m7892b(Ti0, Rg2, java.lang.Class, boolean):UF1");
    }

    /* renamed from: c */
    public final boolean m7893c(Field field, boolean z) {
        boolean z2;
        M20 m20 = this.f16822c;
        m20.getClass();
        if ((136 & field.getModifiers()) == 0 && !field.isSynthetic() && !m20.m4616b(field.getType(), z)) {
            List list = z ? m20.f9140a : m20.f9141b;
            if (!list.isEmpty()) {
                C13827x60 c13827x60 = new C13827x60(field);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((SerializationExclusionStrategy) it.next()).shouldSkipField(c13827x60)) {
                    }
                }
            }
            z2 = false;
            return !z2;
        }
        z2 = true;
        return !z2;
    }

    @Override // p000.InterfaceC12770qf2
    public final AbstractC12607pf2 create(C9696Ti0 c9696Ti0, Rg2 rg2) {
        Class rawType = rg2.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        AbstractC6490eM abstractC6490eM = NF1.f10043a;
        if (!Modifier.isStatic(rawType.getModifiers()) && (rawType.isAnonymousClass() || rawType.isLocalClass())) {
            return new C9480Pi0(2);
        }
        AbstractC1676ZI.m8945x(this.f16824e);
        return NF1.f10043a.mo4327Z(rawType) ? new VF1(rawType, m7892b(c9696Ti0, rg2, rawType, true)) : new TF1(this.f16820a.m30301h(rg2), m7892b(c9696Ti0, rg2, rawType, false));
    }
}
