package p000;

import android.os.Trace;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: Qm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9543Qm1 {

    /* renamed from: a */
    public final C0752LC f12661a;

    /* renamed from: b */
    public final AbstractC0340FC f12662b;

    /* renamed from: c */
    public final C6548fC f12663c;

    /* renamed from: d */
    public final Function2 f12664d;

    /* renamed from: e */
    public final boolean f12665e;

    /* renamed from: f */
    public final AbstractC0392G f12666f;

    /* renamed from: g */
    public final Object f12667g;

    /* renamed from: h */
    public final AtomicReference f12668h = new AtomicReference(EnumC9651Sm1.f14120c);

    /* renamed from: i */
    public long f12669i = AbstractC1609YI.m8525g();

    /* renamed from: j */
    public P31 f12670j;

    /* renamed from: k */
    public final C13366uG1 f12671k;

    /* renamed from: l */
    public final C0495HS f12672l;

    public C9543Qm1(C0752LC c0752lc, AbstractC0340FC abstractC0340FC, C6548fC c6548fC, R31 r31, Function2 function2, boolean z, AbstractC0392G abstractC0392G, Object obj) {
        this.f12661a = c0752lc;
        this.f12662b = abstractC0340FC;
        this.f12663c = c6548fC;
        this.f12664d = function2;
        this.f12665e = z;
        this.f12666f = abstractC0392G;
        this.f12667g = obj;
        P31 p31 = YL1.f18506a;
        AbstractC10379bz0.m10863o(p31, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
        this.f12670j = p31;
        C13366uG1 c13366uG1 = new C13366uG1();
        c13366uG1.m34869g(r31, c6548fC.m29377z());
        this.f12671k = c13366uG1;
        Object obj2 = abstractC0392G.f4719d;
        C0495HS c0495hs = new C0495HS();
        c0495hs.f5793a = new C12349o31();
        c0495hs.f5794b = new E31();
        c0495hs.f5795c = obj2;
        this.f12672l = c0495hs;
    }

    /* renamed from: a */
    public final void m6096a() {
        AtomicReference atomicReference = this.f12668h;
        try {
            switch (((EnumC9651Sm1) atomicReference.get()).ordinal()) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                case 3:
                case 4:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 5:
                    m6097b();
                    EnumC9651Sm1 enumC9651Sm1 = EnumC9651Sm1.f14123f;
                    EnumC9651Sm1 enumC9651Sm12 = EnumC9651Sm1.f14124g;
                    while (!atomicReference.compareAndSet(enumC9651Sm1, enumC9651Sm12)) {
                        if (atomicReference.get() != enumC9651Sm1) {
                            AbstractC9119Iq1.m3679b("Unexpected state change from: " + enumC9651Sm1 + " to: " + enumC9651Sm12 + FilenameUtils.EXTENSION_SEPARATOR);
                            return;
                        }
                    }
                    return;
                case 6:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e) {
            atomicReference.set(EnumC9651Sm1.f14118a);
            throw e;
        }
    }

    /* renamed from: b */
    public final void m6097b() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.f12667g) {
                try {
                    this.f12672l.m3165N(this.f12666f, this.f12671k);
                    this.f12671k.m34866c();
                    this.f12671k.m34867d();
                } finally {
                    this.f12671k.m34865b();
                    this.f12661a.f8497q = null;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: c */
    public final boolean m6098c() {
        return ((EnumC9651Sm1) this.f12668h.get()).compareTo(EnumC9651Sm1.f14123f) >= 0;
    }

    /* renamed from: d */
    public final void m6099d() {
        boolean z;
        EnumC9651Sm1 enumC9651Sm1 = EnumC9651Sm1.f14121d;
        EnumC9651Sm1 enumC9651Sm12 = EnumC9651Sm1.f14123f;
        while (true) {
            AtomicReference atomicReference = this.f12668h;
            if (atomicReference.compareAndSet(enumC9651Sm1, enumC9651Sm12)) {
                z = true;
                break;
            } else if (atomicReference.get() != enumC9651Sm1) {
                z = false;
                break;
            }
        }
        if (z) {
            return;
        }
        AbstractC9119Iq1.m3679b("Unexpected state change from: " + enumC9651Sm1 + " to: " + enumC9651Sm12 + FilenameUtils.EXTENSION_SEPARATOR);
    }

    /* renamed from: e */
    public final boolean m6100e(C0496HT c0496ht) {
        AtomicReference atomicReference = this.f12668h;
        try {
            int ordinal = ((EnumC9651Sm1) atomicReference.get()).ordinal();
            C0752LC c0752lc = this.f12661a;
            AbstractC0340FC abstractC0340FC = this.f12662b;
            switch (ordinal) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                    C6548fC c6548fC = this.f12663c;
                    boolean z = this.f12665e;
                    if (z) {
                        c6548fC.f44790z = 0;
                        c6548fC.f44789y = true;
                    }
                    try {
                        this.f12670j = abstractC0340FC.mo2211b(c0752lc, c0496ht, this.f12664d);
                        EnumC9651Sm1 enumC9651Sm1 = EnumC9651Sm1.f14120c;
                        EnumC9651Sm1 enumC9651Sm12 = EnumC9651Sm1.f14121d;
                        while (true) {
                            if (!atomicReference.compareAndSet(enumC9651Sm1, enumC9651Sm12)) {
                                if (atomicReference.get() != enumC9651Sm1) {
                                    AbstractC9119Iq1.m3679b("Unexpected state change from: " + enumC9651Sm1 + " to: " + enumC9651Sm12 + FilenameUtils.EXTENSION_SEPARATOR);
                                }
                            }
                        }
                        if (this.f12670j.m5525g()) {
                            m6099d();
                        }
                        return m6098c();
                    } finally {
                        if (z) {
                            c6548fC.m29370s();
                        }
                    }
                case 3:
                    EnumC9651Sm1 enumC9651Sm13 = EnumC9651Sm1.f14121d;
                    EnumC9651Sm1 enumC9651Sm14 = EnumC9651Sm1.f14122e;
                    while (true) {
                        if (!atomicReference.compareAndSet(enumC9651Sm13, enumC9651Sm14)) {
                            if (atomicReference.get() != enumC9651Sm13) {
                                AbstractC9119Iq1.m3679b("Unexpected state change from: " + enumC9651Sm13 + " to: " + enumC9651Sm14 + FilenameUtils.EXTENSION_SEPARATOR);
                            }
                        }
                    }
                    long j = this.f12669i;
                    try {
                        this.f12669i = AbstractC1609YI.m8525g();
                        this.f12670j = abstractC0340FC.mo2223n(c0752lc, c0496ht, this.f12670j);
                        this.f12669i = j;
                        EnumC9651Sm1 enumC9651Sm15 = EnumC9651Sm1.f14122e;
                        EnumC9651Sm1 enumC9651Sm16 = EnumC9651Sm1.f14121d;
                        while (true) {
                            if (!atomicReference.compareAndSet(enumC9651Sm15, enumC9651Sm16)) {
                                if (atomicReference.get() != enumC9651Sm15) {
                                    AbstractC9119Iq1.m3679b("Unexpected state change from: " + enumC9651Sm15 + " to: " + enumC9651Sm16 + FilenameUtils.EXTENSION_SEPARATOR);
                                }
                            }
                        }
                        if (this.f12670j.m5525g()) {
                            m6099d();
                        }
                        return m6098c();
                    } catch (Throwable th) {
                        this.f12669i = j;
                        EnumC9651Sm1 enumC9651Sm17 = EnumC9651Sm1.f14122e;
                        EnumC9651Sm1 enumC9651Sm18 = EnumC9651Sm1.f14121d;
                        while (true) {
                            if (!atomicReference.compareAndSet(enumC9651Sm17, enumC9651Sm18)) {
                                if (atomicReference.get() != enumC9651Sm17) {
                                    AbstractC9119Iq1.m3679b("Unexpected state change from: " + enumC9651Sm17 + " to: " + enumC9651Sm18 + FilenameUtils.EXTENSION_SEPARATOR);
                                }
                            }
                        }
                        throw th;
                    }
                case 4:
                    AbstractC6613gC.m29748b("Recursive call to resume()");
                    throw new KotlinNothingValueException();
                case 5:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e) {
            atomicReference.set(EnumC9651Sm1.f14118a);
            throw e;
        }
    }
}
