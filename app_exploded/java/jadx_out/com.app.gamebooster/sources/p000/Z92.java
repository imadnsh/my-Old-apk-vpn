package p000;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Z92 {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f19067b = AtomicIntegerFieldUpdater.newUpdater(Z92.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a */
    public AbstractRunnableC13326u20[] f19068a;

    /* renamed from: a */
    public final void m8845a(AbstractRunnableC13326u20 abstractRunnableC13326u20) {
        abstractRunnableC13326u20.m34837c((C13489v20) this);
        AbstractRunnableC13326u20[] abstractRunnableC13326u20Arr = this.f19068a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f19067b;
        if (abstractRunnableC13326u20Arr == null) {
            abstractRunnableC13326u20Arr = new AbstractRunnableC13326u20[4];
            this.f19068a = abstractRunnableC13326u20Arr;
        } else if (atomicIntegerFieldUpdater.get(this) >= abstractRunnableC13326u20Arr.length) {
            Object[] copyOf = Arrays.copyOf(abstractRunnableC13326u20Arr, atomicIntegerFieldUpdater.get(this) * 2);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            abstractRunnableC13326u20Arr = (AbstractRunnableC13326u20[]) copyOf;
            this.f19068a = abstractRunnableC13326u20Arr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        abstractRunnableC13326u20Arr[i] = abstractRunnableC13326u20;
        abstractRunnableC13326u20.f58160b = i;
        m8847c(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (r6.compareTo(r7) < 0) goto L18;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractRunnableC13326u20 m8846b(int r9) {
        /*
            r8 = this;
            u20[] r0 = r8.f19068a
            p000.AbstractC10379bz0.m10862n(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = p000.Z92.f19067b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L7a
            int r2 = r1.get(r8)
            r8.m8848d(r9, r2)
            int r2 = r9 + (-1)
            int r2 = r2 / 2
            if (r9 <= 0) goto L3a
            r4 = r0[r9]
            p000.AbstractC10379bz0.m10862n(r4)
            r5 = r0[r2]
            p000.AbstractC10379bz0.m10862n(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L3a
            r8.m8848d(r9, r2)
            r8.m8847c(r2)
            goto L7a
        L3a:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L45
            goto L7a
        L45:
            u20[] r5 = r8.f19068a
            p000.AbstractC10379bz0.m10862n(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L63
            r6 = r5[r2]
            p000.AbstractC10379bz0.m10862n(r6)
            r7 = r5[r4]
            p000.AbstractC10379bz0.m10862n(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L63
            goto L64
        L63:
            r2 = r4
        L64:
            r4 = r5[r9]
            p000.AbstractC10379bz0.m10862n(r4)
            r5 = r5[r2]
            p000.AbstractC10379bz0.m10862n(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L75
            goto L7a
        L75:
            r8.m8848d(r9, r2)
            r9 = r2
            goto L3a
        L7a:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            p000.AbstractC10379bz0.m10862n(r9)
            r2 = 0
            r9.m34837c(r2)
            r9.f58160b = r3
            int r1 = r1.get(r8)
            r0[r1] = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Z92.m8846b(int):u20");
    }

    /* renamed from: c */
    public final void m8847c(int i) {
        while (i > 0) {
            AbstractRunnableC13326u20[] abstractRunnableC13326u20Arr = this.f19068a;
            AbstractC10379bz0.m10862n(abstractRunnableC13326u20Arr);
            int i2 = (i - 1) / 2;
            AbstractRunnableC13326u20 abstractRunnableC13326u20 = abstractRunnableC13326u20Arr[i2];
            AbstractC10379bz0.m10862n(abstractRunnableC13326u20);
            AbstractRunnableC13326u20 abstractRunnableC13326u202 = abstractRunnableC13326u20Arr[i];
            AbstractC10379bz0.m10862n(abstractRunnableC13326u202);
            if (abstractRunnableC13326u20.compareTo(abstractRunnableC13326u202) <= 0) {
                return;
            }
            m8848d(i, i2);
            i = i2;
        }
    }

    /* renamed from: d */
    public final void m8848d(int i, int i2) {
        AbstractRunnableC13326u20[] abstractRunnableC13326u20Arr = this.f19068a;
        AbstractC10379bz0.m10862n(abstractRunnableC13326u20Arr);
        AbstractRunnableC13326u20 abstractRunnableC13326u20 = abstractRunnableC13326u20Arr[i2];
        AbstractC10379bz0.m10862n(abstractRunnableC13326u20);
        AbstractRunnableC13326u20 abstractRunnableC13326u202 = abstractRunnableC13326u20Arr[i];
        AbstractC10379bz0.m10862n(abstractRunnableC13326u202);
        abstractRunnableC13326u20Arr[i] = abstractRunnableC13326u20;
        abstractRunnableC13326u20Arr[i2] = abstractRunnableC13326u202;
        abstractRunnableC13326u20.f58160b = i;
        abstractRunnableC13326u202.f58160b = i2;
    }
}
