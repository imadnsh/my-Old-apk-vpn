package com.ironsource;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3753a extends Thread {

    /* renamed from: l */
    private static final int f30357l = 1;

    /* renamed from: m */
    private static final InterfaceC4906b f30358m = new a();

    /* renamed from: n */
    private static final InterfaceC3512M9 f30359n = new b();

    /* renamed from: d */
    private final int f30363d;

    /* renamed from: a */
    private InterfaceC4906b f30360a = f30358m;

    /* renamed from: b */
    private InterfaceC3512M9 f30361b = f30359n;

    /* renamed from: c */
    private final Handler f30362c = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    private String f30364e = "";

    /* renamed from: f */
    private boolean f30365f = false;

    /* renamed from: g */
    private boolean f30366g = false;

    /* renamed from: h */
    private volatile int f30367h = 0;

    /* renamed from: i */
    private int f30368i = 1;

    /* renamed from: j */
    private int f30369j = 0;

    /* renamed from: k */
    private final Runnable f30370k = new c();

    /* renamed from: com.ironsource.a$a */
    public class a implements InterfaceC4906b {
        @Override // com.ironsource.InterfaceC4906b
        /* renamed from: a */
        public void mo17891a() {
        }

        @Override // com.ironsource.InterfaceC4906b
        /* renamed from: b */
        public void mo17892b() {
            throw new RuntimeException("ANRHandler has given up");
        }
    }

    /* renamed from: com.ironsource.a$b */
    public class b implements InterfaceC3512M9 {
        @Override // com.ironsource.InterfaceC3512M9
        /* renamed from: a */
        public void mo19035a(InterruptedException interruptedException) {
            Log.w("ANRHandler", "Interrupted: " + interruptedException.getMessage());
        }
    }

    /* renamed from: com.ironsource.a$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3753a c3753a = C3753a.this;
            c3753a.f30367h = (c3753a.f30367h + 1) % Integer.MAX_VALUE;
        }
    }

    public C3753a(int i) {
        this.f30363d = i;
    }

    /* renamed from: c */
    public C3753a m20403c() {
        this.f30364e = null;
        return this;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("|ANR-ANRHandler|");
        int i = -1;
        while (!isInterrupted() && this.f30369j < this.f30368i) {
            int i2 = this.f30367h;
            this.f30362c.post(this.f30370k);
            try {
                Thread.sleep(this.f30363d);
                if (this.f30367h != i2) {
                    this.f30369j = 0;
                } else if (this.f30366g || !Debug.isDebuggerConnected()) {
                    this.f30369j++;
                    this.f30360a.mo17891a();
                    String str = C3327C4.f28193l;
                    if (str != null && !str.trim().isEmpty()) {
                        new C3760a6(C3327C4.f28193l, String.valueOf(System.currentTimeMillis()), "ANR").m20415a();
                    }
                } else {
                    if (this.f30367h != i) {
                        Log.w("ANRHandler", "An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))");
                    }
                    i = this.f30367h;
                }
            } catch (InterruptedException e) {
                this.f30361b.mo19035a(e);
                return;
            }
        }
        if (this.f30369j >= this.f30368i) {
            this.f30360a.mo17892b();
        }
    }

    /* renamed from: a */
    public void m20400a(int i) {
        this.f30368i = i;
    }

    /* renamed from: b */
    public int m20401b() {
        return this.f30368i;
    }

    /* renamed from: a */
    public int m20395a() {
        return this.f30369j;
    }

    /* renamed from: b */
    public C3753a m20402b(boolean z) {
        this.f30365f = z;
        return this;
    }

    /* renamed from: a */
    public C3753a m20397a(InterfaceC4906b interfaceC4906b) {
        if (interfaceC4906b == null) {
            this.f30360a = f30358m;
            return this;
        }
        this.f30360a = interfaceC4906b;
        return this;
    }

    /* renamed from: a */
    public C3753a m20396a(InterfaceC3512M9 interfaceC3512M9) {
        if (interfaceC3512M9 == null) {
            this.f30361b = f30359n;
            return this;
        }
        this.f30361b = interfaceC3512M9;
        return this;
    }

    /* renamed from: a */
    public C3753a m20398a(String str) {
        if (str == null) {
            str = "";
        }
        this.f30364e = str;
        return this;
    }

    /* renamed from: a */
    public C3753a m20399a(boolean z) {
        this.f30366g = z;
        return this;
    }

    /* renamed from: a */
    private String m20393a(StackTraceElement[] stackTraceElementArr) {
        String str = "";
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (stackTraceElement != null) {
                    StringBuilder m35205p = AbstractC8323vk.m35205p(str);
                    m35205p.append(stackTraceElement.toString());
                    m35205p.append(";\n");
                    str = m35205p.toString();
                }
            }
        }
        return str;
    }
}
