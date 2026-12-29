package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.IVoIPTestListener;
import com.speedchecker.android.sdk.Public.PayloadType;
import java.lang.Thread;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Fw2 {

    /* renamed from: a */
    public static final C11707k62 f4649a = new C11707k62(4);

    /* renamed from: b */
    public static Thread f4650b = null;

    /* renamed from: c */
    public static Thread f4651c;

    /* renamed from: a */
    public static void m2466a(Context context, String str, long j, int i, long j2, PayloadType payloadType, IVoIPTestListener iVoIPTestListener) {
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (!AbstractC10684dr2.m28923a(applicationContext).f60825f) {
            EDebug.m27038l("BaseProbe::startVoIPTest: VoIPTest - permission denied");
            Log.d(EDebug.VISIBLE_LOG_TAG, "08 - permission denied!");
            return;
        }
        Thread thread = f4650b;
        if (thread != null && thread.getState() != Thread.State.TERMINATED) {
            iVoIPTestListener.onFatalError("The VoIP task has already been launched. Please, wait until finish the previous job and try again.");
            return;
        }
        Thread thread2 = new Thread(new RunnableC13310tw2(applicationContext, str, j, i, j2, payloadType, iVoIPTestListener));
        f4650b = thread2;
        thread2.start();
    }

    /* renamed from: b */
    public static void m2467b(Context context) {
        EDebug.m27038l("BaseProbe::initUPnP");
        try {
            C11556jA2 c11556jA2 = RunnableC13153sy2.f57401Z;
            if (c11556jA2 != null && !c11556jA2.f49855g) {
                EDebug.m27038l("BaseProbe::initUPnP: !isInitFinished()");
            } else if (c11556jA2 == null || !c11556jA2.m31445a()) {
                C11556jA2 c11556jA22 = new C11556jA2(context, new C10900f91());
                RunnableC13153sy2.f57401Z = c11556jA22;
                c11556jA22.start();
                try {
                    context.registerReceiver(f4649a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), 2);
                } catch (IllegalArgumentException e) {
                    EDebug.m27040l(e);
                }
            }
        } catch (Exception e2) {
            EDebug.m27040l(e2);
        }
    }
}
