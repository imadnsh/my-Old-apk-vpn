package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class V91 {

    /* renamed from: a */
    public final Context f16082a;

    /* renamed from: e */
    public CharSequence f16086e;

    /* renamed from: f */
    public CharSequence f16087f;

    /* renamed from: g */
    public PendingIntent f16088g;

    /* renamed from: h */
    public IconCompat f16089h;

    /* renamed from: i */
    public int f16090i;

    /* renamed from: j */
    public int f16091j;

    /* renamed from: l */
    public W91 f16093l;

    /* renamed from: m */
    public String f16094m;

    /* renamed from: n */
    public boolean f16095n;

    /* renamed from: p */
    public String f16097p;

    /* renamed from: q */
    public Bundle f16098q;

    /* renamed from: t */
    public String f16101t;

    /* renamed from: v */
    public final boolean f16103v;

    /* renamed from: w */
    public final Notification f16104w;

    /* renamed from: x */
    public final ArrayList f16105x;

    /* renamed from: b */
    public final ArrayList f16083b = new ArrayList();

    /* renamed from: c */
    public final ArrayList f16084c = new ArrayList();

    /* renamed from: d */
    public final ArrayList f16085d = new ArrayList();

    /* renamed from: k */
    public boolean f16092k = true;

    /* renamed from: o */
    public boolean f16096o = false;

    /* renamed from: r */
    public int f16099r = 0;

    /* renamed from: s */
    public int f16100s = 0;

    /* renamed from: u */
    public int f16102u = 0;

    public V91(Context context, String str) {
        Notification notification = new Notification();
        this.f16104w = notification;
        this.f16082a = context;
        this.f16101t = str;
        notification.when = System.currentTimeMillis();
        this.f16104w.audioStreamType = -1;
        this.f16091j = 0;
        this.f16105x = new ArrayList();
        this.f16103v = true;
    }

    /* renamed from: b */
    public static CharSequence m7585b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* renamed from: a */
    public final Notification m7586a() {
        Bundle bundle;
        C1320Ts c1320Ts = new C1320Ts(this);
        V91 v91 = (V91) c1320Ts.f15040d;
        W91 w91 = v91.f16093l;
        if (w91 != null) {
            w91.mo6667a(c1320Ts);
        }
        Notification build = ((Notification.Builder) c1320Ts.f15039c).build();
        if (w91 != null) {
            v91.f16093l.getClass();
        }
        if (w91 != null && (bundle = build.extras) != null) {
            if (w91.f16769a) {
                bundle.putCharSequence("android.summaryText", (CharSequence) w91.f16772d);
            }
            CharSequence charSequence = (CharSequence) w91.f16771c;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", w91.mo6668d());
        }
        return build;
    }

    /* renamed from: c */
    public final void m7587c(int i) {
        Notification notification = this.f16104w;
        notification.defaults = i;
        if ((i & 4) != 0) {
            notification.flags |= 1;
        }
    }

    /* renamed from: d */
    public final void m7588d(int i, boolean z) {
        if (z) {
            Notification notification = this.f16104w;
            notification.flags = i | notification.flags;
        } else {
            Notification notification2 = this.f16104w;
            notification2.flags = (~i) & notification2.flags;
        }
    }

    /* renamed from: e */
    public final void m7589e(Uri uri) {
        Notification notification = this.f16104w;
        notification.sound = uri;
        notification.audioStreamType = -1;
        AudioAttributes.Builder m7286d = U91.m7286d(U91.m7285c(U91.m7284b(), 4), 5);
        this.f16104w.audioAttributes = U91.m7283a(m7286d);
    }

    /* renamed from: f */
    public final void m7590f(W91 w91) {
        if (this.f16093l != w91) {
            this.f16093l = w91;
            if (w91 == null || ((V91) w91.f16770b) == this) {
                return;
            }
            w91.f16770b = this;
            m7590f(w91);
        }
    }
}
