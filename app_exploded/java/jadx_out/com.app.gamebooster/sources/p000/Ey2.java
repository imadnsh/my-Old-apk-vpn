package p000;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Ey2 extends ContentObserver {

    /* renamed from: a */
    public final Handler f3880a;

    /* renamed from: b */
    public final Context f3881b;

    /* renamed from: c */
    public final AudioManager f3882c;

    /* renamed from: d */
    public final C9523Qc1 f3883d;

    /* renamed from: e */
    public final C8389wm f3884e;

    /* renamed from: f */
    public final AtomicReference f3885f;

    /* renamed from: g */
    public final AtomicBoolean f3886g;

    /* renamed from: h */
    public final ExecutorService f3887h;

    public Ey2(Handler handler, Context context, C9523Qc1 c9523Qc1, C8389wm c8389wm) {
        super(handler);
        this.f3885f = new AtomicReference(Float.valueOf(-1.0f));
        this.f3886g = new AtomicBoolean(false);
        this.f3887h = Executors.newSingleThreadExecutor();
        this.f3880a = handler;
        this.f3881b = context;
        this.f3882c = (AudioManager) context.getSystemService("audio");
        this.f3883d = c9523Qc1;
        this.f3884e = c8389wm;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        if (this.f3886g.getAndSet(true)) {
            return;
        }
        this.f3887h.submit(new K82(this, 9));
    }
}
