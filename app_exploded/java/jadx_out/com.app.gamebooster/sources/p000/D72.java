package p000;

import android.content.Context;
import android.text.TextPaint;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D72 {

    /* renamed from: c */
    public float f2449c;

    /* renamed from: d */
    public float f2450d;

    /* renamed from: f */
    public final WeakReference f2452f;

    /* renamed from: g */
    public S62 f2453g;

    /* renamed from: a */
    public final TextPaint f2447a = new TextPaint(1);

    /* renamed from: b */
    public final C8204tw f2448b = new C8204tw(this, 1);

    /* renamed from: e */
    public boolean f2451e = true;

    public D72(C72 c72) {
        this.f2452f = new WeakReference(null);
        this.f2452f = new WeakReference(c72);
    }

    /* renamed from: a */
    public final void m1466a(String str) {
        TextPaint textPaint = this.f2447a;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f2449c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        if (str != null) {
            f = Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.f2450d = f;
        this.f2451e = false;
    }

    /* renamed from: b */
    public final void m1467b(S62 s62, Context context) {
        if (this.f2453g != s62) {
            this.f2453g = s62;
            if (s62 != null) {
                TextPaint textPaint = this.f2447a;
                C8204tw c8204tw = this.f2448b;
                s62.m6643e(context, textPaint, c8204tw);
                C72 c72 = (C72) this.f2452f.get();
                if (c72 != null) {
                    textPaint.drawableState = c72.getState();
                }
                s62.m6642d(context, textPaint, c8204tw);
                this.f2451e = true;
            }
            C72 c722 = (C72) this.f2452f.get();
            if (c722 != null) {
                c722.mo1005a();
                c722.onStateChange(c722.getState());
            }
        }
    }
}
