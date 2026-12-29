package p000;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class P91 {

    /* renamed from: a */
    public final Bundle f11375a;

    /* renamed from: b */
    public IconCompat f11376b;

    /* renamed from: c */
    public final boolean f11377c;

    /* renamed from: d */
    public final boolean f11378d;

    /* renamed from: e */
    public final int f11379e;

    /* renamed from: f */
    public final CharSequence f11380f;

    /* renamed from: g */
    public final PendingIntent f11381g;

    public P91(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        IconCompat m9582a = i == 0 ? null : IconCompat.m9582a(i);
        Bundle bundle = new Bundle();
        this.f11378d = true;
        this.f11376b = m9582a;
        if (m9582a != null && m9582a.m9584c() == 2) {
            this.f11379e = m9582a.m9583b();
        }
        this.f11380f = V91.m7585b(charSequence);
        this.f11381g = pendingIntent;
        this.f11375a = bundle;
        this.f11377c = true;
        this.f11378d = true;
    }
}
