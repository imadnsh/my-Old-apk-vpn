package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import io.sentry.android.core.AbstractC6925S;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class BA0 implements ServiceConnection {

    /* renamed from: a */
    public C8265ut f892a;

    /* renamed from: b */
    public CA0 f893b;

    /* renamed from: c */
    public final Context f894c;

    public BA0(Context context, C8265ut c8265ut) {
        this.f894c = context;
        this.f892a = c8265ut;
    }

    /* renamed from: a */
    public final void m459a(Exception exc) {
        if (this.f893b != null) {
            AbstractC6925S.m30752i("JavaScriptSandbox", "Sandbox has died", exc);
            this.f893b.m1119i();
        } else {
            this.f894c.unbindService(this);
            CA0.f1676j.set(true);
        }
        C8265ut c8265ut = this.f892a;
        if (c8265ut != null) {
            c8265ut.m35006b(exc);
        }
        this.f892a = null;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        m459a(new RuntimeException("JavaScriptSandbox internal error: onBindingDied()"));
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        m459a(new RuntimeException("JavaScriptSandbox internal error: onNullBinding()"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Type inference failed for: r0v3, types: [Xm0] */
    @Override // android.content.ServiceConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onServiceConnected(android.content.ComponentName r3, android.os.IBinder r4) {
        /*
            r2 = this;
            ut r3 = r2.f892a
            if (r3 != 0) goto L5
            return
        L5:
            int r3 = p000.AbstractBinderC9866Wm0.f17179a
            r3 = 0
            if (r4 != 0) goto Lc
            r0 = r3
            goto L22
        Lc:
            java.lang.String r0 = p000.InterfaceC9920Xm0.f17987d9
            android.os.IInterface r0 = r4.queryLocalInterface(r0)
            if (r0 == 0) goto L1b
            boolean r1 = r0 instanceof p000.InterfaceC9920Xm0
            if (r1 == 0) goto L1b
            Xm0 r0 = (p000.InterfaceC9920Xm0) r0
            goto L22
        L1b:
            Vm0 r0 = new Vm0
            r0.<init>()
            r0.f16471a = r4
        L22:
            CA0 r4 = new CA0     // Catch: java.lang.RuntimeException -> L33 android.os.RemoteException -> L35 android.os.DeadObjectException -> L37
            android.content.Context r1 = r2.f894c     // Catch: java.lang.RuntimeException -> L33 android.os.RemoteException -> L35 android.os.DeadObjectException -> L37
            r4.<init>(r1, r2, r0)     // Catch: java.lang.RuntimeException -> L33 android.os.RemoteException -> L35 android.os.DeadObjectException -> L37
            r2.f893b = r4     // Catch: java.lang.RuntimeException -> L33 android.os.RemoteException -> L35 android.os.DeadObjectException -> L37
            ut r0 = r2.f892a
            r0.m35005a(r4)
            r2.f892a = r3
            return
        L33:
            r3 = move-exception
            goto L39
        L35:
            r3 = move-exception
            goto L39
        L37:
            r3 = move-exception
            goto L4a
        L39:
            r2.m459a(r3)
            boolean r4 = r3 instanceof java.lang.RuntimeException
            if (r4 == 0) goto L43
            java.lang.RuntimeException r3 = (java.lang.RuntimeException) r3
            goto L49
        L43:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            r4.<init>(r3)
            r3 = r4
        L49:
            throw r3
        L4a:
            r2.m459a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.BA0.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        m459a(new RuntimeException("JavaScriptSandbox internal error: onServiceDisconnected()"));
    }
}
