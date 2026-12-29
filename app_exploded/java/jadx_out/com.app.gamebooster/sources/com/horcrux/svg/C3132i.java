package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import com.facebook.react.bridge.ReactContext;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC10379bz0;
import p000.AbstractC8140t0;
import p000.AbstractC8978Ga2;
import p000.C0025AN;
import p000.C0091BN;
import p000.C13945xr0;
import p000.C8688Ar0;
import p000.C9120Ir0;
import p000.C9174Jr0;
import p000.CK1;
import p000.Cg2;
import p000.EnumC10036Zq0;
import p000.EnumC9066Hr0;
import p000.InterfaceC1458Vy;
import p000.InterfaceC1654Yy;
import p000.RH1;
import p000.S92;
import p000.ScheduledExecutorServiceC13920xi2;

/* renamed from: com.horcrux.svg.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3132i extends RenderableView {

    /* renamed from: a */
    public CK1 f27528a;

    /* renamed from: b */
    public CK1 f27529b;

    /* renamed from: c */
    public CK1 f27530c;

    /* renamed from: d */
    public CK1 f27531d;

    /* renamed from: e */
    public String f27532e;

    /* renamed from: f */
    public int f27533f;

    /* renamed from: g */
    public int f27534g;

    /* renamed from: h */
    public String f27535h;

    /* renamed from: i */
    public int f27536i;

    /* renamed from: j */
    public final AtomicBoolean f27537j;

    public C3132i(S92 s92) {
        super(s92);
        this.f27537j = new AtomicBoolean(false);
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f) {
        Uri m6322b;
        if (this.f27537j.get()) {
            return;
        }
        C8688Ar0 c8688Ar0 = C8688Ar0.f552p;
        AbstractC8978Ga2.m2708n(c8688Ar0, "ImagePipelineFactory was not initialized!");
        C13945xr0 m328e = c8688Ar0.m328e();
        ReactContext reactContext = this.mContext;
        String str = this.f27532e;
        AbstractC10379bz0.m10865q(reactContext, "context");
        AbstractC10379bz0.m10865q((28 & 16) != 0 ? EnumC10036Zq0.f19621a : null, "cacheControl");
        try {
            m6322b = Uri.parse(str);
            if (m6322b.getScheme() == null) {
                m6322b = RH1.m6322b(reactContext, str);
            }
        } catch (NullPointerException unused) {
            m6322b = RH1.m6322b(reactContext, str);
        }
        C9120Ir0 m3917a = C9174Jr0.m3916d(m6322b).m3917a();
        C0025AN c0025an = m328e.f60694f.get(m328e.f60696h.m35380E(m3917a, null));
        try {
            if (!C0025AN.m160C(c0025an)) {
                this.f27537j.set(true);
                m328e.m35882a(m3917a, this.mContext, null, null, null).m34538k(new C3131h(this), ScheduledExecutorServiceC13920xi2.m35831e());
                return;
            }
            float f2 = f * this.mOpacity;
            ReactContext reactContext2 = this.mContext;
            EnumC9066Hr0 enumC9066Hr0 = EnumC9066Hr0.BITMAP_MEMORY_CACHE;
            CancellationException cancellationException = C13945xr0.f60688k;
            AbstractC8140t0 m35882a = m328e.m35882a(m3917a, reactContext2, enumC9066Hr0, null, null);
            try {
                try {
                    C0025AN c0025an2 = (C0025AN) m35882a.getResult();
                    if (c0025an2 == null) {
                        m35882a.close();
                        return;
                    }
                    try {
                        try {
                            InterfaceC1458Vy interfaceC1458Vy = (InterfaceC1458Vy) c0025an2.m169p();
                            if (!(interfaceC1458Vy instanceof InterfaceC1654Yy)) {
                                c0025an2.close();
                                m35882a.close();
                                return;
                            }
                            Bitmap bitmap = ((C0091BN) ((InterfaceC1654Yy) interfaceC1458Vy)).f1012e;
                            if (bitmap == null) {
                                c0025an2.close();
                                m35882a.close();
                            } else {
                                m16842i(canvas, paint, bitmap, f2);
                                c0025an2.close();
                                m35882a.close();
                            }
                        } catch (Exception e) {
                            throw new IllegalStateException(e);
                        }
                    } catch (Throwable th) {
                        c0025an2.close();
                        throw th;
                    }
                } catch (Exception e2) {
                    throw new IllegalStateException(e2);
                }
            } catch (Throwable th2) {
                m35882a.close();
                throw th2;
            }
        } finally {
            C0025AN.m164h(c0025an);
        }
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        this.mPath = path;
        path.addRect(m16843k(), Path.Direction.CW);
        return this.mPath;
    }

    /* renamed from: i */
    public final void m16842i(Canvas canvas, Paint paint, Bitmap bitmap, float f) {
        if (this.f27533f == 0 || this.f27534g == 0) {
            this.f27533f = bitmap.getWidth();
            this.f27534g = bitmap.getHeight();
        }
        RectF m16843k = m16843k();
        RectF rectF = new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f27533f, this.f27534g);
        Cg2.m1306V(rectF, m16843k, this.f27535h, this.f27536i).mapRect(rectF);
        canvas.clipPath(getPath(canvas, paint));
        Path clipPath = getClipPath(canvas, paint);
        if (clipPath != null) {
            canvas.clipPath(clipPath);
        }
        Paint paint2 = new Paint();
        paint2.setAlpha((int) (f * 255.0f));
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint2);
        this.mCTM.mapRect(rectF);
        setClientRect(rectF);
    }

    /* renamed from: k */
    public final RectF m16843k() {
        double relativeOnWidth = relativeOnWidth(this.f27528a);
        double relativeOnHeight = relativeOnHeight(this.f27529b);
        double relativeOnWidth2 = relativeOnWidth(this.f27530c);
        double relativeOnHeight2 = relativeOnHeight(this.f27531d);
        if (relativeOnWidth2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            relativeOnWidth2 = this.f27533f * this.mScale;
        }
        if (relativeOnHeight2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            relativeOnHeight2 = this.f27534g * this.mScale;
        }
        return new RectF((float) relativeOnWidth, (float) relativeOnHeight, (float) (relativeOnWidth + relativeOnWidth2), (float) (relativeOnHeight + relativeOnHeight2));
    }
}
