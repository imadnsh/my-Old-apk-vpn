package p000;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* renamed from: Ij */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0575Ij {

    /* renamed from: a */
    public boolean f6549a;

    /* renamed from: b */
    public final Object f6550b;

    /* renamed from: c */
    public final Object f6551c;

    /* renamed from: d */
    public final Object f6552d;

    /* renamed from: e */
    public final Object f6553e;

    /* renamed from: f */
    public final Object f6554f;

    /* renamed from: g */
    public final Object f6555g;

    /* renamed from: h */
    public Object f6556h;

    /* renamed from: i */
    public Object f6557i;

    /* renamed from: j */
    public Object f6558j;

    public C0575Ij() {
        this.f6550b = new HashMap();
        this.f6551c = new HashMap();
        this.f6552d = new HashMap();
        this.f6553e = new HashSet();
        this.f6554f = new HashSet();
        this.f6555g = new HashSet();
        this.f6556h = new HashMap();
        this.f6557i = new HashSet();
        this.f6558j = new WeakHashMap();
    }

    /* renamed from: a */
    public void m3656a(C0310Ej c0310Ej) {
        C7804oQ c7804oQ;
        if (!this.f6549a || c0310Ej.equals((C0310Ej) this.f6556h)) {
            return;
        }
        this.f6556h = c0310Ej;
        C7671mN c7671mN = ((C1747aN) this.f6551c).f19992a;
        Looper myLooper = Looper.myLooper();
        Looper looper = c7671mN.f52419i0;
        if (looper != myLooper) {
            throw new IllegalStateException(AbstractC0804Lz.m4594k("Current looper (", myLooper == null ? "null" : myLooper.getThread().getName(), ") is not the playback looper (", looper == null ? "null" : looper.getThread().getName(), ")"));
        }
        if (c0310Ej.equals(c7671mN.f52437x)) {
            return;
        }
        c7671mN.f52437x = c0310Ej;
        K71 k71 = c7671mN.f52432s;
        if (k71 != null) {
            LX0 lx0 = (LX0) k71.f7670b;
            synchronized (lx0.f6581a) {
                c7804oQ = lx0.f6597q;
            }
            if (c7804oQ != null) {
                synchronized (c7804oQ.f53975c) {
                    c7804oQ.f53979g.getClass();
                }
            }
        }
    }

    /* renamed from: b */
    public void m3657b(AudioDeviceInfo audioDeviceInfo) {
        C0650Jj c0650Jj = (C0650Jj) this.f6557i;
        if (Util.areEqual(audioDeviceInfo, c0650Jj == null ? null : c0650Jj.f7362a)) {
            return;
        }
        C0650Jj c0650Jj2 = audioDeviceInfo != null ? new C0650Jj(audioDeviceInfo) : null;
        this.f6557i = c0650Jj2;
        m3656a(C0310Ej.m1952c((Context) this.f6550b, (AudioAttributes) this.f6558j, c0650Jj2));
    }

    public C0575Ij(Context context, C1747aN c1747aN, AudioAttributes audioAttributes, C0650Jj c0650Jj) {
        Context applicationContext = context.getApplicationContext();
        this.f6550b = applicationContext;
        this.f6551c = (C1747aN) Assertions.checkNotNull(c1747aN);
        this.f6558j = audioAttributes;
        this.f6557i = c0650Jj;
        Handler createHandlerForCurrentOrMainLooper = Util.createHandlerForCurrentOrMainLooper();
        this.f6552d = createHandlerForCurrentOrMainLooper;
        int i = Util.SDK_INT;
        this.f6553e = i >= 23 ? new C0446Gj(this) : null;
        this.f6554f = i >= 21 ? new C7623lf(this, 1) : null;
        C0310Ej c0310Ej = C0310Ej.f3606c;
        String str = Util.MANUFACTURER;
        Uri uriFor = ("Amazon".equals(str) || "Xiaomi".equals(str)) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f6555g = uriFor != null ? new C0512Hj(this, createHandlerForCurrentOrMainLooper, applicationContext.getContentResolver(), uriFor) : null;
    }
}
