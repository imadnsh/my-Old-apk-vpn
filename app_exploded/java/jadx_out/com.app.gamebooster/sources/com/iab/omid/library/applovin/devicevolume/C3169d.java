package com.iab.omid.library.applovin.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.iab.omid.library.applovin.devicevolume.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3169d extends ContentObserver {

    /* renamed from: a */
    private final Handler f27642a;

    /* renamed from: b */
    private final Context f27643b;

    /* renamed from: c */
    private final AudioManager f27644c;

    /* renamed from: d */
    private final C3166a f27645d;

    /* renamed from: e */
    private final InterfaceC3168c f27646e;

    /* renamed from: f */
    private final AtomicReference<Float> f27647f;

    /* renamed from: g */
    private final AtomicBoolean f27648g;

    /* renamed from: h */
    private final ExecutorService f27649h;

    /* renamed from: com.iab.omid.library.applovin.devicevolume.d$a */
    public class a implements Runnable {

        /* renamed from: com.iab.omid.library.applovin.devicevolume.d$a$a, reason: collision with other inner class name */
        public class RunnableC8622a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ float f27651a;

            public RunnableC8622a(float f) {
                this.f27651a = f;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3169d.this.f27646e.mo16900a(this.f27651a);
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float m16901a = C3169d.this.m16901a();
            C3169d.this.f27648g.set(false);
            if (((Float) C3169d.this.f27647f.getAndSet(Float.valueOf(m16901a))).floatValue() != m16901a) {
                C3169d.this.f27642a.post(new RunnableC8622a(m16901a));
            }
        }
    }

    public C3169d(Handler handler, Context context, C3166a c3166a, InterfaceC3168c interfaceC3168c) {
        super(handler);
        this.f27647f = new AtomicReference<>(Float.valueOf(-1.0f));
        this.f27648g = new AtomicBoolean(false);
        this.f27649h = Executors.newSingleThreadExecutor();
        this.f27642a = handler;
        this.f27643b = context;
        this.f27644c = (AudioManager) context.getSystemService("audio");
        this.f27645d = c3166a;
        this.f27646e = interfaceC3168c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public float m16901a() {
        return this.f27645d.m16898a(this.f27644c.getStreamVolume(3), this.f27644c.getStreamMaxVolume(3));
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        if (this.f27648g.getAndSet(true)) {
            return;
        }
        m16906d();
    }

    /* renamed from: d */
    private void m16906d() {
        this.f27649h.submit(new a());
    }

    /* renamed from: b */
    public void m16908b() {
        m16906d();
        this.f27643b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* renamed from: c */
    public void m16909c() {
        this.f27643b.getContentResolver().unregisterContentObserver(this);
    }
}
