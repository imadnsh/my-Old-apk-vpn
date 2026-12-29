package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.work.WorkManager;
import com.safedk.android.utils.C5668j;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* renamed from: os1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC12482os1 {

    /* renamed from: a */
    public static final String f54367a;

    static {
        String m35990l = C13996y80.m35990l("ProcessUtils");
        AbstractC10379bz0.m10864p(m35990l, "tagWithPrefix(\"ProcessUtils\")");
        f54367a = m35990l;
    }

    /* renamed from: a */
    public static final boolean m33098a(Context context, C8087sD c8087sD) {
        String str;
        Object obj;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c8087sD, C5668j.f41191c);
        if (Build.VERSION.SDK_INT >= 28) {
            str = C8038re.f56289a.m33853a();
        } else {
            str = null;
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, WorkManager.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(null, null);
                AbstractC10379bz0.m10862n(invoke);
                if (invoke instanceof String) {
                    str = (String) invoke;
                }
            } catch (Throwable th) {
                if (C13996y80.m35989h().f60941b <= 3) {
                    Log.d(f54367a, "Unable to check ActivityThread for processName", th);
                }
            }
            int myPid = Process.myPid();
            Object systemService = context.getSystemService("activity");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<T> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((ActivityManager.RunningAppProcessInfo) obj).pid == myPid) {
                        break;
                    }
                }
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                if (runningAppProcessInfo != null) {
                    str = runningAppProcessInfo.processName;
                }
            }
        }
        return AbstractC10379bz0.m10859k(str, context.getApplicationInfo().processName);
    }
}
