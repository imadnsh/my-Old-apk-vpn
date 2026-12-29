package p000;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.react.bridge.ReadableArray;
import com.horcrux.svg.C3137n;
import com.horcrux.svg.SVGLength$UnitType;

/* renamed from: Qq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1127Qq {

    /* renamed from: a */
    public final int f12701a;

    /* renamed from: b */
    public final CK1[] f12702b;

    /* renamed from: c */
    public ReadableArray f12703c;

    /* renamed from: d */
    public final boolean f12704d;

    /* renamed from: e */
    public boolean f12705e;

    /* renamed from: f */
    public Matrix f12706f;

    /* renamed from: g */
    public Rect f12707g;

    /* renamed from: h */
    public C3137n f12708h;

    public C1127Qq(int i, CK1[] ck1Arr, int i2) {
        this.f12701a = i;
        this.f12702b = ck1Arr;
        this.f12704d = i2 == 1;
    }

    /* renamed from: a */
    public final double m6101a(CK1 ck1, double d, float f, float f2) {
        return AbstractC6490eM.m29039F(ck1, d, (this.f12704d && ck1.f1795b == SVGLength$UnitType.NUMBER) ? d : f, f2);
    }
}
