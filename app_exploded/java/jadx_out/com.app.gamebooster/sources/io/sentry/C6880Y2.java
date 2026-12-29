package io.sentry;

import androidx.media3.common.C1848C;
import com.safedk.android.utils.C5672n;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import io.sentry.protocol.C7305u;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: io.sentry.Y2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6880Y2 extends AbstractC7429z2 {

    /* renamed from: w */
    public static final List f47598w = Collections.unmodifiableList(Arrays.asList("Content-Type", "Content-Length", C5672n.f41222c));

    /* renamed from: f */
    public Double f47600f;

    /* renamed from: g */
    public Double f47601g;

    /* renamed from: n */
    public C7305u f47608n;

    /* renamed from: r */
    public List f47612r;

    /* renamed from: s */
    public List f47613s;

    /* renamed from: t */
    public boolean f47614t;

    /* renamed from: u */
    public List f47615u;

    /* renamed from: v */
    public List f47616v;

    /* renamed from: e */
    public volatile boolean f47599e = false;

    /* renamed from: h */
    public final EnumC6876X2 f47602h = EnumC6876X2.MEDIUM;

    /* renamed from: i */
    public final int f47603i = 1;

    /* renamed from: j */
    public final long f47604j = DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS;

    /* renamed from: k */
    public final long f47605k = C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS;

    /* renamed from: l */
    public final long f47606l = 3600000;

    /* renamed from: m */
    public final boolean f47607m = true;

    /* renamed from: o */
    public boolean f47609o = false;

    /* renamed from: p */
    public EnumC6836N1 f47610p = EnumC6836N1.PIXEL_COPY;

    /* renamed from: q */
    public boolean f47611q = false;

    public C6880Y2(boolean z, C7305u c7305u) {
        List list = Collections.EMPTY_LIST;
        this.f47612r = list;
        this.f47613s = list;
        this.f47614t = true;
        List list2 = f47598w;
        this.f47615u = list2;
        this.f47616v = list2;
        if (z) {
            return;
        }
        this.f49534a.add("android.widget.TextView");
        this.f49534a.add("android.widget.ImageView");
        this.f49534a.add("android.webkit.WebView");
        this.f49534a.add("android.widget.VideoView");
        this.f49534a.add("androidx.camera.view.PreviewView");
        this.f49534a.add("androidx.media3.ui.PlayerView");
        this.f49534a.add("com.google.android.exoplayer2.ui.PlayerView");
        this.f49534a.add("com.google.android.exoplayer2.ui.StyledPlayerView");
        this.f47608n = c7305u;
    }

    @Override // io.sentry.AbstractC7429z2
    /* renamed from: a */
    public final void mo30656a(String str) {
        mo30659d();
        super.mo30656a("com.horcrux.svg.SvgView");
    }

    @Override // io.sentry.AbstractC7429z2
    /* renamed from: b */
    public final void mo30657b(boolean z) {
        if (!z) {
            mo30659d();
        }
        super.mo30657b(z);
    }

    @Override // io.sentry.AbstractC7429z2
    /* renamed from: c */
    public final void mo30658c(boolean z) {
        if (!z) {
            mo30659d();
        }
        super.mo30658c(z);
    }

    @Override // io.sentry.AbstractC7429z2
    /* renamed from: d */
    public final void mo30659d() {
        if (this.f47599e) {
            return;
        }
        this.f47599e = true;
        AbstractC7386b.m31260a("ReplayCustomMasking");
    }

    /* renamed from: e */
    public final List m30660e() {
        return this.f47612r;
    }

    /* renamed from: f */
    public final List m30661f() {
        return this.f47613s;
    }

    /* renamed from: g */
    public final List m30662g() {
        return this.f47615u;
    }

    /* renamed from: h */
    public final List m30663h() {
        return this.f47616v;
    }

    /* renamed from: i */
    public final Double m30664i() {
        return this.f47601g;
    }

    /* renamed from: j */
    public final Double m30665j() {
        return this.f47600f;
    }

    /* renamed from: k */
    public final boolean m30666k() {
        return this.f47611q;
    }

    /* renamed from: l */
    public final boolean m30667l() {
        return this.f47614t;
    }

    /* renamed from: m */
    public final void m30668m(boolean z) {
        this.f47611q = z;
    }

    /* renamed from: n */
    public final void m30669n(boolean z) {
        this.f47609o = z;
    }

    /* renamed from: o */
    public final void m30670o(boolean z) {
        this.f47614t = z;
    }

    /* renamed from: p */
    public final void m30671p(Double d) {
        if (AbstractC7386b.m31274o(d, true)) {
            this.f47601g = d;
            return;
        }
        throw new IllegalArgumentException("The value " + d + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }

    /* renamed from: q */
    public final void m30672q(Double d) {
        if (AbstractC7386b.m31274o(d, true)) {
            this.f47600f = d;
            return;
        }
        throw new IllegalArgumentException("The value " + d + " is not valid. Use null to disable or values >= 0.0 and <= 1.0.");
    }
}
