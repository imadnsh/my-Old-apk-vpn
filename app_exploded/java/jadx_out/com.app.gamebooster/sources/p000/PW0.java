package p000;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class PW0 extends Drawable.ConstantState {

    /* renamed from: a */
    public BS1 f11613a;

    /* renamed from: b */
    public C7898pZ f11614b;

    /* renamed from: c */
    public ColorStateList f11615c;

    /* renamed from: d */
    public ColorStateList f11616d;

    /* renamed from: e */
    public ColorStateList f11617e;

    /* renamed from: f */
    public PorterDuff.Mode f11618f;

    /* renamed from: g */
    public Rect f11619g;

    /* renamed from: h */
    public final float f11620h;

    /* renamed from: i */
    public float f11621i;

    /* renamed from: j */
    public float f11622j;

    /* renamed from: k */
    public int f11623k;

    /* renamed from: l */
    public float f11624l;

    /* renamed from: m */
    public float f11625m;

    /* renamed from: n */
    public int f11626n;

    /* renamed from: o */
    public int f11627o;

    /* renamed from: p */
    public final Paint.Style f11628p;

    public PW0(BS1 bs1) {
        this.f11615c = null;
        this.f11616d = null;
        this.f11617e = null;
        this.f11618f = PorterDuff.Mode.SRC_IN;
        this.f11619g = null;
        this.f11620h = 1.0f;
        this.f11621i = 1.0f;
        this.f11623k = 255;
        this.f11624l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f11625m = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f11626n = 0;
        this.f11627o = 0;
        this.f11628p = Paint.Style.FILL_AND_STROKE;
        this.f11613a = bs1;
        this.f11614b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        RW0 rw0 = new RW0(this);
        rw0.f13176f = true;
        rw0.f13177g = true;
        return rw0;
    }

    public PW0(PW0 pw0) {
        this.f11615c = null;
        this.f11616d = null;
        this.f11617e = null;
        this.f11618f = PorterDuff.Mode.SRC_IN;
        this.f11619g = null;
        this.f11620h = 1.0f;
        this.f11621i = 1.0f;
        this.f11623k = 255;
        this.f11624l = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f11625m = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f11626n = 0;
        this.f11627o = 0;
        this.f11628p = Paint.Style.FILL_AND_STROKE;
        this.f11613a = pw0.f11613a;
        this.f11614b = pw0.f11614b;
        this.f11622j = pw0.f11622j;
        this.f11615c = pw0.f11615c;
        this.f11616d = pw0.f11616d;
        this.f11618f = pw0.f11618f;
        this.f11617e = pw0.f11617e;
        this.f11623k = pw0.f11623k;
        this.f11620h = pw0.f11620h;
        this.f11627o = pw0.f11627o;
        this.f11621i = pw0.f11621i;
        this.f11624l = pw0.f11624l;
        this.f11625m = pw0.f11625m;
        this.f11626n = pw0.f11626n;
        this.f11628p = pw0.f11628p;
        if (pw0.f11619g != null) {
            this.f11619g = new Rect(pw0.f11619g);
        }
    }
}
