package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.compose.p003ui.platform.AndroidComposeView;
import androidx.lifecycle.DefaultLifecycleObserver;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* renamed from: S8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewOnAttachStateChangeListenerC1210S8 implements DefaultLifecycleObserver, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final AndroidComposeView f13680a;

    /* renamed from: b */
    public final C7870p8 f13681b;

    /* renamed from: c */
    public C0479HE f13682c;

    /* renamed from: d */
    public final ArrayList f13683d = new ArrayList();

    /* renamed from: e */
    public final long f13684e = 100;

    /* renamed from: f */
    public EnumC1077Q8 f13685f = EnumC1077Q8.f12259a;

    /* renamed from: g */
    public boolean f13686g = true;

    /* renamed from: h */
    public final C7496jr f13687h = AbstractC13426uh0.m34960a(1, 6, null);

    /* renamed from: i */
    public final Handler f13688i = new Handler(Looper.getMainLooper());

    /* renamed from: j */
    public C12515p31 f13689j;

    /* renamed from: k */
    public long f13690k;

    /* renamed from: l */
    public final C12515p31 f13691l;

    /* renamed from: m */
    public RP1 f13692m;

    /* renamed from: n */
    public boolean f13693n;

    /* renamed from: o */
    public final RunnableC7512k5 f13694o;

    public ViewOnAttachStateChangeListenerC1210S8(AndroidComposeView androidComposeView, C7870p8 c7870p8) {
        this.f13680a = androidComposeView;
        this.f13681b = c7870p8;
        C12515p31 c12515p31 = AbstractC13963xx0.f60838a;
        AbstractC10379bz0.m10863o(c12515p31, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f13689j = c12515p31;
        this.f13691l = new C12515p31();
        QP1 m6998a = androidComposeView.getSemanticsOwner().m6998a();
        AbstractC10379bz0.m10863o(c12515p31, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f13692m = new RP1(m6998a, c12515p31);
        this.f13694o = new RunnableC7512k5(this, 2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004f, code lost:
    
        if (r8 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007d, code lost:
    
        if (p000.FB1.m2152Y(r7.f13684e, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007d -> B:11:0x0047). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6649a(p000.AbstractC0017AF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p000.C1145R8
            if (r0 == 0) goto L13
            r0 = r8
            R8 r0 = (p000.C1145R8) r0
            int r1 = r0.f12910i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12910i = r1
            goto L18
        L13:
            R8 r0 = new R8
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f12908g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f12910i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            er r2 = r0.f12907f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L47
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L34:
            er r2 = r0.f12907f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L52
        L3a:
            p000.AbstractC13426uh0.m34954S(r8)
            jr r8 = r7.f13687h
            r8.getClass()
            er r2 = new er
            r2.<init>(r8)
        L47:
            r0.f12907f = r2
            r0.f12910i = r4
            java.lang.Object r8 = r2.m29205a(r0)
            if (r8 != r1) goto L52
            goto L7f
        L52:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L80
            r2.m29206c()
            boolean r8 = r7.m6653e()
            if (r8 == 0) goto L66
            r7.m6654f()
        L66:
            boolean r8 = r7.f13693n
            if (r8 != 0) goto L73
            r7.f13693n = r4
            android.os.Handler r8 = r7.f13688i
            k5 r5 = r7.f13694o
            r8.post(r5)
        L73:
            r0.f12907f = r2
            r0.f12910i = r3
            long r5 = r7.f13684e
            java.lang.Object r8 = p000.FB1.m2152Y(r5, r0)
            if (r8 != r1) goto L47
        L7f:
            return r1
        L80:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnAttachStateChangeListenerC1210S8.m6649a(AF):java.lang.Object");
    }

    /* renamed from: b */
    public final void m6650b(AbstractC13800wx0 abstractC13800wx0) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        long[] jArr3;
        long[] jArr4;
        long j3;
        long j4;
        AbstractC13800wx0 abstractC13800wx02 = abstractC13800wx0;
        int[] iArr3 = abstractC13800wx02.f60032b;
        long[] jArr5 = abstractC13800wx02.f60031a;
        int length = jArr5.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j5 = jArr5[i2];
            char c2 = 7;
            long j6 = -9187201950435737472L;
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((j5 & 255) < 128) {
                        int i6 = iArr3[(i2 << 3) + i5];
                        c = c2;
                        RP1 rp1 = (RP1) this.f13691l.m35548b(i6);
                        SP1 sp1 = (SP1) abstractC13800wx02.m35548b(i6);
                        QP1 qp1 = sp1 != null ? sp1.f13869a : null;
                        if (qp1 == null) {
                            throw AbstractC0804Lz.m4600q("no value for specified key");
                        }
                        j2 = j6;
                        int i7 = qp1.f12462g;
                        KP1 kp1 = qp1.f12459d;
                        if (rp1 == null) {
                            O31 o31 = kp1.f7900a;
                            Object[] objArr = o31.f10619b;
                            long[] jArr6 = o31.f10618a;
                            int length2 = jArr6.length - 2;
                            iArr2 = iArr3;
                            if (length2 >= 0) {
                                int i8 = i3;
                                int i9 = 0;
                                while (true) {
                                    long j7 = jArr6[i9];
                                    j = j5;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                        for (int i11 = 0; i11 < i10; i11++) {
                                            if ((j7 & 255) < 128) {
                                                j4 = j7;
                                                XP1 xp1 = (XP1) objArr[(i9 << 3) + i11];
                                                XP1 xp12 = UP1.f15409a;
                                                XP1 xp13 = UP1.f15394B;
                                                if (AbstractC10379bz0.m10859k(xp1, xp13)) {
                                                    List list = (List) AbstractC13263th0.m34733z(kp1, xp13);
                                                    m6656h(i7, String.valueOf(list != null ? (C8380wd) AbstractC8207tz.m34797S0(list) : null));
                                                }
                                            } else {
                                                j4 = j7;
                                            }
                                            j7 = j4 >> i8;
                                        }
                                        if (i10 != i8) {
                                            break;
                                        }
                                    }
                                    if (i9 == length2) {
                                        break;
                                    }
                                    i9++;
                                    j5 = j;
                                    i8 = 8;
                                }
                            } else {
                                j = j5;
                            }
                        } else {
                            iArr2 = iArr3;
                            j = j5;
                            O31 o312 = kp1.f7900a;
                            Object[] objArr2 = o312.f10619b;
                            long[] jArr7 = o312.f10618a;
                            int length3 = jArr7.length - 2;
                            if (length3 >= 0) {
                                Object[] objArr3 = objArr2;
                                jArr2 = jArr5;
                                int i12 = 0;
                                while (true) {
                                    long j8 = jArr7[i12];
                                    Object[] objArr4 = objArr3;
                                    i = i5;
                                    if ((((~j8) << c) & j8 & j2) != j2) {
                                        int i13 = 8 - ((~(i12 - length3)) >>> 31);
                                        int i14 = 0;
                                        while (i14 < i13) {
                                            if ((j8 & 255) < 128) {
                                                jArr4 = jArr7;
                                                XP1 xp14 = (XP1) objArr4[(i12 << 3) + i14];
                                                XP1 xp15 = UP1.f15409a;
                                                j3 = j8;
                                                XP1 xp16 = UP1.f15394B;
                                                if (AbstractC10379bz0.m10859k(xp14, xp16)) {
                                                    List list2 = (List) AbstractC13263th0.m34733z(rp1.f13103a, xp16);
                                                    C8380wd c8380wd = list2 != null ? (C8380wd) AbstractC8207tz.m34797S0(list2) : null;
                                                    List list3 = (List) AbstractC13263th0.m34733z(kp1, xp16);
                                                    C8380wd c8380wd2 = list3 != null ? (C8380wd) AbstractC8207tz.m34797S0(list3) : null;
                                                    if (!AbstractC10379bz0.m10859k(c8380wd, c8380wd2)) {
                                                        m6656h(i7, String.valueOf(c8380wd2));
                                                    }
                                                }
                                            } else {
                                                jArr4 = jArr7;
                                                j3 = j8;
                                            }
                                            j8 = j3 >> 8;
                                            i14++;
                                            jArr7 = jArr4;
                                        }
                                        jArr3 = jArr7;
                                        if (i13 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr7;
                                    }
                                    if (i12 == length3) {
                                        break;
                                    }
                                    i12++;
                                    i5 = i;
                                    objArr3 = objArr4;
                                    jArr7 = jArr3;
                                }
                                j5 = j >> 8;
                                i5 = i + 1;
                                jArr5 = jArr2;
                                c2 = c;
                                j6 = j2;
                                iArr3 = iArr2;
                                i3 = 8;
                                abstractC13800wx02 = abstractC13800wx0;
                            }
                        }
                        jArr2 = jArr5;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr5;
                        j = j5;
                        c = c2;
                        j2 = j6;
                    }
                    i = i5;
                    j5 = j >> 8;
                    i5 = i + 1;
                    jArr5 = jArr2;
                    c2 = c;
                    j6 = j2;
                    iArr3 = iArr2;
                    i3 = 8;
                    abstractC13800wx02 = abstractC13800wx0;
                }
                iArr = iArr3;
                int i15 = i3;
                jArr = jArr5;
                if (i4 != i15) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr5;
            }
            if (i2 == length) {
                return;
            }
            i2++;
            abstractC13800wx02 = abstractC13800wx0;
            jArr5 = jArr;
            iArr3 = iArr;
        }
    }

    /* renamed from: c */
    public final void m6651c(QP1 qp1, Function2 function2) {
        qp1.getClass();
        List m6015j = QP1.m6015j(4, qp1);
        int size = m6015j.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = m6015j.get(i2);
            if (m6652d().m35547a(((QP1) obj).f12462g)) {
                function2.invoke(Integer.valueOf(i), obj);
                i++;
            }
        }
    }

    /* renamed from: d */
    public final AbstractC13800wx0 m6652d() {
        if (this.f13686g) {
            this.f13686g = false;
            this.f13689j = QF0.m5992x(this.f13680a.getSemanticsOwner(), C6734i3.f46804n);
            this.f13690k = System.currentTimeMillis();
        }
        return this.f13689j;
    }

    /* renamed from: e */
    public final boolean m6653e() {
        return this.f13682c != null;
    }

    /* renamed from: f */
    public final void m6654f() {
        C0479HE c0479he = this.f13682c;
        if (c0479he == null) {
            return;
        }
        Object obj = c0479he.f5584a;
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        ArrayList arrayList = this.f13683d;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0342FE c0342fe = (C0342FE) arrayList.get(i);
            int ordinal = c0342fe.f4115c.ordinal();
            if (ordinal == 0) {
                Q22 q22 = c0342fe.f4116d;
                if (q22 != null) {
                    ViewStructure viewStructure = (ViewStructure) q22.f12171a;
                    if (Build.VERSION.SDK_INT >= 29) {
                        AbstractC0572Ig.m3636n(AbstractC8423xD.m35682f(obj), viewStructure);
                    }
                }
            } else {
                if (ordinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                AutofillId m3019a = c0479he.m3019a(c0342fe.f4113a);
                if (m3019a != null && Build.VERSION.SDK_INT >= 29) {
                    AbstractC0572Ig.m3637o(AbstractC8423xD.m35682f(obj), m3019a);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0572Ig.m3639q(AbstractC8423xD.m35682f(obj), c0479he.f5585b.getAutofillId(), new long[]{Long.MIN_VALUE});
        }
        arrayList.clear();
    }

    /* renamed from: g */
    public final void m6655g(QP1 qp1, RP1 rp1) {
        m6651c(qp1, new C1931b7(2, rp1, this));
        List m6015j = QP1.m6015j(4, qp1);
        int size = m6015j.size();
        for (int i = 0; i < size; i++) {
            QP1 qp12 = (QP1) m6015j.get(i);
            AbstractC13800wx0 m6652d = m6652d();
            int i2 = qp12.f12462g;
            if (m6652d.m35547a(i2)) {
                C12515p31 c12515p31 = this.f13691l;
                if (c12515p31.m35547a(i2)) {
                    Object m35548b = c12515p31.m35548b(i2);
                    if (m35548b == null) {
                        throw AbstractC0804Lz.m4600q("node not present in pruned tree before this change");
                    }
                    m6655g(qp12, (RP1) m35548b);
                } else {
                    continue;
                }
            }
        }
    }

    /* renamed from: h */
    public final void m6656h(int i, String str) {
        C0479HE c0479he;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && (c0479he = this.f13682c) != null) {
            AutofillId m3019a = c0479he.m3019a(i);
            if (m3019a == null) {
                throw AbstractC0804Lz.m4600q("Invalid content capture ID");
            }
            if (i2 >= 29) {
                AbstractC0572Ig.m3638p(AbstractC8423xD.m35682f(c0479he.f5584a), m3019a, str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x01a4  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m6657i(int r18, p000.QP1 r19) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnAttachStateChangeListenerC1210S8.m6657i(int, QP1):void");
    }

    /* renamed from: j */
    public final void m6658j(QP1 qp1) {
        if (m6653e()) {
            this.f13683d.add(new C0342FE(qp1.f12462g, this.f13690k, EnumC0407GE.f4857b, null));
            List m6015j = QP1.m6015j(4, qp1);
            int size = m6015j.size();
            for (int i = 0; i < size; i++) {
                m6658j((QP1) m6015j.get(i));
            }
        }
    }

    /* renamed from: k */
    public final void m6659k() {
        C12515p31 c12515p31 = this.f13691l;
        c12515p31.m33131c();
        AbstractC13800wx0 m6652d = m6652d();
        int[] iArr = m6652d.f60032b;
        Object[] objArr = m6652d.f60033c;
        long[] jArr = m6652d.f60031a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            c12515p31.m33137i(iArr[i4], new RP1(((SP1) objArr[i4]).f13869a, m6652d()));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.f13692m = new RP1(this.f13680a.getSemanticsOwner().m6998a(), m6652d());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(XN0 xn0) {
        this.f13682c = (C0479HE) this.f13681b.invoke();
        m6657i(-1, this.f13680a.getSemanticsOwner().m6998a());
        m6654f();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(XN0 xn0) {
        m6658j(this.f13680a.getSemanticsOwner().m6998a());
        m6654f();
        this.f13682c = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f13688i.removeCallbacks(this.f13694o);
        this.f13682c = null;
    }
}
