package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: if0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11461if0 {

    /* renamed from: c */
    public static final C11461if0 f47226c = new C11461if0(Uv2.m7484S(C10482cf0.f22695c, C10972ff0.f45096c, C10646df0.f43514c, C10809ef0.f44283c));

    /* renamed from: a */
    public final List f47227a;

    /* renamed from: b */
    public final LinkedHashMap f47228b;

    public C11461if0(List list) {
        this.f47227a = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            C9576Rc0 c9576Rc0 = ((AbstractC11135gf0) obj).f45727a;
            Object obj2 = linkedHashMap.get(c9576Rc0);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(c9576Rc0, obj2);
            }
            ((List) obj2).add(obj);
        }
        this.f47228b = linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001a A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C11298hf0 m30351a(p000.C9576Rc0 r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "packageFqName"
            p000.AbstractC10379bz0.m10865q(r9, r0)
            java.lang.String r0 = "className"
            p000.AbstractC10379bz0.m10865q(r10, r0)
            java.util.LinkedHashMap r0 = r8.f47228b
            java.lang.Object r9 = r0.get(r9)
            java.util.List r9 = (java.util.List) r9
            r0 = 0
            if (r9 != 0) goto L16
            goto L6f
        L16:
            java.util.Iterator r9 = r9.iterator()
        L1a:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L6f
            java.lang.Object r1 = r9.next()
            gf0 r1 = (p000.AbstractC11135gf0) r1
            java.lang.String r2 = r1.f45728b
            r3 = 0
            boolean r2 = p000.E12.m1735v0(r10, r2, r3)
            if (r2 == 0) goto L1a
            java.lang.String r2 = r1.f45728b
            int r2 = r2.length()
            java.lang.String r2 = r10.substring(r2)
            java.lang.String r4 = "substring(...)"
            p000.AbstractC10379bz0.m10864p(r2, r4)
            int r4 = r2.length()
            if (r4 != 0) goto L46
        L44:
            r2 = r0
            goto L63
        L46:
            int r4 = r2.length()
            r5 = r3
        L4b:
            if (r3 >= r4) goto L5f
            char r6 = r2.charAt(r3)
            int r6 = r6 + (-48)
            if (r6 < 0) goto L44
            r7 = 10
            if (r6 >= r7) goto L44
            int r5 = r5 * 10
            int r5 = r5 + r6
            int r3 = r3 + 1
            goto L4b
        L5f:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
        L63:
            if (r2 == 0) goto L1a
            int r9 = r2.intValue()
            hf0 r10 = new hf0
            r10.<init>(r1, r9)
            return r10
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11461if0.m30351a(Rc0, java.lang.String):hf0");
    }
}
