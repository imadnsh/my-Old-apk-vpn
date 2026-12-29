package p000;

import java.util.AbstractSet;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PO0 extends AbstractSet {

    /* renamed from: a */
    public final /* synthetic */ int f11549a;

    /* renamed from: b */
    public final /* synthetic */ RO0 f11550b;

    public /* synthetic */ PO0(RO0 ro0, int i) {
        this.f11549a = i;
        this.f11550b = ro0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f11549a) {
            case 0:
                this.f11550b.clear();
                break;
            default:
                this.f11550b.clear();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean contains(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = r4.f11549a
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            RO0 r0 = r4.f11550b
            boolean r5 = r0.containsKey(r5)
            return r5
        Lc:
            boolean r0 = r5 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 == 0) goto L34
            RO0 r0 = r4.f11550b
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r2 = r5.getKey()
            r3 = 0
            if (r2 == 0) goto L21
            QO0 r0 = r0.m6370a(r2, r1)     // Catch: java.lang.ClassCastException -> L21
            goto L22
        L21:
            r0 = r3
        L22:
            if (r0 == 0) goto L31
            java.lang.Object r2 = r0.f12444h
            java.lang.Object r5 = r5.getValue()
            boolean r5 = java.util.Objects.equals(r2, r5)
            if (r5 == 0) goto L31
            r3 = r0
        L31:
            if (r3 == 0) goto L34
            r1 = 1
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.PO0.contains(java.lang.Object):boolean");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f11549a) {
            case 0:
                return new OO0(this.f11550b, 0);
            default:
                return new OO0(this.f11550b, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean remove(java.lang.Object r6) {
        /*
            r5 = this;
            int r0 = r5.f11549a
            switch(r0) {
                case 0: goto L19;
                default: goto L5;
            }
        L5:
            r0 = 0
            RO0 r1 = r5.f11550b
            r2 = 0
            if (r6 == 0) goto Lf
            QO0 r2 = r1.m6370a(r6, r0)     // Catch: java.lang.ClassCastException -> Lf
        Lf:
            r6 = 1
            if (r2 == 0) goto L15
            r1.m6372c(r2, r6)
        L15:
            if (r2 == 0) goto L18
            r0 = r6
        L18:
            return r0
        L19:
            boolean r0 = r6 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L1f
            goto L46
        L1f:
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r0 = r6.getKey()
            RO0 r2 = r5.f11550b
            r3 = 0
            if (r0 == 0) goto L2f
            QO0 r0 = r2.m6370a(r0, r1)     // Catch: java.lang.ClassCastException -> L2f
            goto L30
        L2f:
            r0 = r3
        L30:
            if (r0 == 0) goto L3f
            java.lang.Object r4 = r0.f12444h
            java.lang.Object r6 = r6.getValue()
            boolean r6 = java.util.Objects.equals(r4, r6)
            if (r6 == 0) goto L3f
            r3 = r0
        L3f:
            if (r3 != 0) goto L42
            goto L46
        L42:
            r1 = 1
            r2.m6372c(r3, r1)
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.PO0.remove(java.lang.Object):boolean");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f11549a) {
        }
        return this.f11550b.f13083d;
    }
}
