package p000;

import android.content.res.Resources;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaNodeJNIBase;
import com.facebook.yoga.YogaValue;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: Uy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC9783Uy1 extends YJ0 {

    /* renamed from: C */
    public int f15901C;

    /* renamed from: E */
    public int f15903E;

    /* renamed from: Z */
    public HashMap f15924Z;

    /* renamed from: z */
    public final LC1 f15925z;

    /* renamed from: B */
    public boolean f15900B = false;

    /* renamed from: D */
    public boolean f15902D = false;

    /* renamed from: F */
    public EnumC13315ty1 f15904F = null;

    /* renamed from: G */
    public EnumC13478uy1 f15905G = null;

    /* renamed from: H */
    public int f15906H = -1;

    /* renamed from: I */
    public int f15907I = 0;

    /* renamed from: J */
    public int f15908J = 1;

    /* renamed from: K */
    public int f15909K = 0;

    /* renamed from: L */
    public float f15910L = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: M */
    public float f15911M = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: N */
    public float f15912N = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: O */
    public int f15913O = 1426063360;

    /* renamed from: P */
    public boolean f15914P = false;

    /* renamed from: Q */
    public boolean f15915Q = false;

    /* renamed from: R */
    public boolean f15916R = true;

    /* renamed from: S */
    public boolean f15917S = false;

    /* renamed from: T */
    public float f15918T = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: U */
    public int f15919U = -1;

    /* renamed from: V */
    public int f15920V = -1;

    /* renamed from: W */
    public String f15921W = null;

    /* renamed from: X */
    public String f15922X = null;

    /* renamed from: Y */
    public boolean f15923Y = false;

    /* renamed from: A */
    public final U62 f15899A = new U62();

    public AbstractC9783Uy1(LC1 lc1) {
        this.f15925z = lc1;
    }

    /* renamed from: I */
    public static void m7546I(AbstractC9783Uy1 abstractC9783Uy1, SpannableStringBuilder spannableStringBuilder, ArrayList arrayList, U62 u62, boolean z, Map map, int i) {
        U62 u622;
        U62 u623;
        int i2;
        float m16293b;
        float f;
        YogaNodeJNIBase yogaNodeJNIBase;
        if (u62 != null) {
            U62 u624 = abstractC9783Uy1.f15899A;
            AbstractC10379bz0.m10865q(u624, "child");
            u622 = new U62();
            u622.f15201a = u62.f15201a;
            u622.f15202b = !Float.isNaN(u624.f15202b) ? u624.f15202b : u62.f15202b;
            u622.f15203c = !Float.isNaN(u624.f15203c) ? u624.f15203c : u62.f15203c;
            u622.f15204d = !Float.isNaN(u624.f15204d) ? u624.f15204d : u62.f15204d;
            u622.m7272e(!Float.isNaN(u624.f15207g) ? u624.f15207g : u62.f15207g);
            u622.f15205e = !Float.isNaN(u624.f15205e) ? u624.f15205e : u62.f15205e;
            J92 j92 = u624.f15206f;
            if (j92 == J92.f6867f) {
                j92 = u62.f15206f;
            }
            u622.f15206f = j92;
        } else {
            u622 = abstractC9783Uy1.f15899A;
        }
        U62 u625 = u622;
        int m29388m = abstractC9783Uy1.m29388m();
        int i3 = 0;
        while (i3 < m29388m) {
            C10909fC1 m29387l = abstractC9783Uy1.m29387l(i3);
            if (m29387l instanceof C14168zB1) {
                String str = ((C14168zB1) m29387l).f61713y;
                if (str != null) {
                    J92 j922 = u625.f15206f;
                    J92.f6862a.getClass();
                    spannableStringBuilder.append((CharSequence) C10900f91.m29307e(str, j922));
                }
            } else if (m29387l instanceof AbstractC9783Uy1) {
                m7546I((AbstractC9783Uy1) m29387l, spannableStringBuilder, arrayList, u625, z, map, spannableStringBuilder.length());
            } else {
                if (m29387l instanceof AbstractC13520vC1) {
                    spannableStringBuilder.append("0");
                    int length = spannableStringBuilder.length() - 1;
                    int length2 = spannableStringBuilder.length();
                    C11784ke0 c11784ke0 = (C11784ke0) ((AbstractC13520vC1) m29387l);
                    S92 s92 = c11784ke0.f44796d;
                    R81.m6236m(s92);
                    Resources resources = s92.getResources();
                    int ceil = (int) Math.ceil(c11784ke0.f51041D);
                    i2 = i3;
                    int ceil2 = (int) Math.ceil(c11784ke0.f51043F);
                    AbstractC10379bz0.m10862n(resources);
                    u623 = u625;
                    arrayList.add(new C10942fS1(length, length2, new C11947le0(resources, ceil2, ceil, c11784ke0.f51044G, c11784ke0.f51039B, c11784ke0.f51040C, c11784ke0.f51045z, c11784ke0.f51038A, c11784ke0.f51042E)));
                } else {
                    u623 = u625;
                    i2 = i3;
                    if (!z) {
                        throw new IllegalViewOperationException("Unexpected view type nested under a <Text> or <TextInput> node: " + m29387l.getClass());
                    }
                    int i4 = m29387l.f44793a;
                    YogaNodeJNIBase yogaNodeJNIBase2 = m29387l.f44813u;
                    YogaValue m16291k = YogaNodeJNIBase.m16291k(YogaNative.jni_YGNodeStyleGetWidthJNI(yogaNodeJNIBase2.f26898f));
                    YogaValue m16291k2 = YogaNodeJNIBase.m16291k(YogaNative.jni_YGNodeStyleGetHeightJNI(yogaNodeJNIBase2.f26898f));
                    if (m16291k.f26903b == 2 && m16291k2.f26903b == 2) {
                        f = m16291k.f26902a;
                        m16293b = m16291k2.f26902a;
                    } else {
                        m29387l.m29385j(Float.NaN, Float.NaN);
                        float m16295d = yogaNodeJNIBase2.m16295d();
                        m16293b = yogaNodeJNIBase2.m16293b();
                        f = m16295d;
                    }
                    spannableStringBuilder.append("0");
                    arrayList.add(new C10942fS1(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), new I82(i4, (int) f, (int) m16293b)));
                    R81.m6236m(map);
                    map.put(Integer.valueOf(i4), m29387l);
                }
                m29387l.f44798f = false;
                if (m29387l.m29393r() && (yogaNodeJNIBase = m29387l.f44813u) != null) {
                    yogaNodeJNIBase.m16299h();
                }
                i3 = i2 + 1;
                u625 = u623;
            }
            u623 = u625;
            i2 = i3;
            m29387l.f44798f = false;
            if (m29387l.m29393r()) {
                yogaNodeJNIBase.m16299h();
            }
            i3 = i2 + 1;
            u625 = u623;
        }
        U62 u626 = u625;
        int length3 = spannableStringBuilder.length();
        if (length3 >= i) {
            if (abstractC9783Uy1.f15900B) {
                arrayList.add(new C10942fS1(i, length3, new C14132yz1(abstractC9783Uy1.f15901C)));
            }
            if (abstractC9783Uy1.f15902D) {
                arrayList.add(new C10942fS1(i, length3, new C9729Ty1(abstractC9783Uy1.f15903E)));
            }
            EnumC13478uy1 enumC13478uy1 = abstractC9783Uy1.f15905G;
            if (enumC13478uy1 == null ? abstractC9783Uy1.f15904F == EnumC13315ty1.f58100d : enumC13478uy1 == EnumC13478uy1.f58759a) {
                arrayList.add(new C10942fS1(i, length3, new C10053Zy1(abstractC9783Uy1.f44793a)));
            }
            float m7269b = u626.m7269b();
            if (!Float.isNaN(m7269b) && (u62 == null || u62.m7269b() != m7269b)) {
                arrayList.add(new C10942fS1(i, length3, new C8162tI(m7269b)));
            }
            int m7268a = u626.m7268a();
            if (u62 == null || u62.m7268a() != m7268a) {
                arrayList.add(new C10942fS1(i, length3, new C12826qy1(m7268a)));
            }
            if (abstractC9783Uy1.f15919U != -1 || abstractC9783Uy1.f15920V != -1 || abstractC9783Uy1.f15921W != null) {
                int i5 = abstractC9783Uy1.f15919U;
                int i6 = abstractC9783Uy1.f15920V;
                String str2 = abstractC9783Uy1.f15922X;
                String str3 = abstractC9783Uy1.f15921W;
                S92 s922 = abstractC9783Uy1.f44796d;
                R81.m6236m(s922);
                arrayList.add(new C10942fS1(i, length3, new C8428xI(i5, i6, str2, str3, s922.getAssets())));
            }
            if (abstractC9783Uy1.f15914P) {
                arrayList.add(new C10942fS1(i, length3, new MC1()));
            }
            if (abstractC9783Uy1.f15915Q) {
                arrayList.add(new C10942fS1(i, length3, new C11235hC1()));
            }
            if ((abstractC9783Uy1.f15910L != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || abstractC9783Uy1.f15911M != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || abstractC9783Uy1.f15912N != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) && Color.alpha(abstractC9783Uy1.f15913O) != 0) {
                arrayList.add(new C10942fS1(i, length3, new C13879xS1(abstractC9783Uy1.f15910L, abstractC9783Uy1.f15911M, abstractC9783Uy1.f15912N, abstractC9783Uy1.f15913O)));
            }
            float m7270c = u626.m7270c();
            if (!Float.isNaN(m7270c) && (u62 == null || u62.m7270c() != m7270c)) {
                arrayList.add(new C10942fS1(i, length3, new C8227uI(m7270c)));
            }
            arrayList.add(new C10942fS1(i, length3, new C13031sC1(abstractC9783Uy1.f44793a)));
        }
    }

    /* renamed from: J */
    public final SpannableStringBuilder m7547J(AbstractC9783Uy1 abstractC9783Uy1, String str, boolean z, O61 o61) {
        int i;
        R81.m6235l((z && o61 == null) ? false : true, "nativeViewHierarchyOptimizer is required when inline views are supported");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = z ? new HashMap() : null;
        if (str != null) {
            J92 j92 = abstractC9783Uy1.f15899A.f15206f;
            J92.f6862a.getClass();
            spannableStringBuilder.append((CharSequence) C10900f91.m29307e(str, j92));
        }
        m7546I(abstractC9783Uy1, spannableStringBuilder, arrayList, null, z, hashMap, 0);
        abstractC9783Uy1.f15923Y = false;
        abstractC9783Uy1.f15924Z = hashMap;
        float f = Float.NaN;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            C10942fS1 c10942fS1 = (C10942fS1) arrayList.get((arrayList.size() - i2) - 1);
            InterfaceC11072gC1 interfaceC11072gC1 = c10942fS1.f44980c;
            boolean z2 = interfaceC11072gC1 instanceof H82;
            if (z2 || (interfaceC11072gC1 instanceof I82)) {
                if (z2) {
                    i = ((C11947le0) ((H82) interfaceC11072gC1)).f51686j;
                    abstractC9783Uy1.f15923Y = true;
                } else {
                    I82 i82 = (I82) interfaceC11072gC1;
                    int i3 = i82.f6208c;
                    R81.m6236m(hashMap);
                    InterfaceC10746eC1 interfaceC10746eC1 = (InterfaceC10746eC1) hashMap.get(Integer.valueOf(i82.f6206a));
                    R81.m6236m(interfaceC10746eC1);
                    R81.m6236m(o61);
                    C10909fC1 c10909fC1 = (C10909fC1) interfaceC10746eC1;
                    if (c10909fC1.f44802j) {
                        o61.m5176h(interfaceC10746eC1, null);
                    }
                    c10909fC1.f44801i = abstractC9783Uy1;
                    i = i3;
                }
                if (Float.isNaN(f) || i > f) {
                    f = i;
                }
            }
            c10942fS1.m29429a(spannableStringBuilder, i2);
        }
        abstractC9783Uy1.f15899A.f15205e = f;
        LC1 lc1 = this.f15925z;
        if (lc1 != null) {
            lc1.onPostProcessSpannable(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    @InterfaceC13680wB1(name = "accessibilityRole")
    public void setAccessibilityRole(String str) {
        if (mo7869e()) {
            this.f15904F = EnumC13315ty1.m34772a(str);
            mo1843t();
        }
    }

    @InterfaceC13680wB1(name = "adjustsFontSizeToFit")
    public void setAdjustFontSizeToFit(boolean z) {
        if (z != this.f15917S) {
            this.f15917S = z;
            mo1843t();
        }
    }

    @InterfaceC13680wB1(defaultBoolean = true, name = "allowFontScaling")
    public void setAllowFontScaling(boolean z) {
        U62 u62 = this.f15899A;
        if (z != u62.f15201a) {
            u62.f15201a = z;
            mo1843t();
        }
    }

    @InterfaceC13680wB1(customType = "Color", name = "backgroundColor")
    public void setBackgroundColor(Integer num) {
        if (mo7869e()) {
            if (num != null) {
                this.f15902D = true;
                this.f15903E = num.intValue();
            }
            mo1843t();
        }
    }

    @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
    public void setColor(Integer num) {
        if (num != null) {
            this.f15900B = true;
            this.f15901C = num.intValue();
        }
        mo1843t();
    }

    @InterfaceC13680wB1(name = "fontFamily")
    public void setFontFamily(String str) {
        this.f15921W = str;
        mo1843t();
    }

    @InterfaceC13680wB1(defaultFloat = Float.NaN, name = "fontSize")
    public void setFontSize(float f) {
        this.f15899A.f15202b = f;
        mo1843t();
    }

    @InterfaceC13680wB1(name = "fontStyle")
    public void setFontStyle(String str) {
        int m2166p0 = FB1.m2166p0(str);
        if (m2166p0 != this.f15919U) {
            this.f15919U = m2166p0;
            mo1843t();
        }
    }

    @InterfaceC13680wB1(name = "fontVariant")
    public void setFontVariant(ReadableArray readableArray) {
        String m2167q0 = FB1.m2167q0(readableArray);
        if (TextUtils.equals(m2167q0, this.f15922X)) {
            return;
        }
        this.f15922X = m2167q0;
        mo1843t();
    }

    @InterfaceC13680wB1(name = "fontWeight")
    public void setFontWeight(String str) {
        int m2168r0 = FB1.m2168r0(str);
        if (m2168r0 != this.f15920V) {
            this.f15920V = m2168r0;
            mo1843t();
        }
    }

    @InterfaceC13680wB1(defaultBoolean = true, name = "includeFontPadding")
    public void setIncludeFontPadding(boolean z) {
        this.f15916R = z;
    }

    @InterfaceC13680wB1(defaultFloat = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, name = "letterSpacing")
    public void setLetterSpacing(float f) {
        this.f15899A.f15204d = f;
        mo1843t();
    }

    @InterfaceC13680wB1(defaultFloat = Float.NaN, name = "lineHeight")
    public void setLineHeight(float f) {
        this.f15899A.f15203c = f;
        mo1843t();
    }

    @InterfaceC13680wB1(defaultFloat = Float.NaN, name = "maxFontSizeMultiplier")
    public void setMaxFontSizeMultiplier(float f) {
        U62 u62 = this.f15899A;
        if (f != u62.f15207g) {
            u62.m7272e(f);
            mo1843t();
        }
    }

    @InterfaceC13680wB1(name = "minimumFontScale")
    public void setMinimumFontScale(float f) {
        if (f != this.f15918T) {
            this.f15918T = f;
            mo1843t();
        }
    }

    @InterfaceC13680wB1(defaultInt = -1, name = "numberOfLines")
    public void setNumberOfLines(int i) {
        if (i == 0) {
            i = -1;
        }
        this.f15906H = i;
        mo1843t();
    }

    @InterfaceC13680wB1(name = "role")
    public void setRole(String str) {
        EnumC13478uy1 enumC13478uy1;
        if (mo7869e()) {
            EnumC13478uy1[] values = EnumC13478uy1.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    enumC13478uy1 = null;
                    break;
                }
                enumC13478uy1 = values[i];
                if (enumC13478uy1.name().equalsIgnoreCase(str)) {
                    break;
                } else {
                    i++;
                }
            }
            this.f15905G = enumC13478uy1;
            mo1843t();
        }
    }

    @InterfaceC13680wB1(name = "textAlign")
    public void setTextAlign(String str) {
        if ("justify".equals(str)) {
            this.f15909K = 1;
            this.f15907I = 3;
        } else {
            this.f15909K = 0;
            if (str == null || "auto".equals(str)) {
                this.f15907I = 0;
            } else if ("left".equals(str)) {
                this.f15907I = 3;
            } else if ("right".equals(str)) {
                this.f15907I = 5;
            } else if ("center".equals(str)) {
                this.f15907I = 1;
            } else {
                AbstractC13498v50.m35073s("ReactNative", "Invalid textAlign: ".concat(str));
                this.f15907I = 0;
            }
        }
        mo1843t();
    }

    @InterfaceC13680wB1(name = "textBreakStrategy")
    public void setTextBreakStrategy(String str) {
        if (str == null || "highQuality".equals(str)) {
            this.f15908J = 1;
        } else if ("simple".equals(str)) {
            this.f15908J = 0;
        } else if ("balanced".equals(str)) {
            this.f15908J = 2;
        } else {
            AbstractC13498v50.m35073s("ReactNative", "Invalid textBreakStrategy: ".concat(str));
            this.f15908J = 1;
        }
        mo1843t();
    }

    @InterfaceC13680wB1(name = "textDecorationLine")
    public void setTextDecorationLine(String str) {
        this.f15914P = false;
        this.f15915Q = false;
        if (str != null) {
            for (String str2 : str.split(" ")) {
                if ("underline".equals(str2)) {
                    this.f15914P = true;
                } else if ("line-through".equals(str2)) {
                    this.f15915Q = true;
                }
            }
        }
        mo1843t();
    }

    @InterfaceC13680wB1(customType = "Color", defaultInt = 1426063360, name = "textShadowColor")
    public void setTextShadowColor(int i) {
        if (i != this.f15913O) {
            this.f15913O = i;
            mo1843t();
        }
    }

    @InterfaceC13680wB1(name = "textShadowOffset")
    public void setTextShadowOffset(ReadableMap readableMap) {
        this.f15910L = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f15911M = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (readableMap != null) {
            if (readableMap.hasKey("width") && !readableMap.isNull("width")) {
                this.f15910L = AbstractC13263th0.m34703X((float) readableMap.getDouble("width"));
            }
            if (readableMap.hasKey("height") && !readableMap.isNull("height")) {
                this.f15911M = AbstractC13263th0.m34703X((float) readableMap.getDouble("height"));
            }
        }
        mo1843t();
    }

    @InterfaceC13680wB1(defaultInt = 1, name = "textShadowRadius")
    public void setTextShadowRadius(float f) {
        if (f != this.f15912N) {
            this.f15912N = f;
            mo1843t();
        }
    }

    @InterfaceC13680wB1(name = "textTransform")
    public void setTextTransform(String str) {
        J92 j92 = J92.f6867f;
        if (str != null) {
            if ("none".equals(str)) {
                j92 = J92.f6863b;
            } else if ("uppercase".equals(str)) {
                j92 = J92.f6864c;
            } else if ("lowercase".equals(str)) {
                j92 = J92.f6865d;
            } else if ("capitalize".equals(str)) {
                j92 = J92.f6866e;
            } else {
                AbstractC13498v50.m35073s("ReactNative", "Invalid textTransform: ".concat(str));
            }
        }
        this.f15899A.f15206f = j92;
        mo1843t();
    }
}
