package p000;

import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: vS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13553vS1 {

    /* renamed from: i */
    public static final int[] f59065i = new int[3];

    /* renamed from: j */
    public static final float[] f59066j = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, 1.0f};

    /* renamed from: k */
    public static final int[] f59067k = new int[4];

    /* renamed from: l */
    public static final float[] f59068l = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, 1.0f};

    /* renamed from: a */
    public final Paint f59069a;

    /* renamed from: b */
    public final Paint f59070b;

    /* renamed from: c */
    public final Paint f59071c;

    /* renamed from: d */
    public final int f59072d;

    /* renamed from: e */
    public final int f59073e;

    /* renamed from: f */
    public final int f59074f;

    /* renamed from: g */
    public final Path f59075g = new Path();

    /* renamed from: h */
    public final Paint f59076h;

    public C13553vS1() {
        Paint paint = new Paint();
        this.f59076h = paint;
        Paint paint2 = new Paint();
        this.f59069a = paint2;
        this.f59072d = AbstractC1459Vz.m7804e(-16777216, 68);
        this.f59073e = AbstractC1459Vz.m7804e(-16777216, 20);
        this.f59074f = AbstractC1459Vz.m7804e(-16777216, 0);
        paint2.setColor(this.f59072d);
        paint.setColor(0);
        Paint paint3 = new Paint(4);
        this.f59070b = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.f59071c = new Paint(paint3);
    }
}
