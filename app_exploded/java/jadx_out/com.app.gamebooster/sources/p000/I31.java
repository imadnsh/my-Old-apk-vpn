package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I31 extends AbstractC10356br1 {

    /* renamed from: a */
    public final LinkedHashMap f6169a;

    /* renamed from: b */
    public final K71 f6170b;

    public I31(LinkedHashMap linkedHashMap, boolean z) {
        this.f6169a = linkedHashMap;
        this.f6170b = new K71(z);
    }

    @Override // p000.AbstractC10356br1
    /* renamed from: a */
    public final Map mo3409a() {
        Pair pair;
        Set<Map.Entry> entrySet = this.f6169a.entrySet();
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(entrySet, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                AbstractC10379bz0.m10864p(copyOf, "copyOf(this, size)");
                pair = new Pair(key, copyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.f51157a, pair.f51158b);
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        AbstractC10379bz0.m10864p(unmodifiableMap, "unmodifiableMap(map)");
        return unmodifiableMap;
    }

    @Override // p000.AbstractC10356br1
    /* renamed from: b */
    public final Object mo3410b(C10037Zq1 c10037Zq1) {
        AbstractC10379bz0.m10865q(c10037Zq1, "key");
        Object obj = this.f6169a.get(c10037Zq1);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    /* renamed from: e */
    public final void m3411e() {
        if (((AtomicBoolean) this.f6170b.f7670b).get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x002c->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p000.I31
            r1 = 0
            if (r0 != 0) goto L6
            goto L62
        L6:
            I31 r7 = (p000.I31) r7
            java.util.LinkedHashMap r0 = r7.f6169a
            java.util.LinkedHashMap r2 = r6.f6169a
            r3 = 1
            if (r0 != r2) goto L10
            goto L63
        L10:
            int r0 = r0.size()
            int r4 = r2.size()
            if (r0 == r4) goto L1b
            goto L62
        L1b:
            java.util.LinkedHashMap r7 = r7.f6169a
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L24
            goto L63
        L24:
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L2c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r7.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r4 = r0.getKey()
            java.lang.Object r4 = r2.get(r4)
            if (r4 == 0) goto L5f
            java.lang.Object r0 = r0.getValue()
            boolean r5 = r0 instanceof byte[]
            if (r5 == 0) goto L5a
            boolean r5 = r4 instanceof byte[]
            if (r5 == 0) goto L5f
            byte[] r0 = (byte[]) r0
            byte[] r4 = (byte[]) r4
            boolean r0 = java.util.Arrays.equals(r0, r4)
            if (r0 == 0) goto L5f
            r0 = r3
            goto L60
        L5a:
            boolean r0 = p000.AbstractC10379bz0.m10859k(r0, r4)
            goto L60
        L5f:
            r0 = r1
        L60:
            if (r0 != 0) goto L2c
        L62:
            return r1
        L63:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.I31.equals(java.lang.Object):boolean");
    }

    /* renamed from: f */
    public final void m3412f(C10037Zq1 c10037Zq1) {
        AbstractC10379bz0.m10865q(c10037Zq1, "key");
        m3411e();
        this.f6169a.remove(c10037Zq1);
    }

    /* renamed from: g */
    public final void m3413g(C10037Zq1 c10037Zq1, Object obj) {
        AbstractC10379bz0.m10865q(c10037Zq1, "key");
        m3414h(c10037Zq1, obj);
    }

    /* renamed from: h */
    public final void m3414h(C10037Zq1 c10037Zq1, Object obj) {
        AbstractC10379bz0.m10865q(c10037Zq1, "key");
        m3411e();
        if (obj == null) {
            m3412f(c10037Zq1);
            return;
        }
        boolean z = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.f6169a;
        if (z) {
            Set unmodifiableSet = Collections.unmodifiableSet(AbstractC8207tz.m34829y1((Set) obj));
            AbstractC10379bz0.m10864p(unmodifiableSet, "unmodifiableSet(set.toSet())");
            linkedHashMap.put(c10037Zq1, unmodifiableSet);
        } else {
            if (!(obj instanceof byte[])) {
                linkedHashMap.put(c10037Zq1, obj);
                return;
            }
            byte[] bArr = (byte[]) obj;
            byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(this, size)");
            linkedHashMap.put(c10037Zq1, copyOf);
        }
    }

    public final int hashCode() {
        Iterator it = this.f6169a.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i;
    }

    public final String toString() {
        return AbstractC8207tz.m34802X0(this.f6169a.entrySet(), ",\n", "{\n", "\n}", C7952qL.f55452C, 24);
    }

    public /* synthetic */ I31(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
