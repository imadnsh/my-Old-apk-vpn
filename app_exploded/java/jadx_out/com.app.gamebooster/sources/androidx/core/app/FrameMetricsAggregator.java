package androidx.core.app;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p000.C1760aa;
import p000.WindowOnFrameMetricsAvailableListenerC9632Sd0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class FrameMetricsAggregator {

    /* renamed from: a */
    public final C1760aa f20823a;

    public FrameMetricsAggregator() {
        this(1);
    }

    /* renamed from: a */
    public final void m9575a(Activity activity) {
        C1760aa c1760aa = this.f20823a;
        c1760aa.getClass();
        if (C1760aa.f20126e == null) {
            HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
            C1760aa.f20126e = handlerThread;
            handlerThread.start();
            C1760aa.f20127f = new Handler(C1760aa.f20126e.getLooper());
        }
        for (int i = 0; i <= 8; i++) {
            SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) c1760aa.f20129b;
            if (sparseIntArrayArr[i] == null && (c1760aa.f20128a & (1 << i)) != 0) {
                sparseIntArrayArr[i] = new SparseIntArray();
            }
        }
        activity.getWindow().addOnFrameMetricsAvailableListener((WindowOnFrameMetricsAvailableListenerC9632Sd0) c1760aa.f20131d, C1760aa.f20127f);
        ((ArrayList) c1760aa.f20130c).add(new WeakReference(activity));
    }

    /* renamed from: b */
    public final void m9576b() {
        C1760aa c1760aa = this.f20823a;
        ArrayList arrayList = (ArrayList) c1760aa.f20130c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            WeakReference weakReference = (WeakReference) arrayList.get(size);
            Activity activity = (Activity) weakReference.get();
            if (weakReference.get() != null) {
                activity.getWindow().removeOnFrameMetricsAvailableListener((WindowOnFrameMetricsAvailableListenerC9632Sd0) c1760aa.f20131d);
                arrayList.remove(size);
            }
        }
    }

    public FrameMetricsAggregator(int i) {
        C1760aa c1760aa = new C1760aa();
        c1760aa.f20129b = new SparseIntArray[9];
        c1760aa.f20130c = new ArrayList();
        c1760aa.f20131d = new WindowOnFrameMetricsAvailableListenerC9632Sd0(c1760aa);
        c1760aa.f20128a = i;
        this.f20823a = c1760aa;
    }
}
