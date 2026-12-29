package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* renamed from: GD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0406GD implements InterfaceC10503cm0 {

    /* renamed from: a */
    public final C11537j41 f4850a = new C11537j41();

    /* renamed from: b */
    public final LinkedHashMap f4851b = new LinkedHashMap();

    /* renamed from: c */
    public final ArrayList f4852c = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m2515a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f4852c;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            InterfaceC10340bm0 interfaceC10340bm0 = (InterfaceC10340bm0) pair.f51157a;
            InterfaceC0344FG interfaceC0344FG = (InterfaceC1012PA) pair.f51158b;
            C13124sp0 c13124sp0 = (C13124sp0) interfaceC10340bm0;
            c13124sp0.getClass();
            LinkedHashMap linkedHashMap = this.f4851b;
            AbstractC10379bz0.m10865q(linkedHashMap, "indexedTokens");
            Map map = (Map) linkedHashMap.get(c13124sp0.f57234a);
            if (map != null) {
                EnumC13287tp0 enumC13287tp0 = EnumC13287tp0.USER;
                if (map.get(enumC13287tp0) != null) {
                    Map map2 = (Map) linkedHashMap.get(c13124sp0.f57234a);
                    Object obj = null;
                    if (map2 != null) {
                        Iterator it2 = AbstractC7626li.m32302u0(new C13374uK1[]{map2.get(enumC13287tp0), map2.get(EnumC13287tp0.SUBSCRIPTION)}).iterator();
                        if (it2.hasNext()) {
                            obj = it2.next();
                            if (it2.hasNext()) {
                                String str = ((C13374uK1) obj).f58368a;
                                do {
                                    Object next = it2.next();
                                    String str2 = ((C13374uK1) next).f58368a;
                                    if (str.compareTo(str2) < 0) {
                                        obj = next;
                                        str = str2;
                                    }
                                } while (it2.hasNext());
                            }
                        }
                        obj = (C13374uK1) obj;
                    }
                    if (!((C12209nB0) interfaceC0344FG).m32621R()) {
                        ((C1079QA) interfaceC0344FG).m32623T(obj);
                    }
                    arrayList.add(new Pair(interfaceC10340bm0, interfaceC0344FG));
                }
            }
        }
        arrayList2.removeAll(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m2516b(p000.C13124sp0 r5, p000.AbstractC0017AF r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof p000.C0277ED
            if (r0 == 0) goto L13
            r0 = r6
            ED r0 = (p000.C0277ED) r0
            int r1 = r0.f3232k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3232k = r1
            goto L18
        L13:
            ED r0 = new ED
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f3230i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f3232k
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            j41 r5 = r0.f3229h
            sp0 r1 = r0.f3228g
            GD r0 = r0.f3227f
            p000.AbstractC13426uh0.m34954S(r6)
            r6 = r5
            r5 = r1
            goto L4c
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            p000.AbstractC13426uh0.m34954S(r6)
            r0.f3227f = r4
            r0.f3228g = r5
            j41 r6 = r4.f4850a
            r0.f3229h = r6
            r0.f3232k = r3
            java.lang.Object r0 = r6.m31419e(r0)
            if (r0 != r1) goto L4b
            return r1
        L4b:
            r0 = r4
        L4c:
            r1 = 0
            QA r2 = p000.C90.m1075a()     // Catch: java.lang.Throwable -> L62
            kotlin.Pair r3 = new kotlin.Pair     // Catch: java.lang.Throwable -> L62
            r3.<init>(r5, r2)     // Catch: java.lang.Throwable -> L62
            java.util.ArrayList r5 = r0.f4852c     // Catch: java.lang.Throwable -> L62
            r5.add(r3)     // Catch: java.lang.Throwable -> L62
            r0.m2515a()     // Catch: java.lang.Throwable -> L62
            r6.m31421g(r1)
            return r2
        L62:
            r5 = move-exception
            r6.m31421g(r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0406GD.m2516b(sp0, AF):java.lang.Object");
    }

    /* renamed from: c */
    public final void m2517c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f4852c;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            InterfaceC10340bm0 interfaceC10340bm0 = (InterfaceC10340bm0) pair.f51157a;
            InterfaceC0344FG interfaceC0344FG = (InterfaceC1012PA) pair.f51158b;
            interfaceC10340bm0.getClass();
            if (!((C12209nB0) interfaceC0344FG).m32621R()) {
                ((C1079QA) interfaceC0344FG).m32623T(null);
            }
            arrayList.add(new Pair(interfaceC10340bm0, interfaceC0344FG));
        }
        arrayList2.removeAll(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:12:0x0055, B:14:0x005d, B:15:0x0068), top: B:11:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m2518d(java.lang.String r5, p000.EnumC13287tp0 r6, p000.C13374uK1 r7, p000.AbstractC0017AF r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof p000.C0341FD
            if (r0 == 0) goto L13
            r0 = r8
            FD r0 = (p000.C0341FD) r0
            int r1 = r0.f4106m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4106m = r1
            goto L18
        L13:
            FD r0 = new FD
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f4104k
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f4106m
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            j41 r5 = r0.f4103j
            uK1 r7 = r0.f4102i
            tp0 r6 = r0.f4101h
            java.lang.String r1 = r0.f4100g
            GD r0 = r0.f4099f
            p000.AbstractC13426uh0.m34954S(r8)
            r8 = r5
            r5 = r1
            goto L54
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            p000.AbstractC13426uh0.m34954S(r8)
            r0.f4099f = r4
            r0.f4100g = r5
            r0.f4101h = r6
            r0.f4102i = r7
            j41 r8 = r4.f4850a
            r0.f4103j = r8
            r0.f4106m = r3
            java.lang.Object r0 = r8.m31419e(r0)
            if (r0 != r1) goto L53
            return r1
        L53:
            r0 = r4
        L54:
            r1 = 0
            java.util.LinkedHashMap r2 = r0.f4851b     // Catch: java.lang.Throwable -> L66
            java.lang.Object r3 = r2.get(r5)     // Catch: java.lang.Throwable -> L66
            if (r3 != 0) goto L68
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L66
            r3.<init>()     // Catch: java.lang.Throwable -> L66
            r2.put(r5, r3)     // Catch: java.lang.Throwable -> L66
            goto L68
        L66:
            r5 = move-exception
            goto L76
        L68:
            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Throwable -> L66
            r3.put(r6, r7)     // Catch: java.lang.Throwable -> L66
            r0.m2515a()     // Catch: java.lang.Throwable -> L66
            r8.m31421g(r1)
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        L76:
            r8.m31421g(r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0406GD.m2518d(java.lang.String, tp0, uK1, AF):java.lang.Object");
    }
}
