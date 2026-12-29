package p000;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;

/* renamed from: jr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C7496jr implements InterfaceC8203tv {

    /* renamed from: b */
    public static final /* synthetic */ AtomicLongFieldUpdater f50405b = AtomicLongFieldUpdater.newUpdater(C7496jr.class, "sendersAndCloseStatus$volatile");

    /* renamed from: c */
    public static final /* synthetic */ AtomicLongFieldUpdater f50406c = AtomicLongFieldUpdater.newUpdater(C7496jr.class, "receivers$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f50407d = AtomicLongFieldUpdater.newUpdater(C7496jr.class, "bufferEnd$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f50408e = AtomicLongFieldUpdater.newUpdater(C7496jr.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f50409f = AtomicReferenceFieldUpdater.newUpdater(C7496jr.class, Object.class, "sendSegment$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f50410g = AtomicReferenceFieldUpdater.newUpdater(C7496jr.class, Object.class, "receiveSegment$volatile");

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f50411h = AtomicReferenceFieldUpdater.newUpdater(C7496jr.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f50412i = AtomicReferenceFieldUpdater.newUpdater(C7496jr.class, Object.class, "_closeCause$volatile");

    /* renamed from: j */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f50413j = AtomicReferenceFieldUpdater.newUpdater(C7496jr.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* renamed from: a */
    public final int f50414a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public C7496jr(int i) {
        this.f50414a = i;
        if (i < 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        C0996Ov c0996Ov = AbstractC7635lr.f51875a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f50407d.get(this);
        C0996Ov c0996Ov2 = new C0996Ov(0L, null, this, 3);
        this.sendSegment$volatile = c0996Ov2;
        this.receiveSegment$volatile = c0996Ov2;
        if (m31787A()) {
            c0996Ov2 = AbstractC7635lr.f51875a;
            AbstractC10379bz0.m10863o(c0996Ov2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = c0996Ov2;
        this._closeCause$volatile = AbstractC7635lr.f51893s;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object m31782D(p000.C7496jr r13, p000.AbstractC0017AF r14) {
        /*
            boolean r0 = r14 instanceof p000.C6720hr
            if (r0 == 0) goto L14
            r0 = r14
            hr r0 = (p000.C6720hr) r0
            int r1 = r0.f46629h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f46629h = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            hr r0 = new hr
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.f46627f
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f46629h
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            p000.AbstractC13426uh0.m34954S(r14)
            Nv r14 = (p000.C0930Nv) r14
            java.lang.Object r13 = r14.f10536a
            return r13
        L2d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L35:
            p000.AbstractC13426uh0.m34954S(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = p000.C7496jr.f50410g
            java.lang.Object r14 = r14.get(r13)
            Ov r14 = (p000.C0996Ov) r14
        L40:
            boolean r1 = r13.m31809x()
            if (r1 == 0) goto L50
            java.lang.Throwable r13 = r13.m31804r()
            Lv r14 = new Lv
            r14.<init>(r13)
            return r14
        L50:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = p000.C7496jr.f50406c
            long r4 = r1.getAndIncrement(r13)
            int r1 = p000.AbstractC7635lr.f51876b
            long r7 = (long) r1
            long r9 = r4 / r7
            long r7 = r4 % r7
            int r3 = (int) r7
            long r7 = r14.f22495c
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r1 == 0) goto L6d
            Ov r1 = r13.m31803q(r9, r14)
            if (r1 != 0) goto L6b
            goto L40
        L6b:
            r8 = r1
            goto L6e
        L6d:
            r8 = r14
        L6e:
            r12 = 0
            r7 = r13
            r9 = r3
            r10 = r4
            java.lang.Object r13 = r7.m31794I(r8, r9, r10, r12)
            r1 = r7
            pV r14 = p000.AbstractC7635lr.f51887m
            if (r13 == r14) goto La0
            pV r14 = p000.AbstractC7635lr.f51889o
            if (r13 != r14) goto L8d
            long r13 = r1.m31807u()
            int r13 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r13 >= 0) goto L8a
            r8.m29399b()
        L8a:
            r13 = r1
            r14 = r8
            goto L40
        L8d:
            pV r14 = p000.AbstractC7635lr.f51888n
            if (r13 != r14) goto L9c
            r6.f46629h = r2
            r2 = r8
            java.lang.Object r13 = r1.m31790E(r2, r3, r4, r6)
            if (r13 != r0) goto L9b
            return r0
        L9b:
            return r13
        L9c:
            r8.m29399b()
            return r13
        La0:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7496jr.m31782D(jr, AF):java.lang.Object");
    }

    /* renamed from: a */
    public static final C0996Ov m31783a(C7496jr c7496jr, long j, C0996Ov c0996Ov) {
        Object m34199w;
        C7496jr c7496jr2;
        C0996Ov c0996Ov2 = AbstractC7635lr.f51875a;
        C7561kr c7561kr = C7561kr.f51187b;
        loop0: while (true) {
            m34199w = AbstractC13032sC2.m34199w(c0996Ov, j, c7561kr);
            if (!AbstractC0492HP.m3098B(m34199w)) {
                AbstractC10446cP1 m3142z = AbstractC0492HP.m3142z(m34199w);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f50409f;
                    AbstractC10446cP1 abstractC10446cP1 = (AbstractC10446cP1) atomicReferenceFieldUpdater.get(c7496jr);
                    if (abstractC10446cP1.f22495c >= m3142z.f22495c) {
                        break loop0;
                    }
                    if (!m3142z.m11038j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c7496jr, abstractC10446cP1, m3142z)) {
                        if (atomicReferenceFieldUpdater.get(c7496jr) != abstractC10446cP1) {
                            if (m3142z.m11036f()) {
                                m3142z.m29401e();
                            }
                        }
                    }
                    if (abstractC10446cP1.m11036f()) {
                        abstractC10446cP1.m29401e();
                    }
                }
            } else {
                break;
            }
        }
        boolean m3098B = AbstractC0492HP.m3098B(m34199w);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f50406c;
        if (m3098B) {
            c7496jr.m31810y();
            if (c0996Ov.f22495c * AbstractC7635lr.f51876b < atomicLongFieldUpdater.get(c7496jr)) {
                c0996Ov.m29399b();
                return null;
            }
        } else {
            C0996Ov c0996Ov3 = (C0996Ov) AbstractC0492HP.m3142z(m34199w);
            long j2 = c0996Ov3.f22495c;
            if (j2 <= j) {
                return c0996Ov3;
            }
            long j3 = AbstractC7635lr.f51876b * j2;
            while (true) {
                long j4 = f50405b.get(c7496jr);
                long j5 = 1152921504606846975L & j4;
                if (j5 >= j3) {
                    c7496jr2 = c7496jr;
                    break;
                }
                c7496jr2 = c7496jr;
                if (f50405b.compareAndSet(c7496jr2, j4, (((int) (j4 >> 60)) << 60) + j5)) {
                    break;
                }
                c7496jr = c7496jr2;
            }
            if (j2 * AbstractC7635lr.f51876b < atomicLongFieldUpdater.get(c7496jr2)) {
                c0996Ov3.m29399b();
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final void m31784e(C7496jr c7496jr, Object obj, C7770nu c7770nu) {
        c7770nu.resumeWith(AbstractC13426uh0.m34972o(c7496jr.m31806t()));
    }

    /* renamed from: f */
    public static final int m31785f(C7496jr c7496jr, C0996Ov c0996Ov, int i, Object obj, long j, Object obj2, boolean z) {
        c0996Ov.m5440n(i, obj);
        if (z) {
            return c7496jr.m31795J(c0996Ov, i, obj, j, obj2, z);
        }
        Object m5438l = c0996Ov.m5438l(i);
        if (m5438l == null) {
            if (c7496jr.m31797g(j)) {
                if (c0996Ov.m5437k(i, null, AbstractC7635lr.f51878d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c0996Ov.m5437k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (m5438l instanceof Rq2) {
            c0996Ov.m5440n(i, null);
            if (c7496jr.m31792G(m5438l, obj)) {
                c0996Ov.m5441o(i, AbstractC7635lr.f51883i);
                return 0;
            }
            C7894pV c7894pV = AbstractC7635lr.f51885k;
            if (c0996Ov.f11255f.getAndSet((i * 2) + 1, c7894pV) == c7894pV) {
                return 5;
            }
            c0996Ov.m5439m(i, true);
            return 5;
        }
        return c7496jr.m31795J(c0996Ov, i, obj, j, obj2, z);
    }

    /* renamed from: v */
    public static void m31786v(C7496jr c7496jr) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f50408e;
        if ((atomicLongFieldUpdater.addAndGet(c7496jr, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(c7496jr) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* renamed from: A */
    public final boolean m31787A() {
        long j = f50407d.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31788B(long r5, p000.C0996Ov r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f22495c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            fD r0 = r7.m29400c()
            Ov r0 = (p000.C0996Ov) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.mo11035d()
            if (r5 == 0) goto L22
            fD r5 = r7.m29400c()
            Ov r5 = (p000.C0996Ov) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = p000.C7496jr.f50411h
            java.lang.Object r6 = r5.get(r4)
            cP1 r6 = (p000.AbstractC10446cP1) r6
            long r0 = r6.f22495c
            long r2 = r7.f22495c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.m11038j()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r5 = r6.m11036f()
            if (r5 == 0) goto L49
            r6.m29401e()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.m11036f()
            if (r5 == 0) goto L22
            r7.m29401e()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7496jr.m31788B(long, Ov):void");
    }

    /* renamed from: C */
    public final Object m31789C(InterfaceC8489yF interfaceC8489yF, Object obj) {
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        c7770nu.resumeWith(AbstractC13426uh0.m34972o(m31806t()));
        Object m32862s = c7770nu.m32862s();
        return m32862s == EnumC1281TG.f14601a ? m32862s : Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m31790E(p000.C0996Ov r15, int r16, long r17, p000.AbstractC0017AF r19) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7496jr.m31790E(Ov, int, long, AF):java.lang.Object");
    }

    /* renamed from: F */
    public final void m31791F(Rq2 rq2, boolean z) {
        if (rq2 instanceof InterfaceC7640lu) {
            ((InterfaceC8489yF) rq2).resumeWith(AbstractC13426uh0.m34972o(z ? m31805s() : m31806t()));
            return;
        }
        if (rq2 instanceof C14173zD1) {
            ((C14173zD1) rq2).f61719a.resumeWith(new C0930Nv(new C0800Lv(m31804r())));
            return;
        }
        if (!(rq2 instanceof C6523er)) {
            if (rq2 instanceof InterfaceC11425iP1) {
                ((C11262hP1) ((InterfaceC11425iP1) rq2)).m30057g(this, AbstractC7635lr.f51886l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + rq2).toString());
            }
        }
        C6523er c6523er = (C6523er) rq2;
        C7770nu c7770nu = c6523er.f44425b;
        AbstractC10379bz0.m10862n(c7770nu);
        c6523er.f44425b = null;
        c6523er.f44424a = AbstractC7635lr.f51886l;
        Throwable m31804r = c6523er.f44426c.m31804r();
        if (m31804r == null) {
            c7770nu.resumeWith(Boolean.FALSE);
        } else {
            c7770nu.resumeWith(AbstractC13426uh0.m34972o(m31804r));
        }
    }

    /* renamed from: G */
    public final boolean m31792G(Object obj, Object obj2) {
        if (obj instanceof InterfaceC11425iP1) {
            return ((C11262hP1) ((InterfaceC11425iP1) obj)).m30057g(this, obj2) == 0;
        }
        if (obj instanceof C14173zD1) {
            AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            return AbstractC7635lr.m32324a(((C14173zD1) obj).f61719a, new C0930Nv(obj2), null);
        }
        if (!(obj instanceof C6523er)) {
            if (obj instanceof InterfaceC7640lu) {
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return AbstractC7635lr.m32324a((InterfaceC7640lu) obj, obj2, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        C6523er c6523er = (C6523er) obj;
        C7770nu c7770nu = c6523er.f44425b;
        AbstractC10379bz0.m10862n(c7770nu);
        c6523er.f44425b = null;
        c6523er.f44424a = obj2;
        Boolean bool = Boolean.TRUE;
        c6523er.f44426c.getClass();
        return AbstractC7635lr.m32324a(c7770nu, bool, null);
    }

    /* renamed from: H */
    public final boolean m31793H(Object obj, C0996Ov c0996Ov, int i) {
        Ze2 ze2;
        boolean z = obj instanceof InterfaceC7640lu;
        Ti2 ti2 = Ti2.f14964a;
        if (z) {
            AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return AbstractC7635lr.m32324a((InterfaceC7640lu) obj, ti2, null);
        }
        if (!(obj instanceof InterfaceC11425iP1)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        int m30057g = ((C11262hP1) obj).m30057g(this, ti2);
        if (m30057g == 0) {
            ze2 = Ze2.f19466a;
        } else if (m30057g == 1) {
            ze2 = Ze2.f19467b;
        } else if (m30057g == 2) {
            ze2 = Ze2.f19468c;
        } else {
            if (m30057g != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + m30057g).toString());
            }
            ze2 = Ze2.f19469d;
        }
        if (ze2 == Ze2.f19467b) {
            c0996Ov.m5440n(i, null);
        }
        return ze2 == Ze2.f19466a;
    }

    /* renamed from: I */
    public final Object m31794I(C0996Ov c0996Ov, int i, long j, Object obj) {
        Object m5438l = c0996Ov.m5438l(i);
        AtomicReferenceArray atomicReferenceArray = c0996Ov.f11255f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f50405b;
        if (m5438l == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC7635lr.f51888n;
                }
                if (c0996Ov.m5437k(i, m5438l, obj)) {
                    m31802p();
                    return AbstractC7635lr.f51887m;
                }
            }
        } else if (m5438l == AbstractC7635lr.f51878d && c0996Ov.m5437k(i, m5438l, AbstractC7635lr.f51883i)) {
            m31802p();
            Object obj2 = atomicReferenceArray.get(i * 2);
            c0996Ov.m5440n(i, null);
            return obj2;
        }
        while (true) {
            Object m5438l2 = c0996Ov.m5438l(i);
            if (m5438l2 == null || m5438l2 == AbstractC7635lr.f51879e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (c0996Ov.m5437k(i, m5438l2, AbstractC7635lr.f51882h)) {
                        m31802p();
                        return AbstractC7635lr.f51889o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC7635lr.f51888n;
                    }
                    if (c0996Ov.m5437k(i, m5438l2, obj)) {
                        m31802p();
                        return AbstractC7635lr.f51887m;
                    }
                }
            } else {
                if (m5438l2 != AbstractC7635lr.f51878d) {
                    C7894pV c7894pV = AbstractC7635lr.f51884j;
                    if (m5438l2 != c7894pV && m5438l2 != AbstractC7635lr.f51882h) {
                        if (m5438l2 == AbstractC7635lr.f51886l) {
                            m31802p();
                            return AbstractC7635lr.f51889o;
                        }
                        if (m5438l2 != AbstractC7635lr.f51881g && c0996Ov.m5437k(i, m5438l2, AbstractC7635lr.f51880f)) {
                            boolean z = m5438l2 instanceof Tq2;
                            if (z) {
                                m5438l2 = ((Tq2) m5438l2).f15017a;
                            }
                            if (m31793H(m5438l2, c0996Ov, i)) {
                                c0996Ov.m5441o(i, AbstractC7635lr.f51883i);
                                m31802p();
                                Object obj3 = atomicReferenceArray.get(i * 2);
                                c0996Ov.m5440n(i, null);
                                return obj3;
                            }
                            c0996Ov.m5441o(i, c7894pV);
                            c0996Ov.m11037i();
                            if (z) {
                                m31802p();
                            }
                            return AbstractC7635lr.f51889o;
                        }
                    }
                    return AbstractC7635lr.f51889o;
                }
                if (c0996Ov.m5437k(i, m5438l2, AbstractC7635lr.f51883i)) {
                    m31802p();
                    Object obj4 = atomicReferenceArray.get(i * 2);
                    c0996Ov.m5440n(i, null);
                    return obj4;
                }
            }
        }
    }

    /* renamed from: J */
    public final int m31795J(C0996Ov c0996Ov, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object m5438l = c0996Ov.m5438l(i);
            if (m5438l == null) {
                if (!m31797g(j) || z) {
                    if (z) {
                        if (c0996Ov.m5437k(i, null, AbstractC7635lr.f51884j)) {
                            c0996Ov.m11037i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c0996Ov.m5437k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (c0996Ov.m5437k(i, null, AbstractC7635lr.f51878d)) {
                    break;
                }
            } else {
                if (m5438l != AbstractC7635lr.f51879e) {
                    C7894pV c7894pV = AbstractC7635lr.f51885k;
                    if (m5438l == c7894pV) {
                        c0996Ov.m5440n(i, null);
                        return 5;
                    }
                    if (m5438l == AbstractC7635lr.f51882h) {
                        c0996Ov.m5440n(i, null);
                        return 5;
                    }
                    if (m5438l == AbstractC7635lr.f51886l) {
                        c0996Ov.m5440n(i, null);
                        m31810y();
                        return 4;
                    }
                    c0996Ov.m5440n(i, null);
                    if (m5438l instanceof Tq2) {
                        m5438l = ((Tq2) m5438l).f15017a;
                    }
                    if (m31792G(m5438l, obj)) {
                        c0996Ov.m5441o(i, AbstractC7635lr.f51883i);
                        return 0;
                    }
                    if (c0996Ov.f11255f.getAndSet((i * 2) + 1, c7894pV) != c7894pV) {
                        c0996Ov.m5439m(i, true);
                    }
                    return 5;
                }
                if (c0996Ov.m5437k(i, m5438l, AbstractC7635lr.f51878d)) {
                    break;
                }
            }
        }
        return 1;
    }

    /* renamed from: K */
    public final void m31796K(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        C7496jr c7496jr = this;
        if (c7496jr.m31787A()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f50407d;
            if (atomicLongFieldUpdater.get(c7496jr) > j) {
                break;
            } else {
                c7496jr = this;
            }
        }
        int i = AbstractC7635lr.f51877c;
        int i2 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f50408e;
            if (i2 < i) {
                long j2 = atomicLongFieldUpdater.get(c7496jr);
                if (j2 == (4611686018427387903L & atomicLongFieldUpdater2.get(c7496jr)) && j2 == atomicLongFieldUpdater.get(c7496jr)) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    long j3 = atomicLongFieldUpdater2.get(c7496jr);
                    if (atomicLongFieldUpdater2.compareAndSet(c7496jr, j3, (j3 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        c7496jr = this;
                    }
                }
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(c7496jr);
                    long j5 = atomicLongFieldUpdater2.get(c7496jr);
                    long j6 = j5 & 4611686018427387903L;
                    boolean z = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(c7496jr)) {
                        break;
                    }
                    if (z) {
                        c7496jr = this;
                    } else {
                        c7496jr = this;
                        atomicLongFieldUpdater2.compareAndSet(c7496jr, j5, 4611686018427387904L + j6);
                    }
                }
                while (true) {
                    long j7 = atomicLongFieldUpdater2.get(c7496jr);
                    if (atomicLongFieldUpdater2.compareAndSet(c7496jr, j7, j7 & 4611686018427387903L)) {
                        return;
                    } else {
                        c7496jr = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0189, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x00c6, code lost:
    
        m31784e(r1, r4, r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0173 A[RETURN] */
    @Override // p000.InterfaceC11264hQ1
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo30058b(p000.InterfaceC8489yF r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7496jr.mo30058b(yF, java.lang.Object):java.lang.Object");
    }

    @Override // p000.AD1
    /* renamed from: c */
    public final void mo128c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m31799i(true, cancellationException);
    }

    @Override // p000.AD1
    /* renamed from: d */
    public final Object mo129d(InterfaceC8489yF interfaceC8489yF) {
        C0996Ov c0996Ov;
        Throwable th;
        C0996Ov c0996Ov2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f50410g;
        C0996Ov c0996Ov3 = (C0996Ov) atomicReferenceFieldUpdater.get(this);
        while (!m31809x()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f50406c;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j = AbstractC7635lr.f51876b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (c0996Ov3.f22495c != j2) {
                C0996Ov m31803q = m31803q(j2, c0996Ov3);
                if (m31803q == null) {
                    continue;
                } else {
                    c0996Ov = m31803q;
                }
            } else {
                c0996Ov = c0996Ov3;
            }
            Object m31794I = m31794I(c0996Ov, i, andIncrement, null);
            C7894pV c7894pV = AbstractC7635lr.f51887m;
            if (m31794I == c7894pV) {
                throw new IllegalStateException("unexpected");
            }
            C7894pV c7894pV2 = AbstractC7635lr.f51889o;
            if (m31794I == c7894pV2) {
                if (andIncrement < m31807u()) {
                    c0996Ov.m29399b();
                }
                c0996Ov3 = c0996Ov;
            } else {
                if (m31794I != AbstractC7635lr.f51888n) {
                    c0996Ov.m29399b();
                    return m31794I;
                }
                C7770nu m4016K = AbstractC0677K8.m4016K(AbstractC10369bv2.m10803y(interfaceC8489yF));
                C7496jr c7496jr = this;
                try {
                    Object m31794I2 = c7496jr.m31794I(c0996Ov, i, andIncrement, m4016K);
                    if (m31794I2 == c7894pV) {
                        m4016K.mo6479b(c0996Ov, i);
                    } else {
                        if (m31794I2 == c7894pV2) {
                            if (andIncrement < m31807u()) {
                                c0996Ov.m29399b();
                            }
                            C0996Ov c0996Ov4 = (C0996Ov) atomicReferenceFieldUpdater.get(this);
                            while (true) {
                                if (m31809x()) {
                                    m4016K.resumeWith(AbstractC13426uh0.m34972o(m31805s()));
                                    break;
                                }
                                C7770nu c7770nu = m4016K;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                    long j3 = AbstractC7635lr.f51876b;
                                    long j4 = andIncrement2 / j3;
                                    int i2 = (int) (andIncrement2 % j3);
                                    if (c0996Ov4.f22495c != j4) {
                                        try {
                                            C0996Ov m31803q2 = m31803q(j4, c0996Ov4);
                                            if (m31803q2 == null) {
                                                m4016K = c7770nu;
                                            } else {
                                                c0996Ov2 = m31803q2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            m4016K = c7770nu;
                                            m4016K.m32853A();
                                            throw th;
                                        }
                                    } else {
                                        c0996Ov2 = c0996Ov4;
                                    }
                                    m31794I2 = c7496jr.m31794I(c0996Ov2, i2, andIncrement2, c7770nu);
                                    C0996Ov c0996Ov5 = c0996Ov2;
                                    m4016K = c7770nu;
                                    if (m31794I2 == AbstractC7635lr.f51887m) {
                                        m4016K.mo6479b(c0996Ov5, i2);
                                        break;
                                    }
                                    if (m31794I2 == AbstractC7635lr.f51889o) {
                                        if (andIncrement2 < m31807u()) {
                                            c0996Ov5.m29399b();
                                        }
                                        c7496jr = this;
                                        c0996Ov4 = c0996Ov5;
                                    } else {
                                        if (m31794I2 == AbstractC7635lr.f51888n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c0996Ov5.m29399b();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    m4016K = c7770nu;
                                    th = th;
                                    m4016K.m32853A();
                                    throw th;
                                }
                            }
                        } else {
                            c0996Ov.m29399b();
                        }
                        m4016K.mo30170o(m31794I2, null);
                    }
                    Object m32862s = m4016K.m32862s();
                    EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                    return m32862s;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable m31805s = m31805s();
        int i3 = AbstractC12752qZ1.f55653a;
        throw m31805s;
    }

    /* renamed from: g */
    public final boolean m31797g(long j) {
        return j < f50407d.get(this) || j < f50406c.get(this) + ((long) this.f50414a);
    }

    /* renamed from: h */
    public final boolean m31798h(Throwable th) {
        return m31799i(false, th);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c A[LOOP:2: B:17:0x003c->B:39:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[LOOP:3: B:22:0x006e->B:30:?, LOOP_LABEL: LOOP:3: B:22:0x006e->B:30:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004c A[LOOP:5: B:40:0x004c->B:48:?, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002f A[SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m31799i(boolean r13, java.lang.Throwable r14) {
        /*
            r12 = this;
            r0 = 60
            r1 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = p000.C7496jr.f50405b
            r9 = 1
            if (r13 == 0) goto L24
        Lc:
            long r5 = r3.get(r12)
            long r7 = r5 >> r0
            int r4 = (int) r7
            if (r4 != 0) goto L24
            long r7 = r5 & r1
            Ov r4 = p000.AbstractC7635lr.f51875a
            long r10 = (long) r9
            long r10 = r10 << r0
            long r7 = r7 + r10
            r4 = r12
            boolean r5 = r3.compareAndSet(r4, r5, r7)
            if (r5 == 0) goto Lc
            goto L25
        L24:
            r4 = r12
        L25:
            pV r5 = p000.AbstractC7635lr.f51893s
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = p000.C7496jr.f50412i
            boolean r7 = r6.compareAndSet(r12, r5, r14)
            if (r7 == 0) goto L31
            r10 = r9
            goto L39
        L31:
            java.lang.Object r6 = r6.get(r12)
            if (r6 == r5) goto L27
            r14 = 0
            r10 = r14
        L39:
            r11 = 3
            if (r13 == 0) goto L4c
        L3c:
            long r5 = r3.get(r12)
            long r13 = r5 & r1
            long r7 = (long) r11
            long r7 = r7 << r0
            long r7 = r7 + r13
            boolean r13 = r3.compareAndSet(r4, r5, r7)
            if (r13 == 0) goto L3c
            goto L69
        L4c:
            long r5 = r3.get(r12)
            long r13 = r5 >> r0
            int r13 = (int) r13
            if (r13 == 0) goto L5e
            if (r13 == r9) goto L58
            goto L69
        L58:
            long r13 = r5 & r1
            long r7 = (long) r11
        L5b:
            long r7 = r7 << r0
            long r7 = r7 + r13
            goto L63
        L5e:
            long r13 = r5 & r1
            r7 = 2
            long r7 = (long) r7
            goto L5b
        L63:
            boolean r13 = r3.compareAndSet(r4, r5, r7)
            if (r13 == 0) goto L4c
        L69:
            r12.m31810y()
            if (r10 == 0) goto L98
        L6e:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r13 = p000.C7496jr.f50413j
            java.lang.Object r14 = r13.get(r12)
            if (r14 != 0) goto L79
            pV r0 = p000.AbstractC7635lr.f51891q
            goto L7b
        L79:
            pV r0 = p000.AbstractC7635lr.f51892r
        L7b:
            boolean r1 = r13.compareAndSet(r12, r14, r0)
            if (r1 == 0) goto L91
            if (r14 != 0) goto L84
            goto L98
        L84:
            p000.Cg2.m1340p(r9, r14)
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            java.lang.Throwable r13 = r12.m31804r()
            r14.invoke(r13)
            return r10
        L91:
            java.lang.Object r1 = r13.get(r12)
            if (r1 == r14) goto L7b
            goto L6e
        L98:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7496jr.m31799i(boolean, java.lang.Throwable):boolean");
    }

    @Override // p000.AD1
    public final C6523er iterator() {
        return new C6523er(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x008d, code lost:
    
        r1 = (p000.C0996Ov) ((p000.AbstractC6549fD) p000.AbstractC6549fD.f44820b.get(r1));
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C0996Ov m31800j(long r13) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7496jr.m31800j(long):Ov");
    }

    @Override // p000.InterfaceC11264hQ1
    /* renamed from: k */
    public final void mo30059k(Function1 function1) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f50413j;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, function1)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C7894pV c7894pV = AbstractC7635lr.f51891q;
            if (obj != c7894pV) {
                if (obj == AbstractC7635lr.f51892r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            C7894pV c7894pV2 = AbstractC7635lr.f51892r;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c7894pV, c7894pV2)) {
                if (atomicReferenceFieldUpdater.get(this) != c7894pV) {
                    break;
                }
            }
            function1.invoke(m31804r());
            return;
        }
    }

    @Override // p000.InterfaceC11264hQ1
    /* renamed from: l */
    public Object mo30060l(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f50405b;
        boolean z = false;
        long j = 1152921504606846975L;
        boolean z2 = m31808w(atomicLongFieldUpdater.get(this), false) ? false : !m31797g(r1 & 1152921504606846975L);
        C0864Mv c0864Mv = C0930Nv.f10535b;
        if (z2) {
            return c0864Mv;
        }
        InterfaceC1693ZZ interfaceC1693ZZ = AbstractC7635lr.f51884j;
        C0996Ov c0996Ov = (C0996Ov) f50409f.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & j;
            boolean m31808w = m31808w(andIncrement, z);
            int i = AbstractC7635lr.f51876b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (c0996Ov.f22495c != j4) {
                C0996Ov m31783a = m31783a(this, j4, c0996Ov);
                if (m31783a != null) {
                    c0996Ov = m31783a;
                } else {
                    if (m31808w) {
                        return new C0800Lv(m31806t());
                    }
                    z = false;
                    j = 1152921504606846975L;
                }
            }
            int m31785f = m31785f(this, c0996Ov, i2, obj, j2, interfaceC1693ZZ, m31808w);
            Ti2 ti2 = Ti2.f14964a;
            if (m31785f == 0) {
                c0996Ov.m29399b();
                return ti2;
            }
            if (m31785f == 1) {
                return ti2;
            }
            if (m31785f == 2) {
                if (m31808w) {
                    c0996Ov.m11037i();
                    return new C0800Lv(m31806t());
                }
                Rq2 rq2 = interfaceC1693ZZ instanceof Rq2 ? (Rq2) interfaceC1693ZZ : null;
                if (rq2 != null) {
                    rq2.mo6479b(c0996Ov, i2 + i);
                }
                c0996Ov.m11037i();
                return c0864Mv;
            }
            if (m31785f == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (m31785f == 4) {
                if (j2 < f50406c.get(this)) {
                    c0996Ov.m29399b();
                }
                return new C0800Lv(m31806t());
            }
            if (m31785f == 5) {
                c0996Ov.m29399b();
            }
            z = false;
            j = 1152921504606846975L;
        }
    }

    @Override // p000.AD1
    /* renamed from: m */
    public final Object mo130m(P32 p32) {
        return m31782D(this, p32);
    }

    @Override // p000.AD1
    /* renamed from: n */
    public final Object mo131n() {
        C0996Ov c0996Ov;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f50406c;
        long j = atomicLongFieldUpdater.get(this);
        long j2 = f50405b.get(this);
        if (m31808w(j2, true)) {
            return new C0800Lv(m31804r());
        }
        long j3 = j2 & 1152921504606846975L;
        C0864Mv c0864Mv = C0930Nv.f10535b;
        if (j >= j3) {
            return c0864Mv;
        }
        Object obj = AbstractC7635lr.f51885k;
        C0996Ov c0996Ov2 = (C0996Ov) f50410g.get(this);
        while (!m31809x()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = AbstractC7635lr.f51876b;
            long j5 = andIncrement / j4;
            int i = (int) (andIncrement % j4);
            if (c0996Ov2.f22495c != j5) {
                C0996Ov m31803q = m31803q(j5, c0996Ov2);
                if (m31803q == null) {
                    continue;
                } else {
                    c0996Ov = m31803q;
                }
            } else {
                c0996Ov = c0996Ov2;
            }
            Object m31794I = m31794I(c0996Ov, i, andIncrement, obj);
            C0996Ov c0996Ov3 = c0996Ov;
            if (m31794I == AbstractC7635lr.f51887m) {
                Rq2 rq2 = obj instanceof Rq2 ? (Rq2) obj : null;
                if (rq2 != null) {
                    rq2.mo6479b(c0996Ov3, i);
                }
                m31796K(andIncrement);
                c0996Ov3.m11037i();
                return c0864Mv;
            }
            if (m31794I != AbstractC7635lr.f51889o) {
                if (m31794I == AbstractC7635lr.f51888n) {
                    throw new IllegalStateException("unexpected");
                }
                c0996Ov3.m29399b();
                return m31794I;
            }
            if (andIncrement < m31807u()) {
                c0996Ov3.m29399b();
            }
            c0996Ov2 = c0996Ov3;
        }
        return new C0800Lv(m31804r());
    }

    /* renamed from: o */
    public final void m31801o(long j) {
        C0996Ov c0996Ov = (C0996Ov) f50410g.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f50406c;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(this.f50414a + j2, f50407d.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j2, 1 + j2)) {
                long j3 = AbstractC7635lr.f51876b;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (c0996Ov.f22495c != j4) {
                    C0996Ov m31803q = m31803q(j4, c0996Ov);
                    if (m31803q != null) {
                        c0996Ov = m31803q;
                    }
                }
                C0996Ov c0996Ov2 = c0996Ov;
                if (m31794I(c0996Ov2, i, j2, null) != AbstractC7635lr.f51889o) {
                    c0996Ov2.m29399b();
                } else if (j2 < m31807u()) {
                    c0996Ov2.m29399b();
                }
                c0996Ov = c0996Ov2;
            }
        }
    }

    /* renamed from: p */
    public final void m31802p() {
        Object m34199w;
        if (m31787A()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f50411h;
        C0996Ov c0996Ov = (C0996Ov) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = f50407d.getAndIncrement(this);
            long j = andIncrement / AbstractC7635lr.f51876b;
            if (m31807u() <= andIncrement) {
                if (c0996Ov.f22495c < j && c0996Ov.m29400c() != null) {
                    m31788B(j, c0996Ov);
                }
                m31786v(this);
                return;
            }
            if (c0996Ov.f22495c != j) {
                C7561kr c7561kr = C7561kr.f51187b;
                while (true) {
                    m34199w = AbstractC13032sC2.m34199w(c0996Ov, j, c7561kr);
                    if (!AbstractC0492HP.m3098B(m34199w)) {
                        AbstractC10446cP1 m3142z = AbstractC0492HP.m3142z(m34199w);
                        while (true) {
                            AbstractC10446cP1 abstractC10446cP1 = (AbstractC10446cP1) atomicReferenceFieldUpdater.get(this);
                            if (abstractC10446cP1.f22495c >= m3142z.f22495c) {
                                break;
                            }
                            if (!m3142z.m11038j()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC10446cP1, m3142z)) {
                                if (atomicReferenceFieldUpdater.get(this) != abstractC10446cP1) {
                                    if (m3142z.m11036f()) {
                                        m3142z.m29401e();
                                    }
                                }
                            }
                            if (abstractC10446cP1.m11036f()) {
                                abstractC10446cP1.m29401e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                C0996Ov c0996Ov2 = null;
                if (AbstractC0492HP.m3098B(m34199w)) {
                    m31810y();
                    m31788B(j, c0996Ov);
                    m31786v(this);
                } else {
                    C0996Ov c0996Ov3 = (C0996Ov) AbstractC0492HP.m3142z(m34199w);
                    long j2 = c0996Ov3.f22495c;
                    if (j2 > j) {
                        long j3 = j2 * AbstractC7635lr.f51876b;
                        if (f50407d.compareAndSet(this, 1 + andIncrement, j3)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f50408e;
                            if ((atomicLongFieldUpdater.addAndGet(this, j3 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            m31786v(this);
                        }
                    } else {
                        c0996Ov2 = c0996Ov3;
                    }
                }
                if (c0996Ov2 == null) {
                    continue;
                } else {
                    c0996Ov = c0996Ov2;
                }
            }
            int i = (int) (andIncrement % AbstractC7635lr.f51876b);
            Object m5438l = c0996Ov.m5438l(i);
            boolean z = m5438l instanceof Rq2;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f50406c;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !c0996Ov.m5437k(i, m5438l, AbstractC7635lr.f51881g)) {
                while (true) {
                    Object m5438l2 = c0996Ov.m5438l(i);
                    if (!(m5438l2 instanceof Rq2)) {
                        if (m5438l2 != AbstractC7635lr.f51884j) {
                            if (m5438l2 != null) {
                                if (m5438l2 == AbstractC7635lr.f51878d || m5438l2 == AbstractC7635lr.f51882h || m5438l2 == AbstractC7635lr.f51883i || m5438l2 == AbstractC7635lr.f51885k || m5438l2 == AbstractC7635lr.f51886l) {
                                    break loop0;
                                }
                                if (m5438l2 != AbstractC7635lr.f51880f) {
                                    throw new IllegalStateException(("Unexpected cell state: " + m5438l2).toString());
                                }
                            } else if (c0996Ov.m5437k(i, m5438l2, AbstractC7635lr.f51879e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                        if (c0996Ov.m5437k(i, m5438l2, new Tq2((Rq2) m5438l2))) {
                            break loop0;
                        }
                    } else if (c0996Ov.m5437k(i, m5438l2, AbstractC7635lr.f51881g)) {
                        if (m31793H(m5438l2, c0996Ov, i)) {
                            c0996Ov.m5441o(i, AbstractC7635lr.f51878d);
                            break;
                        } else {
                            c0996Ov.m5441o(i, AbstractC7635lr.f51884j);
                            c0996Ov.m11037i();
                        }
                    }
                }
            } else if (m31793H(m5438l, c0996Ov, i)) {
                c0996Ov.m5441o(i, AbstractC7635lr.f51878d);
                break;
            } else {
                c0996Ov.m5441o(i, AbstractC7635lr.f51884j);
                c0996Ov.m11037i();
                m31786v(this);
            }
        }
        m31786v(this);
    }

    /* renamed from: q */
    public final C0996Ov m31803q(long j, C0996Ov c0996Ov) {
        Object m34199w;
        long j2;
        C0996Ov c0996Ov2 = AbstractC7635lr.f51875a;
        C7561kr c7561kr = C7561kr.f51187b;
        loop0: while (true) {
            m34199w = AbstractC13032sC2.m34199w(c0996Ov, j, c7561kr);
            if (!AbstractC0492HP.m3098B(m34199w)) {
                AbstractC10446cP1 m3142z = AbstractC0492HP.m3142z(m34199w);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f50410g;
                    AbstractC10446cP1 abstractC10446cP1 = (AbstractC10446cP1) atomicReferenceFieldUpdater.get(this);
                    if (abstractC10446cP1.f22495c >= m3142z.f22495c) {
                        break loop0;
                    }
                    if (!m3142z.m11038j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC10446cP1, m3142z)) {
                        if (atomicReferenceFieldUpdater.get(this) != abstractC10446cP1) {
                            if (m3142z.m11036f()) {
                                m3142z.m29401e();
                            }
                        }
                    }
                    if (abstractC10446cP1.m11036f()) {
                        abstractC10446cP1.m29401e();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC0492HP.m3098B(m34199w)) {
            m31810y();
            if (c0996Ov.f22495c * AbstractC7635lr.f51876b < m31807u()) {
                c0996Ov.m29399b();
                return null;
            }
        } else {
            C0996Ov c0996Ov3 = (C0996Ov) AbstractC0492HP.m3142z(m34199w);
            long j3 = c0996Ov3.f22495c;
            if (!m31787A() && j <= f50407d.get(this) / AbstractC7635lr.f51876b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f50411h;
                    AbstractC10446cP1 abstractC10446cP12 = (AbstractC10446cP1) atomicReferenceFieldUpdater2.get(this);
                    if (abstractC10446cP12.f22495c >= j3 || !c0996Ov3.m11038j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, abstractC10446cP12, c0996Ov3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != abstractC10446cP12) {
                            if (c0996Ov3.m11036f()) {
                                c0996Ov3.m29401e();
                            }
                        }
                    }
                    if (abstractC10446cP12.m11036f()) {
                        abstractC10446cP12.m29401e();
                    }
                }
            }
            if (j3 <= j) {
                return c0996Ov3;
            }
            long j4 = j3 * AbstractC7635lr.f51876b;
            do {
                j2 = f50406c.get(this);
                if (j2 >= j4) {
                    break;
                }
            } while (!f50406c.compareAndSet(this, j2, j4));
            if (j3 * AbstractC7635lr.f51876b < m31807u()) {
                c0996Ov3.m29399b();
            }
        }
        return null;
    }

    /* renamed from: r */
    public final Throwable m31804r() {
        return (Throwable) f50412i.get(this);
    }

    /* renamed from: s */
    public final Throwable m31805s() {
        Throwable m31804r = m31804r();
        return m31804r == null ? new ClosedReceiveChannelException("Channel was closed") : m31804r;
    }

    /* renamed from: t */
    public final Throwable m31806t() {
        Throwable m31804r = m31804r();
        return m31804r == null ? new ClosedSendChannelException("Channel was closed") : m31804r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b9, code lost:
    
        r16 = r7;
        r3 = (p000.C0996Ov) r3.m29400c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c2, code lost:
    
        if (r3 != null) goto L92;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7496jr.toString():java.lang.String");
    }

    /* renamed from: u */
    public final long m31807u() {
        return f50405b.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a2, code lost:
    
        r0 = (p000.C0996Ov) ((p000.AbstractC6549fD) p000.AbstractC6549fD.f44820b.get(r0));
     */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m31808w(long r14, boolean r16) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7496jr.m31808w(long, boolean):boolean");
    }

    /* renamed from: x */
    public final boolean m31809x() {
        return m31808w(f50405b.get(this), true);
    }

    /* renamed from: y */
    public final boolean m31810y() {
        return m31808w(f50405b.get(this), false);
    }

    /* renamed from: z */
    public boolean mo31811z() {
        return false;
    }
}
