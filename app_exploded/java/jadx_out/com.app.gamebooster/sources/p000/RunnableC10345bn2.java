package p000;

import androidx.media3.common.util.Util;
import io.sentry.C7176g;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.AppComponentsBreadcrumbsIntegration;

/* renamed from: bn2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC10345bn2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22035a;

    /* renamed from: b */
    public final /* synthetic */ Object f22036b;

    /* renamed from: c */
    public final /* synthetic */ long f22037c;

    /* renamed from: d */
    public final /* synthetic */ int f22038d;

    public /* synthetic */ RunnableC10345bn2(C11250hJ1 c11250hJ1, int i, long j) {
        this.f22035a = 0;
        this.f22036b = c11250hJ1;
        this.f22038d = i;
        this.f22037c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22035a) {
            case 0:
                ((InterfaceC10835en2) Util.castNonNull((InterfaceC10835en2) ((C11250hJ1) this.f22036b).f46216b)).onDroppedFrames(this.f22038d, this.f22037c);
                break;
            case 1:
                ((InterfaceC10835en2) Util.castNonNull((InterfaceC10835en2) ((C11250hJ1) this.f22036b).f46216b)).onVideoFrameProcessingOffset(this.f22037c, this.f22038d);
                break;
            default:
                AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = (AppComponentsBreadcrumbsIntegration) this.f22036b;
                if (appComponentsBreadcrumbsIntegration.f47673b != null) {
                    C7176g c7176g = new C7176g(this.f22037c);
                    c7176g.f48728e = "system";
                    c7176g.f48730g = "device.event";
                    c7176g.f48727d = "Low memory";
                    c7176g.m31122d("LOW_MEMORY", "action");
                    c7176g.m31122d(Integer.valueOf(this.f22038d), "level");
                    c7176g.f48732i = EnumC7361t2.WARNING;
                    appComponentsBreadcrumbsIntegration.f47673b.mo30558h(c7176g, AppComponentsBreadcrumbsIntegration.f47671e);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ RunnableC10345bn2(Object obj, int i, int i2, long j) {
        this.f22035a = i2;
        this.f22036b = obj;
        this.f22037c = j;
        this.f22038d = i;
    }
}
