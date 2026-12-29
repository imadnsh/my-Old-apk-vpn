package p000;

import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;

/* renamed from: Sd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class WindowOnFrameMetricsAvailableListenerC9632Sd0 implements Window.OnFrameMetricsAvailableListener {

    /* renamed from: a */
    public final /* synthetic */ C1760aa f14023a;

    public WindowOnFrameMetricsAvailableListenerC9632Sd0(C1760aa c1760aa) {
        this.f14023a = c1760aa;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        C1760aa c1760aa = this.f14023a;
        if ((c1760aa.f20128a & 1) != 0) {
            C1760aa.m9287a(((SparseIntArray[]) c1760aa.f20129b)[0], frameMetrics.getMetric(8));
        }
        if ((c1760aa.f20128a & 2) != 0) {
            C1760aa.m9287a(((SparseIntArray[]) c1760aa.f20129b)[1], frameMetrics.getMetric(1));
        }
        if ((c1760aa.f20128a & 4) != 0) {
            C1760aa.m9287a(((SparseIntArray[]) c1760aa.f20129b)[2], frameMetrics.getMetric(3));
        }
        if ((c1760aa.f20128a & 8) != 0) {
            C1760aa.m9287a(((SparseIntArray[]) c1760aa.f20129b)[3], frameMetrics.getMetric(4));
        }
        if ((c1760aa.f20128a & 16) != 0) {
            C1760aa.m9287a(((SparseIntArray[]) c1760aa.f20129b)[4], frameMetrics.getMetric(5));
        }
        if ((c1760aa.f20128a & 64) != 0) {
            C1760aa.m9287a(((SparseIntArray[]) c1760aa.f20129b)[6], frameMetrics.getMetric(7));
        }
        if ((c1760aa.f20128a & 32) != 0) {
            C1760aa.m9287a(((SparseIntArray[]) c1760aa.f20129b)[5], frameMetrics.getMetric(6));
        }
        if ((c1760aa.f20128a & 128) != 0) {
            C1760aa.m9287a(((SparseIntArray[]) c1760aa.f20129b)[7], frameMetrics.getMetric(0));
        }
        if ((c1760aa.f20128a & 256) != 0) {
            C1760aa.m9287a(((SparseIntArray[]) c1760aa.f20129b)[8], frameMetrics.getMetric(2));
        }
    }
}
