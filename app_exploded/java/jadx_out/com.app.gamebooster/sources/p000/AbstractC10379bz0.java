package p000;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.StateListAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.PowerManager;
import android.util.Property;
import android.view.View;
import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.internal.mapping.viewconfig.ConfigNormalizerKt;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.unity3d.services.UnityAdsConstants;
import expo.modules.application.ApplicationPackageNameNotFoundException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: bz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC10379bz0 {

    /* renamed from: c */
    public static C14138z11 f22181c;

    /* renamed from: d */
    public static final C7894pV f22182d;

    /* renamed from: e */
    public static final C7894pV f22183e;

    /* renamed from: f */
    public static final C7894pV f22184f;

    /* renamed from: g */
    public static final C7894pV f22185g;

    /* renamed from: h */
    public static final C7894pV f22186h;

    /* renamed from: j */
    public static WeakReference f22188j;

    /* renamed from: a */
    public static final String[] f22179a = {"standard", "accelerate", "decelerate", "linear"};

    /* renamed from: b */
    public static final C14138z11 f22180b = new C14138z11(null, null, null);

    /* renamed from: i */
    public static final int[] f22187i = {R.attr.stateListAnimator};

    static {
        int i = 2;
        f22182d = new C7894pV("STATE_REG", i);
        f22183e = new C7894pV("STATE_COMPLETED", i);
        f22184f = new C7894pV("STATE_CANCELLED", i);
        f22185g = new C7894pV("NO_RESULT", i);
        f22186h = new C7894pV("PARAM_CLAUSE_0", i);
    }

    /* renamed from: A */
    public static String m10818A(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = AbstractC10379bz0.class.getName();
        int i = 0;
        while (!stackTrace[i].getClassName().equals(name)) {
            i++;
        }
        while (stackTrace[i].getClassName().equals(name)) {
            i++;
        }
        StackTraceElement stackTraceElement = stackTrace[i];
        StringBuilder m34593k = AbstractC13186t92.m34593k("Parameter specified as non-null is null: method ", stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName(), ", parameter ");
        m34593k.append(str);
        return m34593k.toString();
    }

    /* renamed from: B */
    public static final Object m10819B(InterfaceC0882NC interfaceC0882NC, AbstractC10695dv1 abstractC10695dv1) {
        if (!interfaceC0882NC.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        C12956rn1 c12956rn1 = (C12956rn1) IK1.m3494s0(interfaceC0882NC).f20647C;
        c12956rn1.getClass();
        return QF0.m5961O(c12956rn1, abstractC10695dv1);
    }

    /* renamed from: C */
    public static final boolean m10820C(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* renamed from: D */
    public static final F92 m10821D(N30 n30, O30 o30) {
        m10865q(n30, ConfigNormalizerKt.STYLES);
        switch (o30.ordinal()) {
            case 0:
                return n30.f9846a;
            case 1:
                return n30.f9847b;
            case 2:
                return n30.f9848c;
            case 3:
                return n30.f9849d;
            case 4:
                return n30.f9850e;
            case 5:
                return n30.f9851f;
            case 6:
                return n30.f9852g;
            case 7:
                return n30.f9853h;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: E */
    public static final long m10822E(long j, boolean z, int i, float f) {
        int m33513h = ((z || i == 2 || i == 4 || i == 5) && C7945qE.m33509d(j)) ? C7945qE.m33513h(j) : Integer.MAX_VALUE;
        if (C7945qE.m33515j(j) != m33513h) {
            m33513h = C10987fk0.m29587r(AbstractC9028Gz0.m2848F(f), C7945qE.m33515j(j), m33513h);
        }
        return Y51.m8394A(0, m33513h, 0, C7945qE.m33512g(j));
    }

    /* renamed from: F */
    public static final HashSet m10823F(Iterable iterable) {
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set mo389f = ((InterfaceC10139aZ0) it.next()).mo389f();
            if (mo389f == null) {
                return null;
            }
            AbstractC8539yz.m36252x0(mo389f, hashSet);
        }
        return hashSet;
    }

    /* renamed from: G */
    public static final InterfaceC14014yF0 m10824G(InterfaceC14014yF0 interfaceC14014yF0) {
        m10865q(interfaceC14014yF0, "<this>");
        return interfaceC14014yF0.getDescriptor().mo107c() ? interfaceC14014yF0 : new C8713Bc1(interfaceC14014yF0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0044, code lost:
    
        m10863o(r0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        r0 = (p000.InterfaceC6464dx) r0;
     */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.C12231nL0 m10825H(p000.InterfaceC6464dx r3) {
        /*
            java.lang.String r0 = "<this>"
            m10865q(r3, r0)
            int r0 = p000.AbstractC0557IR.f6359a
            KU1 r3 = r3.mo2810h()
            ig2 r3 = r3.mo362r0()
            java.util.Collection r3 = r3.mo1042b()
            java.util.Iterator r3 = r3.iterator()
        L17:
            boolean r0 = r3.hasNext()
            r1 = 0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.next()
            tI0 r0 = (p000.AbstractC13206tI0) r0
            boolean r2 = p000.AbstractC11247hI0.m30006y(r0)
            if (r2 != 0) goto L17
            ig2 r0 = r0.mo362r0()
            zx r0 = r0.mo1043c()
            int r2 = p000.AbstractC0420GR.f4973a
            mx r2 = p000.EnumC7707mx.f52833a
            boolean r2 = p000.AbstractC0420GR.m2611m(r0, r2)
            if (r2 != 0) goto L44
            mx r2 = p000.EnumC7707mx.f52835c
            boolean r2 = p000.AbstractC0420GR.m2611m(r0, r2)
            if (r2 == 0) goto L17
        L44:
            java.lang.String r3 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            m10863o(r0, r3)
            dx r0 = (p000.InterfaceC6464dx) r0
            goto L4d
        L4c:
            r0 = r1
        L4d:
            if (r0 != 0) goto L50
            return r1
        L50:
            aZ0 r3 = r0.mo4956a0()
            boolean r2 = r3 instanceof p000.C12231nL0
            if (r2 == 0) goto L5b
            r1 = r3
            nL0 r1 = (p000.C12231nL0) r1
        L5b:
            if (r1 != 0) goto L62
            nL0 r3 = m10825H(r0)
            return r3
        L62:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10379bz0.m10825H(dx):nL0");
    }

    /* renamed from: I */
    public static final InterfaceC14014yF0 m10826I(Object obj, InterfaceC14014yF0... interfaceC14014yF0Arr) {
        Class[] clsArr;
        try {
            if (interfaceC14014yF0Arr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = interfaceC14014yF0Arr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = InterfaceC14014yF0.class;
                }
                clsArr = clsArr2;
            }
            Object invoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(interfaceC14014yF0Arr, interfaceC14014yF0Arr.length));
            if (invoke instanceof InterfaceC14014yF0) {
                return (InterfaceC14014yF0) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    /* renamed from: J */
    public static final boolean m10827J(XD0 xd0) {
        m10865q(xd0, "<this>");
        return AbstractC13019s81.m34065H(xd0).isInterface();
    }

    /* renamed from: K */
    public static final boolean m10828K(int i, int i2, long j) {
        int m33515j = C7945qE.m33515j(j);
        if (i > C7945qE.m33513h(j) || m33515j > i) {
            return false;
        }
        return i2 <= C7945qE.m33512g(j) && C7945qE.m33514i(j) <= i2;
    }

    /* renamed from: L */
    public static final boolean m10829L(InterfaceC1537XB interfaceC1537XB) {
        return (((Configuration) ((C6548fC) interfaceC1537XB).m29357j(AbstractC1010P8.f11356a)).uiMode & 48) == 32;
    }

    /* renamed from: M */
    public static boolean m10830M(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    /* renamed from: N */
    public static C12734qQ1 m10831N(Function2 function2) {
        C12734qQ1 c12734qQ1 = new C12734qQ1();
        c12734qQ1.f55517d = AbstractC10369bv2.m10795q(c12734qQ1, c12734qQ1, function2);
        return c12734qQ1;
    }

    /* renamed from: O */
    public static WritableArray m10832O(JSONArray jSONArray) {
        WritableArray createArray = Arguments.createArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof Boolean) {
                createArray.pushBoolean(jSONArray.getBoolean(i));
            } else if (obj instanceof Number) {
                createArray.pushDouble(jSONArray.getDouble(i));
            } else if (obj instanceof String) {
                createArray.pushString(jSONArray.getString(i));
            } else if (obj instanceof JSONObject) {
                createArray.pushMap(m10833P(jSONArray.getJSONObject(i)));
            } else if (obj instanceof JSONArray) {
                createArray.pushArray(m10832O(jSONArray.getJSONArray(i)));
            } else if (obj == JSONObject.NULL) {
                createArray.pushNull();
            }
        }
        return createArray;
    }

    /* renamed from: P */
    public static WritableMap m10833P(JSONObject jSONObject) {
        WritableMap createMap = Arguments.createMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof Boolean) {
                createMap.putBoolean(next, jSONObject.getBoolean(next));
            } else if (obj instanceof Number) {
                createMap.putDouble(next, jSONObject.getDouble(next));
            } else if (obj instanceof String) {
                createMap.putString(next, jSONObject.getString(next));
            } else if (obj instanceof JSONObject) {
                createMap.putMap(next, m10833P(jSONObject.getJSONObject(next)));
            } else if (obj instanceof JSONArray) {
                createMap.putArray(next, m10832O(jSONObject.getJSONArray(next)));
            } else if (obj == JSONObject.NULL) {
                createMap.putNull(next);
            }
        }
        return createMap;
    }

    /* renamed from: Q */
    public static final void m10834Q(C11602jW1 c11602jW1, InterfaceC8521yh interfaceC8521yh, int i) {
        while (true) {
            int i2 = c11602jW1.f50065v;
            if (i > i2 && i < c11602jW1.f50064u) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            c11602jW1.m31553M();
            if (c11602jW1.m31585y(c11602jW1.f50065v)) {
                interfaceC8521yh.mo252r();
            }
            c11602jW1.m31570j();
        }
    }

    /* renamed from: R */
    public static final long m10835R(C9612Ru0 c9612Ru0, EnumC8937Fg1 enumC8937Fg1, C9558Qu0 c9558Qu0) {
        float intBitsToFloat;
        long floatToRawIntBits;
        long j;
        if (enumC8937Fg1 == null) {
            return c9612Ru0.f13444c;
        }
        int i = c9558Qu0.f12768a;
        if (i == 1) {
            intBitsToFloat = Float.intBitsToFloat((int) (c9612Ru0.f13444c >> 32));
        } else {
            if (i != 2) {
                return c9612Ru0.f13444c;
            }
            intBitsToFloat = Float.intBitsToFloat((int) (c9612Ru0.f13444c & 4294967295L));
        }
        if (enumC8937Fg1 == EnumC8937Fg1.f4455b) {
            long floatToRawIntBits2 = Float.floatToRawIntBits(intBitsToFloat);
            floatToRawIntBits = Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            j = floatToRawIntBits2 << 32;
        } else {
            long floatToRawIntBits3 = Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            floatToRawIntBits = Float.floatToRawIntBits(intBitsToFloat);
            j = floatToRawIntBits3 << 32;
        }
        return j | (4294967295L & floatToRawIntBits);
    }

    /* renamed from: S */
    public static final long m10836S(C9612Ru0 c9612Ru0, EnumC8937Fg1 enumC8937Fg1, C9558Qu0 c9558Qu0) {
        float intBitsToFloat;
        long j = c9612Ru0.f13448g;
        if (enumC8937Fg1 == null) {
            return j;
        }
        int i = c9558Qu0.f12768a;
        if (i == 1) {
            intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        } else {
            if (i != 2) {
                return j;
            }
            intBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        }
        if (enumC8937Fg1 == EnumC8937Fg1.f4455b) {
            return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) & 4294967295L);
        }
        return (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) << 32);
    }

    /* renamed from: T */
    public static JSONArray m10837T(ReadableArray readableArray) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < readableArray.size(); i++) {
            switch (FB0.f4072a[readableArray.getType(i).ordinal()]) {
                case 1:
                    jSONArray.put(JSONObject.NULL);
                    break;
                case 2:
                    jSONArray.put(readableArray.getBoolean(i));
                    break;
                case 3:
                    jSONArray.put(readableArray.getDouble(i));
                    break;
                case 4:
                    jSONArray.put(readableArray.getString(i));
                    break;
                case 5:
                    jSONArray.put(m10838U(readableArray.getMap(i)));
                    break;
                case 6:
                    jSONArray.put(m10837T(readableArray.getArray(i)));
                    break;
            }
        }
        return jSONArray;
    }

    /* renamed from: U */
    public static JSONObject m10838U(ReadableMap readableMap) {
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            switch (FB0.f4072a[readableMap.getType(nextKey).ordinal()]) {
                case 1:
                    jSONObject.put(nextKey, JSONObject.NULL);
                    break;
                case 2:
                    jSONObject.put(nextKey, readableMap.getBoolean(nextKey));
                    break;
                case 3:
                    jSONObject.put(nextKey, readableMap.getDouble(nextKey));
                    break;
                case 4:
                    jSONObject.put(nextKey, readableMap.getString(nextKey));
                    break;
                case 5:
                    jSONObject.put(nextKey, m10838U(readableMap.getMap(nextKey)));
                    break;
                case 6:
                    jSONObject.put(nextKey, m10837T(readableMap.getArray(nextKey)));
                    break;
            }
        }
        return jSONObject;
    }

    /* renamed from: V */
    public static final N30 m10839V(InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        AssetManager assets = ((Context) c6548fC.m29357j(AbstractC1010P8.f11357b)).getAssets();
        boolean m29349f = c6548fC.m29349f(assets);
        Object m29325L = c6548fC.m29325L();
        Object obj = C1472WB.f16785a;
        if (m29349f || m29325L == obj) {
            m10862n(assets);
            m29325L = new C9303Mb0(AbstractC7626li.m32282a0(new C1533X7[]{Y51.m8418a("fonts/Ubuntu-Regular.ttf", assets, C12432oc0.f54095e)}));
            c6548fC.m29358j0(m29325L);
        }
        AbstractC9087Ib0 abstractC9087Ib0 = (AbstractC9087Ib0) m29325L;
        boolean m29349f2 = c6548fC.m29349f(assets);
        Object m29325L2 = c6548fC.m29325L();
        if (m29349f2 || m29325L2 == obj) {
            m10862n(assets);
            m29325L2 = new C9303Mb0(AbstractC7626li.m32282a0(new C1533X7[]{Y51.m8418a("fonts/Ubuntu-Medium.ttf", assets, C12432oc0.f54096f)}));
            c6548fC.m29358j0(m29325L2);
        }
        AbstractC9087Ib0 abstractC9087Ib02 = (AbstractC9087Ib0) m29325L2;
        boolean m29349f3 = c6548fC.m29349f(assets);
        Object m29325L3 = c6548fC.m29325L();
        if (m29349f3 || m29325L3 == obj) {
            m10862n(assets);
            m29325L3 = new C9303Mb0(AbstractC7626li.m32282a0(new C1533X7[]{Y51.m8418a("fonts/Ubuntu-Bold.ttf", assets, C12432oc0.f54097g)}));
            c6548fC.m29358j0(m29325L3);
        }
        AbstractC9087Ib0 abstractC9087Ib03 = (AbstractC9087Ib0) m29325L3;
        boolean m29349f4 = c6548fC.m29349f(assets);
        Object m29325L4 = c6548fC.m29325L();
        if (m29349f4 || m29325L4 == obj) {
            m10862n(assets);
            m29325L4 = new C9303Mb0(AbstractC7626li.m32282a0(new C1533X7[]{Y51.m8418a("fonts/Organetto-UltraBoldSemiExt.ttf", assets, C12432oc0.f54095e)}));
            c6548fC.m29358j0(m29325L4);
        }
        AbstractC9087Ib0 abstractC9087Ib04 = (AbstractC9087Ib0) m29325L4;
        boolean m29349f5 = c6548fC.m29349f(abstractC9087Ib04) | c6548fC.m29349f(abstractC9087Ib03) | c6548fC.m29349f(abstractC9087Ib02) | c6548fC.m29349f(abstractC9087Ib0);
        Object m29325L5 = c6548fC.m29325L();
        if (m29349f5 || m29325L5 == obj) {
            C12432oc0 c12432oc0 = C12432oc0.f54095e;
            F92 f92 = new F92(0L, AbstractC14007yB2.m36001E(24), c12432oc0, abstractC9087Ib04, AbstractC14007yB2.m36001E(0), 0, AbstractC14007yB2.m36001E(32), 16645977);
            C12432oc0 c12432oc02 = C12432oc0.f54097g;
            F92 f922 = new F92(0L, AbstractC14007yB2.m36001E(32), c12432oc02, abstractC9087Ib03, AbstractC14007yB2.m36001E(0), 0, AbstractC14007yB2.m36001E(40), 16645977);
            F92 f923 = new F92(0L, AbstractC14007yB2.m36001E(24), c12432oc02, abstractC9087Ib03, AbstractC14007yB2.m36001E(0), 0, AbstractC14007yB2.m36001E(32), 16645977);
            F92 f924 = new F92(0L, AbstractC14007yB2.m36001E(18), c12432oc02, abstractC9087Ib03, AbstractC14007yB2.m36001E(0), 0, AbstractC14007yB2.m36001E(24), 16645977);
            F92 f925 = new F92(0L, AbstractC14007yB2.m36001E(16), c12432oc0, abstractC9087Ib0, AbstractC14007yB2.m36001E(0), 0, AbstractC14007yB2.m36001E(20), 16645977);
            F92 f926 = new F92(0L, AbstractC14007yB2.m36001E(12), c12432oc0, abstractC9087Ib0, AbstractC14007yB2.m36001E(0), 0, AbstractC14007yB2.m36001E(16), 16645977);
            C12432oc0 c12432oc03 = C12432oc0.f54096f;
            Object n30 = new N30(f92, f922, f923, f924, f925, f926, new F92(0L, AbstractC14007yB2.m36001E(16), c12432oc03, abstractC9087Ib02, AbstractC14007yB2.m36001E(0), 0, AbstractC14007yB2.m36001E(20), 16645977), new F92(0L, AbstractC14007yB2.m36001E(14), c12432oc03, abstractC9087Ib02, AbstractC14007yB2.m36001E(0), 0, AbstractC14007yB2.m36001E(20), 16645977));
            c6548fC.m29358j0(n30);
            m29325L5 = n30;
        }
        return (N30) m29325L5;
    }

    /* renamed from: W */
    public static void m10840W(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    /* renamed from: X */
    public static void m10841X(C0977Oe c0977Oe, float f) {
        int integer = c0977Oe.getResources().getInteger(2131427331);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, 2130969911, -2130969912}, ObjectAnimator.ofFloat(c0977Oe, "elevation", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(j));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(c0977Oe, "elevation", f).setDuration(j));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(c0977Oe, "elevation", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(0L));
        c0977Oe.setStateListAnimator(stateListAnimator);
    }

    /* renamed from: Y */
    public static void m10842Y(int i, Drawable drawable) {
        drawable.setTint(i);
    }

    /* renamed from: Z */
    public static void m10843Z(Drawable drawable, ColorStateList colorStateList) {
        drawable.setTintList(colorStateList);
    }

    /* renamed from: a */
    public static final C1372Uh m10844a(InterfaceC14014yF0 interfaceC14014yF0) {
        m10865q(interfaceC14014yF0, "elementSerializer");
        return new C1372Uh(interfaceC14014yF0, 0);
    }

    /* renamed from: a0 */
    public static void m10845a0(Drawable drawable, PorterDuff.Mode mode) {
        drawable.setTintMode(mode);
    }

    /* renamed from: b */
    public static final void m10846b(final InterfaceC11202h11 interfaceC11202h11, final float f, final int i, InterfaceC1537XB interfaceC1537XB, final int i2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1956202369);
        int i3 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i2 | 432;
        if (c6548fC.m29327O(i3 & 1, (i3 & 147) != 146)) {
            f = 48;
            InterfaceC11202h11 m9433l = AbstractC1783b.m9433l(interfaceC11202h11, f);
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = new SB0(12);
                c6548fC.m29358j0(m29325L);
            }
            AbstractC12602pe0.m33353b((Function1) m29325L, m9433l, null, c6548fC, 0, 4);
            i = 1000;
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(f, i, i2) { // from class: rQ0

                /* renamed from: b */
                public final /* synthetic */ float f56150b;

                /* renamed from: c */
                public final /* synthetic */ int f56151c;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(1);
                    AbstractC10379bz0.m10846b(InterfaceC11202h11.this, this.f56150b, this.f56151c, (InterfaceC1537XB) obj, m1345r0);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: b0 */
    public static String m10847b0(Object obj, String str) {
        return str + obj;
    }

    /* renamed from: c */
    public static final C8726Bj0 m10848c(InterfaceC14014yF0 interfaceC14014yF0) {
        return new C8726Bj0(C13488v12.f58779a, interfaceC14014yF0, 1);
    }

    /* renamed from: c0 */
    public static void m10849c0() {
        throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* renamed from: d */
    public static final void m10850d(InterfaceC10978fh0 interfaceC10978fh0, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1380468206);
        if ((((c6548fC.m29349f(interfaceC10978fh0) ? 4 : 2) | i) & 3) == 2 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            NX1 nx1 = NX1.f10244b;
            c6548fC.m29338Z(-1115894518);
            c6548fC.m29338Z(1886828752);
            if (!(c6548fC.f44765a instanceof C8453xh)) {
                AbstractC12937rh0.m33894B();
                throw null;
            }
            c6548fC.m29335W();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(new C7684ma((InterfaceC13254te0) nx1, 12));
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, interfaceC10978fh0, C11089gK1.f45521I);
            c6548fC.m29367p(true);
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C7711n0(interfaceC10978fh0, i, 9);
        }
    }

    /* renamed from: d0 */
    public static void m10851d0(String str) {
        UninitializedPropertyAccessException uninitializedPropertyAccessException = new UninitializedPropertyAccessException(AbstractC8323vk.m35203n("lateinit property ", str, " has not been initialized"));
        m10840W(uninitializedPropertyAccessException, AbstractC10379bz0.class.getName());
        throw uninitializedPropertyAccessException;
    }

    /* renamed from: e */
    public static final void m10852e(CY1 cy1, C9612Ru0 c9612Ru0, EnumC8937Fg1 enumC8937Fg1, C9558Qu0 c9558Qu0, C10044Zu0 c10044Zu0, long j) {
        float intBitsToFloat;
        ArrayList arrayList = c10044Zu0.f19682b;
        long j2 = c9612Ru0.f13444c;
        boolean z = c9612Ru0.f13445d;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (c9612Ru0.f13444c & 4294967295L));
        boolean z2 = c9612Ru0.f13449h;
        if (!z2 && z) {
            c10044Zu0.f19681a = 0;
            arrayList.clear();
        }
        if (!m10855g(c9612Ru0) && (z2 || !z)) {
            if (arrayList.size() == 3) {
                int i = c10044Zu0.f19681a;
                c10044Zu0.f19681a = i + 1;
                arrayList.set(i, c9612Ru0);
            } else {
                arrayList.add(c9612Ru0);
            }
            if (c10044Zu0.f19681a == 3) {
                c10044Zu0.f19681a = 0;
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (((C9612Ru0) arrayList.get(i2)).f13444c >> 32))));
            }
            intBitsToFloat2 = (float) AbstractC8207tz.m34789K0(arrayList2);
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(Float.valueOf(Float.intBitsToFloat((int) (((C9612Ru0) arrayList.get(i3)).f13444c & 4294967295L))));
            }
            intBitsToFloat3 = (float) AbstractC8207tz.m34789K0(arrayList3);
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L);
        if (enumC8937Fg1 != null) {
            int i4 = c9558Qu0.f12768a;
            if (i4 == 1) {
                intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
            } else if (i4 == 2) {
                intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
            }
            floatToRawIntBits = enumC8937Fg1 == EnumC8937Fg1.f4455b ? (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) & 4294967295L) : (Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L);
        }
        ((C8170tQ) cy1.f2029a).m34644a(c9612Ru0.f13443b, C13089sd1.m34282g(floatToRawIntBits, j));
    }

    /* renamed from: e0 */
    public static String m10853e0(char c) {
        Locale locale = Locale.ENGLISH;
        m10865q(locale, "locale");
        String valueOf = String.valueOf(c);
        m10863o(valueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = valueOf.toUpperCase(locale);
        m10864p(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            String valueOf2 = String.valueOf(c);
            m10863o(valueOf2, "null cannot be cast to non-null type java.lang.String");
            String upperCase2 = valueOf2.toUpperCase(Locale.ROOT);
            m10864p(upperCase2, "toUpperCase(...)");
            if (upperCase.equals(upperCase2)) {
                return String.valueOf(Character.toTitleCase(c));
            }
        } else if (c != 329) {
            char charAt = upperCase.charAt(0);
            String substring = upperCase.substring(1);
            m10864p(substring, "substring(...)");
            String lowerCase = substring.toLowerCase(Locale.ROOT);
            m10864p(lowerCase, "toLowerCase(...)");
            return charAt + lowerCase;
        }
        return upperCase;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003c -> B:10:0x003f). Please report as a decompilation issue!!! */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m10854f(p000.InterfaceC7978ql r7, p000.AbstractC7556km r8) {
        /*
            boolean r0 = r8 instanceof p000.YI1
            if (r0 == 0) goto L13
            r0 = r8
            YI1 r0 = (p000.YI1) r0
            int r1 = r0.f18473h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18473h = r1
            goto L18
        L13:
            YI1 r0 = new YI1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f18472g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f18473h
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            ql r7 = r0.f18471f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L3f
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p000.AbstractC13426uh0.m34954S(r8)
        L34:
            r0.f18471f = r7
            r0.f18473h = r3
            java.lang.Object r8 = p000.InterfaceC7978ql.m33680D(r7, r0)
            if (r8 != r1) goto L3f
            return r1
        L3f:
            Lp1 r8 = (p000.C9279Lp1) r8
            int r2 = r8.f8967d
            java.lang.Object r8 = r8.f8964a
            r2 = r2 & 66
            if (r2 == 0) goto L34
            r2 = r8
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r4 = 0
            r5 = r4
        L52:
            if (r5 >= r2) goto L64
            java.lang.Object r6 = r8.get(r5)
            Up1 r6 = (p000.C9765Up1) r6
            boolean r6 = p000.AbstractC12586pY0.m33278f(r6)
            if (r6 != 0) goto L61
            goto L34
        L61:
            int r5 = r5 + 1
            goto L52
        L64:
            java.lang.Object r7 = r8.get(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10379bz0.m10854f(ql, km):java.lang.Object");
    }

    /* renamed from: g */
    public static final boolean m10855g(C9612Ru0 c9612Ru0) {
        return c9612Ru0.f13449h && !c9612Ru0.f13445d;
    }

    /* renamed from: h */
    public static final PackageInfo m10856h(PackageManager packageManager, String str) {
        PackageInfo packageInfo;
        PackageManager.PackageInfoFlags of;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                of = PackageManager.PackageInfoFlags.of(0);
                packageInfo = packageManager.getPackageInfo(str, of);
            } else {
                packageInfo = packageManager.getPackageInfo(str, 0);
            }
            m10862n(packageInfo);
            return packageInfo;
        } catch (PackageManager.NameNotFoundException e) {
            throw new ApplicationPackageNameNotFoundException("Unable to get install time of this application. Could not get package info or package name.", e);
        }
    }

    /* renamed from: i */
    public static void m10857i(Context context) {
        PowerManager.WakeLock wakeLock = AbstractServiceC9590Rj0.f13305b;
        if (wakeLock == null || !wakeLock.isHeld()) {
            Object systemService = context.getSystemService("power");
            m10863o(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, AbstractServiceC9590Rj0.class.getCanonicalName());
            newWakeLock.setReferenceCounted(false);
            newWakeLock.acquire();
            AbstractServiceC9590Rj0.f13305b = newWakeLock;
        }
    }

    /* renamed from: j */
    public static boolean m10858j(float f, Float f2) {
        return f2 != null && f2.floatValue() == f;
    }

    /* renamed from: k */
    public static boolean m10859k(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: l */
    public static InterfaceC11202h11 m10860l(InterfaceC11202h11 interfaceC11202h11, float f) {
        return interfaceC11202h11.then(new C8055ri(f));
    }

    /* renamed from: m */
    public static void m10861m(Object obj, String str) {
        if (obj != null) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException(str.concat(" must not be null"));
        m10840W(illegalStateException, AbstractC10379bz0.class.getName());
        throw illegalStateException;
    }

    /* renamed from: n */
    public static void m10862n(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        m10840W(nullPointerException, AbstractC10379bz0.class.getName());
        throw nullPointerException;
    }

    /* renamed from: o */
    public static void m10863o(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        m10840W(nullPointerException, AbstractC10379bz0.class.getName());
        throw nullPointerException;
    }

    /* renamed from: p */
    public static void m10864p(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        m10840W(nullPointerException, AbstractC10379bz0.class.getName());
        throw nullPointerException;
    }

    /* renamed from: q */
    public static void m10865q(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(m10818A(str));
        m10840W(nullPointerException, AbstractC10379bz0.class.getName());
        throw nullPointerException;
    }

    /* renamed from: r */
    public static void m10866r(Object obj, String str) {
        if (obj != null) {
            return;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(m10818A(str));
        m10840W(illegalArgumentException, AbstractC10379bz0.class.getName());
        throw illegalArgumentException;
    }

    /* renamed from: s */
    public static void m10867s(int i) {
        if (2 > i || i >= 37) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "radix ", " was not in valid range ");
            m4814u.append(new C8754Bx0(2, 36, 1));
            throw new IllegalArgumentException(m4814u.toString());
        }
    }

    /* renamed from: t */
    public static final C10242b72 m10868t(InterfaceC0620JQ interfaceC0620JQ) {
        C12528p72 c12528p72;
        Z62 z62 = new Z62();
        AbstractC9028Gz0.m2872b0(interfaceC0620JQ, C10569d72.f43163a, new C11441iX1(new C11441iX1(z62, 4), new C1391V(1, z62, Z62.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0, 15)));
        E31 e31 = new E31();
        E31 e312 = z62.f19017a;
        Object[] objArr = e312.f3111a;
        int i = e312.f3112b;
        int i2 = 0;
        boolean z = true;
        AbstractC10079a72 abstractC10079a72 = null;
        while (true) {
            c12528p72 = C12528p72.f54596b;
            if (i2 >= i) {
                break;
            }
            AbstractC10079a72 abstractC10079a722 = (AbstractC10079a72) objArr[i2];
            if (!z || abstractC10079a722 != c12528p72) {
                if (abstractC10079a722 != c12528p72 || abstractC10079a72 != c12528p72) {
                    if (abstractC10079a722 != c12528p72) {
                        E31 e313 = z62.f19018b;
                        Object[] objArr2 = e313.f3111a;
                        int i3 = e313.f3112b;
                        for (int i4 = 0; i4 < i3; i4++) {
                            if (((Boolean) ((Function1) objArr2[i4]).invoke(abstractC10079a722)).booleanValue()) {
                            }
                        }
                    }
                    e31.m1768a(abstractC10079a722);
                    z = false;
                    abstractC10079a72 = abstractC10079a722;
                }
                z = false;
                break;
            }
            i2++;
        }
        if (((AbstractC10079a72) (e31.m1775h() ? null : e31.f3111a[e31.f3112b - 1])) == c12528p72) {
            e31.m1778k(e31.f3112b - 1);
        }
        C31 c31 = e31.f3113c;
        if (c31 == null) {
            c31 = new C31(e31, 0);
            e31.f3113c = c31;
        }
        return new C10242b72(c31);
    }

    /* renamed from: u */
    public static int m10869u(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    /* renamed from: v */
    public static int m10870v(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:58|(1:(2:60|(1:63)(1:62))(2:111|112))|(5:106|107|108|(8:80|81|(1:(3:83|(1:101)(1:(1:89)(2:86|87))|88)(2:102|(1:104)))|90|(1:100)(1:94)|95|(1:97)|99)|(1:79)(5:70|(4:72|(1:74)|76|77)|78|76|77))|65|(1:67)|80|81|(2:(0)(0)|88)|90|(1:92)|100|95|(0)|99|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0112, code lost:
    
        if (r12 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x00c8, code lost:
    
        if (r11 == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01ce, code lost:
    
        if (r1.mo3768b(r0).equals(r1.mo3768b(p000.C11332hq1.class)) != false) goto L107;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x018f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0178 A[Catch: NoSuchFieldException -> 0x01a7, TryCatch #0 {NoSuchFieldException -> 0x01a7, blocks: (B:81:0x016b, B:83:0x0178, B:92:0x0194, B:94:0x019a, B:95:0x01a0, B:97:0x01a4, B:88:0x018c), top: B:80:0x016b }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a4 A[Catch: NoSuchFieldException -> 0x01a7, TRY_LEAVE, TryCatch #0 {NoSuchFieldException -> 0x01a7, blocks: (B:81:0x016b, B:83:0x0178, B:92:0x0194, B:94:0x019a, B:95:0x01a0, B:97:0x01a4, B:88:0x018c), top: B:80:0x016b }] */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.InterfaceC14014yF0 m10871w(p000.XD0 r16, p000.InterfaceC14014yF0... r17) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10379bz0.m10871w(XD0, yF0[]):yF0");
    }

    /* renamed from: x */
    public static final ArrayList m10872x(ArrayList arrayList, Collection collection, InterfaceC9850We0 interfaceC9850We0) {
        m10865q(collection, "oldValueParameters");
        arrayList.size();
        collection.size();
        ArrayList m34782A1 = AbstractC8207tz.m34782A1(arrayList, collection);
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(m34782A1, 10));
        Iterator it = m34782A1.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) pair.f51157a;
            Ml2 ml2 = (Ml2) pair.f51158b;
            int i = ml2.f9615g;
            InterfaceC1368Ud annotations = ml2.getAnnotations();
            C12352o41 name = ml2.getName();
            m10864p(name, "getName(...)");
            boolean m4780I0 = ml2.m4780I0();
            boolean z = ml2.f9617i;
            boolean z2 = ml2.f9618j;
            AbstractC13206tI0 m30010f = ml2.f9619k != null ? AbstractC0557IR.m3549j(interfaceC9850We0).mo3720e().m30010f(abstractC13206tI0) : null;
            IX1 source = ml2.getSource();
            m10864p(source, "getSource(...)");
            arrayList2.add(new Ml2(interfaceC9850We0, null, i, annotations, name, abstractC13206tI0, m4780I0, z, z2, m30010f, source));
        }
        return arrayList2;
    }

    /* renamed from: y */
    public static ObjectAnimator m10873y(View view, C12275ne2 c12275ne2, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator, NV1 nv1) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (((int[]) c12275ne2.f53355b.getTag(2131362633)) != null) {
            f = (r2[0] - i) + translationX;
            f2 = (r2[1] - i2) + translationY;
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
        if (f == f3 && f2 == f4) {
            return null;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f, f3), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f2, f4));
        C12440oe2 c12440oe2 = new C12440oe2(view, c12275ne2.f53355b, translationX, translationY);
        nv1.m11103a(c12440oe2);
        ofPropertyValuesHolder.addListener(c12440oe2);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }

    /* renamed from: z */
    public static WritableMap m10874z(AbstractC11627jg0 abstractC11627jg0) {
        WritableMap createMap = Arguments.createMap();
        m10864p(createMap, "createMap(...)");
        createMap.putInt("handlerTag", abstractC11627jg0.f50203d);
        createMap.putInt("state", abstractC11627jg0.f50205f);
        createMap.putInt("numberOfTouches", abstractC11627jg0.f50213n);
        createMap.putInt("eventType", abstractC11627jg0.f50212m);
        createMap.putInt("pointerType", abstractC11627jg0.f50194C);
        WritableArray writableArray = abstractC11627jg0.f50210k;
        abstractC11627jg0.f50210k = null;
        if (writableArray == null) {
            writableArray = Arguments.createArray();
            m10864p(writableArray, "createArray(...)");
        }
        createMap.putArray("changedTouches", writableArray);
        WritableArray writableArray2 = abstractC11627jg0.f50211l;
        abstractC11627jg0.f50211l = null;
        if (writableArray2 == null) {
            writableArray2 = Arguments.createArray();
            m10864p(writableArray2, "createArray(...)");
        }
        createMap.putArray("allTouches", writableArray2);
        if (abstractC11627jg0.f50198G && abstractC11627jg0.f50205f == 4) {
            createMap.putInt("state", 2);
        }
        return createMap;
    }
}
