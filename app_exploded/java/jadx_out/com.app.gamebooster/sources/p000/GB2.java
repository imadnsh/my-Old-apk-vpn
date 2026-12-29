package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IInterface;
import android.util.Log;
import com.google.android.gms.internal.playcore_hsdp.zzg;
import com.google.android.gms.internal.playcore_hsdp.zzj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class GB2 {

    /* renamed from: a */
    public final zzg f4824a;

    /* renamed from: b */
    public final Context f4825b;

    /* renamed from: c */
    public final String f4826c;

    /* renamed from: f */
    public boolean f4829f;

    /* renamed from: g */
    public final Intent f4830g;

    /* renamed from: h */
    public final CB2 f4831h;

    /* renamed from: j */
    public N21 f4833j;

    /* renamed from: k */
    public IInterface f4834k;

    /* renamed from: d */
    public final ArrayList f4827d = new ArrayList();

    /* renamed from: e */
    public final CopyOnWriteArrayList f4828e = new CopyOnWriteArrayList();

    /* renamed from: i */
    public final FB2 f4832i = new FB2(this, 0);

    public GB2(Context context, String str, Intent intent, CB2 cb2) {
        this.f4825b = context;
        this.f4826c = str;
        this.f4830g = intent;
        this.f4831h = cb2;
        this.f4824a = zzj.zza(new C8424xE(str));
    }

    /* renamed from: a */
    public final void m2505a(Runnable runnable) {
        m2507c(new RunnableC11357hy2(12, this, runnable));
    }

    /* renamed from: b */
    public final void m2506b() {
        Iterator it = this.f4828e.iterator();
        while (it.hasNext()) {
            C13029sB2 c13029sB2 = (C13029sB2) it.next();
            c13029sB2.getClass();
            Log.i("HsdpClientImpl", "HSDP bound service disconnected");
            ((Handler) c13029sB2.f56793b.f4824a.zza()).post(new K82(c13029sB2, 17));
        }
    }

    /* renamed from: c */
    public final void m2507c(Runnable runnable) {
        ((Handler) this.f4824a.zza()).post(new RunnableC1332U3(runnable, 3));
    }
}
