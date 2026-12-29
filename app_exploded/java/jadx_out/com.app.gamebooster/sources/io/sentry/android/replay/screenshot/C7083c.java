package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import android.view.View;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.C7045E;
import io.sentry.android.replay.C7115y;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.util.RunnableC7098f;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.Hu2;
import p000.OM0;

/* renamed from: io.sentry.android.replay.screenshot.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7083c implements InterfaceC7089i {

    /* renamed from: a */
    public final C7045E f48464a;

    /* renamed from: b */
    public final ReplayIntegration f48465b;

    /* renamed from: c */
    public final SentryAndroidOptions f48466c;

    /* renamed from: d */
    public final C7115y f48467d;

    /* renamed from: e */
    public volatile Bitmap f48468e;

    /* renamed from: f */
    public final AtomicReference f48469f;

    /* renamed from: g */
    public final C7385a f48470g;

    /* renamed from: h */
    public final Object f48471h;

    /* renamed from: i */
    public final AtomicBoolean f48472i;

    /* renamed from: j */
    public final C7090j f48473j;

    /* renamed from: k */
    public final AtomicBoolean f48474k;

    /* renamed from: l */
    public final SurfaceTexture f48475l;

    /* renamed from: m */
    public final Surface f48476m;

    /* renamed from: n */
    public final RunnableC7081a f48477n;

    public C7083c(SentryAndroidOptions sentryAndroidOptions, ReplayIntegration replayIntegration, C7115y c7115y, C7045E c7045e) {
        AbstractC10379bz0.m10865q(c7045e, "executor");
        this.f48464a = c7045e;
        this.f48465b = replayIntegration;
        this.f48466c = sentryAndroidOptions;
        this.f48467d = c7115y;
        this.f48469f = new AtomicReference(null);
        this.f48470g = new C7385a();
        this.f48471h = AbstractC13019s81.m34079V(OM0.f10863c, new Hu2(this, 2));
        this.f48472i = new AtomicBoolean(false);
        this.f48473j = new C7090j();
        this.f48474k = new AtomicBoolean(false);
        SurfaceTexture surfaceTexture = new SurfaceTexture(false);
        surfaceTexture.setDefaultBufferSize(c7115y.f48567a, c7115y.f48568b);
        this.f48475l = surfaceTexture;
        this.f48476m = new Surface(surfaceTexture);
        AbstractC7386b.m31260a("ReplayCanvasStrategy");
        this.f48477n = new RunnableC7081a(this, 0);
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7089i
    /* renamed from: a */
    public final boolean mo4721a() {
        return this.f48472i.get();
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7089i
    /* renamed from: b */
    public final void mo4722b() {
        Bitmap bitmap;
        if (!this.f48472i.get() || (bitmap = this.f48468e) == null || bitmap.isRecycled()) {
            return;
        }
        this.f48465b.m30908h0(bitmap);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // io.sentry.android.replay.screenshot.InterfaceC7089i
    /* renamed from: c */
    public final void mo4723c(View view) {
        AtomicBoolean atomicBoolean = this.f48474k;
        if (atomicBoolean.get()) {
            return;
        }
        Picture picture = new Picture();
        C7115y c7115y = this.f48467d;
        Canvas beginRecording = picture.beginRecording(c7115y.f48567a, c7115y.f48568b);
        AbstractC10379bz0.m10864p(beginRecording, "beginRecording(...)");
        C7090j c7090j = this.f48473j;
        c7090j.getClass();
        c7090j.f48502a = beginRecording;
        c7090j.setMatrix((Matrix) this.f48471h.getValue());
        view.draw(c7090j);
        picture.endRecording();
        if (atomicBoolean.get()) {
            return;
        }
        this.f48469f.set(picture);
        m30942d(this.f48464a.m30901g(), new RunnableC7098f(this.f48477n, "screenshot_recorder.canvas"));
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7089i
    public final void close() {
        this.f48474k.set(true);
        m30942d(this.f48464a.m30901g(), new RunnableC7098f(new RunnableC7081a(this, 1), "CanvasStrategy.close"));
        this.f48469f.getAndSet(null);
    }

    /* renamed from: d */
    public final void m30942d(Handler handler, RunnableC7098f runnableC7098f) {
        try {
            handler.post(runnableC7098f);
        } catch (Throwable th) {
            this.f48466c.getLogger().mo30504f(EnumC7361t2.ERROR, "Canvas Strategy: failed to post runnable " + runnableC7098f.f48525a, th);
        }
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7089i
    public final void onContentChanged() {
    }
}
