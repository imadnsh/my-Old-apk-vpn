package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.text.InputFilter;
import android.text.format.DateFormat;
import android.text.method.TransformationMethod;
import android.util.SizeF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.google.firebase.messaging.Constants;
import com.vungle.ads.internal.executor.FutureC5932b;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* renamed from: gw2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11188gw2 {

    /* renamed from: a */
    public static final C8579za f45937a = new C8579za(4);

    /* renamed from: b */
    public static final InterfaceC14014yF0[] f45938b = new InterfaceC14014yF0[0];

    /* renamed from: c */
    public static final StackTraceElement[] f45939c = new StackTraceElement[0];

    /* renamed from: B */
    public static Intent m29870B(AppCompatActivity appCompatActivity) {
        Intent parentActivityIntent = appCompatActivity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String m29872D = m29872D(appCompatActivity, appCompatActivity.getComponentName());
            if (m29872D == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(appCompatActivity, m29872D);
            try {
                return m29872D(appCompatActivity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                AbstractC6925S.m30751h("NavUtils", "getParentActivityIntent: bad parentActivityName '" + m29872D + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: C */
    public static Intent m29871C(AppCompatActivity appCompatActivity, ComponentName componentName) {
        String m29872D = m29872D(appCompatActivity, componentName);
        if (m29872D == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), m29872D);
        return m29872D(appCompatActivity, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* renamed from: D */
    public static String m29872D(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    /* renamed from: E */
    public static String m29873E(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "tableName");
        AbstractC10379bz0.m10865q(str2, "triggerType");
        return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
    }

    /* renamed from: G */
    public static final InterfaceC11202h11 m29874G(InterfaceC11202h11 interfaceC11202h11) {
        EnumC9836Vy0 enumC9836Vy0 = EnumC9836Vy0.f16598a;
        return interfaceC11202h11.then(new C9566Qy0());
    }

    /* renamed from: H */
    public static final AbstractC11967lk2 m29875H(AbstractC11967lk2 abstractC11967lk2, AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC11967lk2, "<this>");
        AbstractC10379bz0.m10865q(abstractC13206tI0, "origin");
        return m29907i0(abstractC11967lk2, m29920x(abstractC13206tI0));
    }

    /* renamed from: I */
    public static GF0 m29876I(InterfaceC14176zF0 interfaceC14176zF0) {
        AbstractC10379bz0.m10865q(interfaceC14176zF0, "type");
        return new GF0(IF0.f6245a, interfaceC14176zF0);
    }

    /* renamed from: K */
    public static final void m29877K(L31 l31) {
        AbstractC10379bz0.m10864p(T80.f14480p, "MEMBER_KIND");
        C13486v10 c13486v10 = WY0.f17011c;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(c13486v10, 10));
        Iterator<E> it = c13486v10.iterator();
        while (it.hasNext()) {
            arrayList.add(((WY0) it.next()).f17012a);
        }
    }

    /* renamed from: L */
    public static final void m29878L(L31 l31) {
        AbstractC10379bz0.m10864p(T80.f14469e, "MODALITY");
        C13486v10 c13486v10 = M01.f9102c;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(c13486v10, 10));
        Iterator<E> it = c13486v10.iterator();
        while (it.hasNext()) {
            arrayList.add(((M01) it.next()).f9103a);
        }
    }

    /* renamed from: M */
    public static void m29879M(InterfaceC12225nI0 interfaceC12225nI0, Annotation annotation) {
        Class m34065H = AbstractC13019s81.m34065H(AbstractC13019s81.m34059B(annotation));
        InterfaceC11899lI0 mo7112L = interfaceC12225nI0.mo7112L(AbstractC10426cF1.m11011a(m34065H), new C10263bF1(annotation));
        if (mo7112L != null) {
            m29880N(mo7112L, annotation, m34065H);
        }
    }

    /* renamed from: N */
    public static void m29880N(InterfaceC11899lI0 interfaceC11899lI0, Annotation annotation, Class cls) {
        C6732i1 m33297y = AbstractC12586pY0.m33297y(cls.getDeclaredMethods());
        while (m33297y.hasNext()) {
            Method method = (Method) m33297y.next();
            try {
                Object invoke = method.invoke(annotation, null);
                AbstractC10379bz0.m10862n(invoke);
                C12352o41 m32908e = C12352o41.m32908e(method.getName());
                Class<?> cls2 = invoke.getClass();
                if (cls2.equals(Class.class)) {
                    interfaceC11899lI0.mo5102m(m32908e, m29906i((Class) invoke));
                } else if (FF1.f4123a.contains(cls2)) {
                    interfaceC11899lI0.mo5091B(m32908e, invoke);
                } else {
                    List list = AbstractC10426cF1.f22345a;
                    if (Enum.class.isAssignableFrom(cls2)) {
                        if (!cls2.isEnum()) {
                            cls2 = cls2.getEnclosingClass();
                        }
                        AbstractC10379bz0.m10862n(cls2);
                        interfaceC11899lI0.mo5104q(m32908e, AbstractC10426cF1.m11011a(cls2), C12352o41.m32908e(((Enum) invoke).name()));
                    } else if (Annotation.class.isAssignableFrom(cls2)) {
                        Class<?>[] interfaces = cls2.getInterfaces();
                        AbstractC10379bz0.m10864p(interfaces, "getInterfaces(...)");
                        Class cls3 = (Class) AbstractC7626li.m32272J0(interfaces);
                        AbstractC10379bz0.m10862n(cls3);
                        InterfaceC11899lI0 mo5105u = interfaceC11899lI0.mo5105u(AbstractC10426cF1.m11011a(cls3), m32908e);
                        if (mo5105u != null) {
                            m29880N(mo5105u, (Annotation) invoke, cls3);
                        }
                    } else {
                        if (!cls2.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + cls2 + "): " + invoke);
                        }
                        InterfaceC12062mI0 mo5103o = interfaceC11899lI0.mo5103o(m32908e);
                        if (mo5103o != null) {
                            Class<?> componentType = cls2.getComponentType();
                            int i = 0;
                            if (componentType.isEnum()) {
                                C7576kx m11011a = AbstractC10426cF1.m11011a(componentType);
                                Object[] objArr = (Object[]) invoke;
                                int length = objArr.length;
                                while (i < length) {
                                    Object obj = objArr[i];
                                    AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
                                    mo5103o.mo6261E(m11011a, C12352o41.m32908e(((Enum) obj).name()));
                                    i++;
                                }
                            } else if (componentType.equals(Class.class)) {
                                Object[] objArr2 = (Object[]) invoke;
                                int length2 = objArr2.length;
                                while (i < length2) {
                                    Object obj2 = objArr2[i];
                                    AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                    mo5103o.mo6262M(m29906i((Class) obj2));
                                    i++;
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                Object[] objArr3 = (Object[]) invoke;
                                int length3 = objArr3.length;
                                while (i < length3) {
                                    Object obj3 = objArr3[i];
                                    InterfaceC11899lI0 mo6268t = mo5103o.mo6268t(AbstractC10426cF1.m11011a(componentType));
                                    if (mo6268t != null) {
                                        AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type kotlin.Annotation");
                                        m29880N(mo6268t, (Annotation) obj3, componentType);
                                    }
                                    i++;
                                }
                            } else {
                                Object[] objArr4 = (Object[]) invoke;
                                int length4 = objArr4.length;
                                while (i < length4) {
                                    mo5103o.mo6260D(objArr4[i]);
                                    i++;
                                }
                            }
                            mo5103o.mo6263a();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        interfaceC11899lI0.mo5092a();
    }

    /* renamed from: O */
    public static final void m29881O(C8343w2 c8343w2) {
        int i = L80.f8448b;
        if (c8343w2.f59474b != 1 || c8343w2.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w2, " was passed").toString());
        }
    }

    /* renamed from: P */
    public static final boolean m29882P(O31 o31, Object obj, Object obj2) {
        Object m5135g = o31.m5135g(obj);
        if (m5135g == null) {
            return false;
        }
        if (!(m5135g instanceof P31)) {
            if (!m5135g.equals(obj2)) {
                return false;
            }
            o31.m5139k(obj);
            return true;
        }
        P31 p31 = (P31) m5135g;
        boolean m5530l = p31.m5530l(obj2);
        if (m5530l && p31.m5525g()) {
            o31.m5139k(obj);
        }
        return m5530l;
    }

    /* renamed from: Q */
    public static final void m29883Q(C11602jW1 c11602jW1, int i, Object obj) {
        int m31569h = c11602jW1.m31569h(i);
        Object[] objArr = c11602jW1.f50046c;
        Object obj2 = objArr[m31569h];
        objArr[m31569h] = C1472WB.f16785a;
        if (obj == obj2) {
            return;
        }
        AbstractC6613gC.m29747a("Slot table is out of sync (expected " + obj + ", got " + obj2 + ')');
    }

    /* renamed from: R */
    public static final void m29884R(O31 o31, Object obj) {
        boolean z;
        long[] jArr = o31.f10618a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = o31.f10619b[i4];
                        Object obj3 = o31.f10620c[i4];
                        if (obj3 instanceof P31) {
                            AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                            P31 p31 = (P31) obj3;
                            p31.m5530l(obj);
                            z = p31.m5525g();
                        } else {
                            z = obj3 == obj;
                        }
                        if (z) {
                            o31.m5140l(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0121  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.F92 m29885S(p000.F92 r30, p000.EnumC10270bJ0 r31) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11188gw2.m29885S(F92, bJ0):F92");
    }

    /* renamed from: W */
    public static boolean m29886W(InterfaceC8537yx interfaceC8537yx, InterfaceC10108aJ1 interfaceC10108aJ1, InterfaceC10108aJ1 interfaceC10108aJ12) {
        if (interfaceC8537yx.mo777K(interfaceC10108aJ1) == interfaceC8537yx.mo777K(interfaceC10108aJ12) && interfaceC8537yx.mo818m0(interfaceC10108aJ1) == interfaceC8537yx.mo818m0(interfaceC10108aJ12) && interfaceC8537yx.mo825q(interfaceC10108aJ1) == interfaceC8537yx.mo825q(interfaceC10108aJ12) && interfaceC8537yx.mo796b0(interfaceC8537yx.mo785S(interfaceC10108aJ1), interfaceC8537yx.mo785S(interfaceC10108aJ12))) {
            if (interfaceC8537yx.mo794a0(interfaceC10108aJ1, interfaceC10108aJ12)) {
                return true;
            }
            int mo777K = interfaceC8537yx.mo777K(interfaceC10108aJ1);
            for (int i = 0; i < mo777K; i++) {
                Ig2 mo774H = interfaceC8537yx.mo774H(interfaceC10108aJ1, i);
                Ig2 mo774H2 = interfaceC8537yx.mo774H(interfaceC10108aJ12, i);
                if (interfaceC8537yx.mo800d0(mo774H) == interfaceC8537yx.mo800d0(mo774H2)) {
                    if (!interfaceC8537yx.mo800d0(mo774H)) {
                        if (interfaceC8537yx.mo786T(mo774H) == interfaceC8537yx.mo786T(mo774H2)) {
                            AbstractC11967lk2 mo826r = interfaceC8537yx.mo826r(mo774H);
                            AbstractC10379bz0.m10862n(mo826r);
                            AbstractC11967lk2 mo826r2 = interfaceC8537yx.mo826r(mo774H2);
                            AbstractC10379bz0.m10862n(mo826r2);
                            if (!m29888Y(interfaceC8537yx, mo826r, mo826r2)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: X */
    public static boolean m29887X(InterfaceC8537yx interfaceC8537yx, InterfaceC13858xI0 interfaceC13858xI0, InterfaceC13858xI0 interfaceC13858xI02) {
        AbstractC10379bz0.m10865q(interfaceC8537yx, "context");
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "a");
        AbstractC10379bz0.m10865q(interfaceC13858xI02, FutureC5932b.f41786b);
        return m29888Y(interfaceC8537yx, interfaceC13858xI0, interfaceC13858xI02);
    }

    /* renamed from: Y */
    public static boolean m29888Y(InterfaceC8537yx interfaceC8537yx, InterfaceC13858xI0 interfaceC13858xI0, InterfaceC13858xI0 interfaceC13858xI02) {
        if (interfaceC13858xI0 == interfaceC13858xI02) {
            return true;
        }
        KU1 mo771E = interfaceC8537yx.mo771E(interfaceC13858xI0);
        KU1 mo771E2 = interfaceC8537yx.mo771E(interfaceC13858xI02);
        if (mo771E != null && mo771E2 != null) {
            return m29886W(interfaceC8537yx, mo771E, mo771E2);
        }
        W80 mo802e0 = interfaceC8537yx.mo802e0(interfaceC13858xI0);
        W80 mo802e02 = interfaceC8537yx.mo802e0(interfaceC13858xI02);
        return mo802e0 != null && mo802e02 != null && m29886W(interfaceC8537yx, interfaceC8537yx.mo781O(mo802e0), interfaceC8537yx.mo781O(mo802e02)) && m29886W(interfaceC8537yx, interfaceC8537yx.mo834z(mo802e0), interfaceC8537yx.mo834z(mo802e02));
    }

    /* renamed from: Z */
    public static final C10037Zq1 m29889Z(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return new C10037Zq1(str);
    }

    /* renamed from: a */
    public static /* synthetic */ void m29890a(int i) {
        String str = i != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 4 ? 3 : 2];
        switch (i) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String format = String.format(str, objArr);
        if (i == 4) {
            throw new IllegalStateException(format);
        }
    }

    /* renamed from: a0 */
    public static final C10037Zq1 m29891a0(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return new C10037Zq1(str);
    }

    /* JADX WARN: Type inference failed for: r5v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34, types: [java.util.ArrayList] */
    /* renamed from: b */
    public static final void m29892b(int i, long j, InterfaceC1537XB interfaceC1537XB, InterfaceC13885xV1 interfaceC13885xV1, Function2 function2) {
        List list;
        List list2;
        ?? m7483R;
        InterfaceC13885xV1 interfaceC13885xV12 = interfaceC13885xV1;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1526030150);
        Function2 function22 = function2;
        int i2 = i | (c6548fC.m29349f(interfaceC13885xV12) ? 4 : 2) | (c6548fC.m29347e(j) ? 32 : 16) | (c6548fC.m29349f(function22) ? 256 : 128);
        if ((i2 & 147) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            if (interfaceC13885xV12 instanceof C13722wV1) {
                c6548fC.m29338Z(-1173540356);
                c6548fC.m29367p(false);
                list2 = Uv2.m7483R(new C0625JV(j));
            } else {
                if (!(interfaceC13885xV12 instanceof C13559vV1)) {
                    c6548fC.m29338Z(-1173645715);
                    c6548fC.m29367p(false);
                    throw new NoWhenBranchMatchedException();
                }
                c6548fC.m29338Z(-1173538668);
                if (Build.VERSION.SDK_INT >= 31) {
                    c6548fC.m29338Z(-2019914396);
                    Bundle bundle = (Bundle) c6548fC.m29357j(AbstractC1214SC.f13735a);
                    c6548fC.m29338Z(-1173535336);
                    boolean m29347e = c6548fC.m29347e(j);
                    Object m29325L = c6548fC.m29325L();
                    if (m29347e || m29325L == C1472WB.f16785a) {
                        m29325L = new C12744qV1(j);
                        c6548fC.m29358j0(m29325L);
                    }
                    InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) m29325L;
                    c6548fC.m29367p(false);
                    ArrayList<SizeF> parcelableArrayList = bundle.getParcelableArrayList("appWidgetSizes");
                    if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                        int i3 = bundle.getInt("appWidgetMinHeight", 0);
                        int i4 = bundle.getInt("appWidgetMaxHeight", 0);
                        int i5 = bundle.getInt("appWidgetMinWidth", 0);
                        int i6 = bundle.getInt("appWidgetMaxWidth", 0);
                        m7483R = (i3 == 0 || i4 == 0 || i5 == 0 || i6 == 0) ? Uv2.m7483R(interfaceC13254te0.invoke()) : Uv2.m7484S(new C0625JV(AbstractC12937rh0.m33908b(i5, i4)), new C0625JV(AbstractC12937rh0.m33908b(i6, i3)));
                    } else {
                        m7483R = new ArrayList(AbstractC8272uz.m35021t0(parcelableArrayList, 10));
                        for (SizeF sizeF : parcelableArrayList) {
                            m7483R.add(new C0625JV(AbstractC12937rh0.m33908b(sizeF.getWidth(), sizeF.getHeight())));
                        }
                    }
                    c6548fC.m29367p(false);
                    list = m7483R;
                } else {
                    c6548fC.m29338Z(-2019826759);
                    Bundle bundle2 = (Bundle) c6548fC.m29357j(AbstractC1214SC.f13735a);
                    int i7 = bundle2.getInt("appWidgetMinHeight", 0);
                    int i8 = bundle2.getInt("appWidgetMaxWidth", 0);
                    C0625JV c0625jv = null;
                    C0625JV c0625jv2 = (i7 == 0 || i8 == 0) ? null : new C0625JV(AbstractC12937rh0.m33908b(i8, i7));
                    int i9 = bundle2.getInt("appWidgetMaxHeight", 0);
                    int i10 = bundle2.getInt("appWidgetMinWidth", 0);
                    if (i9 != 0 && i10 != 0) {
                        c0625jv = new C0625JV(AbstractC12937rh0.m33908b(i10, i9));
                    }
                    List m32302u0 = AbstractC7626li.m32302u0(new C0625JV[]{c0625jv2, c0625jv});
                    if (m32302u0.isEmpty()) {
                        m32302u0 = Uv2.m7483R(new C0625JV(j));
                    }
                    c6548fC.m29367p(false);
                    list = m32302u0;
                }
                c6548fC.m29367p(false);
                list2 = list;
            }
            List m34791M0 = AbstractC8207tz.m34791M0(list2);
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m34791M0, 10));
            Iterator it = m34791M0.iterator();
            while (it.hasNext()) {
                m29896d(((i2 << 3) & 112) | (i2 & 896), ((C0625JV) it.next()).f7193a, c6548fC, interfaceC13885xV12, function22);
                arrayList.add(Ti2.f14964a);
                interfaceC13885xV12 = interfaceC13885xV1;
                function22 = function2;
            }
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12581pV1(interfaceC13885xV1, j, function2, i);
        }
    }

    /* renamed from: b0 */
    public static Qg2 m29893b0(List list, Og2 og2, InterfaceC7602lM interfaceC7602lM, ArrayList arrayList) {
        if (og2 == null) {
            m29890a(1);
            throw null;
        }
        if (interfaceC7602lM == null) {
            m29890a(2);
            throw null;
        }
        if (arrayList == null) {
            m29890a(3);
            throw null;
        }
        Qg2 m29895c0 = m29895c0(list, og2, interfaceC7602lM, arrayList, null);
        if (m29895c0 != null) {
            return m29895c0;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0044  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29894c(p000.InterfaceC13254te0 r27, p000.InterfaceC11202h11 r28, boolean r29, p000.C12801qq0 r30, p000.C8352wB r31, p000.InterfaceC1537XB r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11188gw2.m29894c(te0, h11, boolean, qq0, wB, XB, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3 A[SYNTHETIC] */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.Qg2 m29895c0(java.util.List r17, p000.Og2 r18, p000.InterfaceC7602lM r19, java.util.List r20, boolean[] r21) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11188gw2.m29895c0(java.util.List, Og2, lM, java.util.List, boolean[]):Qg2");
    }

    /* renamed from: d */
    public static final void m29896d(int i, long j, InterfaceC1537XB interfaceC1537XB, InterfaceC13885xV1 interfaceC13885xV1, Function2 function2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-53921383);
        int i2 = (c6548fC.m29347e(j) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            int i3 = i & 64;
            i2 |= c6548fC.m29349f(interfaceC13885xV1) ? 32 : 16;
        }
        if (((i2 | (c6548fC.m29349f(function2) ? 256 : 128)) & 147) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            AbstractC9028Gz0.m2873c(new C11021fv1[]{AbstractC1149RC.f12940a.mo1432a(new C0625JV(j))}, FB1.m2147S(c6548fC, -1209815847, new C12581pV1(function2, j, interfaceC13885xV1)), c6548fC, 48);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C10858ev1(j, interfaceC13885xV1, function2, i, 2);
        }
    }

    /* renamed from: d0 */
    public static final void m29897d0(String str, long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            Trace.setCounter(str, j);
        }
    }

    /* renamed from: e */
    public static final void m29898e(int i, int i2, List list) {
        int m29914r = m29914r(i, list);
        if (m29914r < 0) {
            m29914r = -(m29914r + 1);
        }
        while (m29914r < list.size() && ((C11847kz0) list.get(m29914r)).f51293b < i2) {
        }
    }

    /* renamed from: e0 */
    public static final void m29899e0(C8343w2 c8343w2) {
        int i = O80.f10684b;
        if (c8343w2.f59474b != 1 || c8343w2.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w2, " was passed").toString());
        }
    }

    /* renamed from: f */
    public static final void m29900f(O31 o31, Object obj, Object obj2) {
        int m5134f = o31.m5134f(obj);
        boolean z = m5134f < 0;
        Object obj3 = z ? null : o31.f10620c[m5134f];
        if (obj3 != null) {
            if (obj3 instanceof P31) {
                ((P31) obj3).m5519a(obj2);
            } else if (obj3 != obj2) {
                P31 p31 = new P31();
                p31.m5519a(obj3);
                p31.m5519a(obj2);
                obj2 = p31;
            }
            obj2 = obj3;
        }
        if (!z) {
            o31.f10620c[m5134f] = obj2;
            return;
        }
        int i = ~m5134f;
        o31.f10619b[i] = obj;
        o31.f10620c[i] = obj2;
    }

    /* renamed from: f0 */
    public static final void m29901f0(L31 l31) {
        AbstractC10379bz0.m10864p(T80.f14468d, "VISIBILITY");
        C13486v10 c13486v10 = Mp2.f9675c;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(c13486v10, 10));
        Iterator<E> it = c13486v10.iterator();
        while (it.hasNext()) {
            arrayList.add(((Mp2) it.next()).f9676a);
        }
    }

    /* renamed from: g */
    public static final void m29902g(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?");
            if (i2 < i - 1) {
                sb.append(",");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: g0 */
    public static final int m29903g0(C12398oM0 c12398oM0) {
        ?? r0 = c12398oM0.f53941k;
        if (r0.isEmpty()) {
            return 0;
        }
        int size = ((Collection) r0).size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((C12562pM0) r0.get(i2)).f54757m;
        }
        return (i / r0.size()) + c12398oM0.f53947q;
    }

    /* renamed from: h */
    public static C8533yt m29904h(C8301vQ c8301vQ) {
        return AbstractC14007yB2.m36045v(new C7647m(c8301vQ, 12));
    }

    /* renamed from: h0 */
    public static final InterfaceC11202h11 m29905h0(InterfaceC11202h11 interfaceC11202h11, EnumC9836Vy0 enumC9836Vy0) {
        return interfaceC11202h11.then(new C9944Xy0(enumC9836Vy0));
    }

    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: i */
    public static C7773nx m29906i(Class cls) {
        int i = 0;
        while (cls.isArray()) {
            i++;
            cls = cls.getComponentType();
            AbstractC10379bz0.m10864p(cls, "getComponentType(...)");
        }
        if (!cls.isPrimitive()) {
            C7576kx m11011a = AbstractC10426cF1.m11011a(cls);
            String str = JA0.f6870a;
            C9576Rc0 m32095a = m11011a.m32095a();
            AbstractC10379bz0.m10865q(m32095a, "fqName");
            C7576kx c7576kx = (C7576kx) JA0.f6877h.get(m32095a.f13237a);
            if (c7576kx != null) {
                m11011a = c7576kx;
            }
            return new C7773nx(m11011a, i);
        }
        if (cls.equals(Void.TYPE)) {
            C9576Rc0 m6763g = FZ1.f4345d.m6763g();
            return new C7773nx(new C7576kx(m6763g.m6439b(), m6763g.f13237a.m6762f()), i);
        }
        EnumC9931Xr1 m32651d = EnumC12215nD0.m32649b(cls.getName()).m32651d();
        AbstractC10379bz0.m10864p(m32651d, "getPrimitiveType(...)");
        if (i > 0) {
            C9576Rc0 c9576Rc0 = (C9576Rc0) m32651d.f18037d.getValue();
            AbstractC10379bz0.m10865q(c9576Rc0, "topLevelFqName");
            return new C7773nx(new C7576kx(c9576Rc0.m6439b(), c9576Rc0.f13237a.m6762f()), i - 1);
        }
        C9576Rc0 c9576Rc02 = (C9576Rc0) m32651d.f18036c.getValue();
        AbstractC10379bz0.m10865q(c9576Rc02, "topLevelFqName");
        return new C7773nx(new C7576kx(c9576Rc02.m6439b(), c9576Rc02.f13237a.m6762f()), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i0 */
    public static final AbstractC11967lk2 m29907i0(AbstractC11967lk2 abstractC11967lk2, AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC11967lk2, "<this>");
        if (abstractC11967lk2 instanceof Xg2) {
            return m29907i0(((Xg2) abstractC11967lk2).mo5212Y(), abstractC13206tI0);
        }
        if (abstractC13206tI0 == null || abstractC13206tI0.equals(abstractC11967lk2)) {
            return abstractC11967lk2;
        }
        if (abstractC11967lk2 instanceof KU1) {
            return new OU1((KU1) abstractC11967lk2, abstractC13206tI0);
        }
        if (abstractC11967lk2 instanceof W80) {
            return new Z80((W80) abstractC11967lk2, abstractC13206tI0);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: j */
    public static final void m29908j(C10950fW1 c10950fW1, ArrayList arrayList, int i) {
        boolean m29462l = c10950fW1.m29462l(i);
        int[] iArr = c10950fW1.f45014b;
        if (m29462l) {
            arrayList.add(c10950fW1.m29464n(i));
            return;
        }
        int i2 = iArr[(i * 5) + 3] + i;
        for (int i3 = i + 1; i3 < i2; i3 += iArr[(i3 * 5) + 3]) {
            m29908j(c10950fW1, arrayList, i3);
        }
    }

    /* renamed from: k */
    public static O31 m29909k() {
        long[] jArr = XL1.f17624a;
        return new O31();
    }

    /* renamed from: n */
    public static final JZ1 m29910n(InterfaceC6464dx interfaceC6464dx, InterfaceC6464dx interfaceC6464dx2) {
        AbstractC10379bz0.m10865q(interfaceC6464dx, Constants.MessagePayloadKeys.FROM);
        AbstractC10379bz0.m10865q(interfaceC6464dx2, "to");
        interfaceC6464dx.mo394i().size();
        interfaceC6464dx2.mo394i().size();
        List mo394i = interfaceC6464dx.mo394i();
        AbstractC10379bz0.m10864p(mo394i, "getDeclaredTypeParameters(...)");
        List list = mo394i;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Eg2) it.next()).mo2811o());
        }
        List mo394i2 = interfaceC6464dx2.mo394i();
        AbstractC10379bz0.m10864p(mo394i2, "getDeclaredTypeParameters(...)");
        List list2 = mo394i2;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            KU1 mo2810h = ((Eg2) it2.next()).mo2810h();
            AbstractC10379bz0.m10864p(mo2810h, "getDefaultType(...)");
            arrayList2.add(Uv2.m7514l(mo2810h));
        }
        return new JZ1(AbstractC10949fW0.m29447t0(AbstractC8207tz.m34782A1(arrayList, arrayList2)), 1);
    }

    /* renamed from: o */
    public static boolean m29911o(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : listFiles) {
            z = m29911o(file2) && z;
        }
        return z;
    }

    /* renamed from: p */
    public static EditText m29912p(int i, View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            int indexOfChild = viewGroup.indexOfChild(view);
            int i2 = i > 0 ? indexOfChild + 1 : indexOfChild - 1;
            int childCount = i > 0 ? viewGroup.getChildCount() : -1;
            while (i2 != childCount) {
                View childAt = viewGroup.getChildAt(i2);
                AbstractC10379bz0.m10862n(childAt);
                EditText m29913q = m29913q(i, childAt);
                if (m29913q != null) {
                    return m29913q;
                }
                i2 += i;
            }
            if (!(viewGroup instanceof EG0)) {
                return m29912p(i, viewGroup);
            }
        }
        return null;
    }

    /* renamed from: q */
    public static EditText m29913q(int i, View view) {
        if ((view instanceof EditText) && ((EditText) view).isEnabled()) {
            return (EditText) view;
        }
        if (!(view instanceof ViewGroup) || (view instanceof EG0)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        C14287zx0 m29598w0 = i > 0 ? C10987fk0.m29598w0(0, childCount) : new C14287zx0(childCount - 1, 0, -1);
        int i2 = m29598w0.f62137a;
        int i3 = m29598w0.f62138b;
        int i4 = m29598w0.f62139c;
        if ((i4 <= 0 || i2 > i3) && (i4 >= 0 || i3 > i2)) {
            return null;
        }
        while (true) {
            View childAt = viewGroup.getChildAt(i2);
            AbstractC10379bz0.m10862n(childAt);
            EditText m29913q = m29913q(i, childAt);
            if (m29913q != null) {
                return m29913q;
            }
            if (i2 == i3) {
                return null;
            }
            i2 += i4;
        }
    }

    /* renamed from: r */
    public static final int m29914r(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int m10869u = AbstractC10379bz0.m10869u(((C11847kz0) list.get(i3)).f51293b, i);
            if (m10869u < 0) {
                i2 = i3 + 1;
            } else {
                if (m10869u <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    /* renamed from: s */
    public static final String m29915s(long j, String str, Locale locale, LinkedHashMap linkedHashMap) {
        String str2 = "S:" + str + locale.toLanguageTag();
        Object obj = linkedHashMap.get(str2);
        if (obj == null) {
            obj = DateFormat.getBestDateTimePattern(locale, str);
            linkedHashMap.put(str2, obj);
        }
        String obj2 = obj.toString();
        ZoneId zoneId = C6722ht.f46639d;
        return Uv2.m7469A(j, obj2, locale, linkedHashMap);
    }

    /* renamed from: t */
    public static final void m29916t(C8343w2 c8343w2) {
        int i = K80.f7694b;
        if (c8343w2.f59474b != 1 || c8343w2.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w2, " was passed").toString());
        }
    }

    /* renamed from: u */
    public static final void m29917u(View view, ArrayList arrayList) {
        if ((view instanceof EditText) && ((EditText) view).isEnabled()) {
            AbstractC10379bz0.m10863o(view, "null cannot be cast to non-null type android.widget.EditText");
            arrayList.add((EditText) view);
        } else {
            if (!(view instanceof ViewGroup) || (view instanceof EG0)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                m29917u(viewGroup.getChildAt(i), arrayList);
            }
        }
    }

    /* renamed from: v */
    public static final C12747qX0 m29918v(HL0 hl0, int i, long j, C9107Ik1 c9107Ik1, long j2, C0184Cn c0184Cn, EnumC10270bJ0 enumC10270bJ0, int i2, C12515p31 c12515p31) {
        List list;
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
        Object mo1856e = c9107Ik1.mo1856e(i);
        List list2 = (List) c12515p31.m35548b(i);
        if (list2 != null) {
            list = list2;
        } else {
            List m3060a = hl0.m3060a(i);
            int size = m3060a.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(((InterfaceC11440iX0) m3060a.get(i3)).mo936P(j));
            }
            c12515p31.m33137i(i, arrayList);
            list = arrayList;
        }
        return new C12747qX0(i, i2, list, j2, mo1856e, c0184Cn, enumC10270bJ0);
    }

    /* renamed from: w */
    public static Context m29919w(AbstractC0239Dc abstractC0239Dc) {
        Object m34972o;
        ArrayList arrayList = abstractC0239Dc.f2782a;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                AbstractC0239Dc abstractC0239Dc2 = (AbstractC0239Dc) it.next();
                if (!(abstractC0239Dc2 instanceof C9179Jt1)) {
                    return m29919w(abstractC0239Dc2);
                }
                C9179Jt1 c9179Jt1 = (C9179Jt1) abstractC0239Dc2;
                c9179Jt1.getClass();
                try {
                    UIManager uIManager = c9179Jt1.f7497i;
                    m34972o = uIManager != null ? uIManager.resolveView(c9179Jt1.f7494f) : null;
                } catch (Throwable th) {
                    m34972o = AbstractC13426uh0.m34972o(th);
                }
                if (m34972o instanceof C11411iI1) {
                    m34972o = null;
                }
                View view = (View) m34972o;
                if (view != null) {
                    return view.getContext();
                }
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public static final AbstractC13206tI0 m29920x(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        if (abstractC13206tI0 instanceof Xg2) {
            return ((Xg2) abstractC13206tI0).mo5211G();
        }
        return null;
    }

    /* renamed from: z */
    public static final Object m29921z(Object obj, Object obj2, Long l) {
        C12372oB0 c12372oB0 = obj instanceof C12372oB0 ? (C12372oB0) obj : null;
        if (c12372oB0 == null) {
            return null;
        }
        Object obj3 = c12372oB0.f53825b;
        Object obj4 = c12372oB0.f53824a;
        if (AbstractC10379bz0.m10859k(obj4, obj2) && AbstractC10379bz0.m10859k(obj3, l)) {
            return obj;
        }
        Object m29921z = m29921z(obj4, obj2, l);
        return m29921z == null ? m29921z(obj3, obj2, l) : m29921z;
    }

    /* renamed from: A */
    public abstract String mo28767A();

    /* renamed from: F */
    public abstract Class mo28768F();

    /* renamed from: J */
    public abstract boolean mo28626J();

    /* renamed from: T */
    public abstract void mo28627T(boolean z);

    /* renamed from: U */
    public void mo28769U(AbstractC11627jg0 abstractC11627jg0, ReadableMap readableMap) {
        abstractC11627jg0.mo636A();
        if (readableMap.hasKey("shouldCancelWhenOutside")) {
            abstractC11627jg0.f50224y = readableMap.getBoolean("shouldCancelWhenOutside");
        }
        if (readableMap.hasKey("enabled")) {
            boolean z = readableMap.getBoolean("enabled");
            if (abstractC11627jg0.f50204e != null && abstractC11627jg0.f50208i != z) {
                UiThreadUtil.runOnUiThread(new RunnableC11301hg0(0, abstractC11627jg0));
            }
            abstractC11627jg0.f50208i = z;
        }
        if (readableMap.hasKey("hitSlop")) {
            if (readableMap.getType("hitSlop") == ReadableType.Number) {
                float m34703X = AbstractC13263th0.m34703X((float) readableMap.getDouble("hitSlop"));
                abstractC11627jg0.m31708C(m34703X, m34703X, m34703X, m34703X, Float.NaN, Float.NaN);
            } else {
                ReadableMap map = readableMap.getMap("hitSlop");
                AbstractC10379bz0.m10862n(map);
                float m34703X2 = map.hasKey("horizontal") ? AbstractC13263th0.m34703X((float) map.getDouble("horizontal")) : Float.NaN;
                float f = m34703X2;
                float m34703X3 = map.hasKey("vertical") ? AbstractC13263th0.m34703X((float) map.getDouble("vertical")) : Float.NaN;
                float f2 = m34703X3;
                if (map.hasKey("left")) {
                    m34703X2 = AbstractC13263th0.m34703X((float) map.getDouble("left"));
                }
                if (map.hasKey("top")) {
                    m34703X3 = AbstractC13263th0.m34703X((float) map.getDouble("top"));
                }
                if (map.hasKey("right")) {
                    f = AbstractC13263th0.m34703X((float) map.getDouble("right"));
                }
                if (map.hasKey("bottom")) {
                    f2 = AbstractC13263th0.m34703X((float) map.getDouble("bottom"));
                }
                float m34703X4 = map.hasKey("width") ? AbstractC13263th0.m34703X((float) map.getDouble("width")) : Float.NaN;
                abstractC11627jg0.m31708C(m34703X2, m34703X3, f, f2, m34703X4, map.hasKey("height") ? AbstractC13263th0.m34703X((float) map.getDouble("height")) : Float.NaN);
            }
        }
        if (readableMap.hasKey("needsPointerData")) {
            abstractC11627jg0.f50215p = readableMap.getBoolean("needsPointerData");
        }
        if (readableMap.hasKey("manualActivation")) {
            abstractC11627jg0.f50220u = readableMap.getBoolean("manualActivation");
        }
        if (readableMap.hasKey("mouseButton")) {
            abstractC11627jg0.f50195D = readableMap.getInt("mouseButton");
        }
    }

    /* renamed from: V */
    public abstract void mo28628V(boolean z);

    /* renamed from: j0 */
    public abstract TransformationMethod mo28629j0(TransformationMethod transformationMethod);

    /* renamed from: l */
    public abstract AbstractC11627jg0 mo28770l(ReactApplicationContext reactApplicationContext);

    /* renamed from: m */
    public abstract AbstractC11790kg0 mo28771m(AbstractC11627jg0 abstractC11627jg0);

    /* renamed from: y */
    public abstract InputFilter[] mo28630y(InputFilter[] inputFilterArr);
}
