package p000;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import com.ironsource.C3597R5;
import com.unity3d.services.UnityAdsConstants;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: Ga2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC8978Ga2 {

    /* renamed from: a */
    public static final C8352wB f5094a = new C8352wB(new C0307Eg(22), false, 106298918);

    /* renamed from: b */
    public static final C8352wB f5095b = new C8352wB(new C0307Eg(23), false, -1234529136);

    /* renamed from: c */
    public static final C8352wB f5096c = new C8352wB(new C0307Eg(24), false, -1514870494);

    /* renamed from: d */
    public static final C13642vy2 f5097d = new C13642vy2(new C0496HT(24));

    /* renamed from: e */
    public static final StackTraceElement[] f5098e = new StackTraceElement[0];

    /* renamed from: f */
    public static final C7894pV f5099f;

    /* renamed from: g */
    public static final C7894pV f5100g;

    /* renamed from: h */
    public static long[] f5101h;

    /* renamed from: i */
    public static long[] f5102i;

    /* renamed from: j */
    public static long[] f5103j;

    /* renamed from: k */
    public static boolean f5104k;

    static {
        int i = 2;
        f5099f = new C7894pV("NONE", i);
        f5100g = new C7894pV("PENDING", i);
    }

    /* renamed from: A */
    public static C7455jC m2668A(View view) {
        if (view.getBackground() instanceof C7455jC) {
            Drawable background = view.getBackground();
            AbstractC10379bz0.m10863o(background, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable");
            return (C7455jC) background;
        }
        Context context = view.getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        Drawable background2 = view.getBackground();
        C12994s00 c12994s00 = C12994s00.f56619a;
        C7455jC c7455jC = new C7455jC(context, background2, c12994s00, null, null, null, null, c12994s00, null, null, null);
        view.setBackground(c7455jC);
        return c7455jC;
    }

    /* renamed from: B */
    public static C13753wh1 m2669B(View view) {
        C7455jC m2668A = m2668A(view);
        C13753wh1 c13753wh1 = m2668A.f49872i;
        if (c13753wh1 != null) {
            return c13753wh1;
        }
        C0316Ep c0316Ep = AbstractC1676ZI.m8942u() ? m2668A.f49874k : m2723z(view).f596y;
        Context context = view.getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        C13916xh1 c13916xh1 = EnumC14078yh1.f61338a;
        C13753wh1 c13753wh12 = new C13753wh1(context, c0316Ep);
        view.setBackground(new C7455jC(m2668A.f49864a, m2668A.f49865b, m2668A.f49866c, m2668A.f49867d, m2668A.f49868e, m2668A.f49869f, m2668A.f49870g, m2668A.f49871h, c13753wh12, m2668A.f49873j, m2668A.f49874k));
        return c13753wh12;
    }

    /* renamed from: C */
    public static final C12352o41 m2670C(AbstractC13206tI0 abstractC13206tI0) {
        String str;
        InterfaceC0569Id mo4982Q = abstractC13206tI0.getAnnotations().mo4982Q(FZ1.f4363r);
        if (mo4982Q != null) {
            Object m34815k1 = AbstractC8207tz.m34815k1(mo4982Q.mo2125a().values());
            C13651w12 c13651w12 = m34815k1 instanceof C13651w12 ? (C13651w12) m34815k1 : null;
            if (c13651w12 != null && (str = (String) c13651w12.f7786a) != null) {
                if (!C12352o41.m32909f(str)) {
                    str = null;
                }
                if (str != null) {
                    return C12352o41.m32908e(str);
                }
            }
        }
        return null;
    }

    /* renamed from: D */
    public static String m2671D(String str, Object... objArr) {
        int indexOf;
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i = 0;
        int i2 = 0;
        while (i < objArr.length && (indexOf = str.indexOf("%s", i2)) != -1) {
            sb.append(str.substring(i2, indexOf));
            sb.append(objArr[i]);
            i2 = indexOf + 2;
            i++;
        }
        sb.append(str.substring(i2));
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i3 = i + 1; i3 < objArr.length; i3++) {
                sb.append(", ");
                sb.append(objArr[i3]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* renamed from: E */
    public static final Integer m2672E(View view) {
        if (AbstractC1676ZI.m8942u()) {
            C7455jC m2673F = m2673F(view);
            C8324vl c8324vl = m2673F != null ? m2673F.f49868e : null;
            if (c8324vl != null) {
                return Integer.valueOf(c8324vl.f59315h);
            }
        } else {
            C7455jC m2673F2 = m2673F(view);
            C0058As c0058As = m2673F2 != null ? m2673F2.f49867d : null;
            if (c0058As != null) {
                return Integer.valueOf(c0058As.f593v);
            }
        }
        return null;
    }

    /* renamed from: F */
    public static C7455jC m2673F(View view) {
        Drawable background = view.getBackground();
        if (background instanceof C7455jC) {
            return (C7455jC) background;
        }
        return null;
    }

    /* renamed from: G */
    public static final List m2674G(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        m2682V(abstractC13206tI0);
        int m2716s = m2716s(abstractC13206tI0);
        if (m2716s == 0) {
            return C12994s00.f56619a;
        }
        List subList = abstractC13206tI0.mo360l0().subList(0, m2716s);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(subList, 10));
        Iterator it = subList.iterator();
        while (it.hasNext()) {
            arrayList.add(((Ig2) it.next()).mo3231b());
        }
        return arrayList;
    }

    /* renamed from: I */
    public static final AbstractC11135gf0 m2675I(InterfaceC8602zx interfaceC8602zx) {
        if (!(interfaceC8602zx instanceof InterfaceC6464dx) || !AbstractC11247hI0.m30001J(interfaceC8602zx)) {
            return null;
        }
        C9630Sc0 m3547h = AbstractC0557IR.m3547h(interfaceC8602zx);
        if (!m3547h.m6761d() || m3547h.m6760c()) {
            return null;
        }
        C11461if0 c11461if0 = C11461if0.f47226c;
        C9576Rc0 m6439b = m3547h.m6763g().m6439b();
        String m32911b = m3547h.m6762f().m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        c11461if0.getClass();
        C11298hf0 m30351a = c11461if0.m30351a(m6439b, m32911b);
        if (m30351a != null) {
            return m30351a.f46428a;
        }
        return null;
    }

    /* renamed from: K */
    public static float m2676K(Float f, Float f2) {
        float floatValue = (f != null ? f.floatValue() : 0.0f) - (f2 != null ? f2.floatValue() : 0.0f);
        return floatValue < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : floatValue;
    }

    /* renamed from: L */
    public static float m2677L(int i, String[] strArr) {
        float parseFloat = Float.parseFloat(strArr[i]);
        if (parseFloat >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    /* renamed from: Q */
    public static final AbstractC13206tI0 m2678Q(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        m2682V(abstractC13206tI0);
        if (abstractC13206tI0.getAnnotations().mo4982Q(FZ1.f4361p) == null) {
            return null;
        }
        return ((Ig2) abstractC13206tI0.mo360l0().get(m2716s(abstractC13206tI0))).mo3231b();
    }

    /* renamed from: T */
    public static final List m2680T(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        m2682V(abstractC13206tI0);
        List mo360l0 = abstractC13206tI0.mo360l0();
        return mo360l0.subList(((!m2682V(abstractC13206tI0) || abstractC13206tI0.getAnnotations().mo4982Q(FZ1.f4361p) == null) ? 0 : 1) + m2716s(abstractC13206tI0), mo360l0.size() - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: U */
    public static final boolean m2681U(AbstractC13852xF0 abstractC13852xF0) {
        if (abstractC13852xF0 instanceof NE0) {
            Field m4014I = AbstractC0677K8.m4014I(abstractC13852xF0);
            if (!(m4014I != null ? m4014I.isAccessible() : true)) {
                return false;
            }
            Method m4015J = AbstractC0677K8.m4015J(abstractC13852xF0.getGetter());
            if (!(m4015J != null ? m4015J.isAccessible() : true)) {
                return false;
            }
            Method m4015J2 = AbstractC0677K8.m4015J(((NE0) abstractC13852xF0).getSetter());
            if (!(m4015J2 != null ? m4015J2.isAccessible() : true)) {
                return false;
            }
        } else {
            Field m4014I2 = AbstractC0677K8.m4014I(abstractC13852xF0);
            if (!(m4014I2 != null ? m4014I2.isAccessible() : true)) {
                return false;
            }
            Method m4015J3 = AbstractC0677K8.m4015J(abstractC13852xF0.getGetter());
            if (!(m4015J3 != null ? m4015J3.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: V */
    public static final boolean m2682V(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        if (mo1043c == null) {
            return false;
        }
        AbstractC11135gf0 m2675I = m2675I(mo1043c);
        return AbstractC10379bz0.m10859k(m2675I, C10482cf0.f22695c) || AbstractC10379bz0.m10859k(m2675I, C10972ff0.f45096c);
    }

    /* renamed from: X */
    public static boolean m2683X(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    /* renamed from: Z */
    public static final boolean m2684Z(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        return AbstractC10379bz0.m10859k(mo1043c != null ? m2675I(mo1043c) : null, C10972ff0.f45096c);
    }

    /* renamed from: a */
    public static final void m2685a(C12694q82 c12694q82, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(2080741862);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(c12694q82) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 32 : 16;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            AbstractC1676ZI.m8922a(c12694q82, c8352wB, c6548fC, i2 & 126);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0143CA(c12694q82, c8352wB, i, 1);
        }
    }

    /* renamed from: b */
    public static C6432dR m2686b() {
        return new C6432dR(1.0f, 1.0f);
    }

    /* renamed from: b0 */
    public static PB0 m2687b0(C12541pC0 c12541pC0) {
        boolean z;
        try {
            try {
                c12541pC0.peek();
                z = false;
            } catch (EOFException e) {
                e = e;
                z = true;
            }
            try {
                return (PB0) Xf2.f17865z.read(c12541pC0);
            } catch (EOFException e2) {
                e = e2;
                if (z) {
                    return C10418cC0.f22312a;
                }
                throw new JsonSyntaxException(e);
            }
        } catch (MalformedJsonException e3) {
            throw new JsonSyntaxException(e3);
        } catch (IOException e4) {
            throw new JsonIOException(e4);
        } catch (NumberFormatException e5) {
            throw new JsonSyntaxException(e5);
        }
    }

    /* renamed from: c */
    public static final void m2688c(InterfaceC13254te0 interfaceC13254te0, InterfaceC11202h11 interfaceC11202h11, SL0 sl0, GL0 gl0, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1055276397);
        int i2 = (c6548fC.m29353h(interfaceC13254te0) ? 4 : 2) | i | (c6548fC.m29349f(interfaceC11202h11) ? 32 : 16) | (c6548fC.m29349f(sl0) ? 256 : 128) | (c6548fC.m29349f(gl0) ? 2048 : 1024);
        if (c6548fC.m29327O(i2 & 1, (i2 & 1171) != 1170)) {
            AbstractC13032sC2.m34177c(FB1.m2174x0(-933153643, new FL0(sl0, interfaceC11202h11, gl0, AbstractC11621je0.m31653N(interfaceC13254te0, c6548fC), 0), c6548fC), c6548fC, 6);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C2041cn(interfaceC13254te0, interfaceC11202h11, sl0, gl0, i);
        }
    }

    /* renamed from: c0 */
    public static final void m2689c0(View view) {
        if (view.getBackground() instanceof C7455jC) {
            Drawable background = view.getBackground();
            AbstractC10379bz0.m10863o(background, "null cannot be cast to non-null type com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable");
            view.setBackground(((C7455jC) background).f49865b);
        }
    }

    /* renamed from: d */
    public static final C11037g02 m2690d(Object obj) {
        if (obj == null) {
            obj = Y51.f18240g;
        }
        return new C11037g02(obj);
    }

    /* renamed from: d0 */
    public static int m2691d0(Context context, int i, int i2) {
        TypedValue m4026f0 = AbstractC0677K8.m4026f0(i, context);
        return (m4026f0 == null || m4026f0.type != 16) ? i2 : m4026f0.data;
    }

    /* renamed from: e */
    public static final void m2692e(String str, InterfaceC10978fh0 interfaceC10978fh0, E92 e92, int i, InterfaceC1537XB interfaceC1537XB, int i2, int i3) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-192911377);
        int i4 = (c6548fC.m29349f(str) ? 4 : 2) | i2 | 48 | (c6548fC.m29349f(e92) ? 256 : 128);
        int i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= c6548fC.m29345d(i) ? 2048 : 1024;
        }
        if ((i4 & 1171) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            c6548fC.m29332T();
            if ((i2 & 1) == 0 || c6548fC.m29376y()) {
                interfaceC10978fh0 = C10652dh0.f43526a;
                if (i5 != 0) {
                    i = Integer.MAX_VALUE;
                }
            } else {
                c6548fC.m29330R();
            }
            c6548fC.m29368q();
            T82 t82 = T82.f14500b;
            c6548fC.m29338Z(-1115894518);
            c6548fC.m29338Z(1886828752);
            if (!(c6548fC.f44765a instanceof C8453xh)) {
                AbstractC12937rh0.m33894B();
                throw null;
            }
            c6548fC.m29335W();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(new C7684ma((InterfaceC13254te0) t82, 12));
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, str, C11089gK1.f45522J);
            C90.m1074Z(c6548fC, interfaceC10978fh0, C11089gK1.f45523K);
            C90.m1074Z(c6548fC, e92, C11089gK1.f45524L);
            C11089gK1 c11089gK1 = C11089gK1.f45525M;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(i))) {
                c6548fC.m29358j0(Integer.valueOf(i));
                c6548fC.m29341b(Integer.valueOf(i), c11089gK1);
            }
            c6548fC.m29367p(true);
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
        }
        InterfaceC10978fh0 interfaceC10978fh02 = interfaceC10978fh0;
        int i6 = i;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12478or0(str, interfaceC10978fh02, e92, i6, i2, i3);
        }
    }

    /* renamed from: e0 */
    public static TimeInterpolator m2693e0(Context context, int i, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String valueOf = String.valueOf(typedValue.string);
        if (!m2683X(valueOf, "cubic-bezier") && !m2683X(valueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (m2683X(valueOf, "cubic-bezier")) {
            String[] split = valueOf.substring(13, valueOf.length() - 1).split(",");
            if (split.length == 4) {
                return new PathInterpolator(m2677L(0, split), m2677L(1, split), m2677L(2, split), m2677L(3, split));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + split.length);
        }
        if (!m2683X(valueOf, "path")) {
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(valueOf));
        }
        String substring = valueOf.substring(5, valueOf.length() - 1);
        Path path = new Path();
        try {
            C9273Lm1.m4514b(AbstractC6490eM.m29096x(substring), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e) {
            throw new RuntimeException("Error in parsing ".concat(substring), e);
        }
    }

    /* renamed from: f */
    public static final boolean m2694f(F92 f92) {
        C8737Bo1 c8737Bo1;
        C9817Vo1 c9817Vo1 = f92.f4062c;
        C10382c00 c10382c00 = (c9817Vo1 == null || (c8737Bo1 = c9817Vo1.f16492b) == null) ? null : new C10382c00(c8737Bo1.f1302b);
        boolean z = false;
        if (c10382c00 != null && c10382c00.f22207a == 1) {
            z = true;
        }
        return !z;
    }

    /* renamed from: f0 */
    public static final Collection m2695f0(Collection collection, Function1 function1) {
        AbstractC10379bz0.m10865q(collection, "<this>");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        int i = C14049yW1.f61227c;
        C14049yW1 m8935n = AbstractC1676ZI.m8935n();
        while (!linkedList.isEmpty()) {
            Object m34795Q0 = AbstractC8207tz.m34795Q0(linkedList);
            int i2 = C14049yW1.f61227c;
            C14049yW1 m8935n2 = AbstractC1676ZI.m8935n();
            ArrayList m280g = C8673Aj1.m280g(m34795Q0, linkedList, function1, new C0463H(m8935n2, 24));
            if (m280g.size() == 1 && m8935n2.isEmpty()) {
                Object m34813i1 = AbstractC8207tz.m34813i1(m280g);
                AbstractC10379bz0.m10864p(m34813i1, "single(...)");
                m8935n.add(m34813i1);
            } else {
                Object m288s = C8673Aj1.m288s(m280g, function1);
                InterfaceC7564kt interfaceC7564kt = (InterfaceC7564kt) function1.invoke(m288s);
                Iterator it = m280g.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    AbstractC10379bz0.m10862n(next);
                    if (!C8673Aj1.m283k(interfaceC7564kt, (InterfaceC7564kt) function1.invoke(next))) {
                        m8935n2.add(next);
                    }
                }
                if (!m8935n2.isEmpty()) {
                    m8935n.addAll(m8935n2);
                }
                m8935n.add(m288s);
            }
        }
        return m8935n;
    }

    /* renamed from: g */
    public static void m2696g(C11602jW1 c11602jW1, List list, C0752LC c0752lc) {
        List list2 = list;
        if (list2.isEmpty()) {
            return;
        }
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            int m31564c = c11602jW1.m31564c((C1009P7) list.get(i));
            int m31554N = c11602jW1.m31554N(c11602jW1.m31578r(m31564c), c11602jW1.f50045b);
            Object obj = m31554N < c11602jW1.m31568g(c11602jW1.m31578r(m31564c + 1), c11602jW1.f50045b) ? c11602jW1.f50046c[c11602jW1.m31569h(m31554N)] : C1472WB.f16785a;
            ND1 nd1 = obj instanceof ND1 ? (ND1) obj : null;
            if (nd1 != null) {
                nd1.f9982a = c0752lc;
            }
        }
    }

    /* renamed from: g0 */
    public static final void m2697g0(C11923lU0 c11923lU0, boolean z) {
        Context context = c11923lU0.getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        S92 s92 = (S92) context;
        EventDispatcher m4412z = LV1.m4412z(s92, c11923lU0.getId());
        if (m4412z != null) {
            m4412z.mo85g(new C9201Kd1(s92.f13720b, c11923lU0.getId(), 0, z));
        }
    }

    /* renamed from: h */
    public static final C7473jU m2698h(KU1 ku1, InterfaceC0063Ax interfaceC0063Ax, int i) {
        if (interfaceC0063Ax == null || X10.m8104f(interfaceC0063Ax)) {
            return null;
        }
        int size = interfaceC0063Ax.mo394i().size() + i;
        if (interfaceC0063Ax.mo395r()) {
            List subList = ku1.mo360l0().subList(i, size);
            InterfaceC7602lM mo521f = interfaceC0063Ax.mo521f();
            return new C7473jU(interfaceC0063Ax, subList, m2698h(ku1, mo521f instanceof InterfaceC0063Ax ? (InterfaceC0063Ax) mo521f : null, size));
        }
        if (size != ku1.mo360l0().size()) {
            AbstractC0420GR.m2612n(interfaceC0063Ax);
        }
        return new C7473jU(interfaceC0063Ax, ku1.mo360l0().subList(i, ku1.mo360l0().size()), (C7473jU) null);
    }

    /* renamed from: h0 */
    public static final void m2699h0(View view, Integer num) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if ((num == null || num.intValue() == 0) && !(view.getBackground() instanceof C7455jC)) {
            return;
        }
        if (!AbstractC1676ZI.m8942u()) {
            C0058As m2723z = m2723z(view);
            m2723z.f593v = num != null ? num.intValue() : 0;
            m2723z.invalidateSelf();
            return;
        }
        C8324vl m2721x = m2721x(view);
        int intValue = num != null ? num.intValue() : 0;
        if (m2721x.f59315h != intValue) {
            m2721x.f59315h = intValue;
            m2721x.f59319l.setColor(intValue);
            m2721x.invalidateSelf();
        }
    }

    /* renamed from: i0 */
    public static final void m2700i0(TC1 tc1, ArrayList arrayList) {
        AbstractC10379bz0.m10865q(tc1, AdaptyUiEventListener.VIEW);
        if (!AbstractC1676ZI.m8942u()) {
            C0058As m2723z = m2723z(tc1);
            m2723z.f594w = arrayList;
            m2723z.invalidateSelf();
        } else {
            C8324vl m2721x = m2721x(tc1);
            if (AbstractC10379bz0.m10859k(m2721x.f59318k, arrayList)) {
                return;
            }
            m2721x.f59318k = arrayList;
            m2721x.invalidateSelf();
        }
    }

    /* renamed from: j0 */
    public static final void m2701j0(View view, EnumC10453cT0 enumC10453cT0, Integer num) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(enumC10453cT0, "edge");
        if (AbstractC1676ZI.m8942u()) {
            C8461xp m2722y = m2722y(view);
            Integer[] numArr = m2722y.f60624f;
            if (numArr == null) {
                numArr = new Integer[EnumC10453cT0.values().length];
            }
            m2722y.f60624f = numArr;
            numArr[enumC10453cT0.ordinal()] = num;
            m2722y.f60631m = true;
            m2722y.invalidateSelf();
            return;
        }
        C0058As m2723z = m2723z(view);
        int mo6036a = enumC10453cT0.mo6036a();
        float intValue = num == null ? Float.NaN : num.intValue() & 16777215;
        float intValue2 = num != null ? num.intValue() >>> 24 : Float.NaN;
        if (m2723z.f573b == null) {
            m2723z.f573b = new OX1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if (!LV1.m4407u(m2723z.f573b.f10932b[mo6036a], intValue)) {
            m2723z.f573b.m5260b(intValue, mo6036a);
            m2723z.invalidateSelf();
        }
        if (m2723z.f574c == null) {
            m2723z.f574c = new OX1(255.0f);
        }
        if (!LV1.m4407u(m2723z.f574c.f10932b[mo6036a], intValue2)) {
            m2723z.f574c.m5260b(intValue2, mo6036a);
            m2723z.invalidateSelf();
        }
        m2723z.f591t = true;
    }

    /* renamed from: k */
    public static void m2702k(Boolean bool) {
        if (!bool.booleanValue()) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: k0 */
    public static final void m2703k0(View view, EnumC0252Dp enumC0252Dp, C11257hN0 c11257hN0) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(enumC0252Dp, "corner");
        C7455jC m2668A = m2668A(view);
        C8461xp c8461xp = m2668A.f49869f;
        C0316Ep c0316Ep = m2668A.f49874k;
        if (c0316Ep == null) {
            c0316Ep = new C0316Ep();
        }
        m2668A.f49874k = c0316Ep;
        c0316Ep.m2012e(enumC0252Dp, c11257hN0);
        if (AbstractC1676ZI.m8942u()) {
            if (view instanceof ImageView) {
                m2721x(view);
            }
            C8324vl c8324vl = m2668A.f49868e;
            if (c8324vl != null) {
                c8324vl.f59309b = m2668A.f49874k;
            }
            if (c8461xp != null) {
                c8461xp.f60621c = m2668A.f49874k;
            }
            if (c8324vl != null) {
                c8324vl.invalidateSelf();
            }
            if (c8461xp != null) {
                c8461xp.invalidateSelf();
            }
        } else {
            C0058As m2723z = m2723z(view);
            C0316Ep c0316Ep2 = m2723z.f596y;
            if (!Objects.equals(c11257hN0, c0316Ep2.m2009b(enumC0252Dp))) {
                c0316Ep2.m2012e(enumC0252Dp, c11257hN0);
                m2723z.f591t = true;
                m2723z.invalidateSelf();
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            List list = m2668A.f49866c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof C9263Lh1) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C9263Lh1) it.next()).f8824f = m2668A.f49874k;
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            List list2 = m2668A.f49871h;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof C9508Pw0) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((C9508Pw0) it2.next()).f12055h = m2668A.f49874k;
            }
        }
        C13753wh1 c13753wh1 = m2668A.f49872i;
        if (c13753wh1 != null) {
            c13753wh1.f59881b = m2668A.f49874k;
        }
        m2668A.invalidateSelf();
    }

    /* renamed from: l */
    public static void m2704l(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: l0 */
    public static final void m2705l0(View view, EnumC0452Gp enumC0452Gp) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (AbstractC1676ZI.m8942u()) {
            C8461xp m2722y = m2722y(view);
            m2722y.f60623e.setValue(m2722y, C8461xp.f60618z[0], enumC0452Gp);
            return;
        }
        C0058As m2723z = m2723z(view);
        if (m2723z.f575d != enumC0452Gp) {
            m2723z.f575d = enumC0452Gp;
            m2723z.f591t = true;
            m2723z.invalidateSelf();
        }
    }

    /* renamed from: m */
    public static void m2706m(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(m2671D(str, objArr));
        }
    }

    /* renamed from: m0 */
    public static final void m2707m0(View view, EnumC10453cT0 enumC10453cT0, Float f) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(enumC10453cT0, "edge");
        C7455jC m2668A = m2668A(view);
        C8461xp c8461xp = m2668A.f49869f;
        C13132sr2 c13132sr2 = m2668A.f49873j;
        if (c13132sr2 == null) {
            c13132sr2 = new C13132sr2(8);
        }
        m2668A.f49873j = c13132sr2;
        ((Float[]) c13132sr2.f57279b)[enumC10453cT0.ordinal()] = f;
        if (AbstractC1676ZI.m8942u()) {
            C8461xp m2722y = m2722y(view);
            int mo6036a = enumC10453cT0.mo6036a();
            float m34703X = AbstractC13263th0.m34703X(f.floatValue());
            OX1 ox1 = m2722y.f60620b;
            Float valueOf = ox1 != null ? Float.valueOf(ox1.f10932b[mo6036a]) : null;
            if (!(valueOf == null ? false : LV1.m4407u(valueOf.floatValue(), m34703X))) {
                if (ox1 != null) {
                    ox1.m5260b(m34703X, mo6036a);
                }
                if (mo6036a == 0 || mo6036a == 1 || mo6036a == 2 || mo6036a == 3 || mo6036a == 4 || mo6036a == 5 || mo6036a == 8) {
                    m2722y.f60631m = true;
                }
                m2722y.invalidateSelf();
            }
            C8324vl c8324vl = m2668A.f49868e;
            if (c8324vl != null) {
                c8324vl.f59310c = m2668A.f49873j;
            }
            if (c8461xp != null) {
                c8461xp.f60622d = m2668A.f49873j;
            }
            if (c8324vl != null) {
                c8324vl.invalidateSelf();
            }
            if (c8461xp != null) {
                c8461xp.invalidateSelf();
            }
        } else {
            C0058As m2723z = m2723z(view);
            int mo6036a2 = enumC10453cT0.mo6036a();
            float m34703X2 = AbstractC13263th0.m34703X(f.floatValue());
            if (m2723z.f572a == null) {
                m2723z.f572a = new OX1(new float[]{Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN}, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            if (!LV1.m4407u(m2723z.f572a.f10932b[mo6036a2], m34703X2)) {
                m2723z.f572a.m5260b(m34703X2, mo6036a2);
                if (mo6036a2 == 0 || mo6036a2 == 1 || mo6036a2 == 2 || mo6036a2 == 3 || mo6036a2 == 4 || mo6036a2 == 5 || mo6036a2 == 8) {
                    m2723z.f591t = true;
                }
                m2723z.invalidateSelf();
            }
        }
        C13132sr2 c13132sr22 = m2668A.f49873j;
        if (c13132sr22 == null) {
            c13132sr22 = new C13132sr2(8);
        }
        m2668A.f49873j = c13132sr22;
        ((Float[]) c13132sr22.f57279b)[enumC10453cT0.ordinal()] = f;
        if (Build.VERSION.SDK_INT >= 29) {
            List list = m2668A.f49871h;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof C9508Pw0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C9508Pw0) it.next()).f12054g = m2668A.f49873j;
            }
        }
    }

    /* renamed from: n */
    public static void m2708n(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    /* renamed from: n0 */
    public static final void m2709n0(View view, List list) {
        C0316Ep c0316Ep;
        C13132sr2 c13132sr2;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (AbstractC10351bp2.m10730b(view) != 2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C7455jC m2668A = m2668A(view);
        C13132sr2 c13132sr22 = m2668A.f49873j;
        C0316Ep c0316Ep2 = m2668A.f49874k;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C6654gq c6654gq = (C6654gq) it.next();
            float f = c6654gq.f45860a;
            float f2 = c6654gq.f45861b;
            Integer num = c6654gq.f45862c;
            int intValue = num != null ? num.intValue() : -16777216;
            Float f3 = c6654gq.f45863d;
            float f4 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            float floatValue = f3 != null ? f3.floatValue() : 0.0f;
            Float f5 = c6654gq.f45864e;
            if (f5 != null) {
                f4 = f5.floatValue();
            }
            float f6 = f4;
            Boolean bool = c6654gq.f45865f;
            boolean booleanValue = bool != null ? bool.booleanValue() : false;
            if (!booleanValue || Build.VERSION.SDK_INT < 29) {
                c0316Ep = c0316Ep2;
                c13132sr2 = c13132sr22;
                if (!booleanValue && Build.VERSION.SDK_INT >= 28) {
                    Context context = view.getContext();
                    AbstractC10379bz0.m10864p(context, "getContext(...)");
                    arrayList2.add(new C9263Lh1(context, intValue, f, f2, floatValue, f6, c0316Ep));
                }
            } else {
                Context context2 = view.getContext();
                AbstractC10379bz0.m10864p(context2, "getContext(...)");
                C0316Ep c0316Ep3 = c0316Ep2;
                C13132sr2 c13132sr23 = c13132sr22;
                C9508Pw0 c9508Pw0 = new C9508Pw0(context2, intValue, f, f2, floatValue, f6, c13132sr23, c0316Ep3);
                c13132sr2 = c13132sr23;
                c0316Ep = c0316Ep3;
                arrayList.add(c9508Pw0);
            }
            c13132sr22 = c13132sr2;
            c0316Ep2 = c0316Ep;
        }
        C7455jC m2668A2 = m2668A(view);
        view.setBackground(new C7455jC(m2668A2.f49864a, m2668A2.f49865b, arrayList2, m2668A2.f49867d, m2668A2.f49868e, m2668A2.f49869f, m2668A2.f49870g, arrayList, m2668A2.f49872i, m2668A2.f49873j, m2668A2.f49874k));
    }

    /* renamed from: o */
    public static void m2710o(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: o0 */
    public static final void m2711o0(TC1 tc1, Drawable drawable) {
        AbstractC10379bz0.m10865q(tc1, AdaptyUiEventListener.VIEW);
        if (AbstractC1676ZI.m8942u()) {
            C7455jC m2668A = m2668A(tc1);
            new C7455jC(m2668A.f49864a, m2668A.f49865b, m2668A.f49866c, m2668A.f49867d, m2668A.f49868e, m2668A.f49869f, drawable, m2668A.f49871h, m2668A.f49872i, m2668A.f49873j, m2668A.f49874k);
        } else {
            C7455jC m2668A2 = m2668A(tc1);
            tc1.setBackground(new C7455jC(m2668A2.f49864a, m2668A2.f49865b, m2668A2.f49866c, m2668A2.f49867d, m2668A2.f49868e, m2668A2.f49869f, drawable, m2668A2.f49871h, m2668A2.f49872i, m2668A2.f49873j, m2668A2.f49874k));
        }
    }

    /* renamed from: p */
    public static final void m2712p(View view, Canvas canvas) {
        RectF rectF;
        C1538XC c1538xc;
        AbstractC10379bz0.m10865q(canvas, "canvas");
        Path path = null;
        if (!AbstractC1676ZI.m8942u()) {
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            C7455jC m2673F = m2673F(view);
            C0058As c0058As = m2673F != null ? m2673F.f49867d : null;
            if (c0058As == null) {
                canvas.clipRect(rect);
                return;
            }
            if (c0058As.f596y.m2010c()) {
                c0058As.m345k();
                Path path2 = c0058As.f576e;
                path2.getClass();
                path = new Path(path2);
            }
            if (path != null) {
                path.offset(rect.left, rect.top);
                canvas.clipPath(path);
                return;
            } else {
                RectF m343e = c0058As.m343e();
                RectF rectF2 = new RectF(m343e.left, m343e.top, c0058As.getBounds().width() - m343e.right, c0058As.getBounds().height() - m343e.bottom);
                rectF2.offset(rect.left, rect.top);
                canvas.clipRect(rectF2);
                return;
            }
        }
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        C7455jC m2673F2 = m2673F(view);
        if (m2673F2 == null) {
            canvas.clipRect(rect2);
            return;
        }
        RectF rectF3 = new RectF();
        C13132sr2 c13132sr2 = m2673F2.f49873j;
        if (c13132sr2 != null) {
            int layoutDirection = m2673F2.getLayoutDirection();
            Context context = view.getContext();
            AbstractC10379bz0.m10864p(context, "getContext(...)");
            rectF = c13132sr2.m34445V(layoutDirection, context);
        } else {
            rectF = null;
        }
        float f = m2673F2.getBounds().left;
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        rectF3.left = f + (rectF != null ? AbstractC13263th0.m34703X(rectF.left) : 0.0f);
        rectF3.top = m2673F2.getBounds().top + (rectF != null ? AbstractC13263th0.m34703X(rectF.top) : 0.0f);
        rectF3.right = m2673F2.getBounds().right - (rectF != null ? AbstractC13263th0.m34703X(rectF.right) : 0.0f);
        float f3 = m2673F2.getBounds().bottom;
        if (rectF != null) {
            f2 = AbstractC13263th0.m34703X(rectF.bottom);
        }
        rectF3.bottom = f3 - f2;
        C0316Ep c0316Ep = m2673F2.f49874k;
        if (c0316Ep == null || !c0316Ep.m2010c()) {
            rectF3.offset(rect2.left, rect2.top);
            canvas.clipRect(rectF3);
            return;
        }
        C0316Ep c0316Ep2 = m2673F2.f49874k;
        if (c0316Ep2 != null) {
            int layoutDirection2 = m2673F2.getLayoutDirection();
            Context context2 = view.getContext();
            AbstractC10379bz0.m10864p(context2, "getContext(...)");
            c1538xc = c0316Ep2.m2011d(layoutDirection2, context2, AbstractC13263th0.m34702W(m2673F2.getBounds().width()), AbstractC13263th0.m34702W(m2673F2.getBounds().height()));
        } else {
            c1538xc = null;
        }
        Path path3 = new Path();
        path3.addRoundRect(rectF3, new float[]{m2676K(c1538xc != null ? Float.valueOf(AbstractC13263th0.m34703X(c1538xc.f17524a.f128a)) : null, rectF != null ? Float.valueOf(AbstractC13263th0.m34703X(rectF.left)) : null), m2676K(c1538xc != null ? Float.valueOf(AbstractC13263th0.m34703X(c1538xc.f17524a.f129b)) : null, rectF != null ? Float.valueOf(AbstractC13263th0.m34703X(rectF.top)) : null), m2676K(c1538xc != null ? Float.valueOf(AbstractC13263th0.m34703X(c1538xc.f17525b.f128a)) : null, rectF != null ? Float.valueOf(AbstractC13263th0.m34703X(rectF.right)) : null), m2676K(c1538xc != null ? Float.valueOf(AbstractC13263th0.m34703X(c1538xc.f17525b.f129b)) : null, rectF != null ? Float.valueOf(AbstractC13263th0.m34703X(rectF.top)) : null), m2676K(c1538xc != null ? Float.valueOf(AbstractC13263th0.m34703X(c1538xc.f17527d.f128a)) : null, rectF != null ? Float.valueOf(AbstractC13263th0.m34703X(rectF.right)) : null), m2676K(c1538xc != null ? Float.valueOf(AbstractC13263th0.m34703X(c1538xc.f17527d.f129b)) : null, rectF != null ? Float.valueOf(AbstractC13263th0.m34703X(rectF.bottom)) : null), m2676K(c1538xc != null ? Float.valueOf(AbstractC13263th0.m34703X(c1538xc.f17526c.f128a)) : null, rectF != null ? Float.valueOf(AbstractC13263th0.m34703X(rectF.left)) : null), m2676K(c1538xc != null ? Float.valueOf(AbstractC13263th0.m34703X(c1538xc.f17526c.f129b)) : null, rectF != null ? Float.valueOf(AbstractC13263th0.m34703X(rectF.bottom)) : null)}, Path.Direction.CW);
        path3.offset(rect2.left, rect2.top);
        canvas.clipPath(path3);
    }

    /* renamed from: q */
    public static final void m2713q(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                C90.m1089h(th, th2);
            }
        }
    }

    /* renamed from: r */
    public static final List m2714r(InterfaceC0063Ax interfaceC0063Ax) {
        List list;
        Object obj;
        InterfaceC11466ig2 mo2811o;
        List mo394i = interfaceC0063Ax.mo394i();
        AbstractC10379bz0.m10864p(mo394i, "getDeclaredTypeParameters(...)");
        if (!interfaceC0063Ax.mo395r() && !(interfaceC0063Ax.mo521f() instanceof InterfaceC7564kt)) {
            return mo394i;
        }
        int i = AbstractC0557IR.f6359a;
        C0506Hd c0506Hd = C0506Hd.f5885E;
        List m34901r0 = AbstractC13386uQ1.m34901r0(new U80(AbstractC13386uQ1.m34892i0(new C0904NX(AbstractC13386uQ1.m34891h0(AbstractC13386uQ1.m34896m0(interfaceC0063Ax, c0506Hd), 1), OF1.f10762u, 1), OF1.f10763v), OF1.f10764w, C13875xQ1.f60369b));
        Iterator it = AbstractC13386uQ1.m34891h0(AbstractC13386uQ1.m34896m0(interfaceC0063Ax, c0506Hd), 1).iterator();
        while (true) {
            list = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (obj instanceof InterfaceC6464dx) {
                break;
            }
        }
        InterfaceC6464dx interfaceC6464dx = (InterfaceC6464dx) obj;
        if (interfaceC6464dx != null && (mo2811o = interfaceC6464dx.mo2811o()) != null) {
            list = mo2811o.getParameters();
        }
        if (list == null) {
            list = C12994s00.f56619a;
        }
        if (m34901r0.isEmpty() && list.isEmpty()) {
            List mo394i2 = interfaceC0063Ax.mo394i();
            AbstractC10379bz0.m10864p(mo394i2, "getDeclaredTypeParameters(...)");
            return mo394i2;
        }
        ArrayList m34810f1 = AbstractC8207tz.m34810f1(list, m34901r0);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m34810f1, 10));
        Iterator it2 = m34810f1.iterator();
        while (it2.hasNext()) {
            Eg2 eg2 = (Eg2) it2.next();
            AbstractC10379bz0.m10862n(eg2);
            arrayList.add(new C0457Gu(eg2, interfaceC0063Ax, mo394i.size()));
        }
        return AbstractC8207tz.m34810f1(arrayList, mo394i);
    }

    /* renamed from: r0 */
    public static final long m2715r0(long j, long j2) {
        int m35089d;
        int m35091f = C13512v92.m35091f(j);
        int m35090e = C13512v92.m35090e(j);
        if ((C13512v92.m35091f(j2) < C13512v92.m35090e(j)) && (C13512v92.m35091f(j) < C13512v92.m35090e(j2))) {
            if ((C13512v92.m35091f(j2) <= C13512v92.m35091f(j)) && (C13512v92.m35090e(j) <= C13512v92.m35090e(j2))) {
                m35091f = C13512v92.m35091f(j2);
                m35090e = m35091f;
            } else {
                if ((C13512v92.m35091f(j) <= C13512v92.m35091f(j2)) && (C13512v92.m35090e(j2) <= C13512v92.m35090e(j))) {
                    m35089d = C13512v92.m35089d(j2);
                } else {
                    int m35091f2 = C13512v92.m35091f(j2);
                    if (m35091f >= C13512v92.m35090e(j2) || m35091f2 > m35091f) {
                        m35090e = C13512v92.m35091f(j2);
                    } else {
                        m35091f = C13512v92.m35091f(j2);
                        m35089d = C13512v92.m35089d(j2);
                    }
                }
                m35090e -= m35089d;
            }
        } else if (m35090e > C13512v92.m35091f(j2)) {
            m35091f -= C13512v92.m35089d(j2);
            m35089d = C13512v92.m35089d(j2);
            m35090e -= m35089d;
        }
        return AbstractC10369bv2.m10785g(m35091f, m35090e);
    }

    /* renamed from: s */
    public static final int m2716s(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        InterfaceC0569Id mo4982Q = abstractC13206tI0.getAnnotations().mo4982Q(FZ1.f4362q);
        if (mo4982Q == null) {
            return 0;
        }
        AbstractC0682KD abstractC0682KD = (AbstractC0682KD) AbstractC10949fW0.m29435h0(GZ1.f5075e, mo4982Q.mo2125a());
        AbstractC10379bz0.m10863o(abstractC0682KD, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((C9132Ix0) abstractC0682KD).f7786a).intValue();
    }

    /* renamed from: t */
    public static Bm2 m2717t(C9505Pu1 c9505Pu1) {
        AbstractC10379bz0.m10865q(c9505Pu1, C3597R5.f29674R);
        if (c9505Pu1.f12032b.size() == 0) {
            return Bm2.f1291b;
        }
        List list = c9505Pu1.f12032b;
        AbstractC10379bz0.m10864p(list, "getRequirementList(...)");
        return new Bm2(list);
    }

    /* renamed from: u */
    public static final KU1 m2718u(AbstractC11247hI0 abstractC11247hI0, InterfaceC1368Ud interfaceC1368Ud, AbstractC13206tI0 abstractC13206tI0, List list, ArrayList arrayList, AbstractC13206tI0 abstractC13206tI02, boolean z) {
        InterfaceC6464dx m30015k;
        InterfaceC1368Ud interfaceC1368Ud2 = W81.f16751c;
        int i = 0;
        ArrayList arrayList2 = new ArrayList(list.size() + arrayList.size() + (abstractC13206tI0 != null ? 1 : 0) + 1);
        List list2 = list;
        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Uv2.m7514l((AbstractC13206tI0) it.next()));
        }
        arrayList2.addAll(arrayList3);
        AbstractC10369bv2.m10786h(arrayList2, abstractC13206tI0 != null ? Uv2.m7514l(abstractC13206tI0) : null);
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                Uv2.m7523p0();
                throw null;
            }
            arrayList2.add(Uv2.m7514l((AbstractC13206tI0) obj));
            i2 = i3;
        }
        arrayList2.add(Uv2.m7514l(abstractC13206tI02));
        int size = list.size() + arrayList.size() + (abstractC13206tI0 == null ? 0 : 1);
        if (z) {
            m30015k = abstractC11247hI0.m30023w(size);
        } else {
            C12352o41 c12352o41 = GZ1.f5071a;
            m30015k = abstractC11247hI0.m30015k("Function" + size);
        }
        if (abstractC13206tI0 != null) {
            C9576Rc0 c9576Rc0 = FZ1.f4361p;
            if (!interfaceC1368Ud.mo4981M(c9576Rc0)) {
                ArrayList m34809e1 = AbstractC8207tz.m34809e1(interfaceC1368Ud, new C8128sr(abstractC11247hI0, c9576Rc0, C13157t00.f57499a));
                interfaceC1368Ud = m34809e1.isEmpty() ? interfaceC1368Ud2 : new C1501Wd(m34809e1, i);
            }
        }
        if (!list.isEmpty()) {
            int size2 = list.size();
            C9576Rc0 c9576Rc02 = FZ1.f4362q;
            if (!interfaceC1368Ud.mo4981M(c9576Rc02)) {
                ArrayList m34809e12 = AbstractC8207tz.m34809e1(interfaceC1368Ud, new C8128sr(abstractC11247hI0, c9576Rc02, AbstractC11112gW0.m29787f0(new Pair(GZ1.f5075e, new C9132Ix0(size2)))));
                if (!m34809e12.isEmpty()) {
                    interfaceC1368Ud2 = new C1501Wd(m34809e12, i);
                }
                interfaceC1368Ud = interfaceC1368Ud2;
            }
        }
        return AbstractC11621je0.m31655P(AbstractC13019s81.m34105k0(interfaceC1368Ud), m30015k, arrayList2);
    }

    /* renamed from: v */
    public static C13865xL1 m2719v(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            C13865xL1 c13865xL1 = new C13865xL1();
            new LinkedHashMap();
            c13865xL1.f60298a = new C8097sN(C13157t00.f57499a);
            return c13865xL1;
        }
        ClassLoader classLoader = C13865xL1.class.getClassLoader();
        AbstractC10379bz0.m10862n(classLoader);
        bundle.setClassLoader(classLoader);
        GV0 gv0 = new GV0(bundle.size());
        for (String str : bundle.keySet()) {
            AbstractC10379bz0.m10862n(str);
            gv0.put(str, bundle.get(str));
        }
        GV0 m2639b = gv0.m2639b();
        C13865xL1 c13865xL12 = new C13865xL1();
        new LinkedHashMap();
        c13865xL12.f60298a = new C8097sN(m2639b);
        return c13865xL12;
    }

    /* renamed from: w */
    public static void m2720w(File file) {
        file.getClass();
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (!parentFile.isDirectory()) {
            throw new IOException(AbstractC8432xM.m35718d(file, "Unable to create parent directories of "));
        }
    }

    /* renamed from: x */
    public static C8324vl m2721x(View view) {
        C7455jC m2668A = m2668A(view);
        C8324vl c8324vl = m2668A.f49868e;
        if (c8324vl != null) {
            return c8324vl;
        }
        Context context = view.getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        C8324vl c8324vl2 = new C8324vl(context, m2668A.f49874k, m2668A.f49873j);
        view.setBackground(new C7455jC(m2668A.f49864a, m2668A.f49865b, m2668A.f49866c, m2668A.f49867d, c8324vl2, m2668A.f49869f, m2668A.f49870g, m2668A.f49871h, m2668A.f49872i, m2668A.f49873j, m2668A.f49874k));
        return c8324vl2;
    }

    /* renamed from: y */
    public static C8461xp m2722y(View view) {
        C7455jC m2668A = m2668A(view);
        C8461xp c8461xp = m2668A.f49869f;
        if (c8461xp != null) {
            return c8461xp;
        }
        Context context = view.getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        C0316Ep c0316Ep = m2668A.f49874k;
        OX1 ox1 = new OX1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        W81 w81 = EnumC0452Gp.f5279a;
        C8461xp c8461xp2 = new C8461xp(context, ox1, c0316Ep, m2668A.f49873j);
        view.setBackground(new C7455jC(m2668A.f49864a, m2668A.f49865b, m2668A.f49866c, m2668A.f49867d, m2668A.f49868e, c8461xp2, m2668A.f49870g, m2668A.f49871h, m2668A.f49872i, m2668A.f49873j, m2668A.f49874k));
        return c8461xp2;
    }

    /* renamed from: z */
    public static C0058As m2723z(View view) {
        C7455jC m2668A = m2668A(view);
        C0058As c0058As = m2668A.f49867d;
        if (c0058As != null) {
            return c0058As;
        }
        C0058As c0058As2 = new C0058As(view.getContext());
        view.setBackground(new C7455jC(m2668A.f49864a, m2668A.f49865b, m2668A.f49866c, c0058As2, m2668A.f49868e, m2668A.f49869f, m2668A.f49870g, m2668A.f49871h, m2668A.f49872i, m2668A.f49873j, m2668A.f49874k));
        return c0058As2;
    }

    /* renamed from: H */
    public abstract int mo2724H();

    /* renamed from: J */
    public abstract int mo2725J();

    /* renamed from: M */
    public abstract int mo2726M();

    /* renamed from: N */
    public abstract int mo2727N();

    /* renamed from: O */
    public abstract int mo2728O(View view);

    /* renamed from: P */
    public abstract int mo2729P(CoordinatorLayout coordinatorLayout);

    /* renamed from: R */
    public abstract int mo2730R();

    /* renamed from: W */
    public abstract boolean mo2731W(float f);

    /* renamed from: Y */
    public abstract boolean mo2732Y(View view);

    /* renamed from: a0 */
    public abstract boolean mo2733a0(float f, float f2);

    /* renamed from: i */
    public abstract int mo2734i(ViewGroup.MarginLayoutParams marginLayoutParams);

    /* renamed from: j */
    public abstract float mo2735j(int i);

    /* renamed from: p0 */
    public abstract boolean mo2736p0(View view, float f);

    /* renamed from: q0 */
    public abstract void mo2737q0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2);
}
