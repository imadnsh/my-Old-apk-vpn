package p000;

import android.content.Context;
import android.view.GestureDetector;
import android.view.ViewConfiguration;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SL1 {

    /* renamed from: a */
    public final C0941O5 f13827a;

    /* renamed from: b */
    public float f13828b;

    /* renamed from: c */
    public float f13829c;

    /* renamed from: d */
    public final boolean f13830d;

    /* renamed from: e */
    public final boolean f13831e;

    /* renamed from: f */
    public float f13832f;

    /* renamed from: g */
    public float f13833g;

    /* renamed from: h */
    public float f13834h;

    /* renamed from: i */
    public long f13835i;

    /* renamed from: j */
    public long f13836j;

    /* renamed from: k */
    public boolean f13837k;

    /* renamed from: l */
    public final int f13838l;

    /* renamed from: m */
    public float f13839m;

    /* renamed from: n */
    public float f13840n;

    /* renamed from: o */
    public int f13841o = 0;

    /* renamed from: p */
    public final GestureDetector f13842p;

    /* renamed from: q */
    public boolean f13843q;

    public SL1(Context context, C0941O5 c0941o5) {
        this.f13827a = c0941o5;
        this.f13838l = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        int i = context.getApplicationInfo().targetSdkVersion;
        if (i > 18) {
            this.f13830d = true;
            if (this.f13842p == null) {
                this.f13842p = new GestureDetector(context, new RL1(this), null);
            }
        }
        if (i > 22) {
            this.f13831e = true;
        }
    }

    /* renamed from: a */
    public final boolean m6679a() {
        return this.f13841o != 0;
    }
}
