package p000;

import com.ironsource.C4933c7;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p000.Le2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Pe2 implements InterfaceC11980lp0, InterfaceC12300nn0 {

    /* renamed from: a */
    public final C0235DY f11733a;

    /* renamed from: b */
    public final ConcurrentHashMap f11734b;

    public Pe2(Re2 re2, C0235DY c0235dy) {
        AbstractC10379bz0.m10865q(re2, "triggerModelStore");
        AbstractC10379bz0.m10865q(c0235dy, "_dynamicTriggerController");
        this.f11733a = c0235dy;
        this.f11734b = new ConcurrentHashMap();
        re2.f22225c.mo2069i(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0052 A[RETURN] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m5660f(java.lang.Number r4, java.lang.Number r5, p000.Le2.EnumC0782b r6) {
        /*
            double r0 = r4.doubleValue()
            double r4 = r5.doubleValue()
            int[] r2 = p000.Me2.f9470a
            int r3 = r6.ordinal()
            r2 = r2[r3]
            r3 = 0
            switch(r2) {
                case 1: goto L4c;
                case 2: goto L47;
                case 3: goto L34;
                case 4: goto L34;
                case 5: goto L34;
                case 6: goto L2f;
                case 7: goto L2a;
                case 8: goto L23;
                case 9: goto L1a;
                default: goto L14;
            }
        L14:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L1a:
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 > 0) goto L50
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L52
            goto L50
        L23:
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 < 0) goto L50
            if (r4 != 0) goto L52
            goto L50
        L2a:
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L52
            goto L50
        L2f:
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 >= 0) goto L52
            goto L50
        L34:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Attempted to use an invalid operator with a numeric value: "
            r4.<init>(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r5 = 0
            p000.PS0.m5635b(r4, r5)
            return r3
        L47:
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L50
            goto L52
        L4c:
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L52
        L50:
            r4 = 1
            return r4
        L52:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Pe2.m5660f(java.lang.Number, java.lang.Number, Le2$b):boolean");
    }

    /* renamed from: k */
    public static boolean m5661k(String str, String str2, Le2.EnumC0782b enumC0782b) {
        int i = Me2.f9470a[enumC0782b.ordinal()];
        if (i == 1) {
            return AbstractC10379bz0.m10859k(str, str2);
        }
        if (i == 2) {
            return !AbstractC10379bz0.m10859k(str, str2);
        }
        PS0.m5635b("Attempted to use an invalid operator for a string trigger comparison: " + enumC0782b, null);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0173, code lost:
    
        if (((java.util.Collection) r4).contains(r5.f8802e) != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x018c, code lost:
    
        if (m5661k(r7, (java.lang.String) r4, r3) != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01a5, code lost:
    
        if (m5660f(r7, (java.lang.Number) r4, r3) != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00df, code lost:
    
        if (p000.C0235DY.m1524a(r13, r9) == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0156, code lost:
    
        if (r3 == p000.Le2.EnumC0782b.NOT_EXISTS) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01fe A[LOOP:1: B:10:0x002c->B:16:0x01fe, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x0053, B:33:0x005b, B:38:0x009f, B:39:0x00c3, B:40:0x00c6, B:43:0x010b, B:50:0x0124, B:53:0x012e, B:55:0x00db, B:58:0x00e4, B:61:0x00ed, B:69:0x00fd, B:75:0x006d, B:78:0x0075, B:81:0x007d, B:82:0x009e, B:83:0x0089, B:85:0x0095, B:86:0x009a), top: B:29:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010b A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x0053, B:33:0x005b, B:38:0x009f, B:39:0x00c3, B:40:0x00c6, B:43:0x010b, B:50:0x0124, B:53:0x012e, B:55:0x00db, B:58:0x00e4, B:61:0x00ed, B:69:0x00fd, B:75:0x006d, B:78:0x0075, B:81:0x007d, B:82:0x009e, B:83:0x0089, B:85:0x0095, B:86:0x009a), top: B:29:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00db A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x0053, B:33:0x005b, B:38:0x009f, B:39:0x00c3, B:40:0x00c6, B:43:0x010b, B:50:0x0124, B:53:0x012e, B:55:0x00db, B:58:0x00e4, B:61:0x00ed, B:69:0x00fd, B:75:0x006d, B:78:0x0075, B:81:0x007d, B:82:0x009e, B:83:0x0089, B:85:0x0095, B:86:0x009a), top: B:29:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x0053, B:33:0x005b, B:38:0x009f, B:39:0x00c3, B:40:0x00c6, B:43:0x010b, B:50:0x0124, B:53:0x012e, B:55:0x00db, B:58:0x00e4, B:61:0x00ed, B:69:0x00fd, B:75:0x006d, B:78:0x0075, B:81:0x007d, B:82:0x009e, B:83:0x0089, B:85:0x0095, B:86:0x009a), top: B:29:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0104  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m5662a(p000.C9986Ys0 r21) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Pe2.m5662a(Ys0):boolean");
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: b */
    public final boolean m5663b(C9986Ys0 c9986Ys0, Collection collection) {
        AbstractC10379bz0.m10865q(c9986Ys0, "message");
        AbstractC10379bz0.m10865q(collection, "triggersKeys");
        ?? r6 = c9986Ys0.f18867c;
        if (r6 == 0) {
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = r6.iterator();
            while (it2.hasNext()) {
                for (Le2 le2 : (List) it2.next()) {
                    if (AbstractC10379bz0.m10859k(str, le2.f8800c) || AbstractC10379bz0.m10859k(str, le2.f8798a)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p000.InterfaceC12300nn0
    /* renamed from: c */
    public final void mo5664c(T01 t01, String str) {
        AbstractC10379bz0.m10865q(t01, "args");
        AbstractC10379bz0.m10865q(str, "tag");
        Qe2 qe2 = (Qe2) t01.f14305a;
        String key = qe2.getKey();
        Object value = qe2.getValue();
        synchronized (this.f11734b) {
            this.f11734b.put(key, value);
        }
        this.f11733a.f2720c.m2065a(new Oe2(qe2));
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: e */
    public final boolean m5665e(C9986Ys0 c9986Ys0) {
        ?? r4 = c9986Ys0.f18867c;
        if (r4 == 0 || r4.isEmpty()) {
            return false;
        }
        Iterator it = r4.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                Le2.EnumC0781a enumC0781a = ((Le2) it2.next()).f8799b;
                if (enumC0781a == Le2.EnumC0781a.CUSTOM || enumC0781a == Le2.EnumC0781a.UNKNOWN) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p000.InterfaceC12300nn0
    /* renamed from: g */
    public final void mo5666g(Q01 q01, String str) {
        Qe2 qe2 = (Qe2) q01;
        AbstractC10379bz0.m10865q(qe2, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        String key = qe2.getKey();
        Object value = qe2.getValue();
        synchronized (this.f11734b) {
            this.f11734b.put(key, value);
        }
        this.f11733a.f2720c.m2065a(new Ne2(qe2));
    }

    @Override // p000.InterfaceC12300nn0
    /* renamed from: h */
    public final void mo5667h(Q01 q01, String str) {
        Qe2 qe2 = (Qe2) q01;
        AbstractC10379bz0.m10865q(qe2, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
        String key = qe2.getKey();
        synchronized (this.f11734b) {
            this.f11734b.remove(key);
        }
    }

    @Override // p000.InterfaceC12463om0
    /* renamed from: i */
    public final void mo2069i(Object obj) {
        this.f11733a.f2720c.mo2069i((InterfaceC12143mp0) obj);
    }
}
