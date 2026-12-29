package p000;

import android.content.Context;
import androidx.work.WorkerParameters;

/* renamed from: zv2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC14283zv2 {

    /* renamed from: a */
    public static final String f62122a = C13996y80.m35990l("WorkerFactory");

    /* renamed from: a */
    public final BP0 m36399a(Context context, String str, WorkerParameters workerParameters) {
        Class cls;
        String str2 = f62122a;
        BP0 bp0 = null;
        try {
            cls = Class.forName(str).asSubclass(BP0.class);
        } catch (Throwable th) {
            C13996y80.m35989h().m35993g(str2, "Invalid class: " + str, th);
            cls = null;
        }
        if (cls != null) {
            try {
                bp0 = (BP0) cls.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            } catch (Throwable th2) {
                C13996y80.m35989h().m35993g(str2, "Could not instantiate " + str, th2);
            }
        }
        if (bp0 == null || !bp0.isUsed()) {
            return bp0;
        }
        throw new IllegalStateException(AbstractC0804Lz.m4594k("WorkerFactory (", getClass().getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
    }
}
