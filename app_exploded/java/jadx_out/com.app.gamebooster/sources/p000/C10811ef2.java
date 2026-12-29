package p000;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.C1848C;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.HorizontalTextInVerticalContextSpan;
import androidx.media3.common.text.RubySpan;
import androidx.media3.common.text.SpanUtil;
import androidx.media3.common.text.TextEmphasisSpan;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import org.apache.commons.p027io.IOUtils;

/* renamed from: ef2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10811ef2 {

    /* renamed from: a */
    public final String f44284a;

    /* renamed from: b */
    public final String f44285b;

    /* renamed from: c */
    public final boolean f44286c;

    /* renamed from: d */
    public final long f44287d;

    /* renamed from: e */
    public final long f44288e;

    /* renamed from: f */
    public final C11300hf2 f44289f;

    /* renamed from: g */
    public final String[] f44290g;

    /* renamed from: h */
    public final String f44291h;

    /* renamed from: i */
    public final String f44292i;

    /* renamed from: j */
    public final C10811ef2 f44293j;

    /* renamed from: k */
    public final HashMap f44294k;

    /* renamed from: l */
    public final HashMap f44295l;

    /* renamed from: m */
    public ArrayList f44296m;

    public C10811ef2(String str, String str2, long j, long j2, C11300hf2 c11300hf2, String[] strArr, String str3, String str4, C10811ef2 c10811ef2) {
        this.f44284a = str;
        this.f44285b = str2;
        this.f44292i = str4;
        this.f44289f = c11300hf2;
        this.f44290g = strArr;
        this.f44286c = str2 != null;
        this.f44287d = j;
        this.f44288e = j2;
        this.f44291h = (String) Assertions.checkNotNull(str3);
        this.f44293j = c10811ef2;
        this.f44294k = new HashMap();
        this.f44295l = new HashMap();
    }

    /* renamed from: a */
    public static C10811ef2 m29166a(String str) {
        return new C10811ef2(null, str.replaceAll("\r\n", IOUtils.LINE_SEPARATOR_UNIX).replaceAll(" *\n *", IOUtils.LINE_SEPARATOR_UNIX).replaceAll(IOUtils.LINE_SEPARATOR_UNIX, " ").replaceAll("[ \t\\x0B\f\r]+", " "), C1848C.TIME_UNSET, C1848C.TIME_UNSET, null, null, "", null, null);
    }

    /* renamed from: e */
    public static SpannableStringBuilder m29167e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            Cue.Builder builder = new Cue.Builder();
            builder.setText(new SpannableStringBuilder());
            treeMap.put(str, builder);
        }
        return (SpannableStringBuilder) Assertions.checkNotNull(((Cue.Builder) treeMap.get(str)).getText());
    }

    /* renamed from: b */
    public final C10811ef2 m29168b(int i) {
        ArrayList arrayList = this.f44296m;
        if (arrayList != null) {
            return (C10811ef2) arrayList.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: c */
    public final int m29169c() {
        ArrayList arrayList = this.f44296m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    /* renamed from: d */
    public final void m29170d(TreeSet treeSet, boolean z) {
        String str = this.f44284a;
        boolean equals = "p".equals(str);
        boolean equals2 = "div".equals(str);
        if (z || equals || (equals2 && this.f44292i != null)) {
            long j = this.f44287d;
            if (j != C1848C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f44288e;
            if (j2 != C1848C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f44296m == null) {
            return;
        }
        for (int i = 0; i < this.f44296m.size(); i++) {
            ((C10811ef2) this.f44296m.get(i)).m29170d(treeSet, z || equals);
        }
    }

    /* renamed from: f */
    public final boolean m29171f(long j) {
        long j2 = this.f44287d;
        long j3 = this.f44288e;
        if (j2 == C1848C.TIME_UNSET && j3 == C1848C.TIME_UNSET) {
            return true;
        }
        if (j2 <= j && j3 == C1848C.TIME_UNSET) {
            return true;
        }
        if (j2 != C1848C.TIME_UNSET || j >= j3) {
            return j2 <= j && j < j3;
        }
        return true;
    }

    /* renamed from: g */
    public final void m29172g(long j, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f44291h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (m29171f(j) && "div".equals(this.f44284a) && (str2 = this.f44292i) != null) {
            AbstractC13186t92.m34602t(arrayList, str, str2);
            return;
        }
        for (int i = 0; i < m29169c(); i++) {
            m29168b(i).m29172g(j, str, arrayList);
        }
    }

    /* renamed from: h */
    public final void m29173h(long j, Map map, HashMap hashMap, String str, TreeMap treeMap) {
        int i;
        C10811ef2 c10811ef2;
        C11300hf2 m33261D;
        int i2;
        int i3;
        int i4;
        Map map2 = map;
        if (m29171f(j)) {
            String str2 = this.f44291h;
            String str3 = "".equals(str2) ? str : str2;
            for (Map.Entry entry : this.f44295l.entrySet()) {
                String str4 = (String) entry.getKey();
                HashMap hashMap2 = this.f44294k;
                int intValue = hashMap2.containsKey(str4) ? ((Integer) hashMap2.get(str4)).intValue() : 0;
                int intValue2 = ((Integer) entry.getValue()).intValue();
                if (intValue != intValue2) {
                    Cue.Builder builder = (Cue.Builder) Assertions.checkNotNull((Cue.Builder) treeMap.get(str4));
                    int i5 = ((C11137gf2) Assertions.checkNotNull((C11137gf2) hashMap.get(str3))).f45741j;
                    C11300hf2 m33261D2 = AbstractC12586pY0.m33261D(this.f44289f, this.f44290g, map2);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) builder.getText();
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        builder.setText(spannableStringBuilder);
                    }
                    if (m33261D2 != null) {
                        int i6 = m33261D2.f46438h;
                        int i7 = 1;
                        if (((i6 == -1 && m33261D2.f46439i == -1) ? -1 : (i6 == 1 ? (char) 1 : (char) 0) | (m33261D2.f46439i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i8 = m33261D2.f46438h;
                            if (i8 == -1) {
                                if (m33261D2.f46439i == -1) {
                                    i4 = -1;
                                    i7 = 1;
                                    StyleSpan styleSpan = new StyleSpan(i4);
                                    i = 33;
                                    spannableStringBuilder.setSpan(styleSpan, intValue, intValue2, 33);
                                } else {
                                    i7 = 1;
                                }
                            }
                            i4 = (i8 == i7 ? i7 : 0) | (m33261D2.f46439i == i7 ? 2 : 0);
                            StyleSpan styleSpan2 = new StyleSpan(i4);
                            i = 33;
                            spannableStringBuilder.setSpan(styleSpan2, intValue, intValue2, 33);
                        } else {
                            i = 33;
                        }
                        if (m33261D2.f46436f == i7) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), intValue, intValue2, i);
                        }
                        if (m33261D2.f46437g == i7) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), intValue, intValue2, i);
                        }
                        if (m33261D2.f46433c) {
                            if (!m33261D2.f46433c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new ForegroundColorSpan(m33261D2.f46432b), intValue, intValue2, i);
                        }
                        if (m33261D2.f46435e) {
                            if (!m33261D2.f46435e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new BackgroundColorSpan(m33261D2.f46434d), intValue, intValue2, 33);
                        }
                        if (m33261D2.f46431a != null) {
                            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new TypefaceSpan(m33261D2.f46431a), intValue, intValue2, 33);
                        }
                        E72 e72 = m33261D2.f46448r;
                        if (e72 != null) {
                            E72 e722 = (E72) Assertions.checkNotNull(e72);
                            int i9 = e722.f3153a;
                            if (i9 == -1) {
                                i9 = (i5 == 2 || i5 == 1) ? 3 : 1;
                                i3 = 1;
                            } else {
                                i3 = e722.f3154b;
                            }
                            int i10 = e722.f3155c;
                            if (i10 == -2) {
                                i10 = 1;
                            }
                            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new TextEmphasisSpan(i9, i3, i10), intValue, intValue2, 33);
                        }
                        int i11 = m33261D2.f46443m;
                        if (i11 == 2) {
                            C10811ef2 c10811ef22 = this.f44293j;
                            while (true) {
                                if (c10811ef22 == null) {
                                    c10811ef22 = null;
                                    break;
                                }
                                C11300hf2 m33261D3 = AbstractC12586pY0.m33261D(c10811ef22.f44289f, c10811ef22.f44290g, map2);
                                if (m33261D3 != null && m33261D3.f46443m == 1) {
                                    break;
                                } else {
                                    c10811ef22 = c10811ef22.f44293j;
                                }
                            }
                            if (c10811ef22 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(c10811ef22);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        c10811ef2 = null;
                                        break;
                                    }
                                    C10811ef2 c10811ef23 = (C10811ef2) arrayDeque.pop();
                                    C11300hf2 m33261D4 = AbstractC12586pY0.m33261D(c10811ef23.f44289f, c10811ef23.f44290g, map2);
                                    if (m33261D4 != null && m33261D4.f46443m == 3) {
                                        c10811ef2 = c10811ef23;
                                        break;
                                    }
                                    for (int m29169c = c10811ef23.m29169c() - 1; m29169c >= 0; m29169c--) {
                                        arrayDeque.push(c10811ef23.m29168b(m29169c));
                                    }
                                }
                                if (c10811ef2 != null) {
                                    if (c10811ef2.m29169c() != 1 || c10811ef2.m29168b(0).f44285b == null) {
                                        Log.m10130i("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str5 = (String) Util.castNonNull(c10811ef2.m29168b(0).f44285b);
                                        C11300hf2 m33261D5 = AbstractC12586pY0.m33261D(c10811ef2.f44289f, c10811ef2.f44290g, map2);
                                        int i12 = m33261D5 != null ? m33261D5.f46444n : -1;
                                        if (i12 == -1 && (m33261D = AbstractC12586pY0.m33261D(c10811ef22.f44289f, c10811ef22.f44290g, map2)) != null) {
                                            i12 = m33261D.f46444n;
                                        }
                                        spannableStringBuilder.setSpan(new RubySpan(str5, i12), intValue, intValue2, 33);
                                    }
                                }
                            }
                        } else if (i11 == 3 || i11 == 4) {
                            spannableStringBuilder.setSpan(new C1552XQ(), intValue, intValue2, 33);
                        }
                        if (m33261D2.f46447q == 1) {
                            i2 = 33;
                            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new HorizontalTextInVerticalContextSpan(), intValue, intValue2, 33);
                        } else {
                            i2 = 33;
                        }
                        int i13 = m33261D2.f46440j;
                        if (i13 == 1) {
                            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new AbsoluteSizeSpan((int) m33261D2.f46441k, true), intValue, intValue2, i2);
                        } else if (i13 == 2) {
                            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(m33261D2.f46441k), intValue, intValue2, i2);
                        } else if (i13 == 3) {
                            SpanUtil.addInheritedRelativeSizeSpan(spannableStringBuilder, m33261D2.f46441k / 100.0f, intValue, intValue2, i2);
                        }
                        if ("p".equals(this.f44284a)) {
                            float f = m33261D2.f46449s;
                            if (f != Float.MAX_VALUE) {
                                builder.setShearDegrees((f * (-90.0f)) / 100.0f);
                            }
                            Layout.Alignment alignment = m33261D2.f46445o;
                            if (alignment != null) {
                                builder.setTextAlignment(alignment);
                            }
                            Layout.Alignment alignment2 = m33261D2.f46446p;
                            if (alignment2 != null) {
                                builder.setMultiRowAlignment(alignment2);
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            int i14 = 0;
            while (i14 < m29169c()) {
                m29168b(i14).m29173h(j, map2, hashMap, str3, treeMap);
                i14++;
                map2 = map;
            }
        }
    }

    /* renamed from: i */
    public final void m29174i(long j, boolean z, String str, TreeMap treeMap) {
        boolean z2;
        TreeMap treeMap2;
        long j2;
        HashMap hashMap = this.f44294k;
        hashMap.clear();
        HashMap hashMap2 = this.f44295l;
        hashMap2.clear();
        String str2 = this.f44284a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.f44291h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.f44286c && z) {
            m29167e(str4, treeMap).append((CharSequence) Assertions.checkNotNull(this.f44285b));
            return;
        }
        if ("br".equals(str2) && z) {
            m29167e(str4, treeMap).append('\n');
            return;
        }
        if (m29171f(j)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                hashMap.put((String) entry.getKey(), Integer.valueOf(((CharSequence) Assertions.checkNotNull(((Cue.Builder) entry.getValue()).getText())).length()));
            }
            boolean equals = "p".equals(str2);
            for (int i = 0; i < m29169c(); i++) {
                C10811ef2 m29168b = m29168b(i);
                if (z || equals) {
                    z2 = true;
                    treeMap2 = treeMap;
                    j2 = j;
                } else {
                    z2 = false;
                    j2 = j;
                    treeMap2 = treeMap;
                }
                m29168b.m29174i(j2, z2, str4, treeMap2);
            }
            if (equals) {
                SpannableStringBuilder m29167e = m29167e(str4, treeMap);
                int length = m29167e.length() - 1;
                while (length >= 0 && m29167e.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && m29167e.charAt(length) != '\n') {
                    m29167e.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                hashMap2.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) Assertions.checkNotNull(((Cue.Builder) entry2.getValue()).getText())).length()));
            }
        }
    }
}
