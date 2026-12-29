package p000;

import android.content.Context;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.SpeedcheckerSDK;

/* renamed from: fy2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC11031fy2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f45319a;

    public RunnableC11031fy2(Context context) {
        this.f45319a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f45319a;
        try {
            Config m35549a = AbstractC13802wx2.m35549a(context, null);
            if (m35549a != null && m35549a.getSettings() != null && m35549a.getSettings().getForegroundModeInterval() != null) {
                C13316ty2.f58123b = m35549a.getSettings().getForegroundModeInterval().intValue();
            }
            while (true) {
                EDebug.m27038l("ForegroundModeHelper::start():: in progress...");
                if (!Sw2.m6819D(context, "PASSIVE_WORKER") && !Sw2.m6819D(context, "PASSIVE_WORKER_ONE_TIME")) {
                    EDebug.m27038l("ForegroundModeHelper::start():: start PM");
                    SpeedcheckerSDK.Probe.startPassiveWorkerOnce(context);
                }
                if (!Sw2.m6819D(context, "CONFIG_COMMAND_WORKER") && !Sw2.m6819D(context, "CONFIG_COMMAND_WORKER_ONE_TIME")) {
                    EDebug.m27038l("ForegroundModeHelper::start():: start Config");
                    SpeedcheckerSDK.Probe.startConfigWorkerOnce(context);
                }
                if (!Sw2.m6819D(context, "BackupWorker") && !Sw2.m6819D(context, "BackupWorker_ONE_TIME")) {
                    EDebug.m27038l("ForegroundModeHelper::start():: start Backup");
                    SpeedcheckerSDK.Probe.startBackupWorkerOnce(context);
                }
                Thread.sleep(C13316ty2.f58123b);
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
            EDebug.m27038l("ForegroundModeHelper::start():: EXIT");
        }
    }
}
