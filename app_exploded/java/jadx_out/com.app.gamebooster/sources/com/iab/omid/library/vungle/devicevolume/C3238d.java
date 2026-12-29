package com.iab.omid.library.vungle.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.iab.omid.library.vungle.devicevolume.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3238d extends ContentObserver {

    /* renamed from: a */
    private final Handler f27810a;

    /* renamed from: b */
    private final Context f27811b;

    /* renamed from: c */
    private final AudioManager f27812c;

    /* renamed from: d */
    private final C3235a f27813d;

    /* renamed from: e */
    private final InterfaceC3237c f27814e;

    /* renamed from: f */
    private final AtomicReference<Float> f27815f;

    /* renamed from: g */
    private final AtomicBoolean f27816g;

    /* renamed from: h */
    private final ExecutorService f27817h;

    /* renamed from: com.iab.omid.library.vungle.devicevolume.d$a */
    public class a implements Runnable {

        /* renamed from: com.iab.omid.library.vungle.devicevolume.d$a$a, reason: collision with other inner class name */
        public class RunnableC8623a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ float f27819a;

            public RunnableC8623a(float f) {
                this.f27819a = f;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3238d.this.f27814e.mo17213a(this.f27819a);
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float m17214a = C3238d.this.m17214a();
            C3238d.this.f27816g.set(false);
            if (((Float) C3238d.this.f27815f.getAndSet(Float.valueOf(m17214a))).floatValue() != m17214a) {
                C3238d.this.f27810a.post(new RunnableC8623a(m17214a));
            }
        }
    }

    public C3238d(Handler handler, Context context, C3235a c3235a, InterfaceC3237c interfaceC3237c) {
        super(handler);
        this.f27815f = new AtomicReference<>(Float.valueOf(-1.0f));
        this.f27816g = new AtomicBoolean(false);
        this.f27817h = Executors.newSingleThreadExecutor();
        this.f27810a = handler;
        this.f27811b = context;
        this.f27812c = (AudioManager) context.getSystemService("audio");
        this.f27813d = c3235a;
        this.f27814e = interfaceC3237c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public float m17214a() {
        return this.f27813d.m17211a(this.f27812c.getStreamVolume(3), this.f27812c.getStreamMaxVolume(3));
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        if (this.f27816g.getAndSet(true)) {
            return;
        }
        m17219d();
    }

    /* renamed from: d */
    private void m17219d() {
        this.f27817h.submit(new a());
    }

    /* renamed from: b */
    public void m17221b() {
        m17219d();
        this.f27811b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* renamed from: c */
    public void m17222c() {
        this.f27811b.getContentResolver().unregisterContentObserver(this);
    }
}
