package p000;

import android.app.job.JobParameters;
import android.net.Uri;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class P42 {
    /* renamed from: a */
    public static String[] m5532a(JobParameters jobParameters) {
        return jobParameters.getTriggeredContentAuthorities();
    }

    /* renamed from: b */
    public static Uri[] m5533b(JobParameters jobParameters) {
        return jobParameters.getTriggeredContentUris();
    }
}
