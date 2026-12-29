package p000;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: ai0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ServiceConnectionC10165ai0 implements ServiceConnection {

    /* renamed from: a */
    public final long f20246a;

    /* renamed from: b */
    public boolean f20247b = false;

    /* renamed from: c */
    public final LinkedBlockingQueue f20248c = new LinkedBlockingQueue(1);

    public ServiceConnectionC10165ai0(long j) {
        this.f20246a = j;
    }

    /* renamed from: a */
    public final IBinder m9313a() {
        if (this.f20247b) {
            throw new IllegalStateException();
        }
        this.f20247b = true;
        return (IBinder) this.f20248c.poll(this.f20246a, TimeUnit.MILLISECONDS);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.f20248c.put(iBinder);
        } catch (InterruptedException unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
