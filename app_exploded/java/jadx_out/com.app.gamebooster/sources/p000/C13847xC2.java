package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.appupdate.internal.zzy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: xC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13847xC2 {

    /* renamed from: n */
    public static final HashMap f60215n = new HashMap();

    /* renamed from: a */
    public final Context f60216a;

    /* renamed from: b */
    public final C13154sz0 f60217b;

    /* renamed from: g */
    public boolean f60222g;

    /* renamed from: h */
    public final Intent f60223h;

    /* renamed from: l */
    public N21 f60227l;

    /* renamed from: m */
    public XB2 f60228m;

    /* renamed from: d */
    public final ArrayList f60219d = new ArrayList();

    /* renamed from: e */
    public final HashSet f60220e = new HashSet();

    /* renamed from: f */
    public final Object f60221f = new Object();

    /* renamed from: j */
    public final FB2 f60225j = new FB2(this, 2);

    /* renamed from: k */
    public final AtomicInteger f60226k = new AtomicInteger(0);

    /* renamed from: c */
    public final String f60218c = "AppUpdateService";

    /* renamed from: i */
    public final WeakReference f60224i = new WeakReference(null);

    public C13847xC2(Context context, C13154sz0 c13154sz0, Intent intent) {
        this.f60216a = context;
        this.f60217b = c13154sz0;
        this.f60223h = intent;
    }

    /* renamed from: b */
    public static void m35669b(C13847xC2 c13847xC2, C11725kC2 c11725kC2) {
        XB2 xb2 = c13847xC2.f60228m;
        C13154sz0 c13154sz0 = c13847xC2.f60217b;
        ArrayList arrayList = c13847xC2.f60219d;
        if (xb2 != null || c13847xC2.f60222g) {
            if (!c13847xC2.f60222g) {
                c11725kC2.run();
                return;
            } else {
                c13154sz0.m34518a("Waiting to bind to the service.", new Object[0]);
                arrayList.add(c11725kC2);
                return;
            }
        }
        c13154sz0.m34518a("Initiate binding to the service.", new Object[0]);
        arrayList.add(c11725kC2);
        N21 n21 = new N21(c13847xC2, 3);
        c13847xC2.f60227l = n21;
        c13847xC2.f60222g = true;
        if (c13847xC2.f60216a.bindService(c13847xC2.f60223h, n21, 1)) {
            return;
        }
        c13154sz0.m34518a("Failed to bind to the service.", new Object[0]);
        c13847xC2.f60222g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractRunnableC12051mC2 abstractRunnableC12051mC2 = (AbstractRunnableC12051mC2) it.next();
            zzy zzyVar = new zzy();
            TaskCompletionSource taskCompletionSource = abstractRunnableC12051mC2.f52202a;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(zzyVar);
            }
        }
        arrayList.clear();
    }

    /* renamed from: a */
    public final Handler m35670a() {
        Handler handler;
        HashMap hashMap = f60215n;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(this.f60218c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f60218c, 10);
                    handlerThread.start();
                    hashMap.put(this.f60218c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) hashMap.get(this.f60218c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* renamed from: c */
    public final void m35671c(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f60221f) {
            this.f60220e.remove(taskCompletionSource);
        }
        m35670a().post(new C12543pC2(this, 0));
    }

    /* renamed from: d */
    public final void m35672d() {
        HashSet hashSet = this.f60220e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f60218c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
