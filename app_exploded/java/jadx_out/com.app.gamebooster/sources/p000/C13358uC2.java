package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.review.internal.zzu;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: uC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13358uC2 {

    /* renamed from: n */
    public static final HashMap f58283n = new HashMap();

    /* renamed from: a */
    public final Context f58284a;

    /* renamed from: b */
    public final C12538pB0 f58285b;

    /* renamed from: g */
    public boolean f58290g;

    /* renamed from: h */
    public final Intent f58291h;

    /* renamed from: l */
    public N21 f58295l;

    /* renamed from: m */
    public WB2 f58296m;

    /* renamed from: d */
    public final ArrayList f58287d = new ArrayList();

    /* renamed from: e */
    public final HashSet f58288e = new HashSet();

    /* renamed from: f */
    public final Object f58289f = new Object();

    /* renamed from: j */
    public final FB2 f58293j = new FB2(this, 1);

    /* renamed from: k */
    public final AtomicInteger f58294k = new AtomicInteger(0);

    /* renamed from: c */
    public final String f58286c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* renamed from: i */
    public final WeakReference f58292i = new WeakReference(null);

    public C13358uC2(Context context, C12538pB0 c12538pB0, Intent intent) {
        this.f58284a = context;
        this.f58285b = c12538pB0;
        this.f58291h = intent;
    }

    /* renamed from: b */
    public static void m34855b(C13358uC2 c13358uC2, VB2 vb2) {
        WB2 wb2 = c13358uC2.f58296m;
        C12538pB0 c12538pB0 = c13358uC2.f58285b;
        ArrayList arrayList = c13358uC2.f58287d;
        if (wb2 != null || c13358uC2.f58290g) {
            if (!c13358uC2.f58290g) {
                vb2.run();
                return;
            } else {
                c12538pB0.m33171c("Waiting to bind to the service.", new Object[0]);
                arrayList.add(vb2);
                return;
            }
        }
        c12538pB0.m33171c("Initiate binding to the service.", new Object[0]);
        arrayList.add(vb2);
        N21 n21 = new N21(c13358uC2, 2);
        c13358uC2.f58295l = n21;
        c13358uC2.f58290g = true;
        if (c13358uC2.f58284a.bindService(c13358uC2.f58291h, n21, 1)) {
            return;
        }
        c12538pB0.m33171c("Failed to bind to the service.", new Object[0]);
        c13358uC2.f58290g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractRunnableC11236hC2 abstractRunnableC11236hC2 = (AbstractRunnableC11236hC2) it.next();
            zzu zzuVar = new zzu();
            TaskCompletionSource taskCompletionSource = abstractRunnableC11236hC2.f46163a;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(zzuVar);
            }
        }
        arrayList.clear();
    }

    /* renamed from: a */
    public final Handler m34856a() {
        Handler handler;
        HashMap hashMap = f58283n;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(this.f58286c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f58286c, 10);
                    handlerThread.start();
                    hashMap.put(this.f58286c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) hashMap.get(this.f58286c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* renamed from: c */
    public final void m34857c() {
        HashSet hashSet = this.f58288e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f58286c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
