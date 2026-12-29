package p000;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import java.util.concurrent.ExecutorService;

/* renamed from: co1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10510co1 implements InterfaceC12024m32 {

    /* renamed from: a */
    public final Context f22781a;

    /* renamed from: b */
    public final C13945xr0 f22782b;

    /* renamed from: c */
    public final C0983Ok f22783c;

    /* JADX WARN: Type inference failed for: r8v1, types: [xc] */
    /* JADX WARN: Type inference failed for: r9v3, types: [xc] */
    public C10510co1(Context context, C0941O5 c0941o5) {
        C8500yQ c8500yQ;
        C7954qN c7954qN;
        C8688Ar0 c8688Ar0 = C8688Ar0.f552p;
        AbstractC8978Ga2.m2708n(c8688Ar0, "ImagePipelineFactory was not initialized!");
        this.f22781a = context;
        C13945xr0 m328e = c8688Ar0.m328e();
        this.f22782b = m328e;
        C0983Ok c0983Ok = new C0983Ok();
        this.f22783c = c0983Ok;
        Resources resources = context.getResources();
        synchronized (C8500yQ.class) {
            try {
                if (C8500yQ.f61101g == null) {
                    C8500yQ.f61101g = new C8500yQ(0);
                }
                c8500yQ = C8500yQ.f61101g;
            } catch (Throwable th) {
                throw th;
            }
        }
        AnimatedFactoryV2Impl m324a = c8688Ar0.m324a();
        if (m324a == null) {
            c7954qN = null;
        } else {
            if (m324a.f26673h == null) {
                final int i = 0;
                ?? r8 = new InterfaceC12024m32() { // from class: xc
                    @Override // p000.InterfaceC12024m32
                    public final Object get() {
                        int i2;
                        switch (i) {
                            case 0:
                                i2 = 2;
                                break;
                            default:
                                i2 = 3;
                                break;
                        }
                        return Integer.valueOf(i2);
                    }
                };
                EQ1 eq1 = m324a.f26674i;
                EQ1 c0418gp = eq1 == null ? new C0418GP((ExecutorService) ((C8097sN) m324a.f26667b).f56938b) : eq1;
                final int i2 = 1;
                ?? r9 = new InterfaceC12024m32() { // from class: xc
                    @Override // p000.InterfaceC12024m32
                    public final Object get() {
                        int i22;
                        switch (i2) {
                            case 0:
                                i22 = 2;
                                break;
                            default:
                                i22 = 3;
                                break;
                        }
                        return Integer.valueOf(i22);
                    }
                };
                if (m324a.f26671f == null) {
                    m324a.f26671f = new C13316ty2(m324a);
                }
                m324a.f26673h = new C7954qN(m324a.f26671f, ScheduledExecutorServiceC13920xi2.m35831e(), c0418gp, RealtimeSinceBootClock.get(), m324a.f26666a, m324a.f26668c, r8, r9, new C6762iU(Boolean.valueOf(m324a.f26676k), 1), new C6762iU(Boolean.valueOf(m324a.f26669d), 1), new C6762iU(Integer.valueOf(m324a.f26675j), 1), new C6762iU(Integer.valueOf(m324a.f26677l), 1));
            }
            c7954qN = m324a.f26673h;
        }
        C10084a91 c10084a91 = c8688Ar0.f555b.f62084u.f53350a ? new C10084a91() : null;
        ScheduledExecutorServiceC13920xi2 m35831e = ScheduledExecutorServiceC13920xi2.m35831e();
        InterfaceC10629dZ0 interfaceC10629dZ0 = m328e.f60694f;
        C6762iU c6762iU = (C6762iU) c0941o5.f10640b;
        c0983Ok.f11080a = resources;
        c0983Ok.f11081b = c8500yQ;
        c0983Ok.f11082c = c7954qN;
        c0983Ok.f11083d = c10084a91;
        c0983Ok.f11084e = m35831e;
        c0983Ok.f11085f = interfaceC10629dZ0;
        c0983Ok.f11086g = c6762iU;
    }

    @Override // p000.InterfaceC12024m32
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C10347bo1 get() {
        return new C10347bo1(this.f22781a, this.f22783c, this.f22782b);
    }
}
