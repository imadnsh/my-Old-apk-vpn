package p000;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;

/* renamed from: bB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10252bB0 {

    /* renamed from: a */
    public final Context f21694a;

    /* renamed from: b */
    public final H20 f21695b;

    /* renamed from: c */
    public final C1441Vk f21696c;

    public C10252bB0(Context context, H20 h20, C1441Vk c1441Vk) {
        this.f21694a = context;
        this.f21695b = h20;
        this.f21696c = c1441Vk;
    }

    /* renamed from: a */
    public final void m10616a(C1572Xk c1572Xk, int i, boolean z) {
        Context context = this.f21694a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName(Constants.ENCODING)));
        String str = c1572Xk.f17937a;
        String str2 = c1572Xk.f17937a;
        adler32.update(str.getBytes(Charset.forName(Constants.ENCODING)));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        EnumC10196as1 enumC10196as1 = c1572Xk.f17939c;
        adler32.update(allocate.putInt(AbstractC10686ds1.m28930a(enumC10196as1)).array());
        byte[] bArr = c1572Xk.f17938b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        AbstractC13019s81.m34122w(c1572Xk, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((AK1) this.f21695b).m150c().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str2, String.valueOf(AbstractC10686ds1.m28930a(enumC10196as1))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            C1441Vk c1441Vk = this.f21696c;
            builder.setMinimumLatency(c1441Vk.m7742a(enumC10196as1, longValue, i));
            Set set = ((C1508Wk) c1441Vk.f16457b.get(enumC10196as1)).f17159c;
            if (set.contains(EnumC11582jM1.f49962a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(EnumC11582jM1.f49964c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(EnumC11582jM1.f49963b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str2);
            persistableBundle.putInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, AbstractC10686ds1.m28930a(enumC10196as1));
            if (bArr != null) {
                persistableBundle.putString(HandleInvocationsFromAdViewer.KEY_EXTRAS, Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {c1572Xk, Integer.valueOf(value), Long.valueOf(c1441Vk.m7742a(enumC10196as1, longValue, i)), valueOf, Integer.valueOf(i)};
            String concat = "TRuntime.".concat("JobInfoScheduler");
            if (Log.isLoggable(concat, 3)) {
                Log.d(concat, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }
}
