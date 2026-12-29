package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;

/* renamed from: ev2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10859ev2 implements InterfaceC13503v62 {

    /* renamed from: a */
    public final DQ1 f44476a;

    /* renamed from: b */
    public final AbstractC0685KG f44477b;

    /* renamed from: c */
    public final Handler f44478c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public final ExecutorC7559kp f44479d = new ExecutorC7559kp(this, 2);

    public C10859ev2(ExecutorService executorService) {
        DQ1 dq1 = new DQ1(executorService, 0);
        this.f44476a = dq1;
        this.f44477b = AbstractC11621je0.m31697z(dq1);
    }
}
