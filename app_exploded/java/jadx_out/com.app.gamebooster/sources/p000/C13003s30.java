package p000;

import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: s30, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C13003s30 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f56649a;

    /* renamed from: b */
    public final /* synthetic */ int f56650b;

    /* renamed from: c */
    public final /* synthetic */ int f56651c;

    /* renamed from: d */
    public final /* synthetic */ Object f56652d;

    public /* synthetic */ C13003s30(int i, int i2, int i3, Object obj) {
        this.f56649a = i3;
        this.f56652d = obj;
        this.f56650b = i;
        this.f56651c = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f56649a) {
            case 0:
                ((Function1) this.f56652d).invoke(Integer.valueOf(C10987fk0.m29587r(C10987fk0.m29576l0(((Float) obj).floatValue()), this.f56650b, this.f56651c)));
                break;
            default:
                C6768ia c6768ia = (C6768ia) this.f56652d;
                C12132ml1 c12132ml1 = (C12132ml1) obj;
                C6441da c6441da = c12132ml1.f52690a;
                int m32530d = c12132ml1.m32530d(this.f56650b);
                int m32530d2 = c12132ml1.m32530d(this.f56651c);
                CharSequence charSequence = c6441da.f43446e;
                if (m32530d < 0 || m32530d > m32530d2 || m32530d2 > charSequence.length()) {
                    StringBuilder m2533o = GD0.m2533o(m32530d, "start(", m32530d2, ") or end(", ") is out of range [0..");
                    m2533o.append(charSequence.length());
                    m2533o.append("], or start > end!");
                    AbstractC13308tw0.m34767a(m2533o.toString());
                }
                Path path = new Path();
                Y82 y82 = c6441da.f43445d;
                y82.f18293f.getSelectionPath(m32530d, m32530d2, path);
                int i = y82.f18295h;
                if (i != 0 && !path.isEmpty()) {
                    path.offset(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i);
                }
                C6768ia c6768ia2 = new C6768ia(path);
                float f = c12132ml1.f52695f;
                c6768ia2.m30349h((Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
                InterfaceC11809km1.m32043b(c6768ia, c6768ia2);
                break;
        }
        return Ti2.f14964a;
    }
}
