package p000;

import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import kotlin.Pair;

/* renamed from: f1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6537f1 {

    /* renamed from: e */
    public static final Object f44568e;

    /* renamed from: a */
    public Interpolator f44569a;

    /* renamed from: b */
    public int f44570b;

    /* renamed from: c */
    public EnumC0302Ec f44571c;

    /* renamed from: d */
    public int f44572d;

    static {
        YM0[] ym0Arr = YM0.f18507a;
        f44568e = AbstractC10949fW0.m29437j0(new Pair(EnumC8864Dy0.f3034b, new LinearInterpolator()), new Pair(EnumC8864Dy0.f3035c, new AccelerateInterpolator()), new Pair(EnumC8864Dy0.f3036d, new DecelerateInterpolator()), new Pair(EnumC8864Dy0.f3037e, new AccelerateDecelerateInterpolator()));
    }

    /* renamed from: a */
    public final Animation m29274a(View view, int i, int i2, int i3, int i4) {
        Animation mo28803b;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (!mo28804d() || (mo28803b = mo28803b(view, i, i2, i3, i4)) == null) {
            return null;
        }
        mo28803b.setDuration(this.f44572d);
        mo28803b.setStartOffset(this.f44570b);
        mo28803b.setInterpolator(this.f44569a);
        return mo28803b;
    }

    /* renamed from: b */
    public abstract Animation mo28803b(View view, int i, int i2, int i3, int i4);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f2  */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, java.util.Map] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m29275c(int r5, com.facebook.react.bridge.ReadableMap r6) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC6537f1.m29275c(int, com.facebook.react.bridge.ReadableMap):void");
    }

    /* renamed from: d */
    public abstract boolean mo28804d();
}
