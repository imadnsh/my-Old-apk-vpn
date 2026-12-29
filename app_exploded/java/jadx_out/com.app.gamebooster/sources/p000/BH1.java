package p000;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BH1 extends AbstractC12506p01 {

    /* renamed from: c */
    public final /* synthetic */ int f938c = 1;

    /* renamed from: d */
    public final Context f939d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BH1(Context context, int i, int i2) {
        super(i, i2);
        AbstractC10379bz0.m10865q(context, "mContext");
        this.f939d = context;
    }

    @Override // p000.AbstractC12506p01
    /* renamed from: a */
    public final void mo494a(C10479ce0 c10479ce0) {
        switch (this.f938c) {
            case 0:
                if (this.f54525b >= 10) {
                    c10479ce0.m11078c(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    this.f939d.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                Context context = this.f939d;
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    c10479ce0.mo11080k();
                    try {
                        c10479ce0.m11078c(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                        c10479ce0.m11078c(new Object[]{"reschedule_needed", Long.valueOf(j2)});
                        sharedPreferences.edit().clear().apply();
                        c10479ce0.mo11083t();
                    } finally {
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i2 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    c10479ce0.mo11080k();
                    try {
                        c10479ce0.m11078c(new Object[]{"next_job_scheduler_id", Integer.valueOf(i)});
                        c10479ce0.m11078c(new Object[]{"next_alarm_manager_id", Integer.valueOf(i2)});
                        sharedPreferences2.edit().clear().apply();
                        c10479ce0.mo11083t();
                        return;
                    } finally {
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BH1(Context context) {
        super(9, 10);
        AbstractC10379bz0.m10865q(context, "context");
        this.f939d = context;
    }
}
