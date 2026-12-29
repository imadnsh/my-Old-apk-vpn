package p000;

import android.content.BroadcastReceiver;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.p003ui.node.LayoutNode;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: yB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC14007yB2 implements Mo2 {

    /* renamed from: a */
    public static C14213zX1 f60957a;

    /* renamed from: b */
    public static final Object f60958b = new Object();

    /* renamed from: c */
    public static final C8488yE f60959c = new C8488yE("InvalidModuleNotifier", 1);

    /* renamed from: d */
    public static final C7899pa f60960d = new C7899pa(1000);

    /* renamed from: e */
    public static final C7899pa f60961e;

    /* renamed from: f */
    public static final C7899pa f60962f;

    /* renamed from: g */
    public static final NL1 f60963g;

    /* renamed from: h */
    public static boolean f60964h;

    static {
        new C7899pa(1007);
        f60961e = new C7899pa(1008);
        f60962f = new C7899pa(1002);
        f60963g = new NL1(26);
    }

    /* renamed from: A */
    public static ColorStateList m35997A(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        if (!m36004H(xmlPullParser, "tint")) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(1, typedValue);
        int i = typedValue.type;
        if (i == 2) {
            throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
        }
        if (i >= 28 && i <= 31) {
            return ColorStateList.valueOf(typedValue.data);
        }
        Resources resources = typedArray.getResources();
        int resourceId = typedArray.getResourceId(1, 0);
        ThreadLocal threadLocal = AbstractC1136Qz.f12834a;
        try {
            return AbstractC1136Qz.m6126a(resources, resources.getXml(resourceId), theme);
        } catch (Exception e) {
            AbstractC6925S.m30752i("CSLCompat", "Failed to inflate ColorStateList.", e);
            return null;
        }
    }

    /* renamed from: B */
    public static C0473H9 m35998B(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        C0473H9 c0473h9;
        if (m36004H(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 >= 28 && i2 <= 31) {
                return new C0473H9((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                c0473h9 = C0473H9.m2983f(typedArray.getResourceId(i, 0), theme, typedArray.getResources());
            } catch (Exception e) {
                AbstractC6925S.m30752i("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                c0473h9 = null;
            }
            if (c0473h9 != null) {
                return c0473h9;
            }
        }
        return new C0473H9((Shader) null, (ColorStateList) null, 0);
    }

    /* renamed from: C */
    public static final int m35999C(C12398oM0 c12398oM0) {
        return (int) (c12398oM0.f53945o == EnumC8937Fg1.f4454a ? c12398oM0.m32964e() & 4294967295L : c12398oM0.m32964e() >> 32);
    }

    /* renamed from: D */
    public static final long m36000D(double d) {
        return m36013Q((float) d, 4294967296L);
    }

    /* renamed from: E */
    public static final long m36001E(int i) {
        return m36013Q(i, 4294967296L);
    }

    /* renamed from: F */
    public static final InterfaceC8602zx m36002F(InterfaceC7602lM interfaceC7602lM) {
        AbstractC10379bz0.m10865q(interfaceC7602lM, "<this>");
        InterfaceC7602lM mo521f = interfaceC7602lM.mo521f();
        if (mo521f == null || (interfaceC7602lM instanceof InterfaceC9753Uj1)) {
            return null;
        }
        if (!(mo521f.mo521f() instanceof InterfaceC9753Uj1)) {
            return m36002F(mo521f);
        }
        if (mo521f instanceof InterfaceC8602zx) {
            return (InterfaceC8602zx) mo521f;
        }
        return null;
    }

    /* renamed from: G */
    public static final void m36003G(BroadcastReceiver broadcastReceiver, InterfaceC0481HG interfaceC0481HG, Function2 function2) {
        C8224uF m8923b = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), interfaceC0481HG));
        AbstractC13263th0.m34687G(m8923b, null, null, new C0280EG(function2, m8923b, broadcastReceiver.goAsync(), null), 3);
    }

    /* renamed from: H */
    public static boolean m36004H(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* renamed from: I */
    public static final boolean m36005I(float[] fArr, float[] fArr2) {
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[9];
        float f11 = fArr[10];
        float f12 = fArr[11];
        float f13 = fArr[12];
        float f14 = fArr[13];
        float f15 = fArr[14];
        float f16 = fArr[15];
        float f17 = (f * f6) - (f2 * f5);
        float f18 = (f * f7) - (f3 * f5);
        float f19 = (f * f8) - (f4 * f5);
        float f20 = (f2 * f7) - (f3 * f6);
        float f21 = (f2 * f8) - (f4 * f6);
        float f22 = (f3 * f8) - (f4 * f7);
        float f23 = (f9 * f14) - (f10 * f13);
        float f24 = (f9 * f15) - (f11 * f13);
        float f25 = (f9 * f16) - (f12 * f13);
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (f22 * f23) + (((f20 * f25) + ((f19 * f26) + ((f17 * f28) - (f18 * f27)))) - (f21 * f24));
        if (f29 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f30 = 1.0f / f29;
            fArr2[0] = ((f8 * f26) + ((f6 * f28) - (f7 * f27))) * f30;
            fArr2[1] = (((f3 * f27) + ((-f2) * f28)) - (f4 * f26)) * f30;
            fArr2[2] = ((f16 * f20) + ((f14 * f22) - (f15 * f21))) * f30;
            fArr2[3] = (((f11 * f21) + ((-f10) * f22)) - (f12 * f20)) * f30;
            float f31 = -f5;
            fArr2[4] = (((f7 * f25) + (f31 * f28)) - (f8 * f24)) * f30;
            fArr2[5] = ((f4 * f24) + ((f28 * f) - (f3 * f25))) * f30;
            float f32 = -f13;
            fArr2[6] = (((f15 * f19) + (f32 * f22)) - (f16 * f18)) * f30;
            fArr2[7] = ((f12 * f18) + ((f22 * f9) - (f11 * f19))) * f30;
            fArr2[8] = ((f8 * f23) + ((f5 * f27) - (f6 * f25))) * f30;
            fArr2[9] = (((f25 * f2) + ((-f) * f27)) - (f4 * f23)) * f30;
            fArr2[10] = ((f16 * f17) + ((f13 * f21) - (f14 * f19))) * f30;
            fArr2[11] = (((f19 * f10) + ((-f9) * f21)) - (f12 * f17)) * f30;
            fArr2[12] = (((f6 * f24) + (f31 * f26)) - (f7 * f23)) * f30;
            fArr2[13] = ((f3 * f23) + ((f * f26) - (f2 * f24))) * f30;
            fArr2[14] = (((f14 * f18) + (f32 * f20)) - (f15 * f17)) * f30;
            fArr2[15] = ((f11 * f17) + ((f9 * f20) - (f10 * f18))) * f30;
        }
        return !(f29 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* renamed from: J */
    public static final boolean m36006J(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        return abstractC13206tI0.mo6344v0() instanceof W80;
    }

    /* renamed from: K */
    public static String m36007K(String str, Object... objArr) {
        int indexOf;
        String sb;
        String valueOf = String.valueOf(str);
        int i = 0;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj == null) {
                sb = "null";
            } else {
                try {
                    sb = obj.toString();
                } catch (Exception e) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e);
                    StringBuilder m4597n = AbstractC0804Lz.m4597n("<", str2, " threw ");
                    m4597n.append(e.getClass().getName());
                    m4597n.append(">");
                    sb = m4597n.toString();
                }
            }
            objArr[i2] = sb;
        }
        StringBuilder sb2 = new StringBuilder((objArr.length * 16) + valueOf.length());
        int i3 = 0;
        while (i < objArr.length && (indexOf = valueOf.indexOf("%s", i3)) != -1) {
            sb2.append((CharSequence) valueOf, i3, indexOf);
            sb2.append(objArr[i]);
            i3 = indexOf + 2;
            i++;
        }
        sb2.append((CharSequence) valueOf, i3, valueOf.length());
        if (i < objArr.length) {
            sb2.append(" [");
            sb2.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb2.append(", ");
                sb2.append(objArr[i4]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    /* renamed from: L */
    public static final long m36008L(long j, long j2, float f) {
        C9093Id1 c9093Id1 = C1067Pz.f12111x;
        long m36407a = C8604zz.m36407a(j, c9093Id1);
        long m36407a2 = C8604zz.m36407a(j2, c9093Id1);
        float m36410d = C8604zz.m36410d(m36407a);
        float m36414h = C8604zz.m36414h(m36407a);
        float m36413g = C8604zz.m36413g(m36407a);
        float m36411e = C8604zz.m36411e(m36407a);
        float m36410d2 = C8604zz.m36410d(m36407a2);
        float m36414h2 = C8604zz.m36414h(m36407a2);
        float m36413g2 = C8604zz.m36413g(m36407a2);
        float m36411e2 = C8604zz.m36411e(m36407a2);
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        return C8604zz.m36407a(m36033j(AbstractC6490eM.m29056a0(m36414h, m36414h2, f), AbstractC6490eM.m29056a0(m36413g, m36413g2, f), AbstractC6490eM.m29056a0(m36411e, m36411e2, f), AbstractC6490eM.m29056a0(m36410d, m36410d2, f), c9093Id1), C8604zz.m36412f(j2));
    }

    /* renamed from: M */
    public static final C13887xW1 m36009M(ArrayList arrayList) {
        C13887xW1 c13887xW1 = new C13887xW1();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC10139aZ0 interfaceC10139aZ0 = (InterfaceC10139aZ0) next;
            if (interfaceC10139aZ0 != null && interfaceC10139aZ0 != ZY0.f19402b) {
                c13887xW1.add(next);
            }
        }
        return c13887xW1;
    }

    /* renamed from: N */
    public static final KU1 m36010N(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        AbstractC11967lk2 mo6344v0 = abstractC13206tI0.mo6344v0();
        if (mo6344v0 instanceof W80) {
            return ((W80) mo6344v0).f16748b;
        }
        if (mo6344v0 instanceof KU1) {
            return (KU1) mo6344v0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: O */
    public static final float m36011O(long j) {
        AbstractC0934Nz m36412f = C8604zz.m36412f(j);
        if (!AbstractC0462Gz.m2841a(m36412f.f10560b, AbstractC0462Gz.f5398a)) {
            AbstractC12982rw0.m34006a("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) AbstractC0462Gz.m2842b(m36412f.f10560b)));
        }
        TI1 ti1 = ((XI1) m36412f).f17578p;
        double mo5718c = ti1.mo5718c(C8604zz.m36414h(j));
        float mo5718c2 = (float) ((ti1.mo5718c(C8604zz.m36411e(j)) * 0.0722d) + (ti1.mo5718c(C8604zz.m36413g(j)) * 0.7152d) + (mo5718c * 0.2126d));
        if (mo5718c2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            mo5718c2 = 0.0f;
        }
        if (mo5718c2 > 1.0f) {
            return 1.0f;
        }
        return mo5718c2;
    }

    /* renamed from: P */
    public static TypedArray m36012P(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* renamed from: Q */
    public static final long m36013Q(float f, long j) {
        long floatToRawIntBits = j | (Float.floatToRawIntBits(f) & 4294967295L);
        N92[] n92Arr = M92.f9202b;
        return floatToRawIntBits;
    }

    /* renamed from: R */
    public static C0909Nb m36014R(FC0 fc0, C13393uU0 c13393uU0) {
        return new C0909Nb(UG0.m7295a(fc0, c13393uU0, 1.0f, C8364wN.f59681d, false), 0);
    }

    /* renamed from: S */
    public static C0974Ob m36015S(AbstractC12704qC0 abstractC12704qC0, C13393uU0 c13393uU0, boolean z) {
        return new C0974Ob(UG0.m7295a(abstractC12704qC0, c13393uU0, z ? AbstractC11644jl2.m31761c() : 1.0f, Y81.f18280e, false), 3);
    }

    /* renamed from: T */
    public static C0909Nb m36016T(FC0 fc0, C13393uU0 c13393uU0, int i) {
        C13996y80 c13996y80 = new C13996y80(6);
        c13996y80.f60941b = i;
        ArrayList m7295a = UG0.m7295a(fc0, c13393uU0, 1.0f, c13996y80, false);
        for (int i2 = 0; i2 < m7295a.size(); i2++) {
            RG0 rg0 = (RG0) m7295a.get(i2);
            C11144gi0 c11144gi0 = (C11144gi0) rg0.f12990b;
            C11144gi0 c11144gi02 = (C11144gi0) rg0.f12991c;
            if (c11144gi0 != null && c11144gi02 != null) {
                float[] fArr = c11144gi0.f45773a;
                int length = fArr.length;
                float[] fArr2 = c11144gi02.f45773a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f = Float.NaN;
                    int i3 = 0;
                    for (int i4 = 0; i4 < length2; i4++) {
                        float f2 = fArr3[i4];
                        if (f2 != f) {
                            fArr3[i3] = f2;
                            i3++;
                            f = fArr3[i4];
                        }
                    }
                    float[] copyOfRange = Arrays.copyOfRange(fArr3, 0, i3);
                    rg0 = new RG0(c11144gi0.m29813b(copyOfRange), c11144gi02.m29813b(copyOfRange));
                }
            }
            m7295a.set(i2, rg0);
        }
        return new C0909Nb(m7295a, 1);
    }

    /* renamed from: U */
    public static C0909Nb m36017U(AbstractC12704qC0 abstractC12704qC0, C13393uU0 c13393uU0) {
        return new C0909Nb(UG0.m7295a(abstractC12704qC0, c13393uU0, 1.0f, W81.f16753e, false), 2);
    }

    /* renamed from: V */
    public static C0909Nb m36018V(FC0 fc0, C13393uU0 c13393uU0) {
        return new C0909Nb(UG0.m7295a(fc0, c13393uU0, AbstractC11644jl2.m31761c(), Y81.f18283h, true), 3);
    }

    /* renamed from: W */
    public static void m36019W(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
        Drawable mutate = drawable.mutate();
        mutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(mutate);
    }

    /* renamed from: X */
    public static final InterfaceC6464dx m36020X(InterfaceC12998s11 interfaceC12998s11, C9576Rc0 c9576Rc0) {
        InterfaceC10139aZ0 mo4949M;
        T81 t81 = T81.f14491a;
        AbstractC10379bz0.m10865q(interfaceC12998s11, "<this>");
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        C9630Sc0 c9630Sc0 = c9576Rc0.f13237a;
        if (!c9630Sc0.m6760c()) {
            InterfaceC8602zx mo388e = ((BM0) interfaceC12998s11.mo3719L(c9576Rc0.m6439b())).f1004h.mo388e(c9630Sc0.m6762f(), t81);
            InterfaceC6464dx interfaceC6464dx = mo388e instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo388e : null;
            if (interfaceC6464dx != null) {
                return interfaceC6464dx;
            }
            InterfaceC6464dx m36020X = m36020X(interfaceC12998s11, c9576Rc0.m6439b());
            InterfaceC8602zx mo388e2 = (m36020X == null || (mo4949M = m36020X.mo4949M()) == null) ? null : mo4949M.mo388e(c9630Sc0.m6762f(), t81);
            if (mo388e2 instanceof InterfaceC6464dx) {
                return (InterfaceC6464dx) mo388e2;
            }
        }
        return null;
    }

    /* renamed from: Y */
    public static final Object m36021Y(C11612jb0 c11612jb0, int i, Function1 function1) {
        int i2;
        int i3;
        Object obj;
        AbstractC11039g11 abstractC11039g11;
        C13538vL0 m31631v0;
        C7954qN c7954qN;
        if (!c11612jb0.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
        }
        AbstractC11039g11 parent$ui = c11612jb0.getNode().getParent$ui();
        LayoutNode m3494s0 = IK1.m3494s0(c11612jb0);
        loop0: while (true) {
            i2 = 0;
            i3 = 1;
            obj = null;
            if (m3494s0 == null) {
                abstractC11039g11 = null;
                break;
            }
            if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 1024) != 0) {
                while (parent$ui != null) {
                    if ((parent$ui.getKindSet$ui() & 1024) != 0) {
                        abstractC11039g11 = parent$ui;
                        X31 x31 = null;
                        while (abstractC11039g11 != null) {
                            if (abstractC11039g11 instanceof C11612jb0) {
                                break loop0;
                            }
                            if ((abstractC11039g11.getKindSet$ui() & 1024) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                int i4 = 0;
                                for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                    if ((abstractC11039g112.getKindSet$ui() & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            abstractC11039g11 = abstractC11039g112;
                                        } else {
                                            if (x31 == null) {
                                                x31 = new X31(new AbstractC11039g11[16]);
                                            }
                                            if (abstractC11039g11 != null) {
                                                x31.m8107b(abstractC11039g11);
                                                abstractC11039g11 = null;
                                            }
                                            x31.m8107b(abstractC11039g112);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            abstractC11039g11 = IK1.m3465M(x31);
                        }
                    }
                    parent$ui = parent$ui.getParent$ui();
                }
            }
            m3494s0 = m3494s0.m9509w();
            parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
        }
        C11612jb0 c11612jb02 = (C11612jb0) abstractC11039g11;
        if ((c11612jb02 != null && AbstractC10379bz0.m10859k(c11612jb02.m31631v0(), c11612jb0.m31631v0())) || (m31631v0 = c11612jb0.m31631v0()) == null) {
            return null;
        }
        int i5 = 5;
        if (i != 5) {
            i5 = 6;
            if (i != 6) {
                i5 = 3;
                if (i != 3) {
                    i5 = 4;
                    if (i != 4) {
                        if (i == 1) {
                            i3 = 2;
                        } else if (i != 2) {
                            throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                        }
                        if (m31631v0.f58992a.mo30045a() > 0 || !m31631v0.f58992a.mo30047c() || !m31631v0.isAttached()) {
                            return function1.invoke(C13538vL0.f58991d);
                        }
                        int mo30049e = m31631v0.m35119s0(i3) ? m31631v0.f58992a.mo30049e() : m31631v0.f58992a.mo30048d();
                        YE1 ye1 = new YE1();
                        C13893xZ1 c13893xZ1 = m31631v0.f58993b;
                        c13893xZ1.getClass();
                        C12886rL0 c12886rL0 = new C12886rL0(mo30049e, mo30049e);
                        ((X31) c13893xZ1.f60442b).m8107b(c12886rL0);
                        ye1.f18428a = c12886rL0;
                        int mo30046b = m31631v0.f58992a.mo30046b() * 2;
                        int mo30045a = m31631v0.f58992a.mo30045a();
                        if (mo30046b > mo30045a) {
                            mo30046b = mo30045a;
                        }
                        while (obj == null && m31631v0.m35118r0((C12886rL0) ye1.f18428a, i3) && i2 < mo30046b) {
                            C12886rL0 c12886rL02 = (C12886rL0) ye1.f18428a;
                            int i6 = c12886rL02.f56078a;
                            int i7 = c12886rL02.f56079b;
                            if (m31631v0.m35119s0(i3)) {
                                i7++;
                            } else {
                                i6--;
                            }
                            C13893xZ1 c13893xZ12 = m31631v0.f58993b;
                            c13893xZ12.getClass();
                            C12886rL0 c12886rL03 = new C12886rL0(i6, i7);
                            ((X31) c13893xZ12.f60442b).m8107b(c12886rL03);
                            ((X31) m31631v0.f58993b.f60442b).m8115k((C12886rL0) ye1.f18428a);
                            ye1.f18428a = c12886rL03;
                            i2++;
                            IK1.m3494s0(m31631v0).m9498l();
                            obj = function1.invoke(new C13375uL0(m31631v0, ye1, i3));
                        }
                        ((X31) m31631v0.f58993b.f60442b).m8115k((C12886rL0) ye1.f18428a);
                        IK1.m3494s0(m31631v0).m9498l();
                        return obj;
                    }
                }
            }
        }
        i3 = i5;
        if (m31631v0.f58992a.mo30045a() > 0) {
        }
        return function1.invoke(C13538vL0.f58991d);
    }

    /* renamed from: Z */
    public static void m36022Z(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = hasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    /* renamed from: a0 */
    public static final int m36023a0(long j) {
        float[] fArr = C1067Pz.f12088a;
        return (int) (C8604zz.m36407a(j, C1067Pz.f12092e) >>> 32);
    }

    /* renamed from: b0 */
    public static void m36024b0(CheckableImageButton checkableImageButton, CharSequence charSequence) {
        if (!checkableImageButton.isFocusable()) {
            charSequence = null;
        }
        checkableImageButton.setTooltipText(charSequence);
    }

    /* renamed from: c0 */
    public static final KU1 m36025c0(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        AbstractC11967lk2 mo6344v0 = abstractC13206tI0.mo6344v0();
        if (mo6344v0 instanceof W80) {
            return ((W80) mo6344v0).f16749c;
        }
        if (mo6344v0 instanceof KU1) {
            return (KU1) mo6344v0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0179  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long m36026d(float r21, float r22, float r23, float r24, p000.AbstractC0934Nz r25) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC14007yB2.m36026d(float, float, float, float, Nz):long");
    }

    /* renamed from: d0 */
    public static Class m36027d0(Class cls) {
        return cls == Integer.TYPE ? Integer.class : cls == Float.TYPE ? Float.class : cls == Byte.TYPE ? Byte.class : cls == Double.TYPE ? Double.class : cls == Long.TYPE ? Long.class : cls == Character.TYPE ? Character.class : cls == Boolean.TYPE ? Boolean.class : cls == Short.TYPE ? Short.class : cls == Void.TYPE ? Void.class : cls;
    }

    /* renamed from: e */
    public static final long m36028e(int i) {
        long j = i << 32;
        int i2 = C8604zz.f62155h;
        return j;
    }

    /* renamed from: f */
    public static final long m36029f(long j) {
        long j2 = j << 32;
        int i = C8604zz.f62155h;
        return j2;
    }

    /* renamed from: g */
    public static long m36030g(int i, int i2, int i3) {
        return m36028e(((i & 255) << 16) | (-16777216) | ((i2 & 255) << 8) | (i3 & 255));
    }

    /* renamed from: h */
    public static final void m36031h(XN0 xn0, Function1 function1, InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1868327245);
        int i2 = (c6548fC.m29353h(xn0) ? 4 : 2) | i | (c6548fC.m29353h(function1) ? 32 : 16) | (c6548fC.m29353h(interfaceC13254te0) ? 256 : 128);
        if ((i2 & 147) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            boolean m29353h = ((i2 & 112) == 32) | c6548fC.m29353h(xn0) | ((i2 & 896) == 256);
            Object m29325L = c6548fC.m29325L();
            if (m29353h || m29325L == C1472WB.f16785a) {
                m29325L = new C1991c3(xn0, function1, interfaceC13254te0, 0);
                c6548fC.m29358j0(m29325L);
            }
            AbstractC9028Gz0.m2877e(xn0, (Function1) m29325L, c6548fC);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C6406d3(xn0, function1, interfaceC13254te0, i, 0);
        }
    }

    /* renamed from: i */
    public static final long m36032i(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long m36033j(float r17, float r18, float r19, float r20, p000.AbstractC0934Nz r21) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC14007yB2.m36033j(float, float, float, float, Nz):long");
    }

    /* renamed from: k */
    public static void m36034k(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* renamed from: l */
    public static final void m36035l(long j) {
        N92[] n92Arr = M92.f9202b;
        if ((j & 1095216660480L) == 0) {
            AbstractC13471uw0.m35010a("Cannot perform operation for Unspecified type.");
        }
    }

    /* renamed from: m */
    public static final long m36036m(long j, long j2) {
        float f;
        float f2;
        long m36407a = C8604zz.m36407a(j, C8604zz.m36412f(j2));
        float m36410d = C8604zz.m36410d(j2);
        float m36410d2 = C8604zz.m36410d(m36407a);
        float f3 = 1.0f - m36410d2;
        float f4 = (m36410d * f3) + m36410d2;
        float m36414h = C8604zz.m36414h(m36407a);
        float m36414h2 = C8604zz.m36414h(j2);
        float f5 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (f4 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = 0.0f;
        } else {
            f = (((m36414h2 * m36410d) * f3) + (m36414h * m36410d2)) / f4;
        }
        float m36413g = C8604zz.m36413g(m36407a);
        float m36413g2 = C8604zz.m36413g(j2);
        if (f4 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f2 = 0.0f;
        } else {
            f2 = (((m36413g2 * m36410d) * f3) + (m36413g * m36410d2)) / f4;
        }
        float m36411e = C8604zz.m36411e(m36407a);
        float m36411e2 = C8604zz.m36411e(j2);
        if (f4 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f5 = (((m36411e2 * m36410d) * f3) + (m36411e * m36410d2)) / f4;
        }
        return m36033j(f, f2, f5, f4, C8604zz.m36412f(j2));
    }

    /* renamed from: n */
    public static final Collection m36037n(Collection collection, Collection collection2) {
        AbstractC10379bz0.m10865q(collection2, "collection");
        if (collection2.isEmpty()) {
            return collection;
        }
        if (collection == null) {
            return collection2;
        }
        if (collection instanceof LinkedHashSet) {
            ((LinkedHashSet) collection).addAll(collection2);
            return collection;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        linkedHashSet.addAll(collection2);
        return linkedHashSet;
    }

    /* renamed from: o */
    public static ImageView.ScaleType m36038o(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 5 ? i != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    /* renamed from: p */
    public static final long m36039p(AbstractC9917Xk1 abstractC9917Xk1) {
        return C10987fk0.m29578m0(((C9217Kl1) abstractC9917Xk1.f17952d.f49899d).m4181h() * abstractC9917Xk1.m8260o()) + (((C9271Ll1) abstractC9917Xk1.f17952d.f49898c).m4510h() * abstractC9917Xk1.m8260o());
    }

    /* renamed from: q */
    public static void m36040q(I00 i00, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "serializer");
        if (interfaceC14014yF0.getDescriptor().mo107c()) {
            i00.mo3405v(interfaceC14014yF0, obj);
        } else if (obj == null) {
            i00.mo3404u();
        } else {
            i00.mo3405v(interfaceC14014yF0, obj);
        }
    }

    /* renamed from: r */
    public static boolean m36041r(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* renamed from: s */
    public static final C10590dF1 m36042s(Annotation[] annotationArr, C9576Rc0 c9576Rc0) {
        Annotation annotation;
        AbstractC10379bz0.m10865q(annotationArr, "<this>");
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        int length = annotationArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                annotation = null;
                break;
            }
            annotation = annotationArr[i];
            if (AbstractC10379bz0.m10859k(AbstractC10426cF1.m11011a(AbstractC13019s81.m34065H(AbstractC13019s81.m34059B(annotation))).m32095a(), c9576Rc0)) {
                break;
            }
            i++;
        }
        if (annotation != null) {
            return new C10590dF1(annotation);
        }
        return null;
    }

    /* renamed from: t */
    public static final ArrayList m36043t(Annotation[] annotationArr) {
        AbstractC10379bz0.m10865q(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new C10590dF1(annotation));
        }
        return arrayList;
    }

    /* renamed from: u */
    public static final long m36044u(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    /* renamed from: v */
    public static C8533yt m36045v(InterfaceC8396wt interfaceC8396wt) {
        C8265ut c8265ut = new C8265ut();
        c8265ut.f58692c = new HH1();
        C8533yt c8533yt = new C8533yt(c8265ut);
        c8265ut.f58691b = c8533yt;
        c8265ut.f58690a = interfaceC8396wt.getClass();
        try {
            Object attachCompleter = interfaceC8396wt.attachCompleter(c8265ut);
            if (attachCompleter == null) {
                return c8533yt;
            }
            c8265ut.f58690a = attachCompleter;
            return c8533yt;
        } catch (Exception e) {
            c8533yt.f61474b.setException(e);
            return c8533yt;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public static final XD0 m36046w(InterfaceC11728kE0 interfaceC11728kE0) {
        InterfaceC6464dx interfaceC6464dx;
        if (interfaceC11728kE0 instanceof XD0) {
            return (XD0) interfaceC11728kE0;
        }
        if (!(interfaceC11728kE0 instanceof CF0)) {
            throw new C12554pI0("Cannot calculate JVM erasure for type: " + interfaceC11728kE0);
        }
        HF1 hf1 = ((DF0) ((CF0) interfaceC11728kE0)).f2539b;
        InterfaceC12711qF0 interfaceC12711qF0 = DF0.f2537d[0];
        Object invoke = hf1.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        List list = (List) invoke;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC14176zF0 interfaceC14176zF0 = (InterfaceC14176zF0) next;
            AbstractC10379bz0.m10863o(interfaceC14176zF0, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            InterfaceC8602zx mo1043c = ((BF0) interfaceC14176zF0).f928a.mo362r0().mo1043c();
            interfaceC6464dx = mo1043c instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo1043c : null;
            if (interfaceC6464dx != null && interfaceC6464dx.mo4957b() != EnumC7707mx.f52834b && interfaceC6464dx.mo4957b() != EnumC7707mx.f52837e) {
                interfaceC6464dx = next;
                break;
            }
        }
        InterfaceC14176zF0 interfaceC14176zF02 = (InterfaceC14176zF0) interfaceC6464dx;
        if (interfaceC14176zF02 == null) {
            interfaceC14176zF02 = (InterfaceC14176zF0) AbstractC8207tz.m34797S0(list);
        }
        return interfaceC14176zF02 != null ? m36047x(interfaceC14176zF02) : IF1.f6249a.mo3768b(Object.class);
    }

    /* renamed from: x */
    public static final XD0 m36047x(InterfaceC14176zF0 interfaceC14176zF0) {
        InterfaceC11728kE0 mo492f = interfaceC14176zF0.mo492f();
        if (mo492f != null) {
            return m36046w(mo492f);
        }
        throw new C12554pI0("Cannot calculate JVM erasure for type: " + interfaceC14176zF0);
    }

    /* renamed from: y */
    public static float m36048y(MotionEvent motionEvent, boolean z) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        int actionIndex = motionEvent.getActionMasked() == 6 ? motionEvent.getActionIndex() : -1;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            int i = pointerCount - 1;
            if (i == actionIndex) {
                i = pointerCount - 2;
            }
            return motionEvent.getX(i);
        }
        int pointerCount2 = motionEvent.getPointerCount();
        float f = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < pointerCount2; i3++) {
            if (i3 != actionIndex) {
                i2++;
                f = motionEvent.getX(i3) + f;
            }
        }
        return f / i2;
    }

    /* renamed from: z */
    public static float m36049z(MotionEvent motionEvent, boolean z) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        int actionIndex = motionEvent.getActionMasked() == 6 ? motionEvent.getActionIndex() : -1;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            int i = pointerCount - 1;
            if (i == actionIndex) {
                i = pointerCount - 2;
            }
            return motionEvent.getY(i);
        }
        int pointerCount2 = motionEvent.getPointerCount();
        float f = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < pointerCount2; i3++) {
            if (i3 != actionIndex) {
                i2++;
                f = motionEvent.getY(i3) + f;
            }
        }
        return f / i2;
    }

    @Override // p000.Mo2
    /* renamed from: a */
    public void mo4824a() {
    }

    @Override // p000.Mo2
    /* renamed from: b */
    public void mo4825b() {
    }
}
