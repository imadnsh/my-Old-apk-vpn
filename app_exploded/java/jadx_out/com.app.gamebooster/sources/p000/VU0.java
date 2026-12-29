package p000;

import android.graphics.Bitmap;
import android.util.Log;
import io.sentry.android.core.AbstractC6925S;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class VU0 implements InterfaceC0655Jo {

    /* renamed from: j */
    public static final Bitmap.Config f16276j = Bitmap.Config.ARGB_8888;

    /* renamed from: a */
    public final C13396uV1 f16277a;

    /* renamed from: b */
    public final Set f16278b;

    /* renamed from: c */
    public final C6505eZ f16279c;

    /* renamed from: d */
    public final long f16280d;

    /* renamed from: e */
    public long f16281e;

    /* renamed from: f */
    public int f16282f;

    /* renamed from: g */
    public int f16283g;

    /* renamed from: h */
    public int f16284h;

    /* renamed from: i */
    public int f16285i;

    public VU0(long j) {
        C13396uV1 c13396uV1 = new C13396uV1();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set unmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f16280d = j;
        this.f16277a = c13396uV1;
        this.f16278b = unmodifiableSet;
        this.f16279c = new C6505eZ(28);
    }

    @Override // p000.InterfaceC0655Jo
    /* renamed from: a */
    public final Bitmap mo3904a(int i, int i2, Bitmap.Config config) {
        Bitmap m7629d = m7629d(i, i2, config);
        if (m7629d != null) {
            return m7629d;
        }
        if (config == null) {
            config = f16276j;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // p000.InterfaceC0655Jo
    /* renamed from: b */
    public final synchronized void mo3905b(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable()) {
                this.f16277a.getClass();
                if (AbstractC10992fl2.m29625c(bitmap) <= this.f16280d && this.f16278b.contains(bitmap.getConfig())) {
                    this.f16277a.getClass();
                    int m29625c = AbstractC10992fl2.m29625c(bitmap);
                    this.f16277a.m34917e(bitmap);
                    this.f16279c.getClass();
                    this.f16284h++;
                    this.f16281e += m29625c;
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        StringBuilder sb = new StringBuilder("Put bitmap in pool=");
                        this.f16277a.getClass();
                        sb.append(C13396uV1.m34913c(AbstractC10992fl2.m29625c(bitmap), bitmap.getConfig()));
                        Log.v("LruBitmapPool", sb.toString());
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        m7628c();
                    }
                    m7630e(this.f16280d);
                    return;
                }
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb2 = new StringBuilder("Reject bitmap from pool, bitmap: ");
                this.f16277a.getClass();
                sb2.append(C13396uV1.m34913c(AbstractC10992fl2.m29625c(bitmap), bitmap.getConfig()));
                sb2.append(", is mutable: ");
                sb2.append(bitmap.isMutable());
                sb2.append(", is allowed config: ");
                sb2.append(this.f16278b.contains(bitmap.getConfig()));
                Log.v("LruBitmapPool", sb2.toString());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: c */
    public final void m7628c() {
        Log.v("LruBitmapPool", "Hits=" + this.f16282f + ", misses=" + this.f16283g + ", puts=" + this.f16284h + ", evictions=" + this.f16285i + ", currentSize=" + this.f16281e + ", maxSize=" + this.f16280d + "\nStrategy=" + this.f16277a);
    }

    /* renamed from: d */
    public final synchronized Bitmap m7629d(int i, int i2, Bitmap.Config config) {
        Bitmap m34915b;
        try {
            if (config == Bitmap.Config.HARDWARE) {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
            m34915b = this.f16277a.m34915b(i, i2, config != null ? config : f16276j);
            if (m34915b == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb = new StringBuilder("Missing bitmap=");
                    this.f16277a.getClass();
                    sb.append(C13396uV1.m34913c(AbstractC10992fl2.m29626d(config) * i * i2, config));
                    Log.d("LruBitmapPool", sb.toString());
                }
                this.f16283g++;
            } else {
                this.f16282f++;
                long j = this.f16281e;
                this.f16277a.getClass();
                this.f16281e = j - AbstractC10992fl2.m29625c(m34915b);
                this.f16279c.getClass();
                m34915b.setHasAlpha(true);
                m34915b.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                StringBuilder sb2 = new StringBuilder("Get bitmap=");
                this.f16277a.getClass();
                sb2.append(C13396uV1.m34913c(AbstractC10992fl2.m29626d(config) * i * i2, config));
                Log.v("LruBitmapPool", sb2.toString());
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                m7628c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return m34915b;
    }

    /* renamed from: e */
    public final synchronized void m7630e(long j) {
        while (this.f16281e > j) {
            try {
                C13396uV1 c13396uV1 = this.f16277a;
                Bitmap bitmap = (Bitmap) c13396uV1.f58493b.m29971u();
                if (bitmap != null) {
                    c13396uV1.m34914a(Integer.valueOf(AbstractC10992fl2.m29625c(bitmap)), bitmap);
                }
                if (bitmap == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        AbstractC6925S.m30769z("LruBitmapPool", "Size mismatch, resetting");
                        m7628c();
                    }
                    this.f16281e = 0L;
                    return;
                }
                this.f16279c.getClass();
                long j2 = this.f16281e;
                this.f16277a.getClass();
                this.f16281e = j2 - AbstractC10992fl2.m29625c(bitmap);
                this.f16285i++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Evicting bitmap=");
                    this.f16277a.getClass();
                    sb.append(C13396uV1.m34913c(AbstractC10992fl2.m29625c(bitmap), bitmap.getConfig()));
                    Log.d("LruBitmapPool", sb.toString());
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    m7628c();
                }
                bitmap.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC0655Jo
    /* renamed from: f */
    public final void mo3906f(int i) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i);
        }
        if (i >= 40 || i >= 20) {
            mo3907g();
        } else if (i >= 20 || i == 15) {
            m7630e(this.f16280d / 2);
        }
    }

    @Override // p000.InterfaceC0655Jo
    /* renamed from: g */
    public final void mo3907g() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        m7630e(0L);
    }

    @Override // p000.InterfaceC0655Jo
    /* renamed from: i */
    public final Bitmap mo3908i(int i, int i2, Bitmap.Config config) {
        Bitmap m7629d = m7629d(i, i2, config);
        if (m7629d != null) {
            m7629d.eraseColor(0);
            return m7629d;
        }
        if (config == null) {
            config = f16276j;
        }
        return Bitmap.createBitmap(i, i2, config);
    }
}
