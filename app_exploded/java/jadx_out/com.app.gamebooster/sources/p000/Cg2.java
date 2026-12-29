package p000;

import android.graphics.RectF;
import android.graphics.text.LineBreakConfig;
import android.os.Build;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import com.facebook.react.bridge.ReadableArray;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5126m4;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Cg2 {

    /* renamed from: c */
    public static BI1 f2137c;

    /* renamed from: e */
    public static byte[] f2139e;

    /* renamed from: f */
    public static String f2140f;

    /* renamed from: a */
    public static final C8352wB f2135a = new C8352wB(new C0079BB(0), false, 636288403);

    /* renamed from: b */
    public static final C8352wB f2136b = new C8352wB(new C0079BB(1), false, -1357803046);

    /* renamed from: d */
    public static final StackTraceElement[] f2138d = new StackTraceElement[0];

    /* renamed from: A */
    public static void m1288A(Object obj, String str, ListenableFuture listenableFuture) {
        if (listenableFuture == null) {
            throw new NullPointerException(AbstractC14007yB2.m36007K(str, obj));
        }
    }

    /* renamed from: B */
    public static void m1289B(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(m1338o(i, i2, FirebaseAnalytics.Param.INDEX));
        }
    }

    /* renamed from: C */
    public static void m1290C(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? m1338o(i, i3, "start index") : (i2 < 0 || i2 > i3) ? m1338o(i2, i3, "end index") : AbstractC14007yB2.m36007K("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    /* renamed from: D */
    public static void m1291D(boolean z, String str) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    /* renamed from: E */
    public static final void m1292E(InterfaceC9915Xj1 interfaceC9915Xj1, C9576Rc0 c9576Rc0, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(interfaceC9915Xj1, "<this>");
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        interfaceC9915Xj1.mo7596b(c9576Rc0, arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001d, code lost:
    
        if (r1.f53732b == false) goto L8;
     */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String m1293F(p000.InterfaceC6464dx r3, p000.C14046yV0 r4) {
        /*
            java.lang.String r0 = "klass"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            java.lang.String r0 = "typeMappingConfiguration"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            lM r0 = r3.mo521f()
            java.lang.String r1 = "getContainingDeclaration(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            o41 r1 = r3.getName()
            if (r1 == 0) goto L20
            o41 r2 = p000.AbstractC10954fY1.f45042a
            boolean r2 = r1.f53732b
            if (r2 != 0) goto L20
            goto L22
        L20:
            o41 r1 = p000.AbstractC10954fY1.f45044c
        L22:
            java.lang.String r1 = r1.m32912c()
            boolean r2 = r0 instanceof p000.InterfaceC9753Uj1
            if (r2 == 0) goto L58
            Uj1 r0 = (p000.InterfaceC9753Uj1) r0
            Vj1 r0 = (p000.AbstractC9807Vj1) r0
            Rc0 r3 = r0.f16453f
            Sc0 r4 = r3.f13237a
            boolean r4 = r4.m6760c()
            if (r4 == 0) goto L39
            return r1
        L39:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            Sc0 r3 = r3.f13237a
            java.lang.String r3 = r3.f14001a
            r0 = 46
            r2 = 47
            java.lang.String r3 = p000.E12.m1731r0(r3, r0, r2)
            r4.append(r3)
            r4.append(r2)
            r4.append(r1)
            java.lang.String r3 = r4.toString()
            return r3
        L58:
            boolean r2 = r0 instanceof p000.InterfaceC6464dx
            if (r2 == 0) goto L60
            r2 = r0
            dx r2 = (p000.InterfaceC6464dx) r2
            goto L61
        L60:
            r2 = 0
        L61:
            if (r2 == 0) goto L7c
            java.lang.String r3 = m1293F(r2, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            r3 = 36
            r4.append(r3)
            r4.append(r1)
            java.lang.String r3 = r4.toString()
            return r3
        L7c:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected container: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = " for "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r4.<init>(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Cg2.m1293F(dx, yV0):java.lang.String");
    }

    /* renamed from: G */
    public static StaticLayout m1294G(CharSequence charSequence, TextPaint textPaint, int i, int i2, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i3, TextUtils.TruncateAt truncateAt, int i4, int i5, boolean z, int i6, int i7, int i8, int i9) {
        LineBreakConfig.Builder lineBreakStyle;
        LineBreakConfig.Builder lineBreakWordStyle;
        LineBreakConfig build;
        if (i2 < 0) {
            AbstractC13308tw0.m34767a("invalid start value");
        }
        int length = charSequence.length();
        if (i2 < 0 || i2 > length) {
            AbstractC13308tw0.m34767a("invalid end value");
        }
        if (i3 < 0) {
            AbstractC13308tw0.m34767a("invalid maxLines value");
        }
        if (i < 0) {
            AbstractC13308tw0.m34767a("invalid width value");
        }
        if (i4 < 0) {
            AbstractC13308tw0.m34767a("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, i2, textPaint, i);
        obtain.setTextDirection(textDirectionHeuristic);
        obtain.setAlignment(alignment);
        obtain.setMaxLines(i3);
        obtain.setEllipsize(truncateAt);
        obtain.setEllipsizedWidth(i4);
        obtain.setLineSpacing(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        obtain.setIncludePad(z);
        obtain.setBreakStrategy(i6);
        obtain.setHyphenationFrequency(i9);
        obtain.setIndents(null, null);
        int i10 = Build.VERSION.SDK_INT;
        obtain.setJustificationMode(i5);
        if (i10 >= 28) {
            obtain.setUseLineSpacingFromFallbacks(true);
        }
        if (i10 >= 33) {
            lineBreakStyle = AbstractC1675ZH.m8877c().setLineBreakStyle(i7);
            lineBreakWordStyle = lineBreakStyle.setLineBreakWordStyle(i8);
            build = lineBreakWordStyle.build();
            obtain.setLineBreakConfig(build);
        }
        if (i10 >= 35) {
            obtain.setUseBoundsForWidth(false);
        }
        return obtain.build();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        if (r1 <= r6.getHeight()) goto L10;
     */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.InterfaceC9928Xq0 m1295I(p000.C0659Js r25, float r26) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Cg2.m1295I(Js, float):Xq0");
    }

    /* renamed from: J */
    public static final void m1296J(C10768eN0 c10768eN0) {
        R82 r82 = c10768eN0.f44051e;
        if (r82 != null) {
            c10768eN0.f44068v.invoke(B82.m452a((B82) c10768eN0.f44050d.f45979b, null, 0L, 3));
            O82 o82 = r82.f12914a;
            AtomicReference atomicReference = o82.f10686b;
            while (true) {
                if (atomicReference.compareAndSet(r82, null)) {
                    o82.f10685a.mo5917c();
                    break;
                } else if (atomicReference.get() != r82) {
                    break;
                }
            }
        }
        c10768eN0.f44051e = null;
    }

    /* renamed from: L */
    public static final int m1297L(int i, CharSequence charSequence) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    /* renamed from: M */
    public static final int m1298M(int i, CharSequence charSequence) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    /* renamed from: N */
    public static /* synthetic */ InterfaceC13999y90 m1299N(InterfaceC12276nf0 interfaceC12276nf0, InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr, int i2) {
        if ((i2 & 1) != 0) {
            interfaceC0481HG = C12505p00.f54523a;
        }
        if ((i2 & 2) != 0) {
            i = -3;
        }
        if ((i2 & 4) != 0) {
            enumC6392cr = EnumC6392cr.f42842a;
        }
        return interfaceC12276nf0.mo29679a(interfaceC0481HG, i, enumC6392cr);
    }

    /* renamed from: O */
    public static final float m1300O(int i, int i2, float[] fArr) {
        return fArr[((i - i2) * 2) + 1];
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: Q */
    public static final ArrayList m1301Q(XD0 xd0) {
        AbstractC10379bz0.m10865q(xd0, "<this>");
        HF1 hf1 = ((C10423cE0) ((C10913fE0) xd0).f44837c.getValue()).f22341o;
        InterfaceC12711qF0 interfaceC12711qF0 = C10423cE0.f22328q[13];
        Object invoke = hf1.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Collection) invoke) {
            WD0 wd0 = (WD0) obj;
            if (!(wd0.mo7883p().mo899I() != null) && (wd0 instanceof InterfaceC11241hF0)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: R */
    public static final InterfaceC13198tE0 m1302R(XD0 xd0) {
        Object obj;
        AbstractC10379bz0.m10865q(xd0, "<this>");
        Iterator it = ((C10913fE0) xd0).mo8165d().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            InterfaceC13198tE0 interfaceC13198tE0 = (InterfaceC13198tE0) obj;
            AbstractC10379bz0.m10863o(interfaceC13198tE0, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
            if (((InterfaceC8556zE) ((C13524vE0) interfaceC13198tE0).mo7883p()).mo8768T()) {
                break;
            }
        }
        return (InterfaceC13198tE0) obj;
    }

    /* renamed from: S */
    public static final int m1303S(String str) {
        int m35596H0;
        char c = File.separatorChar;
        int m35596H02 = AbstractC13814x12.m35596H0(str, c, 0, 4);
        if (m35596H02 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c || (m35596H0 = AbstractC13814x12.m35596H0(str, c, 2, 4)) < 0) {
                return 1;
            }
            int m35596H03 = AbstractC13814x12.m35596H0(str, c, m35596H0 + 1, 4);
            return m35596H03 >= 0 ? m35596H03 + 1 : str.length();
        }
        if (m35596H02 > 0 && str.charAt(m35596H02 - 1) == ':') {
            return m35596H02 + 1;
        }
        if (m35596H02 == -1 && AbstractC13814x12.m35592D0(str, ':')) {
            return str.length();
        }
        return 0;
    }

    /* renamed from: T */
    public static final Bundle m1304T(Bundle bundle, String str) {
        AbstractC10379bz0.m10865q(str, "key");
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        throw new IllegalArgumentException(AbstractC8323vk.m35203n("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }

    /* renamed from: U */
    public static final int m1305U(Y82 y82, Layout layout, O02 o02, int i, RectF rectF, InterfaceC10610dP1 interfaceC10610dP1, C2025ca c2025ca, boolean z) {
        C10923fJ0[] c10923fJ0Arr;
        int i2;
        C10923fJ0[] c10923fJ0Arr2;
        int i3;
        int mo3202e;
        int i4;
        int i5;
        int mo3199b;
        Bidi createLineBidi;
        boolean z2;
        float m8672a;
        float m8672a2;
        float f;
        int lineTop = layout.getLineTop(i);
        int lineBottom = layout.getLineBottom(i);
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i6 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i6];
        Layout layout2 = y82.f18293f;
        int lineStart2 = layout2.getLineStart(i);
        int m8459f = y82.m8459f(i);
        if (i6 < (m8459f - lineStart2) * 2) {
            AbstractC13308tw0.m34767a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        C9970Yk0 c9970Yk0 = new C9970Yk0(y82);
        boolean z3 = false;
        boolean z4 = layout2.getParagraphDirection(i) == 1;
        int i7 = 0;
        while (lineStart2 < m8459f) {
            boolean isRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z4 && !isRtlCharAt) {
                m8672a = c9970Yk0.m8672a(lineStart2, z3, z3, true);
                f = c9970Yk0.m8672a(lineStart2 + 1, true, true, true);
                z2 = z4;
            } else if (z4 && isRtlCharAt) {
                z2 = z4;
                f = c9970Yk0.m8672a(lineStart2, false, false, false);
                m8672a = c9970Yk0.m8672a(lineStart2 + 1, true, true, false);
            } else {
                z2 = z4;
                if (isRtlCharAt) {
                    m8672a2 = c9970Yk0.m8672a(lineStart2, false, false, true);
                    m8672a = c9970Yk0.m8672a(lineStart2 + 1, true, true, true);
                } else {
                    m8672a = c9970Yk0.m8672a(lineStart2, false, false, false);
                    m8672a2 = c9970Yk0.m8672a(lineStart2 + 1, true, true, false);
                }
                f = m8672a2;
            }
            fArr[i7] = m8672a;
            fArr[i7 + 1] = f;
            i7 += 2;
            lineStart2++;
            z4 = z2;
            z3 = false;
        }
        Layout layout3 = (Layout) o02.f10593a;
        int lineStart3 = layout3.getLineStart(i);
        int lineEnd2 = layout3.getLineEnd(i);
        int m5096e = o02.m5096e(lineStart3, false);
        int m5097f = o02.m5097f(m5096e);
        int i8 = lineStart3 - m5097f;
        int i9 = lineEnd2 - m5097f;
        Bidi m5093b = o02.m5093b(m5096e);
        if (m5093b == null || (createLineBidi = m5093b.createLineBidi(i8, i9)) == null) {
            c10923fJ0Arr = new C10923fJ0[]{new C10923fJ0(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = createLineBidi.getRunCount();
            c10923fJ0Arr = new C10923fJ0[runCount];
            int i10 = 0;
            while (i10 < runCount) {
                int i11 = runCount;
                c10923fJ0Arr[i10] = new C10923fJ0(createLineBidi.getRunStart(i10) + lineStart3, createLineBidi.getRunLimit(i10) + lineStart3, createLineBidi.getRunLevel(i10) % 2 == 1);
                i10++;
                runCount = i11;
            }
        }
        C14287zx0 c8754Bx0 = z ? new C8754Bx0(0, c10923fJ0Arr.length - 1, 1) : new C14287zx0(c10923fJ0Arr.length - 1, 0, -1);
        int i12 = c8754Bx0.f62137a;
        int i13 = c8754Bx0.f62138b;
        int i14 = c8754Bx0.f62139c;
        if ((i14 <= 0 || i12 > i13) && (i14 >= 0 || i13 > i12)) {
            return -1;
        }
        while (true) {
            C10923fJ0 c10923fJ0 = c10923fJ0Arr[i12];
            boolean z5 = c10923fJ0.f44886c;
            int i15 = c10923fJ0.f44884a;
            int i16 = c10923fJ0.f44885b;
            float f2 = z5 ? fArr[((i16 - 1) - lineStart) * 2] : fArr[(i15 - lineStart) * 2];
            float m1300O = z5 ? m1300O(i15, lineStart, fArr) : m1300O(i16 - 1, lineStart, fArr);
            if (z) {
                float f3 = rectF.left;
                if (m1300O >= f3) {
                    i2 = i14;
                    float f4 = rectF.right;
                    if (f2 <= f4) {
                        if ((z5 || f3 > f2) && (!z5 || f4 < m1300O)) {
                            int i17 = i16;
                            int i18 = i15;
                            while (true) {
                                i4 = i17;
                                if (i17 - i18 <= 1) {
                                    break;
                                }
                                int i19 = (i4 + i18) / 2;
                                float f5 = fArr[(i19 - lineStart) * 2];
                                if ((z5 || f5 <= rectF.left) && (!z5 || f5 >= rectF.right)) {
                                    i17 = i4;
                                    i18 = i19;
                                } else {
                                    i17 = i19;
                                }
                            }
                            i5 = z5 ? i4 : i18;
                        } else {
                            i5 = i15;
                        }
                        int mo3202e2 = interfaceC10610dP1.mo3202e(i5);
                        if (mo3202e2 != -1 && (mo3199b = interfaceC10610dP1.mo3199b(mo3202e2)) < i16) {
                            if (mo3199b >= i15) {
                                i15 = mo3199b;
                            }
                            if (mo3202e2 > i16) {
                                mo3202e2 = i16;
                            }
                            c10923fJ0Arr2 = c10923fJ0Arr;
                            RectF rectF2 = new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, lineTop, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, lineBottom);
                            int i20 = mo3202e2;
                            while (true) {
                                rectF2.left = z5 ? fArr[((i20 - 1) - lineStart) * 2] : fArr[(i15 - lineStart) * 2];
                                rectF2.right = z5 ? m1300O(i15, lineStart, fArr) : m1300O(i20 - 1, lineStart, fArr);
                                if (!((Boolean) c2025ca.invoke(rectF2, rectF)).booleanValue()) {
                                    i15 = interfaceC10610dP1.mo3198a(i15);
                                    if (i15 == -1 || i15 >= i16) {
                                        break;
                                    }
                                    i20 = interfaceC10610dP1.mo3202e(i15);
                                    if (i20 > i16) {
                                        i20 = i16;
                                    }
                                } else {
                                    break;
                                }
                            }
                            i15 = -1;
                        }
                    }
                } else {
                    i2 = i14;
                }
                c10923fJ0Arr2 = c10923fJ0Arr;
                i15 = -1;
            } else {
                i2 = i14;
                c10923fJ0Arr2 = c10923fJ0Arr;
                float f6 = rectF.left;
                if (m1300O >= f6) {
                    float f7 = rectF.right;
                    if (f2 <= f7) {
                        if ((z5 || f7 < m1300O) && (!z5 || f6 > f2)) {
                            int i21 = i16;
                            int i22 = i15;
                            while (i21 - i22 > 1) {
                                int i23 = (i21 + i22) / 2;
                                float f8 = fArr[(i23 - lineStart) * 2];
                                int i24 = i21;
                                if ((z5 || f8 <= rectF.right) && (!z5 || f8 >= rectF.left)) {
                                    i21 = i24;
                                    i22 = i23;
                                } else {
                                    i21 = i23;
                                }
                            }
                            i3 = z5 ? i21 : i22;
                        } else {
                            i3 = i16 - 1;
                        }
                        int mo3199b2 = interfaceC10610dP1.mo3199b(i3 + 1);
                        if (mo3199b2 != -1 && (mo3202e = interfaceC10610dP1.mo3202e(mo3199b2)) > i15) {
                            if (mo3199b2 < i15) {
                                mo3199b2 = i15;
                            }
                            if (mo3202e <= i16) {
                                i16 = mo3202e;
                            }
                            RectF rectF3 = new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, lineTop, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, lineBottom);
                            int i25 = mo3199b2;
                            while (true) {
                                rectF3.left = z5 ? fArr[((i16 - 1) - lineStart) * 2] : fArr[(i25 - lineStart) * 2];
                                rectF3.right = z5 ? m1300O(i25, lineStart, fArr) : m1300O(i16 - 1, lineStart, fArr);
                                if (!((Boolean) c2025ca.invoke(rectF3, rectF)).booleanValue()) {
                                    i16 = interfaceC10610dP1.mo3203f(i16);
                                    if (i16 == -1 || i16 <= i15) {
                                        break;
                                    }
                                    i25 = interfaceC10610dP1.mo3199b(i16);
                                    if (i25 < i15) {
                                        i25 = i15;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                }
                i16 = -1;
                i15 = i16;
            }
            if (i15 >= 0) {
                return i15;
            }
            if (i12 == i13) {
                return -1;
            }
            i12 += i2;
            i14 = i2;
            c10923fJ0Arr = c10923fJ0Arr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Matrix m1306V(android.graphics.RectF r28, android.graphics.RectF r29, java.lang.String r30, int r31) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Cg2.m1306V(android.graphics.RectF, android.graphics.RectF, java.lang.String, int):android.graphics.Matrix");
    }

    /* renamed from: W */
    public static final InterfaceC11202h11 m1307W(InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        return interfaceC11202h11.then(new C1512Wo(function1));
    }

    /* renamed from: X */
    public static InterfaceC11202h11 m1308X(InterfaceC11202h11 interfaceC11202h11, float f, float f2, float f3, float f4, float f5, long j, AS1 as1, int i) {
        float f6 = (i & 1) != 0 ? 1.0f : f;
        float f7 = (i & 2) != 0 ? 1.0f : f2;
        float f8 = (i & 4) != 0 ? 1.0f : f3;
        float f9 = (i & 32) != 0 ? 0.0f : f4;
        float f10 = (i & 256) != 0 ? 0.0f : f5;
        long j2 = (i & 1024) != 0 ? Gd2.f5153b : j;
        AS1 as12 = (i & 2048) != 0 ? AbstractC6490eM.f44028d : as1;
        long j3 = AbstractC13755wi0.f59897a;
        return interfaceC11202h11.then(new C13103si0(f6, f7, f8, f9, f10, j2, as12, false, j3, j3));
    }

    /* renamed from: Y */
    public static InterfaceC11202h11 m1309Y(InterfaceC11202h11 interfaceC11202h11, float f, float f2, AS1 as1, int i) {
        float f3 = (i & 1) != 0 ? 1.0f : 0.8f;
        float f4 = (i & 2) != 0 ? 1.0f : 0.8f;
        float f5 = (i & 4) != 0 ? 1.0f : f;
        float f6 = (i & 256) != 0 ? 0.0f : f2;
        long j = Gd2.f5153b;
        AS1 as12 = (i & 2048) != 0 ? AbstractC6490eM.f44028d : as1;
        boolean z = (i & 4096) == 0;
        long j2 = AbstractC13755wi0.f59897a;
        return interfaceC11202h11.then(new C13103si0(f3, f4, f5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f6, j, as12, z, j2, j2));
    }

    /* renamed from: Z */
    public static final boolean m1310Z(InterfaceC9915Xj1 interfaceC9915Xj1, C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(interfaceC9915Xj1, "<this>");
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        return interfaceC9915Xj1.mo7595a(c9576Rc0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x049e, code lost:
    
        if (r8 > ((r0 != null ? r0.longValue() : 0) + 5000)) goto L246;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:191:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x06ad A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x06e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0729 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x075f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x079a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x07d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x084b  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x086b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x08a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x08c3  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0907 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x093c  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0951 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x09c5  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x09ee  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x08c6  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x085f  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0434  */
    /* JADX WARN: Type inference failed for: r0v101, types: [h11] */
    /* JADX WARN: Type inference failed for: r15v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r26v3, types: [fC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1311a(final p000.B82 r69, final kotlin.jvm.functions.Function1 r70, final p000.InterfaceC11202h11 r71, final p000.F92 r72, final p000.Pp2 r73, final kotlin.jvm.functions.Function1 r74, final p000.InterfaceC13004s31 r75, final p000.AX1 r76, final boolean r77, final int r78, final int r79, final p000.C10038Zr0 r80, final p000.C10591dG0 r81, final boolean r82, final p000.C8352wB r83, p000.InterfaceC1537XB r84, final int r85, final int r86) {
        /*
            Method dump skipped, instructions count: 2684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Cg2.m1311a(B82, kotlin.jvm.functions.Function1, h11, F92, Pp2, kotlin.jvm.functions.Function1, s31, AX1, boolean, int, int, Zr0, dG0, boolean, wB, XB, int, int):void");
    }

    /* renamed from: a0 */
    public static boolean m1312a0(int i, Object obj) {
        int i2;
        if (obj instanceof InterfaceC8986Ge0) {
            if (obj instanceof InterfaceC9526Qe0) {
                i2 = ((InterfaceC9526Qe0) obj).getArity();
            } else if (obj instanceof InterfaceC13254te0) {
                i2 = 0;
            } else if (obj instanceof Function1) {
                i2 = 1;
            } else if (obj instanceof Function2) {
                i2 = 2;
            } else if (obj instanceof InterfaceC9040He0) {
                i2 = 3;
            } else if (obj instanceof InterfaceC9094Ie0) {
                i2 = 4;
            } else if (obj instanceof InterfaceC9148Je0) {
                i2 = 5;
            } else if (obj instanceof InterfaceC9202Ke0) {
                i2 = 6;
            } else if (obj instanceof InterfaceC9256Le0) {
                i2 = 7;
            } else if (obj instanceof InterfaceC9310Me0) {
                i2 = 8;
            } else if (obj instanceof InterfaceC9364Ne0) {
                i2 = 9;
            } else if (obj instanceof InterfaceC13417ue0) {
                i2 = 10;
            } else if (obj instanceof InterfaceC13580ve0) {
                i2 = 11;
            } else {
                boolean z = obj instanceof InterfaceC11624jf0;
                i2 = z ? 12 : obj instanceof InterfaceC13743we0 ? 13 : obj instanceof InterfaceC13906xe0 ? 14 : obj instanceof InterfaceC14068ye0 ? 15 : obj instanceof InterfaceC14230ze0 ? 16 : obj instanceof InterfaceC8662Ae0 ? 17 : obj instanceof InterfaceC8716Be0 ? 18 : obj instanceof InterfaceC8770Ce0 ? 19 : obj instanceof InterfaceC8878Ee0 ? 20 : obj instanceof InterfaceC8932Fe0 ? 21 : z ? 22 : -1;
            }
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static final void m1313b(InterfaceC11202h11 interfaceC11202h11, C12694q82 c12694q82, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(2036174316);
        int i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i | (c6548fC.m29353h(c12694q82) ? 32 : 16);
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(true, C14046yV0.f61191b);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, interfaceC11202h11);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
            C90.m1070V(c6548fC, C1276TB.f14539h);
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            AbstractC8978Ga2.m2685a(c12694q82, c8352wB, c6548fC, (i2 >> 3) & 126);
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1962bb(i, 1, interfaceC11202h11, c12694q82, c8352wB);
        }
    }

    /* renamed from: b0 */
    public static boolean m1314b0(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof InterfaceC13687wE0) || (obj instanceof BE0);
        }
        return false;
    }

    /* renamed from: c */
    public static final void m1315c(InterfaceC13741wd1 interfaceC13741wd1, InterfaceC7869p7 interfaceC7869p7, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1090171650);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c6548fC.m29349f(interfaceC13741wd1) : c6548fC.m29353h(interfaceC13741wd1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(interfaceC7869p7) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 256 : 128;
        }
        boolean z = true;
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32;
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !c6548fC.m29349f(interfaceC13741wd1))) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object m29325L = c6548fC.m29325L();
            if (z3 || m29325L == C1472WB.f16785a) {
                m29325L = new C12288nj0(interfaceC7869p7, interfaceC13741wd1);
                c6548fC.m29358j0(m29325L);
            }
            AbstractC8514ya.m36159a((C12288nj0) m29325L, null, new C8687Aq1(false, KO1.f7891a, false), c8352wB, c6548fC, ((i2 << 3) & 7168) | 384, 2);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0712Ka(interfaceC13741wd1, interfaceC7869p7, c8352wB, i, 0);
        }
    }

    /* renamed from: c0 */
    public static final boolean m1316c0(DM1 dm1) {
        AbstractC10379bz0.m10865q(dm1, "<this>");
        return dm1.getStackPresentation() == BM1.f1008d && dm1.getSheetDetents().f9369a.size() == 1 && ((Number) AbstractC8207tz.m34795Q0(dm1.getSheetDetents().f9369a)).doubleValue() == -1.0d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x02d6, code lost:
    
        if (r10.m29345d(1) != false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0362, code lost:
    
        if (r10.m29345d(r12) == false) goto L241;
     */
    /* JADX WARN: Removed duplicated region for block: B:192:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x037a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03bd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x040d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0365  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m1317d(p000.InterfaceC11202h11 r45, final p000.AbstractC9917Xk1 r46, final p000.C13273tk1 r47, final p000.GW1 r48, final boolean r49, final p000.C8083s9 r50, int r51, final float r52, final p000.C13762wk1 r53, p000.InterfaceC13016s71 r54, final p000.C0184Cn r55, final p000.MW1 r56, final p000.C8352wB r57, p000.InterfaceC1537XB r58, final int r59, final int r60) {
        /*
            Method dump skipped, instructions count: 1292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Cg2.m1317d(h11, Xk1, tk1, GW1, boolean, s9, int, float, wk1, s71, Cn, MW1, wB, XB, int, int):void");
    }

    /* renamed from: d0 */
    public static final Object m1318d0(AbstractC13206tI0 abstractC13206tI0, Dg2 dg2, InterfaceC9040He0 interfaceC9040He0) {
        ID0 m6950i;
        AbstractC13206tI0 abstractC13206tI02;
        Dg2 dg22;
        Object m1318d0;
        int ordinal;
        JD0 jd0;
        boolean z;
        W80 m9193p;
        C14046yV0 c14046yV0 = C14046yV0.f61215z;
        AbstractC10379bz0.m10865q(abstractC13206tI0, "kotlinType");
        boolean z2 = dg2.f2819c;
        AbstractC10379bz0.m10865q(interfaceC9040He0, "writeGenericType");
        if (AbstractC8978Ga2.m2684Z(abstractC13206tI0)) {
            C11534j31 c11534j31 = O32.f10624a;
            AbstractC8978Ga2.m2684Z(abstractC13206tI0);
            AbstractC11247hI0 m7473E = Uv2.m7473E(abstractC13206tI0);
            InterfaceC1368Ud annotations = abstractC13206tI0.getAnnotations();
            AbstractC13206tI0 m2678Q = AbstractC8978Ga2.m2678Q(abstractC13206tI0);
            List m2674G = AbstractC8978Ga2.m2674G(abstractC13206tI0);
            List m2680T = AbstractC8978Ga2.m2680T(abstractC13206tI0);
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m2680T, 10));
            Iterator it = m2680T.iterator();
            while (it.hasNext()) {
                arrayList.add(((Ig2) it.next()).mo3231b());
            }
            C10651dg2.f43522b.getClass();
            C10651dg2 c10651dg2 = C10651dg2.f43523c;
            InterfaceC11466ig2 mo2811o = O32.f10624a.mo2811o();
            AbstractC8978Ga2.m2682V(abstractC13206tI0);
            AbstractC13206tI0 mo3231b = ((Ig2) AbstractC8207tz.m34804Z0(abstractC13206tI0.mo360l0())).mo3231b();
            AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
            ArrayList m34811g1 = AbstractC8207tz.m34811g1(arrayList, AbstractC11621je0.m31656Q(c10651dg2, mo2811o, Uv2.m7483R(Uv2.m7514l(mo3231b)), false));
            KU1 m30019p = Uv2.m7473E(abstractC13206tI0).m30019p();
            AbstractC10379bz0.m10864p(m30019p, "getNullableAnyType(...)");
            return m1318d0(AbstractC8978Ga2.m2718u(m7473E, annotations, m2678Q, m2674G, m34811g1, m30019p, false).mo365w0(abstractC13206tI0.mo363t0()), dg2, interfaceC9040He0);
        }
        KU1 m9195q = AbstractC10075a61.m9195q(abstractC13206tI0);
        if (m9195q == null && ((m9193p = AbstractC10075a61.m9193p(abstractC13206tI0)) == null || (m9195q = AbstractC10075a61.m9196q0(m9193p)) == null)) {
            m9195q = AbstractC10075a61.m9195q(abstractC13206tI0);
            AbstractC10379bz0.m10862n(m9195q);
        }
        InterfaceC11466ig2 m9141H0 = AbstractC10075a61.m9141H0(m9195q);
        Object obj = null;
        if (AbstractC10075a61.m9160X(m9141H0)) {
            AbstractC10379bz0.m10865q(m9141H0, "$receiver");
            if (!(m9141H0 instanceof InterfaceC11466ig2)) {
                StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb.append(m9141H0);
                sb.append(", ");
                throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, m9141H0.getClass(), sb).toString());
            }
            InterfaceC8602zx mo1043c = m9141H0.mo1043c();
            AbstractC10379bz0.m10863o(mo1043c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            EnumC9931Xr1 m30005u = AbstractC11247hI0.m30005u((InterfaceC6464dx) mo1043c);
            if (m30005u != null) {
                switch (m30005u.ordinal()) {
                    case 0:
                        jd0 = KD0.f7787a;
                        break;
                    case 1:
                        jd0 = KD0.f7788b;
                        break;
                    case 2:
                        jd0 = KD0.f7789c;
                        break;
                    case 3:
                        jd0 = KD0.f7790d;
                        break;
                    case 4:
                        jd0 = KD0.f7791e;
                        break;
                    case 5:
                        jd0 = KD0.f7792f;
                        break;
                    case 6:
                        jd0 = KD0.f7793g;
                        break;
                    case 7:
                        jd0 = KD0.f7794h;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                if (!AbstractC10075a61.m9176g0(abstractC13206tI0)) {
                    C9576Rc0 c9576Rc0 = KC0.f7784p;
                    AbstractC10379bz0.m10864p(c9576Rc0, "ENHANCED_NULLABILITY_ANNOTATION");
                    if (!AbstractC10075a61.m9153Q(abstractC13206tI0, c9576Rc0)) {
                        z = false;
                        obj = m1342q(jd0, z);
                    }
                }
                z = true;
                obj = m1342q(jd0, z);
            } else {
                AbstractC10379bz0.m10865q(m9141H0, "$receiver");
                if (!(m9141H0 instanceof InterfaceC11466ig2)) {
                    StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb2.append(m9141H0);
                    sb2.append(", ");
                    throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, m9141H0.getClass(), sb2).toString());
                }
                InterfaceC8602zx mo1043c2 = m9141H0.mo1043c();
                AbstractC10379bz0.m10863o(mo1043c2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                EnumC9931Xr1 m30004s = AbstractC11247hI0.m30004s((InterfaceC6464dx) mo1043c2);
                if (m30004s != null) {
                    StringBuilder sb3 = new StringBuilder(C5126m4.j.f36037d);
                    EnumC12215nD0 enumC12215nD0 = (EnumC12215nD0) EnumC12215nD0.f53038n.get(m30004s);
                    if (enumC12215nD0 == null) {
                        EnumC12215nD0.m32648a(6);
                        throw null;
                    }
                    sb3.append(enumC12215nD0.m32650c());
                    obj = TA1.m6949h(sb3.toString());
                } else {
                    AbstractC10379bz0.m10865q(m9141H0, "$receiver");
                    if (!(m9141H0 instanceof InterfaceC11466ig2)) {
                        StringBuilder sb4 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb4.append(m9141H0);
                        sb4.append(", ");
                        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, m9141H0.getClass(), sb4).toString());
                    }
                    InterfaceC8602zx mo1043c3 = m9141H0.mo1043c();
                    if (mo1043c3 != null && AbstractC11247hI0.m30001J(mo1043c3)) {
                        AbstractC10379bz0.m10865q(m9141H0, "$receiver");
                        if (!(m9141H0 instanceof InterfaceC11466ig2)) {
                            StringBuilder sb5 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                            sb5.append(m9141H0);
                            sb5.append(", ");
                            throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, m9141H0.getClass(), sb5).toString());
                        }
                        InterfaceC8602zx mo1043c4 = m9141H0.mo1043c();
                        AbstractC10379bz0.m10863o(mo1043c4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        C9630Sc0 m3547h = AbstractC0557IR.m3547h((InterfaceC6464dx) mo1043c4);
                        String str = JA0.f6870a;
                        C7576kx m3750f = JA0.m3750f(m3547h);
                        if (m3750f != null) {
                            if (!dg2.f2823g) {
                                List list = JA0.f6883n;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        if (((IA0) it2.next()).f6219a.equals(m3750f)) {
                                            break;
                                        }
                                    }
                                }
                            }
                            obj = TA1.m6950i(YC0.m8477e(m3750f));
                        }
                    }
                }
            }
        }
        if (obj != null) {
            Object m1342q = m1342q(obj, dg2.f2817a);
            interfaceC9040He0.invoke(abstractC13206tI0, m1342q, dg2);
            return m1342q;
        }
        InterfaceC11466ig2 mo362r0 = abstractC13206tI0.mo362r0();
        if (mo362r0 instanceof C9080Hy0) {
            C9080Hy0 c9080Hy0 = (C9080Hy0) mo362r0;
            AbstractC13206tI0 abstractC13206tI03 = c9080Hy0.f6114a;
            if (abstractC13206tI03 != null) {
                return m1318d0(Uv2.m7501e0(abstractC13206tI03), dg2, interfaceC9040He0);
            }
            LinkedHashSet linkedHashSet = c9080Hy0.f6115b;
            AbstractC10379bz0.m10865q(linkedHashSet, "types");
            throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + AbstractC8207tz.m34802X0(linkedHashSet, null, null, null, null, 63));
        }
        InterfaceC8602zx mo1043c5 = mo362r0.mo1043c();
        if (mo1043c5 == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + abstractC13206tI0);
        }
        if (X10.m8104f(mo1043c5)) {
            return TA1.m6950i("error/NonExistentClass");
        }
        boolean z3 = mo1043c5 instanceof InterfaceC6464dx;
        if (z3 && AbstractC11247hI0.m30007z(abstractC13206tI0)) {
            if (abstractC13206tI0.mo360l0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            Ig2 ig2 = (Ig2) abstractC13206tI0.mo360l0().get(0);
            AbstractC13206tI0 mo3231b2 = ig2.mo3231b();
            AbstractC10379bz0.m10864p(mo3231b2, "getType(...)");
            if (ig2.mo3230a() == Rl2.f13334d) {
                m1318d0 = TA1.m6950i("java/lang/Object");
            } else {
                Rl2 mo3230a = ig2.mo3230a();
                AbstractC10379bz0.m10864p(mo3230a, "getProjectionKind(...)");
                if (z2 || ((ordinal = mo3230a.ordinal()) == 0 ? (dg22 = dg2.f2825i) == null : !(ordinal == 1 ? (dg22 = dg2.f2824h) != null : (dg22 = dg2.f2822f) != null))) {
                    dg22 = dg2;
                }
                m1318d0 = m1318d0(mo3231b2, dg22, interfaceC9040He0);
            }
            return TA1.m6949h(C5126m4.j.f36037d + TA1.m6957r((KD0) m1318d0));
        }
        if (!z3) {
            if (mo1043c5 instanceof Eg2) {
                AbstractC13206tI0 m7477J = Uv2.m7477J((Eg2) mo1043c5);
                if (abstractC13206tI0.mo363t0()) {
                    m7477J = Uv2.m7486U(m7477J);
                }
                return m1318d0(m7477J, dg2, C11950lf0.f51698b);
            }
            if ((mo1043c5 instanceof InterfaceC10161ag2) && dg2.f2826j) {
                return m1318d0(((C7609lS) ((InterfaceC10161ag2) mo1043c5)).m32215I0(), dg2, interfaceC9040He0);
            }
            throw new UnsupportedOperationException("Unknown type " + abstractC13206tI0);
        }
        if (AbstractC13960xw0.m35929b(mo1043c5) && !dg2.f2818b && (abstractC13206tI02 = (AbstractC13206tI0) QF0.m5988t(abstractC13206tI0, new HashSet())) != null) {
            return m1318d0(abstractC13206tI02, new Dg2(dg2.f2817a, true, dg2.f2819c, dg2.f2820d, dg2.f2821e, dg2.f2822f, dg2.f2823g, dg2.f2824h, dg2.f2825i, 512), interfaceC9040He0);
        }
        if (z2) {
            C12352o41 c12352o41 = AbstractC11247hI0.f46208e;
            if (AbstractC11247hI0.m30003b((InterfaceC6464dx) mo1043c5, FZ1.f4329Q)) {
                m6950i = TA1.m6950i("java/lang/Class");
                interfaceC9040He0.invoke(abstractC13206tI0, m6950i, dg2);
                return m6950i;
            }
        }
        InterfaceC6464dx interfaceC6464dx = (InterfaceC6464dx) mo1043c5;
        AbstractC10379bz0.m10864p(interfaceC6464dx.mo191a(), "getOriginal(...)");
        if (interfaceC6464dx.mo4957b() == EnumC7707mx.f52836d) {
            InterfaceC7602lM mo521f = interfaceC6464dx.mo521f();
            AbstractC10379bz0.m10863o(mo521f, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            interfaceC6464dx = (InterfaceC6464dx) mo521f;
        }
        InterfaceC6464dx mo191a = interfaceC6464dx.mo191a();
        AbstractC10379bz0.m10864p(mo191a, "getOriginal(...)");
        m6950i = TA1.m6950i(m1293F(mo191a, c14046yV0));
        interfaceC9040He0.invoke(abstractC13206tI0, m6950i, dg2);
        return m6950i;
    }

    /* renamed from: e */
    public static final void m1319e(final InterfaceC13741wd1 interfaceC13741wd1, final boolean z, final IH1 ih1, final boolean z2, long j, final float f, final InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, final int i) {
        int i2;
        final long j2;
        int i3;
        long j3;
        final boolean z3;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-466280168);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c6548fC.m29349f(interfaceC13741wd1) : c6548fC.m29353h(interfaceC13741wd1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29351g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29345d(ih1.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29351g(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if ((1572864 & i) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 1048576 : 524288;
        }
        if (c6548fC.m29327O(i2 & 1, (533651 & i2) != 533650)) {
            c6548fC.m29332T();
            if ((i & 1) == 0 || c6548fC.m29376y()) {
                i3 = i2 & (-57345);
                j3 = 9205357640488583168L;
            } else {
                c6548fC.m29330R();
                i3 = i2 & (-57345);
                j3 = j;
            }
            c6548fC.m29368q();
            if (z) {
                float f2 = CP1.f1856a;
                z3 = (ih1 == IH1.f6270a && !z2) || (ih1 == IH1.f6271b && z2);
            } else {
                float f3 = CP1.f1856a;
                z3 = !((ih1 == IH1.f6270a && !z2) || (ih1 == IH1.f6271b && z2));
            }
            C0053An c0053An = z3 ? AbstractC1609YI.f18453b : AbstractC1609YI.f18452a;
            int i4 = i3 & 14;
            boolean m29351g = ((i3 & 112) == 32) | (i4 == 4 || ((i3 & 8) != 0 && c6548fC.m29353h(interfaceC13741wd1))) | c6548fC.m29351g(z3);
            Object m29325L = c6548fC.m29325L();
            if (m29351g || m29325L == C1472WB.f16785a) {
                m29325L = new Function1() { // from class: La
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        YP1 yp1 = (YP1) obj;
                        long mo33518a = InterfaceC13741wd1.this.mo33518a();
                        yp1.mo100a(CP1.f1858c, new BP1(z ? EnumC11473ij0.f47278b : EnumC11473ij0.f47279c, mo33518a, z3 ? AP1.f212a : AP1.f214c, (9223372034707292159L & mo33518a) != 9205357640488583168L));
                        return Ti2.f14964a;
                    }
                };
                c6548fC.m29358j0(m29325L);
            }
            final InterfaceC11202h11 m4973c = NP1.m4973c(interfaceC11202h11, false, (Function1) m29325L);
            final Bn2 bn2 = (Bn2) c6548fC.m29357j(AbstractC1277TC.f14562s);
            long j4 = j3;
            C0053An c0053An2 = c0053An;
            j2 = j4;
            m1315c(interfaceC13741wd1, c0053An2, FB1.m2174x0(1365123137, new Function2() { // from class: Ma
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                    int intValue = ((Integer) obj2).intValue();
                    C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC2.m29327O(intValue & 1, (intValue & 3) != 2)) {
                        C11021fv1 mo1432a = AbstractC1277TC.f14562s.mo1432a(Bn2.this);
                        final long j5 = j2;
                        final boolean z4 = z3;
                        final InterfaceC11202h11 interfaceC11202h112 = m4973c;
                        final InterfaceC13741wd1 interfaceC13741wd12 = interfaceC13741wd1;
                        AbstractC9028Gz0.m2871b(mo1432a, FB1.m2174x0(1260045569, new Function2() { // from class: Oa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj3;
                                int intValue2 = ((Integer) obj4).intValue();
                                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB3;
                                if (c6548fC3.m29327O(intValue2 & 1, (intValue2 & 3) != 2)) {
                                    long j6 = j5;
                                    boolean z5 = z4;
                                    InterfaceC11202h11 interfaceC11202h113 = interfaceC11202h112;
                                    final InterfaceC13741wd1 interfaceC13741wd13 = interfaceC13741wd12;
                                    Z81 z81 = C1472WB.f16785a;
                                    if (j6 != 9205357640488583168L) {
                                        c6548fC3.m29337Y(3458246);
                                        InterfaceC0573Ih interfaceC0573Ih = z5 ? AbstractC10216az0.f21595b : AbstractC10216az0.f21594a;
                                        InterfaceC11202h11 m9431j = AbstractC1783b.m9431j(interfaceC11202h113, C0625JV.m3802b(j6), C0625JV.m3801a(j6), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 12);
                                        C11578jK1 m30281a = AbstractC11415iK1.m30281a(interfaceC0573Ih, C14046yV0.f61200k, c6548fC3, 0);
                                        int hashCode = Long.hashCode(c6548fC3.f44763T);
                                        InterfaceC13119sn1 m29361l = c6548fC3.m29361l();
                                        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC3, m9431j);
                                        InterfaceC1340UB.f15274S8.getClass();
                                        C1081QC c1081qc = C1276TB.f14533b;
                                        c6548fC3.m29344c0();
                                        if (c6548fC3.f44762S) {
                                            c6548fC3.m29359k(c1081qc);
                                        } else {
                                            c6548fC3.m29364m0();
                                        }
                                        C90.m1074Z(c6548fC3, m30281a, C1276TB.f14537f);
                                        C90.m1074Z(c6548fC3, m29361l, C1276TB.f14536e);
                                        C90.m1064P(c6548fC3, Integer.valueOf(hashCode), C1276TB.f14538g);
                                        C90.m1070V(c6548fC3, C1276TB.f14539h);
                                        C90.m1074Z(c6548fC3, m34941E, C1276TB.f14535d);
                                        boolean m29353h = c6548fC3.m29353h(interfaceC13741wd13);
                                        Object m29325L2 = c6548fC3.m29325L();
                                        if (m29353h || m29325L2 == z81) {
                                            final int i5 = 1;
                                            m29325L2 = new InterfaceC13254te0() { // from class: Ga
                                                @Override // p000.InterfaceC13254te0
                                                public final Object invoke() {
                                                    switch (i5) {
                                                        case 0:
                                                            return Boolean.valueOf((interfaceC13741wd13.mo33518a() & 9223372034707292159L) != 9205357640488583168L);
                                                        default:
                                                            return Boolean.valueOf((interfaceC13741wd13.mo33518a() & 9223372034707292159L) != 9205357640488583168L);
                                                    }
                                                }
                                            };
                                            c6548fC3.m29358j0(m29325L2);
                                        }
                                        Cg2.m1321f(C10713e11.f43760a, (InterfaceC13254te0) m29325L2, z5, c6548fC3, 6);
                                        c6548fC3.m29367p(true);
                                        c6548fC3.m29367p(false);
                                    } else {
                                        c6548fC3.m29337Y(4389176);
                                        boolean m29353h2 = c6548fC3.m29353h(interfaceC13741wd13);
                                        Object m29325L3 = c6548fC3.m29325L();
                                        if (m29353h2 || m29325L3 == z81) {
                                            final int i6 = 0;
                                            m29325L3 = new InterfaceC13254te0() { // from class: Ga
                                                @Override // p000.InterfaceC13254te0
                                                public final Object invoke() {
                                                    switch (i6) {
                                                        case 0:
                                                            return Boolean.valueOf((interfaceC13741wd13.mo33518a() & 9223372034707292159L) != 9205357640488583168L);
                                                        default:
                                                            return Boolean.valueOf((interfaceC13741wd13.mo33518a() & 9223372034707292159L) != 9205357640488583168L);
                                                    }
                                                }
                                            };
                                            c6548fC3.m29358j0(m29325L3);
                                        }
                                        Cg2.m1321f(interfaceC11202h113, (InterfaceC13254te0) m29325L3, z5, c6548fC3, 0);
                                        c6548fC3.m29367p(false);
                                    }
                                } else {
                                    c6548fC3.m29330R();
                                }
                                return Ti2.f14964a;
                            }
                        }, c6548fC2), c6548fC2, 56);
                    } else {
                        c6548fC2.m29330R();
                    }
                    return Ti2.f14964a;
                }
            }, c6548fC), c6548fC, i4 | 384);
        } else {
            c6548fC.m29330R();
            j2 = j;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            final long j5 = j2;
            m29369r.f9985d = new Function2() { // from class: Na
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    Cg2.m1319e(InterfaceC13741wd1.this, z, ih1, z2, j5, f, interfaceC11202h11, (InterfaceC1537XB) obj, Cg2.m1345r0(i | 1));
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: e0 */
    public static final void m1320e0(C10768eN0 c10768eN0, B82 b82, InterfaceC13578vd1 interfaceC13578vd1) {
        OW1 m29041J = AbstractC6490eM.m29041J();
        Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
        OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
        try {
            C10901f92 m29106d = c10768eN0.m29106d();
            if (m29106d == null) {
                return;
            }
            R82 r82 = c10768eN0.f44051e;
            if (r82 == null) {
                return;
            }
            YI0 m29105c = c10768eN0.m29105c();
            if (m29105c == null) {
                return;
            }
            C10987fk0.m29556b0(b82, c10768eN0.f44047a, m29106d.f44681a, m29105c, r82, c10768eN0.m29104b(), interfaceC13578vd1);
        } finally {
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
        }
    }

    /* renamed from: f */
    public static final void m1321f(InterfaceC11202h11 interfaceC11202h11, InterfaceC13254te0 interfaceC13254te0, boolean z, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(2111672474);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (c6548fC.m29353h(interfaceC13254te0) ? 32 : 16) | (c6548fC.m29351g(z) ? 256 : 128);
        if (c6548fC.m29327O(i3 & 1, (i3 & 147) != 146)) {
            AbstractC9028Gz0.m2892q(c6548fC, AbstractC13426uh0.m34970m(AbstractC1783b.m9434m(interfaceC11202h11, CP1.f1856a, CP1.f1857b), new C0503Ha(interfaceC13254te0, z)));
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0366Fa(interfaceC11202h11, interfaceC13254te0, z, i);
        }
    }

    /* renamed from: g */
    public static final void m1322g(final C12694q82 c12694q82, final boolean z, InterfaceC1537XB interfaceC1537XB, final int i) {
        C10901f92 m29106d;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(626339208);
        int i2 = (c6548fC.m29353h(c12694q82) ? 4 : 2) | i | (c6548fC.m29351g(z) ? 32 : 16);
        if (!c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            c6548fC.m29330R();
        } else if (z) {
            c6548fC.m29337Y(1530097388);
            C10768eN0 c10768eN0 = c12694q82.f55338d;
            C10738e92 c10738e92 = null;
            if (c10768eN0 != null && (m29106d = c10768eN0.m29106d()) != null) {
                C10738e92 c10738e922 = m29106d.f44681a;
                C10768eN0 c10768eN02 = c12694q82.f55338d;
                if (!(c10768eN02 != null ? c10768eN02.f44062p : true)) {
                    c10738e92 = c10738e922;
                }
            }
            if (c10738e92 == null) {
                c6548fC.m29337Y(1530097387);
            } else {
                c6548fC.m29337Y(1530097388);
                if (C13512v92.m35088c(c12694q82.m33491n().f883b)) {
                    c6548fC.m29337Y(2062097806);
                } else {
                    c6548fC.m29337Y(2109807302);
                    int mo238N = c12694q82.f55336b.mo238N((int) (c12694q82.m33491n().f883b >> 32));
                    int mo238N2 = c12694q82.f55336b.mo238N((int) (c12694q82.m33491n().f883b & 4294967295L));
                    IH1 m29010a = c10738e92.m29010a(mo238N);
                    IH1 m29010a2 = c10738e92.m29010a(Math.max(mo238N2 - 1, 0));
                    C10768eN0 c10768eN03 = c12694q82.f55338d;
                    if (c10768eN03 == null || !((Boolean) c10768eN03.f44059m.getValue()).booleanValue()) {
                        c6548fC.m29337Y(2062097806);
                    } else {
                        c6548fC.m29337Y(2110225306);
                        Y51.m8419b(true, m29010a, c12694q82, c6548fC, ((i2 << 6) & 896) | 6);
                    }
                    c6548fC.m29367p(false);
                    C10768eN0 c10768eN04 = c12694q82.f55338d;
                    if (c10768eN04 == null || !((Boolean) c10768eN04.f44060n.getValue()).booleanValue()) {
                        c6548fC.m29337Y(2062097806);
                    } else {
                        c6548fC.m29337Y(2110574459);
                        Y51.m8419b(false, m29010a2, c12694q82, c6548fC, ((i2 << 6) & 896) | 6);
                    }
                    c6548fC.m29367p(false);
                }
                c6548fC.m29367p(false);
                C10768eN0 c10768eN05 = c12694q82.f55338d;
                if (c10768eN05 != null) {
                    C9433Ol1 c9433Ol1 = c10768eN05.f44058l;
                    if (!AbstractC10379bz0.m10859k(c12694q82.f55355u.f882a.f59823b, c12694q82.m33491n().f882a.f59823b)) {
                        c9433Ol1.setValue(Boolean.FALSE);
                    }
                    if (c10768eN05.m29104b()) {
                        if (((Boolean) c9433Ol1.getValue()).booleanValue()) {
                            c12694q82.m33495r();
                        } else {
                            c12694q82.m33492o();
                        }
                    }
                }
            }
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
        } else {
            c6548fC.m29337Y(1989076778);
            c6548fC.m29367p(false);
            c12694q82.m33492o();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(z, i) { // from class: hG

                /* renamed from: b */
                public final /* synthetic */ boolean f46199b;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(1);
                    Cg2.m1322g(C12694q82.this, this.f46199b, (InterfaceC1537XB) obj, m1345r0);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: g0 */
    public static final ArrayList m1323g0(InterfaceC9915Xj1 interfaceC9915Xj1, C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(interfaceC9915Xj1, "<this>");
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        ArrayList arrayList = new ArrayList();
        m1292E(interfaceC9915Xj1, c9576Rc0, arrayList);
        return arrayList;
    }

    /* renamed from: h */
    public static final void m1324h(C12694q82 c12694q82, InterfaceC1537XB interfaceC1537XB, int i) {
        C8380wd m33490m;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1436003720);
        int i2 = 2;
        int i3 = (c6548fC.m29353h(c12694q82) ? 4 : 2) | i;
        int i4 = 0;
        if (c6548fC.m29327O(i3 & 1, (i3 & 3) != 2)) {
            C10768eN0 c10768eN0 = c12694q82.f55338d;
            if (c10768eN0 == null || !((Boolean) c10768eN0.f44061o.getValue()).booleanValue() || (m33490m = c12694q82.m33490m()) == null || m33490m.f59823b.length() <= 0) {
                c6548fC.m29337Y(2132946858);
            } else {
                c6548fC.m29337Y(-2112351432);
                boolean m29349f = c6548fC.m29349f(c12694q82);
                Object m29325L = c6548fC.m29325L();
                Z81 z81 = C1472WB.f16785a;
                if (m29349f || m29325L == z81) {
                    m29325L = new C11550j82(c12694q82);
                    c6548fC.m29358j0(m29325L);
                }
                B72 b72 = (B72) m29325L;
                InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) c6548fC.m29357j(AbstractC1277TC.f14551h);
                InterfaceC13578vd1 interfaceC13578vd1 = c12694q82.f55336b;
                long j = c12694q82.m33491n().f883b;
                int i5 = C13512v92.f58876c;
                int mo238N = interfaceC13578vd1.mo238N((int) (j >> 32));
                C10768eN0 c10768eN02 = c12694q82.f55338d;
                C10901f92 m29106d = c10768eN02 != null ? c10768eN02.m29106d() : null;
                AbstractC10379bz0.m10862n(m29106d);
                C10738e92 c10738e92 = m29106d.f44681a;
                C11403iE1 m29012c = c10738e92.m29012c(C10987fk0.m29587r(mo238N, 0, c10738e92.f43865a.f19049a.f59823b.length()));
                long floatToRawIntBits = (Float.floatToRawIntBits((interfaceC2015cR.mo1656f0(H72.f5485a) / 2) + m29012c.f47005a) << 32) | (4294967295L & Float.floatToRawIntBits(m29012c.f47008d));
                boolean m29347e = c6548fC.m29347e(floatToRawIntBits);
                Object m29325L2 = c6548fC.m29325L();
                if (m29347e || m29325L2 == z81) {
                    m29325L2 = new C7947qG(floatToRawIntBits);
                    c6548fC.m29358j0(m29325L2);
                }
                InterfaceC13741wd1 interfaceC13741wd1 = (InterfaceC13741wd1) m29325L2;
                boolean m29353h = c6548fC.m29353h(b72) | c6548fC.m29353h(c12694q82);
                Object m29325L3 = c6548fC.m29325L();
                if (m29353h || m29325L3 == z81) {
                    m29325L3 = new C8225uG(i4, b72, c12694q82);
                    c6548fC.m29358j0(m29325L3);
                }
                InterfaceC11202h11 m6632a = S32.m6632a(C10713e11.f43760a, b72, (PointerInputEventHandler) m29325L3);
                boolean m29347e2 = c6548fC.m29347e(floatToRawIntBits);
                Object m29325L4 = c6548fC.m29325L();
                if (m29347e2 || m29325L4 == z81) {
                    m29325L4 = new C1733a9(floatToRawIntBits, i2);
                    c6548fC.m29358j0(m29325L4);
                }
                AbstractC1933b9.m10588a(interfaceC13741wd1, NP1.m4973c(m6632a, false, (Function1) m29325L4), 0L, c6548fC, 0);
            }
            c6548fC.m29367p(false);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C2025ca(c12694q82, i, i2);
        }
    }

    /* renamed from: h0 */
    public static int m1325h0(ParsableBitArray parsableBitArray, int i, int i2, int i3) {
        Assertions.checkArgument(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        R81.m6240q(R81.m6240q(i4, i5), 1 << i3);
        if (parsableBitArray.bitsLeft() < i) {
            return -1;
        }
        int readBits = parsableBitArray.readBits(i);
        if (readBits == i4) {
            if (parsableBitArray.bitsLeft() < i2) {
                return -1;
            }
            int readBits2 = parsableBitArray.readBits(i2);
            readBits += readBits2;
            if (readBits2 == i5) {
                if (parsableBitArray.bitsLeft() < i3) {
                    return -1;
                }
                return parsableBitArray.readBits(i3) + readBits;
            }
        }
        return readBits;
    }

    /* renamed from: i */
    public static final void m1326i(Xx2 xx2) {
        int i;
        LinkedHashMap linkedHashMap = (LinkedHashMap) xx2.f18151d;
        int i2 = 0;
        int i3 = 1;
        Pair[] pairArr = {new Pair("borderColor", 8), new Pair("borderLeftColor", 0), new Pair("borderRightColor", 2), new Pair("borderTopColor", 1), new Pair("borderBottomColor", 3), new Pair("borderStartColor", 4), new Pair("borderEndColor", 5), new Pair("borderBlockColor", 9), new Pair("borderBlockEndColor", 10), new Pair("borderBlockStartColor", 11)};
        C11950lf0 c11950lf0 = new C11950lf0(2);
        for (int i4 = 0; i4 < 10; i4++) {
            Pair pair = pairArr[i4];
            String str = (String) pair.f51157a;
            C0122Bs c0122Bs = new C0122Bs(i2, c11950lf0, pair.f51158b);
            GV0 gv0 = AbstractC7688me.f52619a;
            JF1 jf1 = IF1.f6249a;
            C7483je c7483je = (C7483je) AbstractC7688me.f52619a.get(new Pair(jf1.mo3768b(Integer.class), Boolean.TRUE));
            if (c7483je == null) {
                c7483je = new C7483je(new C12723qL0(jf1.mo3768b(Integer.class), true, C6710hh.f46479f), null);
            }
            linkedHashMap.put(str, new C1937bD(str, c7483je, c0122Bs));
        }
        String[] strArr = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"};
        C11950lf0 c11950lf02 = new C11950lf0(4);
        int i5 = 0;
        int i6 = 0;
        while (i5 < 7) {
            String str2 = strArr[i5];
            int i7 = i6 + 1;
            C0189Cs c0189Cs = new C0189Cs(c11950lf02, i6, i3);
            GV0 gv02 = AbstractC7688me.f52619a;
            JF1 jf12 = IF1.f6249a;
            C7483je c7483je2 = (C7483je) AbstractC7688me.f52619a.get(new Pair(jf12.mo3768b(Float.class), Boolean.TRUE));
            if (c7483je2 == null) {
                c7483je2 = new C7483je(new C12723qL0(jf12.mo3768b(Float.class), true, C6710hh.f46482i), null);
            }
            linkedHashMap.put(str2, new C1937bD(str2, c7483je2, c0189Cs));
            i5++;
            i6 = i7;
        }
        String[] strArr2 = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS, "borderTopStartRadius", "borderTopEndRadius", "borderBottomStartRadius", "borderBottomEndRadius", "borderEndEndRadius", "borderEndStartRadius", "borderStartEndRadius", "borderStartStartRadius"};
        C11950lf0 c11950lf03 = new C11950lf0(3);
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i = 13;
            if (i8 >= 13) {
                break;
            }
            String str3 = strArr2[i8];
            int i10 = i9 + 1;
            C0189Cs c0189Cs2 = new C0189Cs(c11950lf03, i9, 0);
            GV0 gv03 = AbstractC7688me.f52619a;
            JF1 jf13 = IF1.f6249a;
            C7483je c7483je3 = (C7483je) AbstractC7688me.f52619a.get(new Pair(jf13.mo3768b(Float.class), Boolean.TRUE));
            if (c7483je3 == null) {
                c7483je3 = new C7483je(new C12723qL0(jf13.mo3768b(Float.class), true, C6710hh.f46480g), null);
            }
            linkedHashMap.put(str3, new C1937bD(str3, c7483je3, c0189Cs2));
            i8++;
            i9 = i10;
        }
        C0529I c0529i = new C0529I(i);
        GV0 gv04 = AbstractC7688me.f52619a;
        JF1 jf14 = IF1.f6249a;
        XD0 mo3768b = jf14.mo3768b(String.class);
        Boolean bool = Boolean.TRUE;
        Pair pair2 = new Pair(mo3768b, bool);
        GV0 gv05 = AbstractC7688me.f52619a;
        C7483je c7483je4 = (C7483je) gv05.get(pair2);
        if (c7483je4 == null) {
            c7483je4 = new C7483je(new C12723qL0(jf14.mo3768b(String.class), true, C6710hh.f46481h), null);
        }
        linkedHashMap.put("borderStyle", new C1937bD("borderStyle", c7483je4, c0529i));
        C0529I c0529i2 = new C0529I(12);
        C7483je c7483je5 = (C7483je) gv05.get(new Pair(jf14.mo3768b(Integer.class), bool));
        if (c7483je5 == null) {
            c7483je5 = new C7483je(new C12723qL0(jf14.mo3768b(Integer.class), true, C6710hh.f46478e), null);
        }
        linkedHashMap.put("backgroundColor", new C1937bD("backgroundColor", c7483je5, c0529i2));
        C0529I c0529i3 = new C0529I(14);
        C7483je c7483je6 = (C7483je) gv05.get(new Pair(jf14.mo3768b(ReadableArray.class), bool));
        if (c7483je6 == null) {
            c7483je6 = new C7483je(new C12723qL0(jf14.mo3768b(ReadableArray.class), true, C6710hh.f46483j), null);
        }
        linkedHashMap.put("boxShadow", new C1937bD("boxShadow", c7483je6, c0529i3));
    }

    /* renamed from: i0 */
    public static void m1327i0(EditorInfo editorInfo, CharSequence charSequence) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            AbstractC1331U2.m7222i(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i >= 30) {
            AbstractC1331U2.m7222i(editorInfo, charSequence);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = charSequence.length();
        if (i4 < 0 || i2 > length) {
            m1331k0(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            m1331k0(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            m1331k0(editorInfo, charSequence, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int i8 = 2048 - i7;
        int min = Math.min(charSequence.length() - i2, i8 - Math.min(i4, (int) (i8 * 0.8d)));
        int min2 = Math.min(i4, i8 - min);
        int i9 = i4 - min2;
        if (Character.isLowSurrogate(charSequence.charAt(i9))) {
            i9++;
            min2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i2 + min) - 1))) {
            min--;
        }
        int i10 = min2 + i7;
        m1331k0(editorInfo, i7 != i6 ? TextUtils.concat(charSequence.subSequence(i9, i9 + min2), charSequence.subSequence(i2, min + i2)) : charSequence.subSequence(i9, i10 + min + i9), min2, i10);
    }

    /* renamed from: j */
    public static final int m1328j(int i, X31 x31) {
        int i2 = x31.f17380c - 1;
        int i3 = 0;
        while (i3 < i2) {
            int m4587d = AbstractC0804Lz.m4587d(i2, i3, 2, i3);
            Object[] objArr = x31.f17378a;
            int i4 = ((C9512Py0) objArr[m4587d]).f12069a;
            if (i4 != i) {
                if (i4 < i) {
                    i3 = m4587d + 1;
                    if (i < ((C9512Py0) objArr[i3]).f12069a) {
                    }
                } else {
                    i2 = m4587d - 1;
                }
            }
            return m4587d;
        }
        return i3;
    }

    /* renamed from: j0 */
    public static void m1329j0(EditorInfo editorInfo, boolean z) {
        if (Build.VERSION.SDK_INT >= 35) {
            AbstractC6702hZ.m30074b(editorInfo, z);
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", z);
    }

    /* renamed from: k */
    public static Collection m1330k(Collection collection) {
        if ((collection instanceof InterfaceC13687wE0) && !(collection instanceof InterfaceC14012yE0)) {
            m1339o0(collection, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return collection;
        } catch (ClassCastException e) {
            AbstractC10379bz0.m10840W(e, Cg2.class.getName());
            throw e;
        }
    }

    /* renamed from: k0 */
    public static void m1331k0(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i2);
    }

    /* renamed from: l */
    public static List m1332l(List list) {
        if ((list instanceof InterfaceC13687wE0) && !(list instanceof InterfaceC14174zE0)) {
            m1339o0(list, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return list;
        } catch (ClassCastException e) {
            AbstractC10379bz0.m10840W(e, Cg2.class.getName());
            throw e;
        }
    }

    /* renamed from: l0 */
    public static void m1333l0(ParsableBitArray parsableBitArray) {
        parsableBitArray.skipBits(3);
        parsableBitArray.skipBits(8);
        boolean readBit = parsableBitArray.readBit();
        boolean readBit2 = parsableBitArray.readBit();
        if (readBit) {
            parsableBitArray.skipBits(5);
        }
        if (readBit2) {
            parsableBitArray.skipBits(6);
        }
    }

    /* renamed from: m */
    public static Map m1334m(Object obj) {
        if ((obj instanceof InterfaceC13687wE0) && !(obj instanceof BE0)) {
            m1339o0(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            AbstractC10379bz0.m10840W(e, Cg2.class.getName());
            throw e;
        }
    }

    /* renamed from: m0 */
    public static void m1335m0(ParsableBitArray parsableBitArray) {
        int readBits;
        int readBits2 = parsableBitArray.readBits(2);
        if (readBits2 == 0) {
            parsableBitArray.skipBits(6);
            return;
        }
        int m1325h0 = m1325h0(parsableBitArray, 5, 8, 16) + 1;
        if (readBits2 == 1) {
            parsableBitArray.skipBits(m1325h0 * 7);
            return;
        }
        if (readBits2 == 2) {
            boolean readBit = parsableBitArray.readBit();
            int i = readBit ? 1 : 5;
            int i2 = readBit ? 7 : 5;
            int i3 = readBit ? 8 : 6;
            int i4 = 0;
            while (i4 < m1325h0) {
                if (parsableBitArray.readBit()) {
                    parsableBitArray.skipBits(7);
                    readBits = 0;
                } else {
                    if (parsableBitArray.readBits(2) == 3 && parsableBitArray.readBits(i2) * i != 0) {
                        parsableBitArray.skipBit();
                    }
                    readBits = parsableBitArray.readBits(i3) * i;
                    if (readBits != 0 && readBits != 180) {
                        parsableBitArray.skipBit();
                    }
                    parsableBitArray.skipBit();
                }
                if (readBits != 0 && readBits != 180 && parsableBitArray.readBit()) {
                    i4++;
                }
                i4++;
            }
        }
    }

    /* renamed from: n */
    public static Set m1336n(Object obj) {
        if ((obj instanceof InterfaceC13687wE0) && !(obj instanceof OE0)) {
            m1339o0(obj, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e) {
            AbstractC10379bz0.m10840W(e, Cg2.class.getName());
            throw e;
        }
    }

    /* renamed from: n0 */
    public static final void m1337n0(O82 o82, C10768eN0 c10768eN0, B82 b82, C10038Zr0 c10038Zr0, InterfaceC13578vd1 interfaceC13578vd1) {
        C11197gz2 c11197gz2 = c10768eN0.f44050d;
        C7459jG c7459jG = c10768eN0.f44068v;
        C7459jG c7459jG2 = c10768eN0.f44069w;
        YE1 ye1 = new YE1();
        C0567Ib c0567Ib = new C0567Ib(c11197gz2, c7459jG, ye1, 12);
        InterfaceC9763Uo1 interfaceC9763Uo1 = o82.f10685a;
        interfaceC9763Uo1.mo5915a(b82, c10038Zr0, c0567Ib, c7459jG2);
        R82 r82 = new R82(o82, interfaceC9763Uo1);
        o82.f10686b.set(r82);
        ye1.f18428a = r82;
        c10768eN0.f44051e = r82;
        m1320e0(c10768eN0, b82, interfaceC13578vd1);
    }

    /* renamed from: o */
    public static String m1338o(int i, int i2, String str) {
        if (i < 0) {
            return AbstractC14007yB2.m36007K("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return AbstractC14007yB2.m36007K("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i2, "negative size: "));
    }

    /* renamed from: o0 */
    public static void m1339o0(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(AbstractC8323vk.m35212w(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        AbstractC10379bz0.m10840W(classCastException, Cg2.class.getName());
        throw classCastException;
    }

    /* renamed from: p */
    public static void m1340p(int i, Object obj) {
        if (obj == null || m1312a0(i, obj)) {
            return;
        }
        m1339o0(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    /* renamed from: p0 */
    public static final C11708k70 m1341p0(File file) {
        List list;
        String path = file.getPath();
        AbstractC10379bz0.m10862n(path);
        int m1303S = m1303S(path);
        String substring = path.substring(0, m1303S);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        String substring2 = path.substring(m1303S);
        AbstractC10379bz0.m10864p(substring2, "substring(...)");
        if (substring2.length() == 0) {
            list = C12994s00.f56619a;
        } else {
            List m35613Y0 = AbstractC13814x12.m35613Y0(substring2, new char[]{File.separatorChar});
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m35613Y0, 10));
            Iterator it = m35613Y0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new C11708k70(new File(substring), list);
    }

    /* renamed from: q */
    public static final Object m1342q(Object obj, boolean z) {
        EnumC12215nD0 enumC12215nD0;
        AbstractC10379bz0.m10865q(obj, "possiblyPrimitiveType");
        if (z) {
            obj = (KD0) obj;
            if ((obj instanceof JD0) && (enumC12215nD0 = ((JD0) obj).f6960i) != null) {
                C9576Rc0 c9576Rc0 = enumC12215nD0.f53046d;
                if (c9576Rc0 == null) {
                    EnumC12215nD0.m32648a(15);
                    throw null;
                }
                String m8478d = YC0.m8475b(c9576Rc0).m8478d();
                AbstractC10379bz0.m10864p(m8478d, "getInternalName(...)");
                return TA1.m6950i(m8478d);
            }
        }
        return obj;
    }

    /* renamed from: q0 */
    public static final String m1343q0(byte b) {
        return b == 1 ? "quotation mark '\"'" : b == 2 ? "string escape sequence '\\'" : b == 4 ? "comma ','" : b == 5 ? "colon ':'" : b == 6 ? "start of the object '{'" : b == 7 ? "end of the object '}'" : b == 8 ? "start of the array '['" : b == 9 ? "end of the array ']'" : b == 10 ? "end of the input" : b == Byte.MAX_VALUE ? "invalid token" : "valid token";
    }

    /* renamed from: r */
    public static final byte m1344r(char c) {
        if (c < '~') {
            return C1584Xv.f18110b[c];
        }
        return (byte) 0;
    }

    /* renamed from: r0 */
    public static final int m1345r0(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    /* renamed from: s */
    public static void m1346s(long j, String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(AbstractC14007yB2.m36007K(str, Long.valueOf(j)));
        }
    }

    /* renamed from: s0 */
    public static final boolean m1347s0(DM1 dm1) {
        AbstractC10379bz0.m10865q(dm1, "<this>");
        return dm1.getStackPresentation() == BM1.f1008d;
    }

    /* renamed from: t */
    public static void m1348t(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: u */
    public static void m1349u(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: v */
    public static void m1350v(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(AbstractC14007yB2.m36007K(str, obj));
        }
    }

    /* renamed from: w */
    public static void m1351w(int i, int i2) {
        String m36007K;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                m36007K = AbstractC14007yB2.m36007K("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i2, "negative size: "));
                }
                m36007K = AbstractC14007yB2.m36007K("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(m36007K);
        }
    }

    /* renamed from: x */
    public static void m1352x(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(AbstractC8323vk.m35201l(obj2, "null key in entry: null="));
        }
        if (obj2 == null) {
            throw new NullPointerException(AbstractC9327Mm1.m4810q(obj, "null value in entry: ", "=null"));
        }
    }

    /* renamed from: y */
    public static void m1353y(int i, String str) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    /* renamed from: z */
    public static void m1354z(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: H */
    public abstract AbstractC0535I5 mo1355H(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1);

    /* renamed from: K */
    public abstract void mo1356K(AbstractC0535I5 abstractC0535I5, C9568Qz0 c9568Qz0);

    /* renamed from: P */
    public abstract Map mo1357P(AbstractC0535I5 abstractC0535I5, int i);

    /* renamed from: f0 */
    public abstract void mo1358f0(AbstractC0535I5 abstractC0535I5);
}
