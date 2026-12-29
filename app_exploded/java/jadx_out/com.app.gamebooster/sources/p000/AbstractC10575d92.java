package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: d92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC10575d92 {

    /* renamed from: a */
    public static final C6769ib f43181a = new C6769ib(3);

    /* renamed from: b */
    public static final ConcurrentHashMap f43182b = new ConcurrentHashMap();

    /* renamed from: a */
    public static final void m28772a(Spannable spannable, float f, float f2, EnumC10372bw2 enumC10372bw2, float f3, int i, boolean z, int i2, int i3, Layout.Alignment alignment, int i4, TextPaint textPaint) {
        Spannable spannable2 = spannable;
        TextPaint textPaint2 = textPaint;
        AbstractC10379bz0.m10865q(alignment, "alignment");
        AbstractC10379bz0.m10865q(textPaint2, "paint");
        BoringLayout.Metrics m28781j = m28781j(spannable2, textPaint2);
        EnumC10372bw2 enumC10372bw22 = EnumC10372bw2.f22165b;
        Layout m28775d = m28775d(spannable2, m28781j, f, enumC10372bw22, z, i2, i3, alignment, i4, null, -1, textPaint2);
        int m34703X = (int) (Float.isNaN(f3) ? AbstractC13263th0.m34703X(4) : f3);
        int i5 = 0;
        C6732i1 m33297y = AbstractC12586pY0.m33297y((C12826qy1[]) spannable2.getSpans(0, spannable2.length(), C12826qy1.class));
        int i6 = m34703X;
        while (m33297y.hasNext()) {
            i6 = Math.max(i6, ((C12826qy1) m33297y.next()).getSize());
        }
        int i7 = i6;
        while (i7 > m34703X) {
            if ((i == -1 || i == 0 || m28775d.getLineCount() <= i) && ((enumC10372bw2 == EnumC10372bw2.f22164a || m28775d.getHeight() <= f2) && (spannable2.length() != 1 || m28775d.getLineWidth(i5) <= f))) {
                return;
            }
            int max = i7 - Math.max(1, (int) AbstractC13263th0.m34703X(1));
            float f4 = max / i6;
            textPaint2.setTextSize(Math.max((int) (textPaint2.getTextSize() * f4), m34703X));
            C6732i1 m33297y2 = AbstractC12586pY0.m33297y((C12826qy1[]) spannable2.getSpans(i5, spannable2.length(), C12826qy1.class));
            while (m33297y2.hasNext()) {
                C12826qy1 c12826qy1 = (C12826qy1) m33297y2.next();
                spannable2.setSpan(new C12826qy1(Math.max((int) (c12826qy1.getSize() * f4), m34703X)), spannable2.getSpanStart(c12826qy1), spannable2.getSpanEnd(c12826qy1), spannable2.getSpanFlags(c12826qy1));
                spannable2.removeSpan(c12826qy1);
                m28781j = m28781j;
            }
            BoringLayout.Metrics metrics = m28781j;
            m28781j = metrics != null ? m28781j(spannable2, textPaint2) : metrics;
            m28775d = m28775d(spannable2, m28781j, f, enumC10372bw22, z, i2, i3, alignment, i4, null, -1, textPaint2);
            spannable2 = spannable;
            textPaint2 = textPaint;
            i7 = max;
            i6 = i6;
            i5 = 0;
        }
    }

    /* renamed from: b */
    public static float m28773b(Layout layout, float f, EnumC10372bw2 enumC10372bw2, int i) {
        if (enumC10372bw2 != EnumC10372bw2.f22165b) {
            float lineBottom = layout.getLineBottom(i - 1);
            if (enumC10372bw2 != EnumC10372bw2.f22166c || lineBottom <= f) {
                return lineBottom;
            }
        }
        return f;
    }

    /* renamed from: c */
    public static int m28774c(Layout layout, int i) {
        return (i == -1 || i == 0) ? layout.getLineCount() : Math.min(i, layout.getLineCount());
    }

    /* renamed from: d */
    public static Layout m28775d(Spannable spannable, BoringLayout.Metrics metrics, float f, EnumC10372bw2 enumC10372bw2, boolean z, int i, int i2, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, TextPaint textPaint) {
        if (metrics != null && (enumC10372bw2 == EnumC10372bw2.f22164a || metrics.width <= ((float) Math.floor(f)))) {
            BoringLayout make = BoringLayout.make(spannable, textPaint, enumC10372bw2 == EnumC10372bw2.f22165b ? (int) Math.floor(f) : metrics.width, alignment, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, metrics, z);
            AbstractC10379bz0.m10864p(make, "make(...)");
            return make;
        }
        int ceil = (int) Math.ceil(Layout.getDesiredWidth(spannable, textPaint));
        int ordinal = enumC10372bw2.ordinal();
        if (ordinal == 1) {
            ceil = (int) Math.floor(f);
        } else if (ordinal == 2) {
            ceil = Math.min(ceil, (int) Math.floor(f));
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, ceil).setAlignment(alignment).setLineSpacing(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f).setIncludePad(z).setBreakStrategy(i).setHyphenationFrequency(i2);
        AbstractC10379bz0.m10864p(hyphenationFrequency, "setHyphenationFrequency(...)");
        if (i4 != -1 && i4 != 0) {
            hyphenationFrequency.setEllipsize(truncateAt).setMaxLines(i4);
        }
        int i5 = Build.VERSION.SDK_INT;
        hyphenationFrequency.setJustificationMode(i3);
        if (i5 >= 28) {
            hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
        }
        StaticLayout build = hyphenationFrequency.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return build;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0090, code lost:
    
        if (r7.equals("head") == false) goto L38;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0031  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.text.Layout m28776e(android.text.Spannable r18, android.text.TextPaint r19, p000.CV0 r20, p000.CV0 r21, float r22, p000.EnumC10372bw2 r23, float r24, p000.EnumC10372bw2 r25) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10575d92.m28776e(android.text.Spannable, android.text.TextPaint, CV0, CV0, float, bw2, float, bw2):android.text.Layout");
    }

    /* renamed from: f */
    public static Layout m28777f(Context context, ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f, EnumC10372bw2 enumC10372bw2, float f2, EnumC10372bw2 enumC10372bw22, LC1 lc1) {
        Spannable spannable;
        EnumC10372bw2 enumC10372bw23;
        float f3;
        EnumC10372bw2 enumC10372bw24;
        float f4;
        ReadableMapBuffer readableMapBuffer3;
        ReadableMapBuffer readableMapBuffer4;
        TextPaint textPaint;
        Spannable m28778g = m28778g(context, readableMapBuffer, lc1);
        if (readableMapBuffer.mo1215h(3)) {
            textPaint = ((CC1[]) m28778g.getSpans(0, 0, CC1.class))[0].f1729a;
            spannable = m28778g;
            enumC10372bw23 = enumC10372bw22;
            f3 = f2;
            enumC10372bw24 = enumC10372bw2;
            f4 = f;
            readableMapBuffer3 = readableMapBuffer2;
            readableMapBuffer4 = readableMapBuffer;
        } else {
            T62 m6933a = T62.m6933a(readableMapBuffer.mo1214A(4));
            Object obj = f43181a.get();
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            TextPaint textPaint2 = (TextPaint) obj;
            textPaint2.setTypeface(null);
            textPaint2.setTextSize(12.0f);
            textPaint2.setFakeBoldText(false);
            textPaint2.setTextSkewX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            m28784m(textPaint2, m6933a, context);
            spannable = m28778g;
            enumC10372bw23 = enumC10372bw22;
            f3 = f2;
            enumC10372bw24 = enumC10372bw2;
            f4 = f;
            readableMapBuffer3 = readableMapBuffer2;
            readableMapBuffer4 = readableMapBuffer;
            textPaint = textPaint2;
        }
        return m28776e(spannable, textPaint, readableMapBuffer4, readableMapBuffer3, f4, enumC10372bw24, f3, enumC10372bw23);
    }

    /* renamed from: g */
    public static Spannable m28778g(Context context, CV0 cv0, LC1 lc1) {
        int i;
        CV0 cv02;
        int i2;
        int i3;
        Iterator it;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(cv0, "attributedString");
        if (cv0.mo1215h(3)) {
            Object obj = f43182b.get(Integer.valueOf(cv0.getInt(3)));
            if (obj != null) {
                return (Spannable) obj;
            }
            throw new IllegalStateException("Required value was null.");
        }
        boolean enableAndroidTextMeasurementOptimizations = ((JA1) AbstractC1676ZI.f19141f).enableAndroidTextMeasurementOptimizations();
        EnumC13315ty1 enumC13315ty1 = EnumC13315ty1.f58100d;
        EnumC13478uy1 enumC13478uy1 = EnumC13478uy1.f58759a;
        int i4 = 5;
        int i5 = 0;
        int i6 = 1;
        if (enableAndroidTextMeasurementOptimizations) {
            CV0 mo1214A = cv0.mo1214A(2);
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList = new ArrayList(mo1214A.getF26763c());
            int f26763c = mo1214A.getF26763c();
            int i7 = 0;
            while (i7 < f26763c) {
                CV0 mo1214A2 = mo1214A.mo1214A(i7);
                T62 m6933a = T62.m6933a(mo1214A2.mo1214A(i4));
                C10900f91 c10900f91 = J92.f6862a;
                String string = mo1214A2.getString(i5);
                J92 j92 = m6933a.f14423m;
                c10900f91.getClass();
                String m29307e = C10900f91.m29307e(string, j92);
                sb.append(m29307e);
                int length = m29307e.length();
                int i8 = mo1214A2.mo1215h(1) ? mo1214A2.getInt(1) : -1;
                boolean z = mo1214A2.mo1215h(2) && mo1214A2.getBoolean(2);
                double d = Double.NaN;
                double d2 = mo1214A2.mo1215h(3) ? mo1214A2.getDouble(3) : Double.NaN;
                if (mo1214A2.mo1215h(4)) {
                    d = mo1214A2.getDouble(4);
                }
                arrayList.add(new C10248b92(m6933a, length, i8, z, d2, d));
                i7++;
                i4 = 5;
                i5 = 0;
            }
            SpannableString spannableString = new SpannableString(sb);
            Iterator it2 = arrayList.iterator();
            AbstractC10379bz0.m10864p(it2, "iterator(...)");
            int i9 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                AbstractC10379bz0.m10864p(next, "next(...)");
                C10248b92 c10248b92 = (C10248b92) next;
                int i10 = c10248b92.f21685c;
                T62 t62 = c10248b92.f21683a;
                int i11 = c10248b92.f21684b + i9;
                int i12 = i9 == 0 ? 18 : 34;
                if (c10248b92.f21686d) {
                    it = it2;
                    spannableString.setSpan(new I82(i10, (int) AbstractC13263th0.m34704Y((float) c10248b92.f21687e, Float.NaN), (int) AbstractC13263th0.m34704Y((float) c10248b92.f21688f, Float.NaN)), i9, i11, i12);
                } else {
                    it = it2;
                    EnumC13478uy1 enumC13478uy12 = t62.f14431u;
                    if (enumC13478uy12 == null ? t62.f14430t == enumC13315ty1 : enumC13478uy12 == enumC13478uy1) {
                        spannableString.setSpan(new C10053Zy1(i10), i9, i11, i12);
                    }
                    if (t62.f14412b) {
                        spannableString.setSpan(new C14132yz1(t62.f14415e), i9, i11, i12);
                    }
                    if (t62.f14416f) {
                        spannableString.setSpan(new C9729Ty1(t62.f14417g), i9, i11, i12);
                    }
                    if (!Float.isNaN(t62.f14418h)) {
                        spannableString.setSpan(new C11721kB1(t62.f14418h), i9, i11, i12);
                    }
                    if (!Float.isNaN(t62.m6936d())) {
                        spannableString.setSpan(new C8162tI(t62.m6936d()), i9, i11, i12);
                    }
                    spannableString.setSpan(new C12826qy1(t62.f14419i), i9, i11, i12);
                    if (t62.f14432v != -1 || t62.f14433w != -1 || t62.f14434x != null) {
                        int i13 = t62.f14432v;
                        int i14 = t62.f14433w;
                        String str = t62.f14435y;
                        String str2 = t62.f14434x;
                        AssetManager assets = context.getAssets();
                        AbstractC10379bz0.m10864p(assets, "getAssets(...)");
                        spannableString.setSpan(new C8428xI(i13, i14, str, str2, assets), i9, i11, i12);
                    }
                    if (t62.f14428r) {
                        spannableString.setSpan(new MC1(), i9, i11, i12);
                    }
                    if (t62.f14429s) {
                        spannableString.setSpan(new C11235hC1(), i9, i11, i12);
                    }
                    if ((t62.f14424n != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || t62.f14425o != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || t62.f14426p != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) && Color.alpha(t62.f14427q) != 0) {
                        spannableString.setSpan(new C13879xS1(t62.f14424n, t62.f14425o, t62.f14426p, t62.f14427q), i9, i11, i12);
                    }
                    if (!Float.isNaN(t62.m6935b())) {
                        spannableString.setSpan(new C8227uI(t62.m6935b()), i9, i11, i12);
                    }
                    spannableString.setSpan(new C13031sC1(i10), i9, i11, i12);
                }
                it2 = it;
                i9 = i11;
            }
            if (lc1 != null) {
                lc1.onPostProcessSpannable(spannableString);
            }
            return spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList2 = new ArrayList();
        CV0 mo1214A3 = cv0.mo1214A(2);
        int f26763c2 = mo1214A3.getF26763c();
        int i15 = 0;
        while (i15 < f26763c2) {
            CV0 mo1214A4 = mo1214A3.mo1214A(i15);
            int length2 = spannableStringBuilder.length();
            T62 m6933a2 = T62.m6933a(mo1214A4.mo1214A(5));
            C10900f91 c10900f912 = J92.f6862a;
            String string2 = mo1214A4.getString(0);
            J92 j922 = m6933a2.f14423m;
            c10900f912.getClass();
            spannableStringBuilder.append((CharSequence) C10900f91.m29307e(string2, j922));
            int length3 = spannableStringBuilder.length();
            int i16 = mo1214A4.mo1215h(i6) ? mo1214A4.getInt(i6) : -1;
            if (mo1214A4.mo1215h(2) && mo1214A4.getBoolean(2)) {
                i = i6;
                arrayList2.add(new C10942fS1(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), new I82(i16, (int) AbstractC13263th0.m34704Y((float) mo1214A4.getDouble(3), Float.NaN), (int) AbstractC13263th0.m34704Y((float) mo1214A4.getDouble(4), Float.NaN))));
                cv02 = mo1214A3;
                i2 = f26763c2;
                i3 = i15;
            } else {
                i = i6;
                if (length3 >= length2) {
                    EnumC13478uy1 enumC13478uy13 = m6933a2.f14431u;
                    if (enumC13478uy13 == null ? m6933a2.f14430t == enumC13315ty1 : enumC13478uy13 == enumC13478uy1) {
                        arrayList2.add(new C10942fS1(length2, length3, new C10053Zy1(i16)));
                    }
                    if (m6933a2.f14412b) {
                        arrayList2.add(new C10942fS1(length2, length3, new C14132yz1(m6933a2.f14415e)));
                    }
                    if (m6933a2.f14416f) {
                        arrayList2.add(new C10942fS1(length2, length3, new C9729Ty1(m6933a2.f14417g)));
                    }
                    if (!Float.isNaN(m6933a2.f14418h)) {
                        arrayList2.add(new C10942fS1(length2, length3, new C11721kB1(m6933a2.f14418h)));
                    }
                    if (!Float.isNaN(m6933a2.m6936d())) {
                        arrayList2.add(new C10942fS1(length2, length3, new C8162tI(m6933a2.m6936d())));
                    }
                    arrayList2.add(new C10942fS1(length2, length3, new C12826qy1(m6933a2.f14419i)));
                    if (m6933a2.f14432v == -1 && m6933a2.f14433w == -1 && m6933a2.f14434x == null) {
                        cv02 = mo1214A3;
                    } else {
                        int i17 = m6933a2.f14432v;
                        int i18 = m6933a2.f14433w;
                        cv02 = mo1214A3;
                        String str3 = m6933a2.f14435y;
                        String str4 = m6933a2.f14434x;
                        AssetManager assets2 = context.getAssets();
                        AbstractC10379bz0.m10864p(assets2, "getAssets(...)");
                        arrayList2.add(new C10942fS1(length2, length3, new C8428xI(i17, i18, str3, str4, assets2)));
                    }
                    if (m6933a2.f14428r) {
                        arrayList2.add(new C10942fS1(length2, length3, new MC1()));
                    }
                    if (m6933a2.f14429s) {
                        arrayList2.add(new C10942fS1(length2, length3, new C11235hC1()));
                    }
                    if ((m6933a2.f14424n == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && m6933a2.f14425o == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && m6933a2.f14426p == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) || Color.alpha(m6933a2.f14427q) == 0) {
                        i2 = f26763c2;
                        i3 = i15;
                    } else {
                        i2 = f26763c2;
                        i3 = i15;
                        arrayList2.add(new C10942fS1(length2, length3, new C13879xS1(m6933a2.f14424n, m6933a2.f14425o, m6933a2.f14426p, m6933a2.f14427q)));
                    }
                    if (!Float.isNaN(m6933a2.m6935b())) {
                        arrayList2.add(new C10942fS1(length2, length3, new C8227uI(m6933a2.m6935b())));
                    }
                    arrayList2.add(new C10942fS1(length2, length3, new C13031sC1(i16)));
                } else {
                    cv02 = mo1214A3;
                    i2 = f26763c2;
                    i3 = i15;
                }
            }
            i15 = i3 + 1;
            i6 = i;
            f26763c2 = i2;
            mo1214A3 = cv02;
        }
        int size = arrayList2.size();
        for (int i19 = 0; i19 < size; i19++) {
            ((C10942fS1) arrayList2.get((arrayList2.size() - i19) - 1)).m29429a(spannableStringBuilder, i19);
        }
        if (lc1 != null) {
            lc1.onPostProcessSpannable(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    /* renamed from: h */
    public static Layout.Alignment m28779h(CV0 cv0, Spannable spannable, String str) {
        boolean z = m28782k(cv0) != TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannable, 0, spannable.length());
        Layout.Alignment alignment = z ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        return str == null ? alignment : str.equals("center") ? Layout.Alignment.ALIGN_CENTER : str.equals("right") ? z ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : alignment;
    }

    /* renamed from: i */
    public static String m28780i(CV0 cv0) {
        if (!cv0.mo1215h(2)) {
            return null;
        }
        CV0 mo1214A = cv0.mo1214A(2);
        if (mo1214A.getF26763c() == 0) {
            return null;
        }
        CV0 mo1214A2 = mo1214A.mo1214A(0).mo1214A(5);
        if (mo1214A2.mo1215h(12)) {
            return mo1214A2.getString(12);
        }
        return null;
    }

    /* renamed from: j */
    public static BoringLayout.Metrics m28781j(Spannable spannable, TextPaint textPaint) {
        BoringLayout.Metrics isBoring;
        if (Build.VERSION.SDK_INT < 33) {
            return BoringLayout.isBoring(spannable, textPaint);
        }
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        isBoring = BoringLayout.isBoring(spannable, textPaint, TextDirectionHeuristics.FIRSTSTRONG_LTR, true, null);
        return isBoring;
    }

    /* renamed from: k */
    public static boolean m28782k(CV0 cv0) {
        AbstractC10379bz0.m10865q(cv0, "attributedString");
        if (cv0.mo1215h(2)) {
            CV0 mo1214A = cv0.mo1214A(2);
            if (mo1214A.getF26763c() != 0) {
                CV0 mo1214A2 = mo1214A.mo1214A(0).mo1214A(5);
                if (mo1214A2.mo1215h(23) && T62.m6934c(mo1214A2.getString(23)) == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r1 >= (r9.getEllipsisStart(r4) + r9.getLineStart(r4))) goto L43;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m28783l(android.text.Layout r9, android.text.Spanned r10, float r11, int r12, int r13, float r14, p000.C10085a92 r15) {
        /*
            int r0 = r10.length()
            java.lang.Class<I82> r1 = p000.I82.class
            int r0 = r10.nextSpanTransition(r13, r0, r1)
            java.lang.Object[] r13 = r10.getSpans(r13, r0, r1)
            I82[] r13 = (p000.I82[]) r13
            int r1 = r13.length
            r2 = 0
            if (r1 != 0) goto L17
            r15.f19860a = r2
            return r0
        L17:
            int r1 = r13.length
            r3 = 1
            if (r1 != r3) goto L1d
            r1 = r3
            goto L1e
        L1d:
            r1 = r2
        L1e:
            p000.R81.m6234k(r1)
            r13 = r13[r2]
            int r1 = r10.getSpanStart(r13)
            int r4 = r9.getLineForOffset(r1)
            int r5 = r9.getEllipsisCount(r4)
            if (r5 <= 0) goto L33
            r5 = r3
            goto L34
        L33:
            r5 = r2
        L34:
            if (r4 > r12) goto Laa
            if (r5 == 0) goto L45
            int r12 = r9.getLineStart(r4)
            int r5 = r9.getEllipsisStart(r4)
            int r5 = r5 + r12
            if (r1 < r5) goto L45
            goto Laa
        L45:
            int r12 = r13.f6207b
            float r12 = (float) r12
            int r5 = r13.f6208c
            float r5 = (float) r5
            boolean r6 = r9.isRtlCharAt(r1)
            int r7 = r9.getParagraphDirection(r4)
            r8 = -1
            if (r7 != r8) goto L57
            r2 = r3
        L57:
            int r7 = r10.length()
            int r7 = r7 - r3
            if (r1 != r7) goto L85
            int r1 = r10.length()
            if (r1 <= 0) goto L76
            int r1 = r9.getLineEnd(r4)
            int r1 = r1 - r3
            char r10 = r10.charAt(r1)
            r1 = 10
            if (r10 != r1) goto L76
            float r10 = r9.getLineMax(r4)
            goto L7a
        L76:
            float r10 = r9.getLineWidth(r4)
        L7a:
            if (r2 == 0) goto L7e
            float r11 = r11 - r10
            goto L9f
        L7e:
            float r10 = r9.getLineRight(r4)
            float r11 = r10 - r12
            goto L9f
        L85:
            if (r2 != r6) goto L8c
            float r10 = r9.getPrimaryHorizontal(r1)
            goto L90
        L8c:
            float r10 = r9.getSecondaryHorizontal(r1)
        L90:
            if (r2 == 0) goto L9b
            if (r6 != 0) goto L9b
            float r1 = r9.getLineRight(r4)
            float r1 = r1 - r10
            float r11 = r11 - r1
            goto L9c
        L9b:
            r11 = r10
        L9c:
            if (r6 == 0) goto L9f
            float r11 = r11 - r12
        L9f:
            int r9 = r9.getLineBaseline(r4)
            float r9 = (float) r9
            float r9 = r9 - r5
            r15.f19861b = r9
            r15.f19862c = r11
            goto Lb0
        Laa:
            r9 = 2143289344(0x7fc00000, float:NaN)
            r15.f19861b = r9
            r15.f19862c = r9
        Lb0:
            float r9 = r15.f19861b
            float r9 = r9 + r14
            r15.f19861b = r9
            r15.f19860a = r3
            int r9 = r13.f6207b
            float r9 = (float) r9
            r15.f19863d = r9
            int r9 = r13.f6208c
            float r9 = (float) r9
            r15.f19864e = r9
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10575d92.m28783l(android.text.Layout, android.text.Spanned, float, int, int, float, a92):int");
    }

    /* renamed from: m */
    public static void m28784m(TextPaint textPaint, T62 t62, Context context) {
        int i = t62.f14419i;
        if (i != -1) {
            textPaint.setTextSize(i);
        }
        int i2 = t62.f14432v;
        if (i2 == -1 && t62.f14433w == -1 && t62.f14434x == null) {
            return;
        }
        int i3 = t62.f14433w;
        String str = t62.f14434x;
        AssetManager assets = context.getAssets();
        AbstractC10379bz0.m10864p(assets, "getAssets(...)");
        Typeface m2142M = FB1.m2142M(null, i2, i3, str, assets);
        textPaint.setTypeface(m2142M);
        int i4 = t62.f14432v;
        if (i4 == -1 || i4 == m2142M.getStyle()) {
            return;
        }
        int i5 = t62.f14432v & (~m2142M.getStyle());
        textPaint.setFakeBoldText((i5 & 1) != 0);
        textPaint.setTextSkewX((i5 & 2) != 0 ? -0.25f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }
}
