package p000;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Rw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1197Rw {

    /* renamed from: a */
    public final RectF f13510a = new RectF();

    /* renamed from: b */
    public final Paint f13511b;

    /* renamed from: c */
    public final Paint f13512c;

    /* renamed from: d */
    public final Paint f13513d;

    /* renamed from: e */
    public float f13514e;

    /* renamed from: f */
    public float f13515f;

    /* renamed from: g */
    public float f13516g;

    /* renamed from: h */
    public float f13517h;

    /* renamed from: i */
    public int[] f13518i;

    /* renamed from: j */
    public int f13519j;

    /* renamed from: k */
    public float f13520k;

    /* renamed from: l */
    public float f13521l;

    /* renamed from: m */
    public float f13522m;

    /* renamed from: n */
    public boolean f13523n;

    /* renamed from: o */
    public Path f13524o;

    /* renamed from: p */
    public float f13525p;

    /* renamed from: q */
    public float f13526q;

    /* renamed from: r */
    public int f13527r;

    /* renamed from: s */
    public int f13528s;

    /* renamed from: t */
    public int f13529t;

    /* renamed from: u */
    public int f13530u;

    public C1197Rw() {
        Paint paint = new Paint();
        this.f13511b = paint;
        Paint paint2 = new Paint();
        this.f13512c = paint2;
        Paint paint3 = new Paint();
        this.f13513d = paint3;
        this.f13514e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f13515f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f13516g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f13517h = 5.0f;
        this.f13525p = 1.0f;
        this.f13529t = 255;
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint3.setColor(0);
    }

    /* renamed from: a */
    public final void m6502a(int i) {
        this.f13519j = i;
        this.f13530u = this.f13518i[i];
    }
}
