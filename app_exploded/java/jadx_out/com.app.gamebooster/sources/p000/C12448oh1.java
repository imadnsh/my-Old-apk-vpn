package p000;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: oh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12448oh1 implements InterfaceC10509co0 {

    /* renamed from: a */
    public final InterfaceC11808km0 f54210a;

    public C12448oh1(InterfaceC11808km0 interfaceC11808km0) {
        AbstractC10379bz0.m10865q(interfaceC11808km0, "_databaseProvider");
        this.f54210a = interfaceC11808km0;
    }

    /* renamed from: a */
    public static final void m33058a(C12448oh1 c12448oh1, EnumC12653pv0 enumC12653pv0, C12775qh1 c12775qh1, C12775qh1 c12775qh12, String str, C12612ph1 c12612ph1) {
        c12448oh1.getClass();
        int i = AbstractC10653dh1.f43527a[enumC12653pv0.ordinal()];
        if (i == 1) {
            c12775qh1.f55713b = new JSONArray(str);
            if (c12612ph1 != null) {
                c12612ph1.f54978a = c12775qh1;
                return;
            } else {
                new C12612ph1(c12775qh1, null);
                return;
            }
        }
        if (i != 2) {
            return;
        }
        c12775qh12.f55713b = new JSONArray(str);
        if (c12612ph1 != null) {
            c12612ph1.f54979b = c12775qh12;
        } else {
            new C12612ph1(null, c12775qh12);
        }
    }

    /* renamed from: b */
    public static void m33059b(ArrayList arrayList, JSONArray jSONArray, EnumC11672jv0 enumC11672jv0) {
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    String string = jSONArray.getString(i);
                    AbstractC10379bz0.m10862n(string);
                    arrayList.add(new C1580Xs(string, enumC11672jv0));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: c */
    public final Object m33060c(C9531Qg1 c9531Qg1, AbstractC0017AF abstractC0017AF) {
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        Object m34711c0 = AbstractC13263th0.m34711c0(ExecutorC0554IO.f6345b, new C10979fh1(this, c9531Qg1, null), abstractC0017AF);
        return m34711c0 == EnumC1281TG.f14601a ? m34711c0 : Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33061d(p000.AbstractC0017AF r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p000.C11142gh1
            if (r0 == 0) goto L13
            r0 = r7
            gh1 r0 = (p000.C11142gh1) r0
            int r1 = r0.f45769i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45769i = r1
            goto L18
        L13:
            gh1 r0 = new gh1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f45767g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f45769i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.util.ArrayList r0 = r0.f45766f
            p000.AbstractC13426uh0.m34954S(r7)
            return r0
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L31:
            p000.AbstractC13426uh0.m34954S(r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            AP r2 = p000.AbstractC0624JU.f7176a
            IO r2 = p000.ExecutorC0554IO.f6345b
            ih1 r4 = new ih1
            r5 = 0
            r4.<init>(r6, r7, r5)
            r0.f45766f = r7
            r0.f45769i = r3
            java.lang.Object r0 = p000.AbstractC13263th0.m34711c0(r2, r4, r0)
            if (r0 != r1) goto L4e
            return r1
        L4e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12448oh1.m33061d(AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33062e(java.lang.String r11, java.util.List r12, p000.AbstractC0017AF r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof p000.C11631jh1
            if (r0 == 0) goto L13
            r0 = r13
            jh1 r0 = (p000.C11631jh1) r0
            int r1 = r0.f50239i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50239i = r1
            goto L18
        L13:
            jh1 r0 = new jh1
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.f50237g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f50239i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.util.ArrayList r11 = r0.f50236f
            p000.AbstractC13426uh0.m34954S(r13)
            return r11
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            p000.AbstractC13426uh0.m34954S(r13)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            AP r13 = p000.AbstractC0624JU.f7176a
            IO r13 = p000.ExecutorC0554IO.f6345b
            lh1 r4 = new lh1
            r9 = 0
            r7 = r10
            r6 = r11
            r5 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f50236f = r8
            r0.f50239i = r3
            java.lang.Object r11 = p000.AbstractC13263th0.m34711c0(r13, r4, r0)
            if (r11 != r1) goto L51
            return r1
        L51:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12448oh1.m33062e(java.lang.String, java.util.List, AF):java.lang.Object");
    }
}
