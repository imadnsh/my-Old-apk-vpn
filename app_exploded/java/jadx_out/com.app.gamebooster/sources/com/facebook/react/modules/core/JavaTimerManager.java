package com.facebook.react.modules.core;

import android.util.SparseArray;
import androidx.media3.common.PlaybackException;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.PriorityQueue;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC10216az0;
import p000.AbstractC10379bz0;
import p000.C0546IG;
import p000.C0880NA;
import p000.C9428Oj0;
import p000.C9999Yy1;
import p000.ChoreographerFrameCallbackC1220SI;
import p000.ChoreographerFrameCallbackC7619lb;
import p000.DA0;
import p000.EnumC9945Xy1;
import p000.GA0;
import p000.HA0;
import p000.InterfaceC0096BS;
import p000.InterfaceC7539kV;
import p000.InterfaceC9482Pj0;
import p000.RunnableC7710n;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class JavaTimerManager implements LifecycleEventListener, InterfaceC9482Pj0 {

    /* renamed from: a */
    public final ReactApplicationContext f26786a;

    /* renamed from: b */
    public final DA0 f26787b;

    /* renamed from: c */
    public final C9999Yy1 f26788c;

    /* renamed from: d */
    public final InterfaceC0096BS f26789d;

    /* renamed from: e */
    public final Object f26790e;

    /* renamed from: f */
    public final Object f26791f;

    /* renamed from: g */
    public final SparseArray f26792g;

    /* renamed from: h */
    public final AtomicBoolean f26793h;

    /* renamed from: i */
    public final AtomicBoolean f26794i;

    /* renamed from: j */
    public final ChoreographerFrameCallbackC7619lb f26795j;

    /* renamed from: k */
    public final ChoreographerFrameCallbackC1220SI f26796k;

    /* renamed from: l */
    public GA0 f26797l;

    /* renamed from: m */
    public boolean f26798m;

    /* renamed from: n */
    public boolean f26799n;

    /* renamed from: o */
    public boolean f26800o;

    /* renamed from: p */
    public final PriorityQueue f26801p;

    public JavaTimerManager(ReactApplicationContext reactApplicationContext, DA0 da0, C9999Yy1 c9999Yy1, InterfaceC0096BS interfaceC0096BS) {
        AbstractC10379bz0.m10865q(da0, "javaScriptTimerExecutor");
        AbstractC10379bz0.m10865q(c9999Yy1, "reactChoreographer");
        AbstractC10379bz0.m10865q(interfaceC0096BS, "devSupportManager");
        this.f26786a = reactApplicationContext;
        this.f26787b = da0;
        this.f26788c = c9999Yy1;
        this.f26789d = interfaceC0096BS;
        this.f26790e = new Object();
        this.f26791f = new Object();
        this.f26792g = new SparseArray();
        int i = 1;
        this.f26793h = new AtomicBoolean(true);
        this.f26794i = new AtomicBoolean(false);
        this.f26795j = new ChoreographerFrameCallbackC7619lb(this);
        this.f26796k = new ChoreographerFrameCallbackC1220SI(this, i);
        this.f26801p = new PriorityQueue(11, new C0880NA(new C0546IG(12, (byte) 0), i));
        reactApplicationContext.addLifecycleEventListener(this);
        WeakHashMap weakHashMap = C9428Oj0.f11073g;
        AbstractC10216az0.m10519o(reactApplicationContext).m5318a(this);
    }

    @Override // p000.InterfaceC9482Pj0
    /* renamed from: a */
    public final void mo5680a() {
        if (this.f26794i.getAndSet(true)) {
            return;
        }
        if (!this.f26798m) {
            this.f26788c.m8776b(EnumC9945Xy1.f18157d, this.f26795j);
            this.f26798m = true;
        }
        synchronized (this.f26791f) {
            if (this.f26800o && !this.f26799n) {
                this.f26788c.m8776b(EnumC9945Xy1.f18158e, this.f26796k);
                this.f26799n = true;
            }
        }
    }

    @Override // p000.InterfaceC9482Pj0
    /* renamed from: b */
    public final void mo5681b(int i) {
        WeakHashMap weakHashMap = C9428Oj0.f11073g;
        if (AbstractC10216az0.m10519o(this.f26786a).f11077d.isEmpty()) {
            this.f26794i.set(false);
            m16197c();
            m16198d();
        }
    }

    /* renamed from: c */
    public final void m16197c() {
        WeakHashMap weakHashMap = C9428Oj0.f11073g;
        C9428Oj0 m10519o = AbstractC10216az0.m10519o(this.f26786a);
        if (this.f26798m && this.f26793h.get() && m10519o.f11077d.isEmpty()) {
            this.f26788c.m8778d(EnumC9945Xy1.f18157d, this.f26795j);
            this.f26798m = false;
        }
    }

    @InterfaceC7539kV
    public void createTimer(int i, long j, boolean z) {
        HA0 ha0 = new HA0(i, (int) j, (System.nanoTime() / PlaybackException.CUSTOM_ERROR_CODE_BASE) + j, z);
        synchronized (this.f26790e) {
            this.f26801p.add(ha0);
            this.f26792g.put(i, ha0);
        }
    }

    /* renamed from: d */
    public final void m16198d() {
        if (!this.f26793h.get() || this.f26794i.get()) {
            return;
        }
        m16197c();
    }

    @InterfaceC7539kV
    public void deleteTimer(int i) {
        synchronized (this.f26790e) {
            HA0 ha0 = (HA0) this.f26792g.get(i);
            if (ha0 == null) {
                return;
            }
            this.f26792g.remove(i);
            this.f26801p.remove(ha0);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        m16197c();
        m16198d();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        this.f26793h.set(true);
        m16197c();
        m16198d();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        this.f26793h.set(false);
        if (!this.f26798m) {
            this.f26788c.m8776b(EnumC9945Xy1.f18157d, this.f26795j);
            this.f26798m = true;
        }
        synchronized (this.f26791f) {
            if (this.f26800o && !this.f26799n) {
                this.f26788c.m8776b(EnumC9945Xy1.f18158e, this.f26796k);
                this.f26799n = true;
            }
        }
    }

    @InterfaceC7539kV
    public void setSendIdleEvents(boolean z) {
        synchronized (this.f26791f) {
            this.f26800o = z;
        }
        UiThreadUtil.runOnUiThread(new RunnableC7710n(this, z, 3));
    }
}
