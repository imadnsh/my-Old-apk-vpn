package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.net.wifi.ScanResult;
import android.text.TextUtils;
import android.view.inputmethod.ExtractedText;
import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import androidx.media3.common.PlaybackException;
import com.facebook.react.common.DebugServerException;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider;
import com.onesignal.common.AndroidUtils;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import org.apache.commons.p027io.FilenameUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Y51 implements ReactNativeFeatureFlagsProvider {

    /* renamed from: b */
    public static boolean f18235b;

    /* renamed from: g */
    public static final C7894pV f18240g;

    /* renamed from: h */
    public static final C7894pV f18241h;

    /* renamed from: a */
    public final /* synthetic */ int f18244a;

    /* renamed from: c */
    public static final C1058Ps f18236c = new C1058Ps(12);

    /* renamed from: d */
    public static final C1058Ps f18237d = new C1058Ps(13);

    /* renamed from: e */
    public static final ExecutorC8284v9 f18238e = new ExecutorC8284v9(2);

    /* renamed from: f */
    public static final ExecutorC8284v9 f18239f = new ExecutorC8284v9(3);

    /* renamed from: i */
    public static final long[] f18242i = new long[0];

    /* renamed from: j */
    public static final int[] f18243j = {20, 40, 80, 160, 160};

    static {
        int i = 2;
        f18240g = new C7894pV("NULL", i);
        f18241h = new C7894pV("UNINITIALIZED", i);
    }

    public /* synthetic */ Y51(int i) {
        this.f18244a = i;
    }

    /* renamed from: A */
    public static long m8394A(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int min = Math.min(i, 262142);
        int min2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int i6 = min2 == Integer.MAX_VALUE ? min : min2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    AbstractC8158tE.m34622l(i6);
                    throw new KotlinNothingValueException();
                }
                i5 = 8190;
            }
        }
        return AbstractC8158tE.m34611a(min, min2, Math.min(i5, i3), i4 != Integer.MAX_VALUE ? Math.min(i5, i4) : Integer.MAX_VALUE);
    }

    /* renamed from: B */
    public static final boolean m8395B(int i, C1991c3 c1991c3, C11612jb0 c11612jb0, C11403iE1 c11403iE1) {
        if (m8407N(i, c1991c3, c11612jb0, c11403iE1)) {
            return true;
        }
        Boolean bool = (Boolean) AbstractC14007yB2.m36021Y(c11612jb0, i, new C0285EL(((C9786Va0) IK1.m3495t0(c11612jb0).getFocusOwner()).m7678f(), c11612jb0, c11403iE1, i, c1991c3, 2));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* renamed from: C */
    public static final String m8396C(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        String path = new File(new File(new File(context.getCacheDir(), "onesignal"), "otel"), "crashes").getPath();
        AbstractC10379bz0.m10864p(path, "getPath(...)");
        return path;
    }

    /* renamed from: D */
    public static final C10763eK1 m8397D(InterfaceC9674Sy0 interfaceC9674Sy0) {
        Object mo3081t = interfaceC9674Sy0.mo3081t();
        if (mo3081t instanceof C10763eK1) {
            return (C10763eK1) mo3081t;
        }
        return null;
    }

    /* renamed from: E */
    public static final float m8398E(C10763eK1 c10763eK1) {
        return c10763eK1 != null ? c10763eK1.f44019a : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: F */
    public static final int m8399F(int i, int i2) {
        return (i >> i2) & 31;
    }

    /* renamed from: G */
    public static final boolean m8400G(C11403iE1 c11403iE1, C11403iE1 c11403iE12, C11403iE1 c11403iE13, int i) {
        if (!m8401H(i, c11403iE1, c11403iE13)) {
            return false;
        }
        if (m8401H(i, c11403iE12, c11403iE13) && !m8425h(c11403iE13, c11403iE1, c11403iE12, i)) {
            return !m8425h(c11403iE13, c11403iE12, c11403iE1, i) && m8402I(i, c11403iE13, c11403iE1) < m8402I(i, c11403iE13, c11403iE12);
        }
        return true;
    }

    /* renamed from: H */
    public static final boolean m8401H(int i, C11403iE1 c11403iE1, C11403iE1 c11403iE12) {
        if (i == 3) {
            float f = c11403iE12.f47007c;
            float f2 = c11403iE12.f47005a;
            float f3 = c11403iE1.f47007c;
            return (f > f3 || f2 >= f3) && f2 > c11403iE1.f47005a;
        }
        if (i == 4) {
            float f4 = c11403iE12.f47005a;
            float f5 = c11403iE12.f47007c;
            float f6 = c11403iE1.f47005a;
            return (f4 < f6 || f5 <= f6) && f5 < c11403iE1.f47007c;
        }
        if (i == 5) {
            float f7 = c11403iE12.f47008d;
            float f8 = c11403iE12.f47006b;
            float f9 = c11403iE1.f47008d;
            return (f7 > f9 || f8 >= f9) && f8 > c11403iE1.f47006b;
        }
        if (i != 6) {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        float f10 = c11403iE12.f47006b;
        float f11 = c11403iE12.f47008d;
        float f12 = c11403iE1.f47006b;
        return (f10 < f12 || f11 <= f12) && f11 < c11403iE1.f47008d;
    }

    /* renamed from: I */
    public static final long m8402I(int i, C11403iE1 c11403iE1, C11403iE1 c11403iE12) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (i == 3) {
            f = c11403iE1.f47005a;
            f2 = c11403iE12.f47007c;
        } else if (i == 4) {
            f = c11403iE12.f47005a;
            f2 = c11403iE1.f47007c;
        } else if (i == 5) {
            f = c11403iE1.f47006b;
            f2 = c11403iE12.f47008d;
        } else {
            if (i != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f = c11403iE12.f47006b;
            f2 = c11403iE1.f47008d;
        }
        float f7 = f - f2;
        if (f7 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f7 = 0.0f;
        }
        long j = (long) f7;
        if (i == 3 || i == 4) {
            float f8 = c11403iE1.f47006b;
            f3 = 2;
            f4 = ((c11403iE1.f47008d - f8) / f3) + f8;
            f5 = c11403iE12.f47006b;
            f6 = c11403iE12.f47008d;
        } else {
            if (i != 5 && i != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float f9 = c11403iE1.f47005a;
            f3 = 2;
            f4 = ((c11403iE1.f47007c - f9) / f3) + f9;
            f5 = c11403iE12.f47005a;
            f6 = c11403iE12.f47007c;
        }
        long j2 = (long) (f4 - (((f6 - f5) / f3) + f5));
        return (j2 * j2) + (13 * j * j);
    }

    /* renamed from: J */
    public static boolean m8403J(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return (context.getApplicationInfo().flags & 4194304) != 0 && (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_forceRTL", false) || E12.m1726m0(System.getProperty("FORCE_RTL_FOR_TESTING", "false"), "true", true) || (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_allowRTL", true) && TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1));
    }

    /* renamed from: K */
    public static DebugServerException m8404K(String str, String str2, String str3, Exception exc) {
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(str3, "extra");
        Uri parse = Uri.parse(str);
        int i = DebugServerException.f26752a;
        String str4 = str2 + E12.m1732s0("\n\nTry the following to fix the issue:\n\\u2022 Ensure that Metro is running\n\\u2022 Ensure that your device/emulator is connected to your machine and has USB debugging enabled - run 'adb devices' to see a list of connected devices\n\\u2022 Ensure Airplane Mode is disabled\n\\u2022 If you're on a physical device connected to the same machine, run 'adb reverse tcp:<PORT> tcp:<PORT> to forward requests from your device\n\\u2022 If your device is on the same Wi-Fi network, set 'Debug server host & port for device' in 'Dev settings' to your machine's IP address and the port of the local dev server - e.g. 10.0.1.1:<PORT>\n\n", "<PORT>", String.valueOf(parse.getPort())) + str3;
        AbstractC10379bz0.m10865q(str4, "detailMessage");
        return new DebugServerException(str4, exc);
    }

    /* renamed from: L */
    public static final long m8405L(String str) {
        char charAt;
        int length = str.length();
        int i = (length <= 0 || !AbstractC13814x12.m35632z0("+-", str.charAt(0))) ? 0 : 1;
        if (length - i > 16) {
            int i2 = i;
            while (true) {
                if (i < length) {
                    char charAt2 = str.charAt(i);
                    if (charAt2 != '0') {
                        if ('1' > charAt2 || charAt2 >= ':') {
                            break;
                        }
                    } else if (i2 == i) {
                        i2++;
                    }
                    i++;
                } else if (length - i2 > 16) {
                    return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
            }
        }
        return (!E12.m1735v0(str, "+", false) || length <= 1 || '0' > (charAt = str.charAt(1)) || charAt >= ':') ? Long.parseLong(str) : Long.parseLong(AbstractC13814x12.m35589A0(1, str));
    }

    /* renamed from: M */
    public static final SK0 m8406M(C1320Ts c1320Ts, InterfaceC10249bA0 interfaceC10249bA0) {
        AbstractC10379bz0.m10865q(c1320Ts, "<this>");
        AbstractC10379bz0.m10865q(interfaceC10249bA0, "annotationsOwner");
        return new SK0(c1320Ts, interfaceC10249bA0, false);
    }

    /* renamed from: N */
    public static final boolean m8407N(int i, C1991c3 c1991c3, C11612jb0 c11612jb0, C11403iE1 c11403iE1) {
        C11612jb0 m8439x;
        X31 x31 = new X31(new C11612jb0[16]);
        if (!c11612jb0.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitChildren called on an unattached node");
        }
        X31 x312 = new X31(new AbstractC11039g11[16]);
        AbstractC11039g11 child$ui = c11612jb0.getNode().getChild$ui();
        if (child$ui == null) {
            IK1.m3463K(x312, c11612jb0.getNode());
        } else {
            x312.m8107b(child$ui);
        }
        while (true) {
            int i2 = x312.f17380c;
            if (i2 == 0) {
                break;
            }
            AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) x312.m8116l(i2 - 1);
            if ((abstractC11039g11.getAggregateChildKindSet$ui() & 1024) == 0) {
                IK1.m3463K(x312, abstractC11039g11);
            } else {
                while (true) {
                    if (abstractC11039g11 == null) {
                        break;
                    }
                    if ((abstractC11039g11.getKindSet$ui() & 1024) != 0) {
                        X31 x313 = null;
                        while (abstractC11039g11 != null) {
                            if (abstractC11039g11 instanceof C11612jb0) {
                                C11612jb0 c11612jb02 = (C11612jb0) abstractC11039g11;
                                if (c11612jb02.isAttached()) {
                                    x31.m8107b(c11612jb02);
                                }
                            } else if ((abstractC11039g11.getKindSet$ui() & 1024) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                int i3 = 0;
                                for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                    if ((abstractC11039g112.getKindSet$ui() & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            abstractC11039g11 = abstractC11039g112;
                                        } else {
                                            if (x313 == null) {
                                                x313 = new X31(new AbstractC11039g11[16]);
                                            }
                                            if (abstractC11039g11 != null) {
                                                x313.m8107b(abstractC11039g11);
                                                abstractC11039g11 = null;
                                            }
                                            x313.m8107b(abstractC11039g112);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            abstractC11039g11 = IK1.m3465M(x313);
                        }
                    } else {
                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                    }
                }
            }
        }
        while (x31.f17380c != 0 && (m8439x = m8439x(x31, c11403iE1, i)) != null) {
            if (m8439x.m31629t0().f17740a) {
                return ((Boolean) c1991c3.invoke(m8439x)).booleanValue();
            }
            if (m8395B(i, c1991c3, m8439x, c11403iE1)) {
                return true;
            }
            x31.m8115k(m8439x);
        }
        return false;
    }

    /* renamed from: O */
    public static String m8408O(String str) {
        List list;
        Collection collection;
        Pattern compile = Pattern.compile("/");
        AbstractC10379bz0.m10864p(compile, "compile(...)");
        AbstractC13814x12.m35610V0(0);
        Matcher matcher = compile.matcher(str);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int i = 0;
            do {
                arrayList.add(str.subSequence(i, matcher.start()).toString());
                i = matcher.end();
            } while (matcher.find());
            arrayList.add(str.subSequence(i, str.length()).toString());
            list = arrayList;
        } else {
            list = Uv2.m7483R(str.toString());
        }
        if (!list.isEmpty()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    collection = AbstractC8207tz.m34820p1(list, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        collection = C12994s00.f56619a;
        return (String) AbstractC7626li.m32269G0((String[]) collection.toArray(new String[0]));
    }

    /* renamed from: P */
    public static final String m8409P(InterfaceC6464dx interfaceC6464dx, String str) {
        AbstractC10379bz0.m10865q(interfaceC6464dx, "classDescriptor");
        AbstractC10379bz0.m10865q(str, "jvmDescriptor");
        String str2 = JA0.f6870a;
        C7576kx m3750f = JA0.m3750f(AbstractC0557IR.m3546g(interfaceC6464dx).f13237a);
        String m8477e = m3750f != null ? YC0.m8477e(m3750f) : Cg2.m1293F(interfaceC6464dx, C14046yV0.f61215z);
        AbstractC10379bz0.m10865q(m8477e, "internalName");
        return m8477e + FilenameUtils.EXTENSION_SEPARATOR + str;
    }

    /* renamed from: Q */
    public static final JH0 m8410Q(Collection collection, KH0 kh0) {
        Iterator it = collection.iterator();
        JH0 jh0 = null;
        while (it.hasNext()) {
            JH0 jh02 = (JH0) it.next();
            if (AbstractC10379bz0.m10859k(jh02.getType(), kh0)) {
                if (jh0 != null) {
                    throw new IllegalStateException("Multiple extensions handle the same extension type: " + kh0);
                }
                jh0 = jh02;
            }
        }
        if (jh0 != null) {
            return jh0;
        }
        throw new IllegalStateException("No extensions handle the extension type: " + kh0);
    }

    /* renamed from: R */
    public static final long m8411R(C11403iE1 c11403iE1) {
        float f = c11403iE1.f47007c - c11403iE1.f47005a;
        float f2 = c11403iE1.f47008d - c11403iE1.f47006b;
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* renamed from: S */
    public static final long m8412S(double d, EnumC6439dY enumC6439dY) {
        AbstractC10379bz0.m10865q(enumC6439dY, "unit");
        double m9213z = AbstractC10075a61.m9213z(d, enumC6439dY, EnumC6439dY.f43419b);
        if (Double.isNaN(m9213z)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long m29578m0 = C10987fk0.m29578m0(m9213z);
        return (-4611686018426999999L > m29578m0 || m29578m0 >= 4611686018427000000L) ? m8434s(C10987fk0.m29578m0(AbstractC10075a61.m9213z(d, enumC6439dY, EnumC6439dY.f43421d))) : m8435t(m29578m0);
    }

    /* renamed from: T */
    public static final long m8413T(int i, EnumC6439dY enumC6439dY) {
        AbstractC10379bz0.m10865q(enumC6439dY, "unit");
        return enumC6439dY.compareTo(EnumC6439dY.f43422e) <= 0 ? m8435t(AbstractC10075a61.m9128B(i, enumC6439dY, EnumC6439dY.f43419b)) : m8414U(i, enumC6439dY);
    }

    /* renamed from: U */
    public static final long m8414U(long j, EnumC6439dY enumC6439dY) {
        AbstractC10379bz0.m10865q(enumC6439dY, "unit");
        EnumC6439dY enumC6439dY2 = EnumC6439dY.f43419b;
        long m9128B = AbstractC10075a61.m9128B(4611686018426999999L, enumC6439dY2, enumC6439dY);
        return ((-m9128B) > j || j > m9128B) ? m8433r(C10987fk0.m29589s(AbstractC10075a61.m9126A(j, enumC6439dY, EnumC6439dY.f43421d), -4611686018427387903L, 4611686018427387903L)) : m8435t(AbstractC10075a61.m9128B(j, enumC6439dY, enumC6439dY2));
    }

    /* renamed from: V */
    public static final ExtractedText m8415V(B82 b82) {
        ExtractedText extractedText = new ExtractedText();
        String str = b82.f882a.f59823b;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = b82.f883b;
        extractedText.selectionStart = C13512v92.m35091f(j);
        extractedText.selectionEnd = C13512v92.m35090e(j);
        extractedText.flags = !AbstractC13814x12.m35632z0(b82.f882a.f59823b, '\n') ? 1 : 0;
        return extractedText;
    }

    /* renamed from: W */
    public static String m8416W(long j) {
        return "PointerId(value=" + j + ')';
    }

    /* renamed from: X */
    public static final Boolean m8417X(int i, C1991c3 c1991c3, C11612jb0 c11612jb0, C11403iE1 c11403iE1) {
        int ordinal = c11612jb0.m31632w0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                C11612jb0 m10518n = AbstractC10216az0.m10518n(c11612jb0);
                if (m10518n == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int ordinal2 = m10518n.m31632w0().ordinal();
                if (ordinal2 != 0) {
                    if (ordinal2 == 1) {
                        Boolean m8417X = m8417X(i, c1991c3, m10518n, c11403iE1);
                        if (!AbstractC10379bz0.m10859k(m8417X, Boolean.FALSE)) {
                            return m8417X;
                        }
                        if (c11403iE1 == null) {
                            if (m10518n.m31632w0() != EnumC10797eb0.f44251b) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy");
                            }
                            C11612jb0 m10515k = AbstractC10216az0.m10515k(m10518n);
                            if (m10515k == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild");
                            }
                            c11403iE1 = AbstractC10216az0.m10517m(m10515k);
                        }
                        return Boolean.valueOf(m8395B(i, c1991c3, c11612jb0, c11403iE1));
                    }
                    if (ordinal2 != 2) {
                        if (ordinal2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                if (c11403iE1 == null) {
                    c11403iE1 = AbstractC10216az0.m10517m(m10518n);
                }
                return Boolean.valueOf(m8395B(i, c1991c3, c11612jb0, c11403iE1));
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return c11612jb0.m31629t0().f17740a ? (Boolean) c1991c3.invoke(c11612jb0) : c11403iE1 == null ? Boolean.valueOf(m8440y(c11612jb0, i, c1991c3)) : Boolean.valueOf(m8407N(i, c1991c3, c11612jb0, c11403iE1));
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return Boolean.valueOf(m8440y(c11612jb0, i, c1991c3));
    }

    /* renamed from: a */
    public static C1533X7 m8418a(String str, AssetManager assetManager, C12432oc0 c12432oc0) {
        InterfaceC11615jc0[] interfaceC11615jc0Arr = new InterfaceC11615jc0[0];
        EH0 eh0 = new EH0(3);
        int i = c12432oc0.f54099a;
        if (1 > i || i >= 1001) {
            AbstractC13308tw0.m34767a("'wght' value must be in [1, 1000]. Actual: " + i);
        }
        eh0.m1848a(new C11941lc0(i));
        float f = 0;
        if (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT > f || f > 1.0f) {
            AbstractC13308tw0.m34767a("'ital' must be in 0.0f..1.0f. Actual: " + f);
        }
        eh0.m1848a(new C11778kc0(f));
        eh0.m1849b(interfaceC11615jc0Arr);
        ArrayList arrayList = eh0.f3269a;
        return new C1533X7(assetManager, str, c12432oc0, new C12104mc0((InterfaceC11615jc0[]) arrayList.toArray(new InterfaceC11615jc0[arrayList.size()])));
    }

    /* renamed from: b */
    public static final void m8419b(boolean z, IH1 ih1, C12694q82 c12694q82, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C10901f92 m29106d;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1344558920);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29351g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29345d(ih1.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(c12694q82) ? 256 : 128;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 & 14;
            boolean m29349f = (i3 == 4) | c6548fC.m29349f(c12694q82);
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29349f || m29325L == z81) {
                m29325L = new C11876l82(c12694q82, z);
                c6548fC.m29358j0(m29325L);
            }
            B72 b72 = (B72) m29325L;
            boolean m29353h = (i3 == 4) | c6548fC.m29353h(c12694q82);
            Object m29325L2 = c6548fC.m29325L();
            if (m29353h || m29325L2 == z81) {
                m29325L2 = new C12857r82(c12694q82, z);
                c6548fC.m29358j0(m29325L2);
            }
            InterfaceC13741wd1 interfaceC13741wd1 = (InterfaceC13741wd1) m29325L2;
            boolean m35092g = C13512v92.m35092g(c12694q82.m33491n().f883b);
            int i4 = (int) (z ? c12694q82.m33491n().f883b >> 32 : c12694q82.m33491n().f883b & 4294967295L);
            C10768eN0 c10768eN0 = c12694q82.f55338d;
            float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            if (c10768eN0 != null && (m29106d = c10768eN0.m29106d()) != null) {
                C10738e92 c10738e92 = m29106d.f44681a;
                if (i4 >= 0) {
                    Z82 z82 = c10738e92.f43865a;
                    S21 s21 = c10738e92.f43866b;
                    if (z82.f19049a.f59823b.length() != 0) {
                        int min = Math.min(s21.m6609d(i4), Math.min(s21.f13598b - 1, s21.f13602f - 1));
                        if (i4 <= s21.m6608c(min, false)) {
                            s21.m6616m(min);
                            ArrayList arrayList = s21.f13604h;
                            C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(AbstractC12776qh2.m33619M(min, arrayList));
                            C6441da c6441da = c12132ml1.f52690a;
                            int i5 = min - c12132ml1.f52693d;
                            Y82 y82 = c6441da.f43445d;
                            f = y82.m8458e(i5) - y82.m8460g(i5);
                        }
                    }
                }
            }
            float f2 = f;
            boolean m29353h2 = c6548fC.m29353h(b72);
            Object m29325L3 = c6548fC.m29325L();
            if (m29353h2 || m29325L3 == z81) {
                m29325L3 = new C8006r9(b72, 7);
                c6548fC.m29358j0(m29325L3);
            }
            Cg2.m1319e(interfaceC13741wd1, z, ih1, m35092g, 0L, f2, S32.m6632a(C10713e11.f43760a, b72, (PointerInputEventHandler) m29325L3), c6548fC, (i2 << 3) & 1008);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0366Fa(z, ih1, c12694q82, i);
        }
    }

    /* renamed from: c */
    public static int m8420c(ScanResult scanResult) {
        int i = scanResult.channelWidth;
        if (i < 0 || i > 4) {
            i = 0;
        }
        return f18243j[i];
    }

    /* renamed from: d */
    public static String m8421d(String str) {
        return str.replaceAll("^\"|\"$", "");
    }

    /* renamed from: e */
    public static final long m8422e(String str) {
        EnumC6439dY enumC6439dY;
        char charAt;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        C1624YX c1624yx = C1691ZX.f19391b;
        char charAt2 = str.charAt(0);
        int i = (charAt2 == '+' || charAt2 == '-') ? 1 : 0;
        boolean z = i > 0 && AbstractC13814x12.m35615a1(str, '-');
        if (length <= i) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i) != 'P') {
            throw new IllegalArgumentException();
        }
        int i2 = i + 1;
        if (i2 == length) {
            throw new IllegalArgumentException();
        }
        EnumC6439dY enumC6439dY2 = null;
        long j = 0;
        boolean z2 = false;
        while (i2 < length) {
            if (str.charAt(i2) != 'T') {
                int i3 = i2;
                while (i3 < str.length() && (('0' <= (charAt = str.charAt(i3)) && charAt < ':') || AbstractC13814x12.m35632z0("+-.", charAt))) {
                    i3++;
                }
                String substring = str.substring(i2, i3);
                AbstractC10379bz0.m10864p(substring, "substring(...)");
                if (substring.length() == 0) {
                    throw new IllegalArgumentException();
                }
                int length2 = substring.length() + i2;
                if (length2 < 0 || length2 >= str.length()) {
                    throw new IllegalArgumentException("Missing unit for value ".concat(substring));
                }
                char charAt3 = str.charAt(length2);
                int i4 = length2 + 1;
                if (z2) {
                    if (charAt3 == 'H') {
                        enumC6439dY = EnumC6439dY.f43424g;
                    } else if (charAt3 == 'M') {
                        enumC6439dY = EnumC6439dY.f43423f;
                    } else {
                        if (charAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + charAt3);
                        }
                        enumC6439dY = EnumC6439dY.f43422e;
                    }
                } else {
                    if (charAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + charAt3);
                    }
                    enumC6439dY = EnumC6439dY.f43425h;
                }
                if (enumC6439dY2 != null && enumC6439dY2.compareTo(enumC6439dY) <= 0) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                int m35596H0 = AbstractC13814x12.m35596H0(substring, FilenameUtils.EXTENSION_SEPARATOR, 0, 6);
                if (enumC6439dY != EnumC6439dY.f43422e || m35596H0 <= 0) {
                    j = C1691ZX.m9003i(j, m8414U(m8405L(substring), enumC6439dY));
                } else {
                    String substring2 = substring.substring(0, m35596H0);
                    AbstractC10379bz0.m10864p(substring2, "substring(...)");
                    long m9003i = C1691ZX.m9003i(j, m8414U(m8405L(substring2), enumC6439dY));
                    String substring3 = substring.substring(m35596H0);
                    AbstractC10379bz0.m10864p(substring3, "substring(...)");
                    j = C1691ZX.m9003i(m9003i, m8412S(Double.parseDouble(substring3), enumC6439dY));
                }
                enumC6439dY2 = enumC6439dY;
                i2 = i4;
            } else {
                if (z2 || (i2 = i2 + 1) == length) {
                    throw new IllegalArgumentException();
                }
                z2 = true;
            }
        }
        return z ? C1691ZX.m9007m(j) : j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0075  */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [EC] */
    /* JADX WARN: Type inference failed for: r1v8, types: [EC] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [Vg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v5, types: [VD1] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v5, types: [ZA0] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v18, types: [int] */
    /* JADX WARN: Type inference failed for: r4v19, types: [int] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m8423f(p000.C9413Ob2 r18, android.content.Context r19, p000.C1437Vg r20, p000.C9251Lb2 r21, p000.C11972lm1 r22, p000.AbstractC0017AF r23) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Y51.m8423f(Ob2, android.content.Context, Vg, Lb2, lm1, AF):java.lang.Object");
    }

    /* renamed from: g */
    public static int m8424g(ScanResult scanResult) {
        return scanResult.frequency;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004a, code lost:
    
        if (r21 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004d, code lost:
    
        if (r21 != 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        if (r21 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        r1 = r11 - r19.f47007c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006d, code lost:
    
        if (r1 >= com.unity3d.services.UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006f, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        if (r21 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0073, code lost:
    
        r11 = r11 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
    
        if (r11 >= 1.0f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0089, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008c, code lost:
    
        if (r1 >= r11) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
    
        if (r21 != 4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0077, code lost:
    
        r11 = r2 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        if (r21 != 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
    
        r11 = r9 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r21 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        r11 = r6 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0057, code lost:
    
        if (r21 != 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0059, code lost:
    
        r1 = r19.f47005a - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x005d, code lost:
    
        if (r21 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005f, code lost:
    
        r1 = r9 - r19.f47008d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
    
        if (r21 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0066, code lost:
    
        r1 = r19.f47006b - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009b, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x003a, code lost:
    
        if (r10 <= r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0041, code lost:
    
        if (r9 >= r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0048, code lost:
    
        if (r8 <= r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0033, code lost:
    
        if (r11 >= r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x009c, code lost:
    
        return true;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m8425h(p000.C11403iE1 r18, p000.C11403iE1 r19, p000.C11403iE1 r20, int r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            boolean r4 = m8426i(r3, r2, r0)
            float r5 = r2.f47006b
            float r6 = r2.f47008d
            float r7 = r2.f47005a
            float r2 = r2.f47007c
            float r8 = r0.f47008d
            float r9 = r0.f47006b
            float r10 = r0.f47007c
            float r11 = r0.f47005a
            r12 = 0
            if (r4 != 0) goto La3
            boolean r0 = m8426i(r3, r1, r0)
            if (r0 != 0) goto L27
            goto La3
        L27:
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r13 = 6
            r14 = 5
            r15 = 4
            r18 = 1
            r0 = 3
            if (r3 != r0) goto L36
            int r16 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r16 < 0) goto L9c
            goto L4a
        L36:
            if (r3 != r15) goto L3d
            int r16 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r16 > 0) goto L9c
            goto L4a
        L3d:
            if (r3 != r14) goto L44
            int r16 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r16 < 0) goto L9c
            goto L4a
        L44:
            if (r3 != r13) goto L9d
            int r16 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r16 > 0) goto L9c
        L4a:
            if (r3 != r0) goto L4d
            goto L4f
        L4d:
            if (r3 != r15) goto L50
        L4f:
            return r18
        L50:
            if (r3 != r0) goto L57
            float r1 = r1.f47007c
            float r1 = r11 - r1
            goto L69
        L57:
            if (r3 != r15) goto L5d
            float r1 = r1.f47005a
            float r1 = r1 - r10
            goto L69
        L5d:
            if (r3 != r14) goto L64
            float r1 = r1.f47008d
            float r1 = r9 - r1
            goto L69
        L64:
            if (r3 != r13) goto L96
            float r1 = r1.f47006b
            float r1 = r1 - r8
        L69:
            r16 = 0
            int r17 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r17 >= 0) goto L71
            r1 = r16
        L71:
            if (r3 != r0) goto L75
            float r11 = r11 - r7
            goto L83
        L75:
            if (r3 != r15) goto L7a
            float r11 = r2 - r10
            goto L83
        L7a:
            if (r3 != r14) goto L7f
            float r11 = r9 - r5
            goto L83
        L7f:
            if (r3 != r13) goto L90
            float r11 = r6 - r8
        L83:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 >= 0) goto L8a
            r11 = r0
        L8a:
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L8f
            return r18
        L8f:
            return r12
        L90:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L96:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L9c:
            return r18
        L9d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        La3:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Y51.m8425h(iE1, iE1, iE1, int):boolean");
    }

    /* renamed from: i */
    public static final boolean m8426i(int i, C11403iE1 c11403iE1, C11403iE1 c11403iE12) {
        if (i == 3 || i == 4) {
            return c11403iE1.f47008d > c11403iE12.f47006b && c11403iE1.f47006b < c11403iE12.f47008d;
        }
        if (i == 5 || i == 6) {
            return c11403iE1.f47007c > c11403iE12.f47005a && c11403iE1.f47005a < c11403iE12.f47007c;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* renamed from: j */
    public static final void m8427j(C11612jb0 c11612jb0, X31 x31) {
        if (!c11612jb0.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitChildren called on an unattached node");
        }
        X31 x312 = new X31(new AbstractC11039g11[16]);
        AbstractC11039g11 child$ui = c11612jb0.getNode().getChild$ui();
        if (child$ui == null) {
            IK1.m3463K(x312, c11612jb0.getNode());
        } else {
            x312.m8107b(child$ui);
        }
        while (true) {
            int i = x312.f17380c;
            if (i == 0) {
                return;
            }
            AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) x312.m8116l(i - 1);
            if ((abstractC11039g11.getAggregateChildKindSet$ui() & 1024) == 0) {
                IK1.m3463K(x312, abstractC11039g11);
            } else {
                while (true) {
                    if (abstractC11039g11 == null) {
                        break;
                    }
                    if ((abstractC11039g11.getKindSet$ui() & 1024) != 0) {
                        X31 x313 = null;
                        while (abstractC11039g11 != null) {
                            if (abstractC11039g11 instanceof C11612jb0) {
                                C11612jb0 c11612jb02 = (C11612jb0) abstractC11039g11;
                                if (c11612jb02.isAttached() && !IK1.m3494s0(c11612jb02).f20662R) {
                                    if (c11612jb02.m31629t0().f17740a) {
                                        x31.m8107b(c11612jb02);
                                    } else {
                                        m8427j(c11612jb02, x31);
                                    }
                                }
                            } else if ((abstractC11039g11.getKindSet$ui() & 1024) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                int i2 = 0;
                                for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                    if ((abstractC11039g112.getKindSet$ui() & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            abstractC11039g11 = abstractC11039g112;
                                        } else {
                                            if (x313 == null) {
                                                x313 = new X31(new AbstractC11039g11[16]);
                                            }
                                            if (abstractC11039g11 != null) {
                                                x313.m8107b(abstractC11039g11);
                                                abstractC11039g11 = null;
                                            }
                                            x313.m8107b(abstractC11039g112);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            abstractC11039g11 = IK1.m3465M(x313);
                        }
                    } else {
                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                    }
                }
            }
        }
    }

    /* renamed from: l */
    public static final void m8428l(int i, int i2) {
        if (i > i2) {
            throw new IndexOutOfBoundsException(GD0.m2525g(i, "toIndex (", i2, ") is greater than size (", ")."));
        }
    }

    /* renamed from: m */
    public static final KS0 m8429m(Context context, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "featureManagerProvider");
        String m8396C = m8396C(context);
        String packageName = context.getPackageName();
        AbstractC10379bz0.m10864p(packageName, "getPackageName(...)");
        AndroidUtils.f38450a.getClass();
        String m24979a = AndroidUtils.m24979a(context);
        if (m24979a == null) {
            m24979a = "unknown";
        }
        return new KS0(new LS0(m8396C, packageName, m24979a, context, null, 16, null), interfaceC13254te0);
    }

    /* renamed from: n */
    public static C11140gg2 m8430n(boolean z, C13557vU1 c13557vU1, C14020yI0 c14020yI0, int i) {
        if ((i & 4) != 0) {
            c13557vU1 = C13557vU1.f59082a;
        }
        C13557vU1 c13557vU12 = c13557vU1;
        if ((i & 8) != 0) {
            c14020yI0 = C14020yI0.f61004a;
        }
        return new C11140gg2(z, true, c13557vU12, c14020yI0, C14182zI0.f61762a);
    }

    /* renamed from: p */
    public static boolean m8431p(Context context) {
        return context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true);
    }

    /* renamed from: q */
    public static void m8432q(InterfaceC0562IW interfaceC0562IW, AbstractC13590vh1 abstractC13590vh1, long j) {
        if (abstractC13590vh1 instanceof C13264th1) {
            C11403iE1 c11403iE1 = ((C13264th1) abstractC13590vh1).f57930a;
            float f = c11403iE1.f47005a;
            float f2 = c11403iE1.f47006b;
            interfaceC0562IW.mo3597p0(j, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), m8411R(c11403iE1), 1.0f, 3);
            return;
        }
        boolean z = abstractC13590vh1 instanceof C13427uh1;
        G70 g70 = G70.f4784a;
        if (!z) {
            if (!(abstractC13590vh1 instanceof C13101sh1)) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC0562IW.mo3598r(((C13101sh1) abstractC13590vh1).f57148a, j, g70);
            return;
        }
        C13427uh1 c13427uh1 = (C13427uh1) abstractC13590vh1;
        C6768ia c6768ia = c13427uh1.f58593b;
        if (c6768ia != null) {
            interfaceC0562IW.mo3598r(c6768ia, j, g70);
            return;
        }
        MJ1 mj1 = c13427uh1.f58592a;
        float intBitsToFloat = Float.intBitsToFloat((int) (mj1.f9284h >> 32));
        float f3 = mj1.f9277a;
        float f4 = mj1.f9278b;
        long floatToRawIntBits = (Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
        float m4715b = mj1.m4715b();
        float m4714a = mj1.m4714a();
        interfaceC0562IW.mo3593e0(j, floatToRawIntBits, (Float.floatToRawIntBits(m4715b) << 32) | (Float.floatToRawIntBits(m4714a) & 4294967295L), (4294967295L & Float.floatToRawIntBits(intBitsToFloat)) | (Float.floatToRawIntBits(intBitsToFloat) << 32));
    }

    /* renamed from: r */
    public static final long m8433r(long j) {
        long j2 = (j << 1) + 1;
        C1624YX c1624yx = C1691ZX.f19391b;
        int i = AbstractC1959bY.f21853a;
        return j2;
    }

    /* renamed from: s */
    public static final long m8434s(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? m8433r(C10987fk0.m29589s(j, -4611686018427387903L, 4611686018427387903L)) : m8435t(j * PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    /* renamed from: t */
    public static final long m8435t(long j) {
        long j2 = j << 1;
        C1624YX c1624yx = C1691ZX.f19391b;
        int i = AbstractC1959bY.f21853a;
        return j2;
    }

    /* renamed from: u */
    public static final void m8436u(AbstractC13190tB0 abstractC13190tB0, C6454dm c6454dm, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "serializer");
        new C11692k12(abstractC13190tB0.f57601a.f3194d ? new C6678hC(c6454dm, abstractC13190tB0) : new C0990Op(c6454dm), abstractC13190tB0, Qv2.f12784c, new VB0[Qv2.f12789h.size()]).mo3405v(interfaceC14014yF0, obj);
    }

    /* renamed from: v */
    public static synchronized void m8437v() {
        synchronized (Y51.class) {
            if (!f18235b) {
                AbstractC10075a61.m9192o0("native-imagetranscoder");
                f18235b = true;
            }
        }
    }

    /* renamed from: w */
    public static final boolean m8438w(long j, long j2) {
        return j == j2;
    }

    /* renamed from: x */
    public static final C11612jb0 m8439x(X31 x31, C11403iE1 c11403iE1, int i) {
        C11403iE1 m30273h;
        if (i == 3) {
            m30273h = c11403iE1.m30273h((c11403iE1.f47007c - c11403iE1.f47005a) + 1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else if (i == 4) {
            m30273h = c11403iE1.m30273h(-((c11403iE1.f47007c - c11403iE1.f47005a) + 1), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else if (i == 5) {
            m30273h = c11403iE1.m30273h(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (c11403iE1.f47008d - c11403iE1.f47006b) + 1);
        } else {
            if (i != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            m30273h = c11403iE1.m30273h(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -((c11403iE1.f47008d - c11403iE1.f47006b) + 1));
        }
        Object[] objArr = x31.f17378a;
        int i2 = x31.f17380c;
        C11612jb0 c11612jb0 = null;
        for (int i3 = 0; i3 < i2; i3++) {
            C11612jb0 c11612jb02 = (C11612jb0) objArr[i3];
            if (AbstractC10216az0.m10526v(c11612jb02)) {
                C11403iE1 m10517m = AbstractC10216az0.m10517m(c11612jb02);
                if (m8400G(m10517m, m30273h, c11403iE1, i)) {
                    c11612jb0 = c11612jb02;
                    m30273h = m10517m;
                }
            }
        }
        return c11612jb0;
    }

    /* renamed from: y */
    public static final boolean m8440y(C11612jb0 c11612jb0, int i, Function1 function1) {
        C11403iE1 c11403iE1;
        X31 x31 = new X31(new C11612jb0[16]);
        m8427j(c11612jb0, x31);
        int i2 = x31.f17380c;
        if (i2 <= 1) {
            C11612jb0 c11612jb02 = (C11612jb0) (i2 == 0 ? null : x31.f17378a[0]);
            if (c11612jb02 != null) {
                return ((Boolean) function1.invoke(c11612jb02)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                C11403iE1 m10517m = AbstractC10216az0.m10517m(c11612jb0);
                float f = m10517m.f47005a;
                float f2 = m10517m.f47006b;
                c11403iE1 = new C11403iE1(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                C11403iE1 m10517m2 = AbstractC10216az0.m10517m(c11612jb0);
                float f3 = m10517m2.f47007c;
                float f4 = m10517m2.f47008d;
                c11403iE1 = new C11403iE1(f3, f4, f3, f4);
            }
            C11612jb0 m8439x = m8439x(x31, c11403iE1, i);
            if (m8439x != null) {
                return ((Boolean) function1.invoke(m8439x)).booleanValue();
            }
        }
        return false;
    }

    /* renamed from: z */
    public static long m8441z(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int min = Math.min(i3, 262142);
        int min2 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i4, 262142);
        int i6 = min2 == Integer.MAX_VALUE ? min : min2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    AbstractC8158tE.m34622l(i6);
                    throw new KotlinNothingValueException();
                }
                i5 = 8190;
            }
        }
        return AbstractC8158tE.m34611a(Math.min(i5, i), i2 != Integer.MAX_VALUE ? Math.min(i5, i2) : Integer.MAX_VALUE, min, min2);
    }

    /* renamed from: Y */
    public abstract void mo8442Y(int i, byte[] bArr, int i2);

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean animatedShouldSignalBatch() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean commonTestFlag() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean cxxNativeAnimatedEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean cxxNativeAnimatedRemoveJsSync() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableMainQueueSyncDispatchIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableMountItemReorderingAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean disableTextLayoutManagerCacheAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAccessibilityOrder() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAccumulatedUpdatesInRawPropsAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableAndroidTextMeasurementOptimizations() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableCppPropsIteratorSetter() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableCustomFocusSearchOnClippedElementsAndroid() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableDestroyShadowTreeRevisionAsync() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableDoubleMeasurementFixAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableEagerRootViewAttachment() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFabricLogs() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFixForParentTagDuringReparenting() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFontScaleChangesUpdatingLayout() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSTextBaselineOffsetPerLine() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableIOSViewClipToPaddingBox() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableInteropViewManagerClassLookUpOptimizationIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableLayoutAnimationsOnAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableLayoutAnimationsOnIOS() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableMainQueueCoordinatorOnIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableMainQueueModulesOnIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableModuleArgumentNSNullConversionIOS() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableNativeCSSParsing() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableNetworkEventReporting() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableNewBackgroundAndBorderDrawables() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enablePreparedTextLayout() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enablePropsUpdateReconciliationAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableResourceTimingAPI() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableSynchronousStateUpdates() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewCulling() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecycling() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForText() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableViewRecyclingForView() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableVirtualViewDebugFeatures() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableVirtualViewRenderState() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableVirtualViewWindowFocusDetection() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fixMappingOfEventPrioritiesBetweenFabricAndReact() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxEnabledRelease() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean fuseboxNetworkInspectionEnabled() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean hideOffscreenVirtualViewsOnIOS() {
        return false;
    }

    /* renamed from: o */
    public abstract Object mo170o();

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double preparedTextCacheSize() {
        return 200.0d;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean preventShadowTreeCommitExhaustion() {
        return this instanceof LA1;
    }

    public String toString() {
        switch (this.f18244a) {
            case 14:
                return mo170o().toString();
            default:
                return super.toString();
        }
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean traceTurboModulePromiseRejectionsOnAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean updateRuntimeShadowNodeReferencesOnCommit() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useAlwaysAvailableJSErrorHandling() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useFabricInterop() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useNativeEqualsInNativeReadableArrayAndroid() {
        return this instanceof LA1;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useNativeTransformHelperAndroid() {
        return this instanceof LA1;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useOptimizedEventBatchingOnAndroid() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useRawPropsJsiValue() {
        return false;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useShadowNodeStateOnClone() {
        return this instanceof MA1;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public double virtualViewPrerenderRatio() {
        return 5.0d;
    }
}
