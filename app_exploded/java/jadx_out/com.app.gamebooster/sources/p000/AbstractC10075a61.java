package p000;

import android.content.Context;
import android.graphics.Path;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.WindowInsets;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.foundation.layout.FillElement;
import androidx.media3.common.ParserException;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.executor.FutureC5932b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: a61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC10075a61 {

    /* renamed from: a */
    public static InterfaceC10238b61 f19809a;

    /* renamed from: b */
    public static final C1058Ps f19810b = new C1058Ps(14);

    /* renamed from: c */
    public static final C1058Ps f19811c = new C1058Ps(15);

    /* renamed from: d */
    public static final Y81 f19812d = new Y81(23);

    /* renamed from: e */
    public static final C13561vW1 f19813e = new C13561vW1(1);

    /* renamed from: f */
    public static final C12746qW1 f19814f = new C12746qW1(0);

    /* renamed from: g */
    public static C9714Tr0 f19815g;

    /* renamed from: h */
    public static Context f19816h;

    /* renamed from: A */
    public static final long m9126A(long j, EnumC6439dY enumC6439dY, EnumC6439dY enumC6439dY2) {
        AbstractC10379bz0.m10865q(enumC6439dY, "sourceUnit");
        AbstractC10379bz0.m10865q(enumC6439dY2, "targetUnit");
        return enumC6439dY2.f43427a.convert(j, enumC6439dY.f43427a);
    }

    /* renamed from: A0 */
    public static final String m9127A0(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    /* renamed from: B */
    public static final long m9128B(long j, EnumC6439dY enumC6439dY, EnumC6439dY enumC6439dY2) {
        AbstractC10379bz0.m10865q(enumC6439dY, "sourceUnit");
        AbstractC10379bz0.m10865q(enumC6439dY2, "targetUnit");
        return enumC6439dY2.f43427a.convert(j, enumC6439dY.f43427a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B0 */
    public static C8469xx m9129B0(InterfaceC8537yx interfaceC8537yx, InterfaceC10108aJ1 interfaceC10108aJ1) {
        if (interfaceC10108aJ1 instanceof KU1) {
            AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) interfaceC10108aJ1;
            return new C8469xx(interfaceC8537yx, new Qg2(AbstractC11792kg2.f51061b.m36206f(abstractC13206tI0.mo362r0(), abstractC13206tI0.mo360l0())));
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC10108aJ1);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC10108aJ1.getClass(), sb).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C9789Vb0 m9130C(android.content.Context r13) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Le
            eO r0 = new eO
            r1 = 18
            r0.<init>(r1)
            goto L15
        Le:
            V81 r0 = new V81
            r1 = 18
            r0.<init>(r1)
        L15:
            android.content.pm.PackageManager r1 = r13.getPackageManager()
            java.lang.String r2 = "Package manager required to locate emoji font provider"
            p000.AbstractC12776qh2.m33656q(r1, r2)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "androidx.content.action.LOAD_EMOJI_FONT"
            r2.<init>(r3)
            r3 = 0
            java.util.List r2 = r1.queryIntentContentProviders(r2, r3)
            java.util.Iterator r2 = r2.iterator()
        L2e:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r2.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ProviderInfo r4 = r4.providerInfo
            if (r4 == 0) goto L2e
            android.content.pm.ApplicationInfo r6 = r4.applicationInfo
            if (r6 == 0) goto L2e
            int r6 = r6.flags
            r7 = 1
            r6 = r6 & r7
            if (r6 != r7) goto L2e
            goto L4b
        L4a:
            r4 = r5
        L4b:
            if (r4 != 0) goto L4f
        L4d:
            r6 = r5
            goto L8a
        L4f:
            java.lang.String r7 = r4.authority     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            java.lang.String r8 = r4.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            android.content.pm.Signature[] r0 = r0.mo7581n(r1, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            r1.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            int r2 = r0.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
        L5d:
            if (r3 >= r2) goto L6b
            r4 = r0[r3]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            byte[] r4 = r4.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            r1.add(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            int r3 = r3 + 1
            goto L5d
        L6b:
            java.util.List r10 = java.util.Collections.singletonList(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            Tb0 r6 = new Tb0     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            java.lang.String r9 = "emojicompat-emoji-font"
            r11 = 0
            r12 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            goto L8a
        L79:
            r0 = move-exception
            io.sentry.t2 r1 = io.sentry.EnumC7361t2.ERROR
            java.lang.String r2 = "emoji2.text.DefaultEmojiConfig"
            io.sentry.android.core.AbstractC6925S.m30744a(r2, r1, r5, r0)
            io.sentry.x2 r1 = io.sentry.EnumC7421x2.FATAL
            io.sentry.android.core.AbstractC6925S.m30745b(r1, r5, r0)
            android.util.Log.wtf(r2, r0)
            goto L4d
        L8a:
            if (r6 != 0) goto L8d
            goto L97
        L8d:
            Vb0 r5 = new Vb0
            Ub0 r0 = new Ub0
            r0.<init>(r13, r6)
            r5.<init>(r0)
        L97:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10075a61.m9130C(android.content.Context):Vb0");
    }

    /* renamed from: C0 */
    public static Collection m9131C0(InterfaceC11629jg2 interfaceC11629jg2) {
        AbstractC10379bz0.m10865q(interfaceC11629jg2, "$receiver");
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            Collection mo1042b = ((InterfaceC11466ig2) interfaceC11629jg2).mo1042b();
            AbstractC10379bz0.m10864p(mo1042b, "getSupertypes(...)");
            return mo1042b;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* renamed from: D */
    public static RQ1 m9132D(RQ1 rq1, InterfaceC10161ag2 interfaceC10161ag2, List list) {
        AbstractC10379bz0.m10865q(interfaceC10161ag2, "typeAliasDescriptor");
        List parameters = ((C7609lS) interfaceC10161ag2).f51569i.getParameters();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(parameters, 10));
        Iterator it = parameters.iterator();
        while (it.hasNext()) {
            arrayList.add(((Eg2) it.next()).mo191a());
        }
        return new RQ1(rq1, interfaceC10161ag2, list, AbstractC10949fW0.m29447t0(AbstractC8207tz.m34782A1(arrayList, list)));
    }

    /* renamed from: D0 */
    public static C7473jU m9133D0(int i, E50 e50) {
        boolean z = false;
        return new C7473jU(new C13454uq1(i), e50, f19812d, z, 6);
    }

    /* renamed from: E */
    public static AbstractC11967lk2 m9134E(InterfaceC8537yx interfaceC8537yx, InterfaceC10108aJ1 interfaceC10108aJ1, InterfaceC10108aJ1 interfaceC10108aJ12) {
        AbstractC10379bz0.m10865q(interfaceC10108aJ1, "lowerBound");
        AbstractC10379bz0.m10865q(interfaceC10108aJ12, "upperBound");
        if (!(interfaceC10108aJ1 instanceof KU1)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(interfaceC8537yx);
            sb.append(", ");
            throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC8537yx.getClass(), sb).toString());
        }
        if (interfaceC10108aJ12 instanceof KU1) {
            return AbstractC11621je0.m31696y((KU1) interfaceC10108aJ1, (KU1) interfaceC10108aJ12);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC8537yx);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC8537yx.getClass(), sb2).toString());
    }

    /* renamed from: E0 */
    public static final void m9135E0(C9279Lp1 c9279Lp1, long j, Function1 function1, boolean z) {
        MotionEvent m4548a = c9279Lp1.m4548a();
        if (m4548a == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
        }
        int action = m4548a.getAction();
        if (z) {
            m4548a.setAction(3);
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        m4548a.offsetLocation(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
        function1.invoke(m4548a);
        m4548a.offsetLocation(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        m4548a.setAction(action);
    }

    /* renamed from: F */
    public static boolean m9136F(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            if (set.size() == set2.size()) {
                return set.containsAll(set2);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* renamed from: F0 */
    public static C9576Rc0 m9137F0(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "shortName");
        String m32911b = c12352o41.m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        return new C9576Rc0(new C9630Sc0(m32911b, C9576Rc0.f13236c.f13237a, c12352o41));
    }

    /* renamed from: G */
    public static C11431iS1 m9138G(Set set, InterfaceC9551Qq1 interfaceC9551Qq1) {
        if (!(set instanceof SortedSet)) {
            if (!(set instanceof C11431iS1)) {
                set.getClass();
                return new C11431iS1(set, interfaceC9551Qq1);
            }
            C11431iS1 c11431iS1 = (C11431iS1) set;
            InterfaceC9551Qq1 interfaceC9551Qq12 = c11431iS1.f47121b;
            interfaceC9551Qq12.getClass();
            return new C11431iS1(c11431iS1.f47120a, new C9659Sq1(Arrays.asList(interfaceC9551Qq12, interfaceC9551Qq1)));
        }
        Set set2 = (SortedSet) set;
        if (!(set2 instanceof C11431iS1)) {
            set2.getClass();
            return new C11594jS1(set2, interfaceC9551Qq1);
        }
        C11431iS1 c11431iS12 = (C11431iS1) set2;
        InterfaceC9551Qq1 interfaceC9551Qq13 = c11431iS12.f47121b;
        interfaceC9551Qq13.getClass();
        return new C11594jS1((SortedSet) c11431iS12.f47120a, new C9659Sq1(Arrays.asList(interfaceC9551Qq13, interfaceC9551Qq1)));
    }

    /* renamed from: G0 */
    public static C81 m9139G0(InterfaceC0386Fu interfaceC0386Fu) {
        AbstractC10379bz0.m10865q(interfaceC0386Fu, "$receiver");
        if (interfaceC0386Fu instanceof B81) {
            return ((B81) interfaceC0386Fu).f876c;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC0386Fu);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC0386Fu.getClass(), sb).toString());
    }

    /* renamed from: H */
    public static final void m9140H(long j, byte[] bArr, int i, int i2, int i3) {
        int i4 = 7 - i2;
        int i5 = 8 - i3;
        if (i5 > i4) {
            return;
        }
        while (true) {
            int i6 = AbstractC10171ak0.f20304a[(int) ((j >> (i4 << 3)) & 255)];
            int i7 = i + 1;
            bArr[i] = (byte) (i6 >> 8);
            i += 2;
            bArr[i7] = (byte) i6;
            if (i4 == i5) {
                return;
            } else {
                i4--;
            }
        }
    }

    /* renamed from: H0 */
    public static InterfaceC11466ig2 m9141H0(InterfaceC10108aJ1 interfaceC10108aJ1) {
        AbstractC10379bz0.m10865q(interfaceC10108aJ1, "$receiver");
        if (interfaceC10108aJ1 instanceof KU1) {
            return ((KU1) interfaceC10108aJ1).mo362r0();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC10108aJ1);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC10108aJ1.getClass(), sb).toString());
    }

    /* renamed from: I */
    public static final int m9142I(C12432oc0 c12432oc0, int i) {
        boolean z = c12432oc0.compareTo(C12432oc0.f54094d) >= 0;
        boolean z2 = i == 1;
        if (z2 && z) {
            return 3;
        }
        if (z) {
            return 1;
        }
        return z2 ? 2 : 0;
    }

    /* renamed from: I0 */
    public static KU1 m9143I0(W80 w80) {
        if (w80 instanceof W80) {
            return w80.f16749c;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w80);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, w80.getClass(), sb).toString());
    }

    /* renamed from: J */
    public static Ig2 m9144J(InterfaceC13858xI0 interfaceC13858xI0, int i) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "$receiver");
        if (interfaceC13858xI0 instanceof AbstractC13206tI0) {
            return (Ig2) ((AbstractC13206tI0) interfaceC13858xI0).mo360l0().get(i);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC13858xI0);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC13858xI0.getClass(), sb).toString());
    }

    /* renamed from: J0 */
    public static InterfaceC13858xI0 m9145J0(InterfaceC8537yx interfaceC8537yx, InterfaceC13858xI0 interfaceC13858xI0) {
        if (interfaceC13858xI0 instanceof InterfaceC10108aJ1) {
            return interfaceC8537yx.mo792Z((InterfaceC10108aJ1) interfaceC13858xI0);
        }
        if (!(interfaceC13858xI0 instanceof W80)) {
            throw new IllegalStateException("sealed");
        }
        W80 w80 = (W80) interfaceC13858xI0;
        return interfaceC8537yx.mo822o0(interfaceC8537yx.mo792Z(interfaceC8537yx.mo817m(w80)), interfaceC8537yx.mo792Z(interfaceC8537yx.mo813k(w80)));
    }

    /* renamed from: K */
    public static final long m9146K(int i, byte[] bArr) {
        return (bArr[i + 7] & 255) | ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
    }

    /* renamed from: K0 */
    public static KU1 m9147K0(InterfaceC10108aJ1 interfaceC10108aJ1, boolean z) {
        AbstractC10379bz0.m10865q(interfaceC10108aJ1, "$receiver");
        if (interfaceC10108aJ1 instanceof KU1) {
            return ((KU1) interfaceC10108aJ1).mo365w0(z);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC10108aJ1);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC10108aJ1.getClass(), sb).toString());
    }

    /* renamed from: L */
    public static Eg2 m9148L(InterfaceC11629jg2 interfaceC11629jg2, int i) {
        AbstractC10379bz0.m10865q(interfaceC11629jg2, "$receiver");
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            Object obj = ((InterfaceC11466ig2) interfaceC11629jg2).getParameters().get(i);
            AbstractC10379bz0.m10864p(obj, "get(...)");
            return (Eg2) obj;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* renamed from: M */
    public static List m9149M(InterfaceC11629jg2 interfaceC11629jg2) {
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            List parameters = ((InterfaceC11466ig2) interfaceC11629jg2).getParameters();
            AbstractC10379bz0.m10864p(parameters, "getParameters(...)");
            return parameters;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* renamed from: N */
    public static AbstractC11967lk2 m9150N(InterfaceC8537yx interfaceC8537yx, Ig2 ig2) {
        AbstractC10379bz0.m10865q(ig2, "$receiver");
        if (interfaceC8537yx.mo800d0(ig2)) {
            return null;
        }
        if (ig2 instanceof Ig2) {
            return ig2.mo3231b().mo6344v0();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ig2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, ig2.getClass(), sb).toString());
    }

    /* renamed from: O */
    public static Eg2 m9151O(InterfaceC11629jg2 interfaceC11629jg2) {
        AbstractC10379bz0.m10865q(interfaceC11629jg2, "$receiver");
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            InterfaceC8602zx mo1043c = ((InterfaceC11466ig2) interfaceC11629jg2).mo1043c();
            if (mo1043c instanceof Eg2) {
                return (Eg2) mo1043c;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* renamed from: P */
    public static Wg2 m9152P(Ig2 ig2) {
        AbstractC10379bz0.m10865q(ig2, "$receiver");
        if (ig2 instanceof Ig2) {
            Rl2 mo3230a = ig2.mo3230a();
            AbstractC10379bz0.m10864p(mo3230a, "getProjectionKind(...)");
            return AbstractC10369bv2.m10793o(mo3230a);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ig2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, ig2.getClass(), sb).toString());
    }

    /* renamed from: Q */
    public static boolean m9153Q(InterfaceC13858xI0 interfaceC13858xI0, C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "$receiver");
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        if (interfaceC13858xI0 instanceof AbstractC13206tI0) {
            return ((AbstractC13206tI0) interfaceC13858xI0).getAnnotations().mo4981M(c9576Rc0);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC13858xI0);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC13858xI0.getClass(), sb).toString());
    }

    /* renamed from: R */
    public static boolean m9154R(Eg2 eg2, InterfaceC11629jg2 interfaceC11629jg2) {
        if (interfaceC11629jg2 == null ? true : interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            return Uv2.m7479N(eg2, (InterfaceC11466ig2) interfaceC11629jg2, 4);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(eg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, eg2.getClass(), sb).toString());
    }

    /* renamed from: S */
    public static int m9155S(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    /* renamed from: T */
    public static boolean m9156T(InterfaceC10108aJ1 interfaceC10108aJ1, InterfaceC10108aJ1 interfaceC10108aJ12) {
        AbstractC10379bz0.m10865q(interfaceC10108aJ1, "a");
        AbstractC10379bz0.m10865q(interfaceC10108aJ12, FutureC5932b.f41786b);
        if (!(interfaceC10108aJ1 instanceof KU1)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(interfaceC10108aJ1);
            sb.append(", ");
            throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC10108aJ1.getClass(), sb).toString());
        }
        if (interfaceC10108aJ12 instanceof KU1) {
            return ((KU1) interfaceC10108aJ1).mo360l0() == ((KU1) interfaceC10108aJ12).mo360l0();
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC10108aJ12);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC10108aJ12.getClass(), sb2).toString());
    }

    /* renamed from: U */
    public static void m9157U(InterfaceC10238b61 interfaceC10238b61) {
        boolean z;
        synchronized (AbstractC10075a61.class) {
            z = f19809a != null;
        }
        if (z) {
            return;
        }
        synchronized (AbstractC10075a61.class) {
            try {
                if (f19809a != null) {
                    throw new IllegalStateException("Cannot re-initialize NativeLoader.");
                }
                f19809a = interfaceC10238b61;
            } finally {
            }
        }
    }

    /* renamed from: V */
    public static C11268hS1 m9158V(Set set, AbstractC13622vs0 abstractC13622vs0) {
        Cg2.m1354z(set, "set1");
        Cg2.m1354z(abstractC13622vs0, "set2");
        return new C11268hS1(set, abstractC13622vs0);
    }

    /* renamed from: W */
    public static boolean m9159W(InterfaceC11629jg2 interfaceC11629jg2) {
        AbstractC10379bz0.m10865q(interfaceC11629jg2, "$receiver");
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            return AbstractC11247hI0.m30000I((InterfaceC11466ig2) interfaceC11629jg2, FZ1.f4339a);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* renamed from: X */
    public static boolean m9160X(InterfaceC11629jg2 interfaceC11629jg2) {
        AbstractC10379bz0.m10865q(interfaceC11629jg2, "$receiver");
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            return ((InterfaceC11466ig2) interfaceC11629jg2).mo1043c() instanceof InterfaceC6464dx;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* renamed from: Y */
    public static boolean m9161Y(InterfaceC11629jg2 interfaceC11629jg2) {
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            InterfaceC8602zx mo1043c = ((InterfaceC11466ig2) interfaceC11629jg2).mo1043c();
            InterfaceC6464dx interfaceC6464dx = mo1043c instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo1043c : null;
            return (interfaceC6464dx == null || interfaceC6464dx.mo916k() != N01.f9825b || interfaceC6464dx.mo4957b() == EnumC7707mx.f52835c || interfaceC6464dx.mo4957b() == EnumC7707mx.f52836d || interfaceC6464dx.mo4957b() == EnumC7707mx.f52837e) ? false : true;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* renamed from: Z */
    public static boolean m9162Z(InterfaceC11629jg2 interfaceC11629jg2) {
        AbstractC10379bz0.m10865q(interfaceC11629jg2, "$receiver");
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            return ((InterfaceC11466ig2) interfaceC11629jg2).mo1044d();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* renamed from: a */
    public static final void m9163a(final List list, final long j, InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, final int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1932831430);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29347e(j) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (c6548fC.m29327O(i3 & 1, (i3 & 147) != 146)) {
            FillElement fillElement = AbstractC1783b.f20567c;
            boolean m29353h = c6548fC.m29353h(list) | ((i3 & 112) == 32);
            Object m29325L = c6548fC.m29325L();
            if (m29353h || m29325L == C1472WB.f16785a) {
                m29325L = new Function1() { // from class: Vh1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Float valueOf;
                        InterfaceC0562IW interfaceC0562IW = (InterfaceC0562IW) obj;
                        AbstractC10379bz0.m10865q(interfaceC0562IW, "$this$Canvas");
                        char c = ' ';
                        float intBitsToFloat = Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() >> 32));
                        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        if (intBitsToFloat > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            long j2 = 4294967295L;
                            if (Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() & 4294967295L)) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                C13870xO0 m5712a = C1056Pq.m5712a(AbstractC1191Rq.Companion, Uv2.m7484S(new C8604zz(AbstractC14007yB2.m36028e(259120895)), new C8604zz(AbstractC14007yB2.m36028e(256148889))), Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() >> 32)), 8);
                                List list2 = list;
                                if (list2.isEmpty()) {
                                    list2 = Uv2.m7483R(Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                                }
                                List list3 = list2;
                                List list4 = list3;
                                Iterator it = list4.iterator();
                                if (it.hasNext()) {
                                    float floatValue = ((Number) it.next()).floatValue();
                                    while (it.hasNext()) {
                                        floatValue = Math.max(floatValue, ((Number) it.next()).floatValue());
                                    }
                                    valueOf = Float.valueOf(floatValue);
                                } else {
                                    valueOf = null;
                                }
                                float max = Math.max(valueOf != null ? valueOf.floatValue() : 0.0f, 1.0f) - UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                Float valueOf2 = Float.valueOf(max);
                                if (max <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                    valueOf2 = null;
                                }
                                float floatValue2 = valueOf2 != null ? valueOf2.floatValue() : 1.0f;
                                float intBitsToFloat2 = list3.size() <= 1 ? 0.0f : Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() >> 32)) / (list3.size() - 1);
                                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list4, 10));
                                Iterator it2 = list4.iterator();
                                int i4 = 0;
                                int i5 = 0;
                                while (it2.hasNext()) {
                                    Object next = it2.next();
                                    int i6 = i5 + 1;
                                    if (i5 < 0) {
                                        Uv2.m7523p0();
                                        throw null;
                                    }
                                    float floatValue3 = ((Number) next).floatValue();
                                    float f2 = i5 * intBitsToFloat2;
                                    if (floatValue3 < f) {
                                        floatValue3 = f;
                                    }
                                    char c2 = c;
                                    long j3 = j2;
                                    arrayList.add(new C13089sd1((Float.floatToRawIntBits(Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() & j3)) - (Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() & j3)) * ((floatValue3 - f) / floatValue2))) & j3) | (Float.floatToRawIntBits(f2) << c2)));
                                    c = c2;
                                    it2 = it2;
                                    i5 = i6;
                                    j2 = j3;
                                    f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                }
                                char c3 = c;
                                long j4 = j2;
                                C6768ia m32011a = AbstractC7544ka.m32011a();
                                Path path = m32011a.f47186a;
                                if (arrayList.size() == 1) {
                                    int i7 = (int) (((C13089sd1) arrayList.get(0)).f57104a & j4);
                                    path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.intBitsToFloat(i7));
                                    m32011a.m30346e(Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() >> c3)), Float.intBitsToFloat(i7));
                                    m32011a.m30346e(Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() >> c3)), Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() & j4)));
                                    m32011a.m30346e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() & j4)));
                                    path.close();
                                } else {
                                    path.moveTo(Float.intBitsToFloat((int) (((C13089sd1) AbstractC8207tz.m34795Q0(arrayList)).f57104a >> c3)), Float.intBitsToFloat((int) (((C13089sd1) AbstractC8207tz.m34795Q0(arrayList)).f57104a & j4)));
                                    int size = arrayList.size();
                                    for (int i8 = 1; i8 < size; i8++) {
                                        m32011a.m30346e(Float.intBitsToFloat((int) (((C13089sd1) arrayList.get(i8)).f57104a >> c3)), Float.intBitsToFloat((int) (((C13089sd1) arrayList.get(i8)).f57104a & j4)));
                                    }
                                    m32011a.m30346e(Float.intBitsToFloat((int) (((C13089sd1) AbstractC8207tz.m34804Z0(arrayList)).f57104a >> c3)), Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() & j4)));
                                    m32011a.m30346e(Float.intBitsToFloat((int) (((C13089sd1) AbstractC8207tz.m34795Q0(arrayList)).f57104a >> c3)), Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() & j4)));
                                    path.close();
                                }
                                InterfaceC0562IW.m3582c0(interfaceC0562IW, m32011a, m5712a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 60);
                                C6768ia m32011a2 = AbstractC7544ka.m32011a();
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    Object next2 = it3.next();
                                    int i9 = i4 + 1;
                                    if (i4 < 0) {
                                        Uv2.m7523p0();
                                        throw null;
                                    }
                                    long j5 = ((C13089sd1) next2).f57104a;
                                    if (i4 == 0) {
                                        m32011a2.f47186a.moveTo(Float.intBitsToFloat((int) (j5 >> c3)), Float.intBitsToFloat((int) (j5 & j4)));
                                    } else {
                                        m32011a2.m30346e(Float.intBitsToFloat((int) (j5 >> c3)), Float.intBitsToFloat((int) (j5 & j4)));
                                    }
                                    i4 = i9;
                                }
                                AbstractC0626JW f12 = new F12(2.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1, 0, 26);
                                if ((52 & 8) != 0) {
                                    f12 = G70.f4784a;
                                }
                                interfaceC0562IW.mo3598r(m32011a2, j, f12);
                            }
                        }
                        return Ti2.f14964a;
                    }
                };
                c6548fC.m29358j0(m29325L);
            }
            AbstractC1609YI.m8518a((Function1) m29325L, fillElement, c6548fC, 0);
            interfaceC11202h11 = C10713e11.f43760a;
        } else {
            c6548fC.m29330R();
        }
        final InterfaceC11202h11 interfaceC11202h112 = interfaceC11202h11;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2() { // from class: Wh1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    AbstractC10075a61.m9163a(list, j, interfaceC11202h112, (InterfaceC1537XB) obj, Cg2.m1345r0(i | 1));
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: a0 */
    public static boolean m9164a0(InterfaceC13858xI0 interfaceC13858xI0) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "$receiver");
        if (interfaceC13858xI0 instanceof AbstractC13206tI0) {
            return AbstractC12602pe0.m33328C((AbstractC13206tI0) interfaceC13858xI0);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC13858xI0);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC13858xI0.getClass(), sb).toString());
    }

    /* renamed from: b */
    public static Object m9165b(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    /* renamed from: b0 */
    public static boolean m9166b0(InterfaceC11629jg2 interfaceC11629jg2) {
        AbstractC10379bz0.m10865q(interfaceC11629jg2, "$receiver");
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            InterfaceC8602zx mo1043c = ((InterfaceC11466ig2) interfaceC11629jg2).mo1043c();
            InterfaceC6464dx interfaceC6464dx = mo1043c instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo1043c : null;
            return (interfaceC6464dx != null ? interfaceC6464dx.mo4950N() : null) instanceof C13797ww0;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* renamed from: c */
    public static final C7576kx m9167c(String str) {
        C9576Rc0 c9576Rc0 = CZ1.f2044a;
        return new C7576kx(CZ1.f2051h, C12352o41.m32908e(str));
    }

    /* renamed from: c0 */
    public static boolean m9168c0(InterfaceC11629jg2 interfaceC11629jg2) {
        AbstractC10379bz0.m10865q(interfaceC11629jg2, "$receiver");
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            return interfaceC11629jg2 instanceof C9240Kx0;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* renamed from: d */
    public static final C7576kx m9169d(String str) {
        C9576Rc0 c9576Rc0 = CZ1.f2044a;
        return new C7576kx(CZ1.f2044a, C12352o41.m32908e(str));
    }

    /* renamed from: d0 */
    public static boolean m9170d0(InterfaceC11629jg2 interfaceC11629jg2) {
        AbstractC10379bz0.m10865q(interfaceC11629jg2, "$receiver");
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            return interfaceC11629jg2 instanceof C9080Hy0;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* renamed from: e */
    public static final C7576kx m9171e(String str) {
        C9576Rc0 c9576Rc0 = CZ1.f2044a;
        return new C7576kx(CZ1.f2046c, C12352o41.m32908e(str));
    }

    /* renamed from: e0 */
    public static boolean m9172e0(InterfaceC13858xI0 interfaceC13858xI0) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "$receiver");
        return (interfaceC13858xI0 instanceof KU1) && ((KU1) interfaceC13858xI0).mo363t0();
    }

    /* renamed from: f */
    public static final float m9173f(long j, long j2) {
        return Math.min(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    /* renamed from: f0 */
    public static boolean m9174f0(InterfaceC11629jg2 interfaceC11629jg2) {
        AbstractC10379bz0.m10865q(interfaceC11629jg2, "$receiver");
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            return AbstractC11247hI0.m30000I((InterfaceC11466ig2) interfaceC11629jg2, FZ1.f4341b);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* renamed from: g */
    public static final void m9175g(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> entrySet = linkedHashMap.entrySet();
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(entrySet, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m29786e0);
        for (Map.Entry entry : entrySet) {
            linkedHashMap2.put(entry.getValue(), entry.getKey());
        }
    }

    /* renamed from: g0 */
    public static boolean m9176g0(InterfaceC13858xI0 interfaceC13858xI0) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "$receiver");
        if (interfaceC13858xI0 instanceof AbstractC13206tI0) {
            return Ug2.m7392e((AbstractC13206tI0) interfaceC13858xI0);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC13858xI0);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC13858xI0.getClass(), sb).toString());
    }

    /* renamed from: h */
    public static final C7576kx m9177h(C12352o41 c12352o41) {
        C9576Rc0 c9576Rc0 = CZ1.f2044a;
        C7576kx c7576kx = CZ1.f2055l;
        return new C7576kx(c7576kx.f51275a, C12352o41.m32908e(c12352o41.m32912c().concat(c7576kx.m32099f().m32912c())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h0 */
    public static boolean m9178h0(MU1 mu1) {
        AbstractC10379bz0.m10865q(mu1, "$receiver");
        if (mu1 instanceof AbstractC13206tI0) {
            return AbstractC11247hI0.m29998G((AbstractC13206tI0) mu1);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(mu1);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, mu1.getClass(), sb).toString());
    }

    /* renamed from: i */
    public static final C7576kx m9179i(String str) {
        C9576Rc0 c9576Rc0 = CZ1.f2044a;
        return new C7576kx(CZ1.f2045b, C12352o41.m32908e(str));
    }

    /* renamed from: i0 */
    public static boolean m9180i0(InterfaceC0386Fu interfaceC0386Fu) {
        if (interfaceC0386Fu instanceof B81) {
            return ((B81) interfaceC0386Fu).f880g;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC0386Fu);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC0386Fu.getClass(), sb).toString());
    }

    /* renamed from: j */
    public static final C7576kx m9181j(C7576kx c7576kx) {
        C9576Rc0 c9576Rc0 = CZ1.f2044a;
        return new C7576kx(CZ1.f2044a, C12352o41.m32908e("U".concat(c7576kx.m32099f().m32912c())));
    }

    /* renamed from: j0 */
    public static boolean m9182j0(InterfaceC13858xI0 interfaceC13858xI0) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "$receiver");
        if (interfaceC13858xI0 instanceof AbstractC13206tI0) {
            return interfaceC13858xI0 instanceof C12334ny1;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC13858xI0);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC13858xI0.getClass(), sb).toString());
    }

    /* renamed from: k */
    public static boolean m9183k(InterfaceC11629jg2 interfaceC11629jg2, InterfaceC11629jg2 interfaceC11629jg22) {
        AbstractC10379bz0.m10865q(interfaceC11629jg2, "c1");
        AbstractC10379bz0.m10865q(interfaceC11629jg22, "c2");
        if (!(interfaceC11629jg2 instanceof InterfaceC11466ig2)) {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(interfaceC11629jg2);
            sb.append(", ");
            throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
        }
        if (interfaceC11629jg22 instanceof InterfaceC11466ig2) {
            return interfaceC11629jg2.equals(interfaceC11629jg22);
        }
        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb2.append(interfaceC11629jg22);
        sb2.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg22.getClass(), sb2).toString());
    }

    /* renamed from: k0 */
    public static final boolean m9184k0(C12694q82 c12694q82, boolean z) {
        YI0 m29105c;
        C10768eN0 c10768eN0 = c12694q82.f55338d;
        if (c10768eN0 == null || (m29105c = c10768eN0.m29105c()) == null) {
            return false;
        }
        C11403iE1 m34354c0 = AbstractC13100sh0.m34354c0(m29105c);
        long m33489l = c12694q82.m33489l(z);
        float f = m34354c0.f47005a;
        float f2 = m34354c0.f47007c;
        float intBitsToFloat = Float.intBitsToFloat((int) (m33489l >> 32));
        if (f > intBitsToFloat || intBitsToFloat > f2) {
            return false;
        }
        float f3 = m34354c0.f47006b;
        float f4 = m34354c0.f47008d;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (m33489l & 4294967295L));
        return f3 <= intBitsToFloat2 && intBitsToFloat2 <= f4;
    }

    /* renamed from: l */
    public static int m9185l(InterfaceC13858xI0 interfaceC13858xI0) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "$receiver");
        if (interfaceC13858xI0 instanceof AbstractC13206tI0) {
            return ((AbstractC13206tI0) interfaceC13858xI0).mo360l0().size();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC13858xI0);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC13858xI0.getClass(), sb).toString());
    }

    /* renamed from: l0 */
    public static boolean m9186l0(Ig2 ig2) {
        AbstractC10379bz0.m10865q(ig2, "$receiver");
        if (ig2 instanceof Ig2) {
            return ig2.mo3232c();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(ig2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, ig2.getClass(), sb).toString());
    }

    /* renamed from: m */
    public static InterfaceC10487cg2 m9187m(InterfaceC10108aJ1 interfaceC10108aJ1) {
        AbstractC10379bz0.m10865q(interfaceC10108aJ1, "$receiver");
        if (interfaceC10108aJ1 instanceof KU1) {
            return (InterfaceC10487cg2) interfaceC10108aJ1;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC10108aJ1);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC10108aJ1.getClass(), sb).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m0 */
    public static void m9188m0(InterfaceC10108aJ1 interfaceC10108aJ1) {
        AbstractC10379bz0.m10865q(interfaceC10108aJ1, "$receiver");
        if (interfaceC10108aJ1 instanceof KU1) {
            return;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC10108aJ1);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC10108aJ1.getClass(), sb).toString());
    }

    /* renamed from: n */
    public static InterfaceC0386Fu m9189n(InterfaceC8537yx interfaceC8537yx, MU1 mu1) {
        AbstractC10379bz0.m10865q(mu1, "$receiver");
        if (mu1 instanceof KU1) {
            if (mu1 instanceof OU1) {
                return interfaceC8537yx.mo788V(((OU1) mu1).f10914b);
            }
            if (mu1 instanceof B81) {
                return (B81) mu1;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(mu1);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, mu1.getClass(), sb).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n0 */
    public static void m9190n0(InterfaceC10108aJ1 interfaceC10108aJ1) {
        AbstractC10379bz0.m10865q(interfaceC10108aJ1, "$receiver");
        if (interfaceC10108aJ1 instanceof KU1) {
            return;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC10108aJ1);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC10108aJ1.getClass(), sb).toString());
    }

    /* renamed from: o */
    public static C8568zQ m9191o(InterfaceC10108aJ1 interfaceC10108aJ1) {
        AbstractC10379bz0.m10865q(interfaceC10108aJ1, "$receiver");
        if (interfaceC10108aJ1 instanceof KU1) {
            if (interfaceC10108aJ1 instanceof C8568zQ) {
                return (C8568zQ) interfaceC10108aJ1;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC10108aJ1);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC10108aJ1.getClass(), sb).toString());
    }

    /* renamed from: o0 */
    public static boolean m9192o0(String str) {
        InterfaceC10238b61 interfaceC10238b61;
        synchronized (AbstractC10075a61.class) {
            interfaceC10238b61 = f19809a;
            if (interfaceC10238b61 == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return interfaceC10238b61.mo7276c(str);
    }

    /* renamed from: p */
    public static W80 m9193p(InterfaceC13858xI0 interfaceC13858xI0) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "$receiver");
        if (interfaceC13858xI0 instanceof AbstractC13206tI0) {
            AbstractC11967lk2 mo6344v0 = ((AbstractC13206tI0) interfaceC13858xI0).mo6344v0();
            if (mo6344v0 instanceof W80) {
                return (W80) mo6344v0;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC13858xI0);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC13858xI0.getClass(), sb).toString());
    }

    /* renamed from: p0 */
    public static final String m9194p0(Throwable th) {
        AbstractC10379bz0.m10865q(th, "<this>");
        String localizedMessage = th.getLocalizedMessage();
        Throwable cause = th.getCause();
        return AbstractC8207tz.m34802X0(AbstractC7626li.m32302u0(new String[]{localizedMessage, cause != null ? m9194p0(cause) : null}), ": ", null, null, null, 62);
    }

    /* renamed from: q */
    public static KU1 m9195q(InterfaceC13858xI0 interfaceC13858xI0) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "$receiver");
        if (interfaceC13858xI0 instanceof AbstractC13206tI0) {
            AbstractC11967lk2 mo6344v0 = ((AbstractC13206tI0) interfaceC13858xI0).mo6344v0();
            if (mo6344v0 instanceof KU1) {
                return (KU1) mo6344v0;
            }
            return null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC13858xI0);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC13858xI0.getClass(), sb).toString());
    }

    /* renamed from: q0 */
    public static KU1 m9196q0(W80 w80) {
        if (w80 instanceof W80) {
            return w80.f16748b;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w80);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, w80.getClass(), sb).toString());
    }

    /* renamed from: r */
    public static IZ1 m9197r(InterfaceC13858xI0 interfaceC13858xI0) {
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "$receiver");
        if (interfaceC13858xI0 instanceof AbstractC13206tI0) {
            return Uv2.m7514l((AbstractC13206tI0) interfaceC13858xI0);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC13858xI0);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC13858xI0.getClass(), sb).toString());
    }

    /* renamed from: r0 */
    public static AbstractC11967lk2 m9198r0(InterfaceC0386Fu interfaceC0386Fu) {
        if (interfaceC0386Fu instanceof B81) {
            return ((B81) interfaceC0386Fu).f877d;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC0386Fu);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC0386Fu.getClass(), sb).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x017f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x016e  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.KU1 m9199s(p000.InterfaceC10108aJ1 r13) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10075a61.m9199s(aJ1):KU1");
    }

    /* renamed from: s0 */
    public static AbstractC11967lk2 m9200s0(InterfaceC13858xI0 interfaceC13858xI0) {
        if (interfaceC13858xI0 instanceof AbstractC11967lk2) {
            return U51.m7265x((AbstractC11967lk2) interfaceC13858xI0, false);
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC13858xI0);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC13858xI0.getClass(), sb).toString());
    }

    /* renamed from: t */
    public static EnumC8599zu m9201t(InterfaceC0386Fu interfaceC0386Fu) {
        AbstractC10379bz0.m10865q(interfaceC0386Fu, "$receiver");
        if (interfaceC0386Fu instanceof B81) {
            return ((B81) interfaceC0386Fu).f875b;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC0386Fu);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC0386Fu.getClass(), sb).toString());
    }

    /* renamed from: t0 */
    public static final InterfaceC12420oX0 m9202t0(InterfaceC10600dK1 interfaceC10600dK1, int i, int i2, int i3, int i4, int i5, InterfaceC12584pX0 interfaceC12584pX0, List list, AbstractC10837eo1[] abstractC10837eo1Arr, int i6, int i7, int[] iArr, int i8) {
        int i9;
        float f;
        long j;
        int i10;
        int i11;
        int i12;
        List list2 = list;
        long j2 = i5;
        int i13 = i7 - i6;
        int[] iArr2 = new int[i13];
        int i14 = i6;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        while (i14 < i7) {
            InterfaceC11440iX0 interfaceC11440iX0 = (InterfaceC11440iX0) list2.get(i14);
            float m8398E = Y51.m8398E(Y51.m8397D(interfaceC11440iX0));
            if (m8398E > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                f2 += m8398E;
                i16++;
                j = j2;
                i10 = i14;
            } else {
                int i19 = i3 - i17;
                AbstractC10837eo1 abstractC10837eo1 = abstractC10837eo1Arr[i14];
                j = j2;
                if (abstractC10837eo1 == null) {
                    if (i3 == Integer.MAX_VALUE) {
                        i10 = i14;
                        i11 = i16;
                        i12 = Integer.MAX_VALUE;
                    } else {
                        i10 = i14;
                        i11 = i16;
                        i12 = i19 < 0 ? 0 : i19;
                    }
                    abstractC10837eo1 = interfaceC11440iX0.mo936P(interfaceC10600dK1.mo9228d(0, i12, i4, false));
                } else {
                    i10 = i14;
                    i11 = i16;
                }
                AbstractC10837eo1 abstractC10837eo12 = abstractC10837eo1;
                int mo9227c = interfaceC10600dK1.mo9227c(abstractC10837eo12);
                int mo9226b = interfaceC10600dK1.mo9226b(abstractC10837eo12);
                iArr2[i10 - i6] = mo9227c;
                int i20 = i19 - mo9227c;
                if (i20 < 0) {
                    i20 = 0;
                }
                i18 = Math.min(i5, i20);
                i17 += mo9227c + i18;
                i15 = Math.max(i15, mo9226b);
                abstractC10837eo1Arr[i10] = abstractC10837eo12;
                i16 = i11;
            }
            i14 = i10 + 1;
            j2 = j;
        }
        long j3 = j2;
        if (i16 == 0) {
            i17 -= i18;
            i9 = 0;
        } else {
            long j4 = (r22 - 1) * j3;
            long j5 = ((i3 != Integer.MAX_VALUE ? i3 : i) - i17) - j4;
            if (j5 < 0) {
                j5 = 0;
            }
            float f3 = j5 / f2;
            for (int i21 = i6; i21 < i7; i21++) {
                j5 -= Math.round(Y51.m8398E(Y51.m8397D((InterfaceC11440iX0) list2.get(i21))) * f3);
            }
            int i22 = i6;
            int i23 = i15;
            int i24 = 0;
            while (i22 < i7) {
                if (abstractC10837eo1Arr[i22] == null) {
                    InterfaceC11440iX0 interfaceC11440iX02 = (InterfaceC11440iX0) list2.get(i22);
                    f = f3;
                    C10763eK1 m8397D = Y51.m8397D(interfaceC11440iX02);
                    float m8398E2 = Y51.m8398E(m8397D);
                    if (m8398E2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        AbstractC12819qw0.m33731b("All weights <= 0 should have placeables");
                    }
                    int signum = Long.signum(j5);
                    long j6 = j5 - signum;
                    int max = Math.max(0, Math.round(m8398E2 * f) + signum);
                    AbstractC10837eo1 mo936P = interfaceC11440iX02.mo936P(interfaceC10600dK1.mo9228d((!(m8397D != null ? m8397D.f44020b : true) || max == Integer.MAX_VALUE) ? 0 : max, max, i4, true));
                    int mo9227c2 = interfaceC10600dK1.mo9227c(mo936P);
                    int mo9226b2 = interfaceC10600dK1.mo9226b(mo936P);
                    iArr2[i22 - i6] = mo9227c2;
                    i24 += mo9227c2;
                    int max2 = Math.max(i23, mo9226b2);
                    abstractC10837eo1Arr[i22] = mo936P;
                    i23 = max2;
                    j5 = j6;
                } else {
                    f = f3;
                }
                i22++;
                list2 = list;
                f3 = f;
            }
            i9 = (int) (i24 + j4);
            int i25 = i3 - i17;
            if (i9 < 0) {
                i9 = 0;
            }
            if (i9 > i25) {
                i9 = i25;
            }
            i15 = i23;
        }
        int i26 = i9 + i17;
        if (i26 < 0) {
            i26 = 0;
        }
        int max3 = Math.max(i26, i);
        int max4 = Math.max(i15, Math.max(i2, 0));
        int[] iArr3 = new int[i13];
        interfaceC10600dK1.mo9225a(max3, iArr2, iArr3, interfaceC12584pX0);
        return interfaceC10600dK1.mo9229e(abstractC10837eo1Arr, interfaceC12584pX0, iArr3, max3, max4, iArr, i8, i6, i7);
    }

    /* renamed from: u */
    public static void m9203u(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: u0 */
    public static HashSet m9204u0(int i) {
        int ceil;
        if (i < 3) {
            Cg2.m1353y(i, "expectedSize");
            ceil = i + 1;
        } else {
            ceil = i < 1073741824 ? (int) Math.ceil(i / 0.75d) : Integer.MAX_VALUE;
        }
        return new HashSet(ceil);
    }

    /* renamed from: v */
    public static void m9205v(String str, boolean z) {
        if (!z) {
            throw ParserException.createForMalformedContainer(str, null);
        }
    }

    /* renamed from: v0 */
    public static final InterfaceC11202h11 m9206v0(InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        return interfaceC11202h11.then(new C13904xd1(function1, new C12188n40(function1, 3)));
    }

    /* renamed from: w */
    public static final void m9207w(int i, String str) {
        if (str.charAt(i) == '-') {
            return;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Expected '-' (hyphen) at index ", ", but was '");
        m4814u.append(str.charAt(i));
        m4814u.append('\'');
        throw new IllegalArgumentException(m4814u.toString().toString());
    }

    /* renamed from: w0 */
    public static int m9208w0(InterfaceC11629jg2 interfaceC11629jg2) {
        AbstractC10379bz0.m10865q(interfaceC11629jg2, "$receiver");
        if (interfaceC11629jg2 instanceof InterfaceC11466ig2) {
            return ((InterfaceC11466ig2) interfaceC11629jg2).getParameters().size();
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC11629jg2);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC11629jg2.getClass(), sb).toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00aa, code lost:
    
        if ((r6 instanceof p000.C8801Ct1) == false) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m9209x(p000.InterfaceC9850We0 r6, int r7) {
        /*
            lf0 r0 = p000.C11950lf0.f51698b
            r1 = r7 & 1
            r2 = 0
            r3 = 1
            if (r1 == 0) goto La
            r1 = r3
            goto Lb
        La:
            r1 = r2
        Lb:
            r7 = r7 & 2
            if (r7 == 0) goto L10
            r2 = r3
        L10:
            java.lang.String r7 = "<this>"
            p000.AbstractC10379bz0.m10865q(r6, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            if (r2 == 0) goto L36
            boolean r2 = r6 instanceof p000.InterfaceC8556zE
            if (r2 == 0) goto L23
            java.lang.String r2 = "<init>"
            goto L33
        L23:
            r2 = r6
            mM r2 = (p000.AbstractC7670mM) r2
            o41 r2 = r2.getName()
            java.lang.String r2 = r2.m32911b()
            java.lang.String r3 = "asString(...)"
            p000.AbstractC10379bz0.m10864p(r2, r3)
        L33:
            r7.append(r2)
        L36:
            java.lang.String r2 = "("
            r7.append(r2)
            hK0 r2 = r6.mo899I()
            java.lang.String r3 = "getType(...)"
            if (r2 == 0) goto L55
            tI0 r2 = r2.getType()
            p000.AbstractC10379bz0.m10864p(r2, r3)
            Dg2 r4 = p000.Dg2.f2816k
            java.lang.Object r2 = p000.Cg2.m1318d0(r2, r4, r0)
            KD0 r2 = (p000.KD0) r2
            r7.append(r2)
        L55:
            java.util.List r2 = r6.mo1413z()
            java.util.Iterator r2 = r2.iterator()
        L5d:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L7e
            java.lang.Object r4 = r2.next()
            Ml2 r4 = (p000.Ml2) r4
            Ql2 r4 = (p000.Ql2) r4
            tI0 r4 = r4.getType()
            p000.AbstractC10379bz0.m10864p(r4, r3)
            Dg2 r5 = p000.Dg2.f2816k
            java.lang.Object r4 = p000.Cg2.m1318d0(r4, r5, r0)
            KD0 r4 = (p000.KD0) r4
            r7.append(r4)
            goto L5d
        L7e:
            java.lang.String r2 = ")"
            r7.append(r2)
            if (r1 == 0) goto Lc4
            boolean r1 = r6 instanceof p000.InterfaceC8556zE
            if (r1 == 0) goto L8a
            goto Lac
        L8a:
            tI0 r1 = r6.getReturnType()
            p000.AbstractC10379bz0.m10862n(r1)
            o41 r2 = p000.AbstractC11247hI0.f46208e
            Sc0 r2 = p000.FZ1.f4345d
            boolean r1 = p000.AbstractC11247hI0.m29996E(r1, r2)
            if (r1 == 0) goto Lb2
            tI0 r1 = r6.getReturnType()
            p000.AbstractC10379bz0.m10862n(r1)
            boolean r1 = p000.Ug2.m7392e(r1)
            if (r1 != 0) goto Lb2
            boolean r1 = r6 instanceof p000.C8801Ct1
            if (r1 != 0) goto Lb2
        Lac:
            java.lang.String r6 = "V"
            r7.append(r6)
            goto Lc4
        Lb2:
            tI0 r6 = r6.getReturnType()
            p000.AbstractC10379bz0.m10862n(r6)
            Dg2 r1 = p000.Dg2.f2816k
            java.lang.Object r6 = p000.Cg2.m1318d0(r6, r1, r0)
            KD0 r6 = (p000.KD0) r6
            r7.append(r6)
        Lc4:
            java.lang.String r6 = r7.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10075a61.m9209x(We0, int):java.lang.String");
    }

    /* renamed from: x0 */
    public static Collection m9210x0(InterfaceC8537yx interfaceC8537yx, InterfaceC10108aJ1 interfaceC10108aJ1) {
        InterfaceC11466ig2 mo785S = interfaceC8537yx.mo785S(interfaceC10108aJ1);
        if (mo785S instanceof C9240Kx0) {
            return ((C9240Kx0) mo785S).f8297a;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC10108aJ1);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC10108aJ1.getClass(), sb).toString());
    }

    /* renamed from: y */
    public static final String m9211y(InterfaceC7564kt interfaceC7564kt) {
        AbstractC10379bz0.m10865q(interfaceC7564kt, "<this>");
        if (!AbstractC0420GR.m2612n(interfaceC7564kt)) {
            InterfaceC7602lM mo521f = interfaceC7564kt.mo521f();
            InterfaceC6464dx interfaceC6464dx = mo521f instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo521f : null;
            if (interfaceC6464dx != null && !interfaceC6464dx.getName().f53732b) {
                InterfaceC7564kt mo191a = interfaceC7564kt.mo191a();
                AU1 au1 = mo191a instanceof AU1 ? (AU1) mo191a : null;
                if (au1 != null) {
                    return Y51.m8409P(interfaceC6464dx, m9209x(au1, 3));
                }
            }
        }
        return null;
    }

    /* renamed from: y0 */
    public static Ig2 m9212y0(InterfaceC0191Cu interfaceC0191Cu) {
        AbstractC10379bz0.m10865q(interfaceC0191Cu, "$receiver");
        if (interfaceC0191Cu instanceof C81) {
            return ((C81) interfaceC0191Cu).f1651a;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(interfaceC0191Cu);
        sb.append(", ");
        throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC0191Cu.getClass(), sb).toString());
    }

    /* renamed from: z */
    public static final double m9213z(double d, EnumC6439dY enumC6439dY, EnumC6439dY enumC6439dY2) {
        AbstractC10379bz0.m10865q(enumC6439dY, "sourceUnit");
        AbstractC10379bz0.m10865q(enumC6439dY2, "targetUnit");
        long convert = enumC6439dY2.f43427a.convert(1L, enumC6439dY.f43427a);
        return convert > 0 ? d * convert : d / r8.convert(1L, r9);
    }

    /* renamed from: z0 */
    public static C9670Sw0 m9214z0(C1283TI c1283ti, int i, WindowInsets windowInsets) {
        if (windowInsets == null) {
            return C9670Sw0.f14251e;
        }
        C9670Sw0 mo2445g = Qt2.m6113g(null, windowInsets).f12764a.mo2445g(i);
        AbstractC10379bz0.m10862n(mo2445g);
        return mo2445g;
    }

    /* renamed from: L0 */
    public abstract void mo9215L0(int i, byte[] bArr, int i2);
}
