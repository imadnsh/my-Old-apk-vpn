package p000;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EC1 extends AbstractC9783Uy1 {

    /* renamed from: c0 */
    public static final TextPaint f3224c0 = new TextPaint(1);

    /* renamed from: a0 */
    public SpannableStringBuilder f3225a0;

    /* renamed from: b0 */
    public boolean f3226b0;

    public EC1(LC1 lc1) {
        super(lc1);
        DC1 dc1 = new DC1(this);
        DC1 dc12 = new DC1(this);
        m29381D(dc1);
        YogaNodeJNIBase yogaNodeJNIBase = this.f44813u;
        yogaNodeJNIBase.f26897e = dc12;
        YogaNative.jni_YGNodeSetHasBaselineFuncJNI(yogaNodeJNIBase.f26898f, true);
    }

    /* renamed from: K */
    public final Layout m1840K(SpannableStringBuilder spannableStringBuilder, float f, EnumC10372bw2 enumC10372bw2) {
        float m7268a = this.f15899A.m7268a();
        TextPaint textPaint = f3224c0;
        textPaint.setTextSize(m7268a);
        BoringLayout.Metrics isBoring = BoringLayout.isBoring(spannableStringBuilder, textPaint);
        float desiredWidth = isBoring == null ? Layout.getDesiredWidth(spannableStringBuilder, textPaint) : Float.NaN;
        boolean z = enumC10372bw2 == EnumC10372bw2.f22164a || f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        int i = this.f15907I;
        if (this.f44813u.m16292a() == Zv2.f19706c) {
            if (i == 3) {
                i = 5;
            } else if (i == 5) {
                i = 3;
            }
        }
        Layout.Alignment alignment = i != 1 ? i != 3 ? i != 5 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
        if (isBoring == null && (z || (!AbstractC10351bp2.m10731c(desiredWidth) && desiredWidth <= f))) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, (int) Math.ceil(desiredWidth)).setAlignment(alignment).setLineSpacing(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f).setIncludePad(this.f15916R).setBreakStrategy(this.f15908J).setHyphenationFrequency(0);
            AbstractC10379bz0.m10864p(hyphenationFrequency, "setHyphenationFrequency(...)");
            int i2 = Build.VERSION.SDK_INT;
            hyphenationFrequency.setJustificationMode(this.f15909K);
            if (i2 >= 28) {
                hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
            }
            StaticLayout build = hyphenationFrequency.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
            return build;
        }
        if (isBoring != null && (z || isBoring.width <= f)) {
            BoringLayout make = BoringLayout.make(spannableStringBuilder, textPaint, (int) Math.max(isBoring.width, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), alignment, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, isBoring, this.f15916R);
            AbstractC10379bz0.m10864p(make, "make(...)");
            return make;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 29) {
            f = (float) Math.ceil(f);
        }
        StaticLayout.Builder hyphenationFrequency2 = StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, (int) f).setAlignment(alignment).setLineSpacing(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f).setIncludePad(this.f15916R).setBreakStrategy(this.f15908J).setHyphenationFrequency(0);
        AbstractC10379bz0.m10864p(hyphenationFrequency2, "setHyphenationFrequency(...)");
        hyphenationFrequency2.setJustificationMode(this.f15909K);
        if (i3 >= 28) {
            hyphenationFrequency2.setUseLineSpacingFromFallbacks(true);
        }
        StaticLayout build2 = hyphenationFrequency2.build();
        AbstractC10379bz0.m10864p(build2, "build(...)");
        return build2;
    }

    @Override // p000.C10909fC1, p000.InterfaceC10746eC1
    /* renamed from: d */
    public final ArrayList mo1841d() {
        HashMap hashMap = this.f15924Z;
        if (hashMap == null || hashMap.isEmpty()) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = this.f3225a0;
        if (spannableStringBuilder == null) {
            throw new IllegalStateException("Spannable element has not been prepared in onBeforeLayout");
        }
        I82[] i82Arr = (I82[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), I82.class);
        ArrayList arrayList = new ArrayList();
        C6732i1 m33297y = AbstractC12586pY0.m33297y(i82Arr);
        while (m33297y.hasNext()) {
            I82 i82 = (I82) m33297y.next();
            HashMap hashMap2 = this.f15924Z;
            InterfaceC10746eC1 interfaceC10746eC1 = hashMap2 != null ? (InterfaceC10746eC1) hashMap2.get(Integer.valueOf(i82.f6206a)) : null;
            if (interfaceC10746eC1 == null) {
                throw new IllegalStateException("Child is null");
            }
            ((C10909fC1) interfaceC10746eC1).m29385j(Float.NaN, Float.NaN);
            arrayList.add(interfaceC10746eC1);
        }
        return arrayList;
    }

    @Override // p000.C10909fC1, p000.InterfaceC10746eC1
    /* renamed from: f */
    public final void mo1842f(O61 o61) {
        AbstractC10379bz0.m10865q(o61, "nativeViewHierarchyOptimizer");
        this.f3225a0 = m7547J(this, null, true, o61);
        mo1843t();
    }

    @InterfaceC13680wB1(name = "onTextLayout")
    public final void setShouldNotifyOnTextLayout(boolean z) {
        this.f3226b0 = z;
    }

    @Override // p000.C10909fC1
    /* renamed from: t */
    public final void mo1843t() {
        super.mo1843t();
        m29386k();
    }

    @Override // p000.C10909fC1
    /* renamed from: u */
    public final void mo120u(C10820ei2 c10820ei2) {
        AbstractC10379bz0.m10865q(c10820ei2, "uiViewOperationQueue");
        SpannableStringBuilder spannableStringBuilder = this.f3225a0;
        if (spannableStringBuilder == null) {
            return;
        }
        boolean z = this.f15923Y;
        float m29391p = m29391p(4);
        float m29391p2 = m29391p(1);
        float m29391p3 = m29391p(5);
        float m29391p4 = m29391p(3);
        int i = this.f15907I;
        if (this.f44813u.m16292a() == Zv2.f19706c) {
            if (i == 3) {
                i = 5;
            } else if (i == 5) {
                i = 3;
            }
        }
        c10820ei2.f44319h.add(new C10493ci2(c10820ei2, this.f44793a, new FC1(spannableStringBuilder, -1, z, m29391p, m29391p2, m29391p3, m29391p4, i, this.f15908J, this.f15909K), 1));
    }
}
