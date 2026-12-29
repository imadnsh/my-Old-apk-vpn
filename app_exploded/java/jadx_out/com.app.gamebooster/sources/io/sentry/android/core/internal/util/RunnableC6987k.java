package io.sentry.android.core.internal.util;

import android.os.Handler;
import android.view.Window;
import io.sentry.EnumC7361t2;

/* renamed from: io.sentry.android.core.internal.util.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC6987k implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48094a;

    /* renamed from: b */
    public final /* synthetic */ C6992p f48095b;

    /* renamed from: c */
    public final /* synthetic */ Window f48096c;

    public /* synthetic */ RunnableC6987k(C6992p c6992p, Window window, int i) {
        this.f48094a = i;
        this.f48095b = c6992p;
        this.f48096c = window;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48094a) {
            case 0:
                C6992p c6992p = this.f48095b;
                Window window = this.f48096c;
                if (c6992p.f48107b.add(window)) {
                    try {
                        C6979c c6979c = c6992p.f48114i;
                        WindowOnFrameMetricsAvailableListenerC6988l windowOnFrameMetricsAvailableListenerC6988l = c6992p.f48115j;
                        Handler handler = c6992p.f48109d;
                        c6979c.getClass();
                        if (windowOnFrameMetricsAvailableListenerC6988l != null) {
                            window.addOnFrameMetricsAvailableListener(windowOnFrameMetricsAvailableListenerC6988l, handler);
                            break;
                        } else {
                            break;
                        }
                    } catch (Throwable th) {
                        c6992p.f48108c.mo30504f(EnumC7361t2.ERROR, "Failed to add frameMetricsAvailableListener", th);
                        return;
                    }
                }
                break;
            default:
                C6992p c6992p2 = this.f48095b;
                Window window2 = this.f48096c;
                try {
                    if (c6992p2.f48107b.remove(window2)) {
                        C6979c c6979c2 = c6992p2.f48114i;
                        WindowOnFrameMetricsAvailableListenerC6988l windowOnFrameMetricsAvailableListenerC6988l2 = c6992p2.f48115j;
                        c6979c2.getClass();
                        if (windowOnFrameMetricsAvailableListenerC6988l2 != null) {
                            window2.removeOnFrameMetricsAvailableListener(windowOnFrameMetricsAvailableListenerC6988l2);
                            break;
                        } else {
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    c6992p2.f48108c.mo30504f(EnumC7361t2.ERROR, "Failed to remove frameMetricsAvailableListener", th2);
                }
                break;
        }
    }
}
