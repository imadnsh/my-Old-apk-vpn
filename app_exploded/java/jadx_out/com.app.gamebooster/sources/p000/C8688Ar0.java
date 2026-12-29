package p000;

import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;

/* renamed from: Ar0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8688Ar0 {

    /* renamed from: p */
    public static C8688Ar0 f552p;

    /* renamed from: q */
    public static C13945xr0 f553q;

    /* renamed from: a */
    public final HU1 f554a;

    /* renamed from: b */
    public final C14269zr0 f555b;

    /* renamed from: c */
    public final T41 f556c;

    /* renamed from: d */
    public final C8175tU f557d;

    /* renamed from: e */
    public ZU0 f558e;

    /* renamed from: f */
    public C11197gz2 f559f;

    /* renamed from: g */
    public ZU0 f560g;

    /* renamed from: h */
    public C11197gz2 f561h;

    /* renamed from: i */
    public C8500yQ f562i;

    /* renamed from: j */
    public J21 f563j;

    /* renamed from: k */
    public C13949xs1 f564k;

    /* renamed from: l */
    public C8745Bs1 f565l;

    /* renamed from: m */
    public C7907pi f566m;

    /* renamed from: n */
    public C0495HS f567n;

    /* renamed from: o */
    public AnimatedFactoryV2Impl f568o;

    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, kotlin.Lazy] */
    public C8688Ar0(C14269zr0 c14269zr0) {
        AbstractC12602pe0.m33331F();
        this.f555b = c14269zr0;
        C12273ne0 c12273ne0 = c14269zr0.f62084u;
        c12273ne0.getClass();
        ExecutorService executorService = (ExecutorService) c14269zr0.f62071h.f56940d;
        AbstractC10379bz0.m10865q(executorService, "executor");
        HU1 hu1 = new HU1();
        hu1.f5806a = executorService;
        hu1.f5807b = new ArrayDeque();
        this.f554a = hu1;
        this.f556c = new T41(c14269zr0.f62086w);
        AbstractC12602pe0.m33331F();
        this.f557d = c14269zr0.f62069f;
        if (c12273ne0.f53350a) {
            ((C11008fr0) C11008fr0.f45237d.getValue()).f45240c = true;
        }
    }

    /* renamed from: a */
    public final AnimatedFactoryV2Impl m324a() {
        if (this.f568o == null) {
            AbstractC12141mo1 m329f = m329f();
            C14269zr0 c14269zr0 = this.f555b;
            C8097sN c8097sN = c14269zr0.f62071h;
            InterfaceC1942bH m325b = m325b();
            c14269zr0.f62084u.getClass();
            c14269zr0.f62084u.getClass();
            c14269zr0.f62084u.getClass();
            c14269zr0.f62084u.getClass();
            c14269zr0.getClass();
            if (!AbstractC13032sC2.f56803g) {
                try {
                    Class cls = Boolean.TYPE;
                    Class cls2 = Integer.TYPE;
                    Constructor constructor = AnimatedFactoryV2Impl.class.getConstructor(AbstractC12141mo1.class, V20.class, InterfaceC1942bH.class, cls, cls, cls2, cls2, EQ1.class);
                    Boolean bool = Boolean.FALSE;
                    Object newInstance = constructor.newInstance(m329f, c8097sN, m325b, bool, bool, 30, 1000, null);
                    AbstractC10379bz0.m10863o(newInstance, "null cannot be cast to non-null type com.facebook.imagepipeline.animated.factory.AnimatedFactory");
                    AbstractC13032sC2.f56804h = (AnimatedFactoryV2Impl) newInstance;
                } catch (Throwable unused) {
                }
                if (AbstractC13032sC2.f56804h != null) {
                    AbstractC13032sC2.f56803g = true;
                }
            }
            this.f568o = AbstractC13032sC2.f56804h;
        }
        return this.f568o;
    }

    /* renamed from: b */
    public final InterfaceC1942bH m325b() {
        if (this.f558e == null) {
            C14269zr0 c14269zr0 = this.f555b;
            W81 w81 = c14269zr0.f62087x;
            C8167tN c8167tN = c14269zr0.f62064a;
            Y81 y81 = c14269zr0.f62075l;
            C14046yV0 c14046yV0 = c14269zr0.f62065b;
            c14269zr0.f62084u.getClass();
            c14269zr0.f62084u.getClass();
            c14269zr0.getClass();
            w81.getClass();
            ZU0 zu0 = new ZU0(new V81(17), c8167tN);
            y81.getClass();
            this.f558e = zu0;
        }
        return this.f558e;
    }

    /* renamed from: c */
    public final C11197gz2 m326c() {
        if (this.f559f == null) {
            InterfaceC1942bH m325b = m325b();
            X81 x81 = this.f555b.f62072i;
            x81.getClass();
            this.f559f = new C11197gz2(17, m325b, new C13132sr2(x81, 18));
        }
        return this.f559f;
    }

    /* renamed from: d */
    public final C11197gz2 m327d() {
        if (this.f561h == null) {
            C14269zr0 c14269zr0 = this.f555b;
            c14269zr0.getClass();
            if (this.f560g == null) {
                C6560fO c6560fO = c14269zr0.f62070g;
                Y81 y81 = c14269zr0.f62075l;
                ZU0 zu0 = new ZU0(new C10381bz2(20), c6560fO);
                y81.getClass();
                this.f560g = zu0;
            }
            ZU0 zu02 = this.f560g;
            X81 x81 = c14269zr0.f62072i;
            x81.getClass();
            this.f561h = new C11197gz2(17, zu02, new C0941O5(x81, 15));
        }
        return this.f561h;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 xr0, still in use, count: 3, list:
          (r2v0 xr0) from 0x014e: MOVE (r21v0 xr0) = (r2v0 xr0)
          (r2v0 xr0) from 0x0118: MOVE (r21v2 xr0) = (r2v0 xr0)
          (r2v0 xr0) from 0x00a8: MOVE (r21v4 xr0) = (r2v0 xr0)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    /* renamed from: e */
    public final p000.C13945xr0 m328e() {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8688Ar0.m328e():xr0");
    }

    /* renamed from: f */
    public final AbstractC12141mo1 m329f() {
        if (this.f566m == null) {
            C6773ig c6773ig = this.f555b.f62077n;
            InterfaceC12304no1 m330g = m330g();
            AbstractC10379bz0.m10865q(c6773ig, "poolFactory");
            AbstractC10379bz0.m10865q(m330g, "platformDecoder");
            T41 t41 = this.f556c;
            AbstractC10379bz0.m10865q(t41, "closeableReferenceFactory");
            InterfaceC0580Io m30358g = c6773ig.m30358g();
            AbstractC10379bz0.m10864p(m30358g, "getBitmapPool(...)");
            this.f566m = new C7907pi(m30358g, t41);
        }
        return this.f566m;
    }

    /* renamed from: g */
    public final InterfaceC12304no1 m330g() {
        if (this.f567n == null) {
            C14269zr0 c14269zr0 = this.f555b;
            C6773ig c6773ig = c14269zr0.f62077n;
            c14269zr0.f62084u.getClass();
            c14269zr0.f62084u.getClass();
            C10900f91 c10900f91 = (C10900f91) c14269zr0.f62084u.f53353d;
            AbstractC10379bz0.m10865q(c6773ig, "poolFactory");
            AbstractC10379bz0.m10865q(c10900f91, "platformDecoderOptions");
            InterfaceC0580Io m30358g = c6773ig.m30358g();
            AbstractC10379bz0.m10864p(m30358g, "getBitmapPool(...)");
            int i = ((C12147mq1) c6773ig.f47235a).f52763c.f53548d;
            C13454uq1 c13454uq1 = new C13454uq1(i);
            for (int i2 = 0; i2 < i; i2++) {
                C6769ib c6769ib = C8166tM.f57674a;
                ByteBuffer allocate = ByteBuffer.allocate(16384);
                AbstractC10379bz0.m10864p(allocate, "allocate(...)");
                c13454uq1.mo3939a(allocate);
            }
            C0495HS c0495hs = new C0495HS();
            c0495hs.f5794b = new PreverificationHelper();
            c0495hs.f5793a = m30358g;
            if (m30358g instanceof C1425VX) {
                c10900f91.getClass();
            }
            c0495hs.f5795c = c13454uq1;
            this.f567n = c0495hs;
        }
        return this.f567n;
    }
}
