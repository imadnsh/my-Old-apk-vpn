package io.sentry.android.core;

import android.app.Activity;
import androidx.core.app.FrameMetricsAggregator;
import io.sentry.util.C7390f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p000.C0983Ok;
import p000.C1760aa;
import p000.WindowOnFrameMetricsAvailableListenerC9632Sd0;

/* renamed from: io.sentry.android.core.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC6942b implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f47904a;

    /* renamed from: b */
    public final /* synthetic */ C0983Ok f47905b;

    /* renamed from: c */
    public final /* synthetic */ Activity f47906c;

    public /* synthetic */ RunnableC6942b(C0983Ok c0983Ok, Activity activity, int i) {
        this.f47904a = i;
        this.f47905b = c0983Ok;
        this.f47906c = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        switch (this.f47904a) {
            case 0:
                ((FrameMetricsAggregator) ((C7390f) this.f47905b.f11080a).m31291a()).m9575a(this.f47906c);
                break;
            default:
                C1760aa c1760aa = ((FrameMetricsAggregator) ((C7390f) this.f47905b.f11080a).m31291a()).f20823a;
                ArrayList arrayList = (ArrayList) c1760aa.f20130c;
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    activity = this.f47906c;
                    if (hasNext) {
                        WeakReference weakReference = (WeakReference) it.next();
                        if (weakReference.get() == activity) {
                            arrayList.remove(weakReference);
                        }
                    }
                }
                activity.getWindow().removeOnFrameMetricsAvailableListener((WindowOnFrameMetricsAvailableListenerC9632Sd0) c1760aa.f20131d);
                break;
        }
    }
}
