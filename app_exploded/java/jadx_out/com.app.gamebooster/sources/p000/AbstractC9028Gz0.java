package p000;

import android.R;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.glance.appwidget.action.InvisibleActionTrampolineActivity;
import androidx.javascriptengine.common.LengthLimitExceededException;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.util.RCTLog;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.config.AbstractC7152a;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.MissingFieldException;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Gz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC9028Gz0 {

    /* renamed from: a */
    public static boolean f5403a = false;

    /* renamed from: b */
    public static final C1033PU f5404b = new C1033PU();

    /* renamed from: c */
    public static final String[] f5405c = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};

    /* renamed from: d */
    public static final int[] f5406d = {44100, 48000, 32000};

    /* renamed from: e */
    public static final int[] f5407e = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: f */
    public static final int[] f5408f = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: g */
    public static final int[] f5409g = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: h */
    public static final int[] f5410h = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: i */
    public static final int[] f5411i = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* renamed from: j */
    public static final C12837r20 f5412j = new C12837r20();

    /* renamed from: k */
    public static volatile boolean f5413k = true;

    /* renamed from: A */
    public static C10251bA2 m2843A(String[] strArr) {
        C10251bA2 c10251bA2 = new C10251bA2(20);
        for (String str : strArr) {
            NQ0 m5990v = QF0.m5990v(str);
            ULocale[] availableLocales = ULocale.getAvailableLocales();
            m5990v.m4976b();
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(m5990v.f10121a);
            builder.clearExtensions();
            boolean[] zArr = new boolean[1];
            ULocale acceptLanguage = ULocale.acceptLanguage(new ULocale[]{builder.build()}, availableLocales, zArr);
            if (zArr[0] || acceptLanguage == null) {
                acceptLanguage = null;
            }
            if (acceptLanguage != null) {
                c10251bA2.f21692b = new NQ0(acceptLanguage);
                c10251bA2.f21691a = m5990v.m4978d();
                return c10251bA2;
            }
        }
        c10251bA2.f21692b = new NQ0(ULocale.getDefault(ULocale.Category.FORMAT));
        return c10251bA2;
    }

    /* renamed from: B */
    public static String[] m2844B(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            NQ0 m5990v = QF0.m5990v(str);
            ULocale[] availableLocales = ULocale.getAvailableLocales();
            m5990v.m4976b();
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(m5990v.f10121a);
            builder.clearExtensions();
            ULocale[] uLocaleArr = {builder.build()};
            boolean[] zArr = new boolean[1];
            ULocale acceptLanguage = ULocale.acceptLanguage(uLocaleArr, availableLocales, zArr);
            if (zArr[0] || acceptLanguage == null) {
                acceptLanguage = null;
            }
            if (acceptLanguage != null) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: C */
    public static final CQ1 m2845C(String str, AQ1[] aq1Arr, Function1 function1) {
        if (AbstractC13814x12.m35599K0(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        C8070rx c8070rx = new C8070rx(str);
        function1.invoke(c8070rx);
        return new CQ1(str, H12.f5431f, c8070rx.f56566c.size(), AbstractC7626li.m32278P0(aq1Arr), c8070rx);
    }

    /* renamed from: D */
    public static final CQ1 m2846D(String str, QF0 qf0, AQ1[] aq1Arr, Function1 function1) {
        AbstractC10379bz0.m10865q(str, "serialName");
        if (AbstractC13814x12.m35599K0(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (qf0.equals(H12.f5431f)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        C8070rx c8070rx = new C8070rx(str);
        function1.invoke(c8070rx);
        return new CQ1(str, qf0, c8070rx.f56566c.size(), AbstractC7626li.m32278P0(aq1Arr), c8070rx);
    }

    /* renamed from: E */
    public static CQ1 m2847E(String str, QF0 qf0, AQ1[] aq1Arr) {
        AbstractC10379bz0.m10865q(str, "serialName");
        if (AbstractC13814x12.m35599K0(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (qf0.equals(H12.f5431f)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        C8070rx c8070rx = new C8070rx(str);
        return new CQ1(str, qf0, c8070rx.f56566c.size(), AbstractC7626li.m32278P0(aq1Arr), c8070rx);
    }

    /* renamed from: F */
    public static final int m2848F(float f) {
        return Math.round((float) Math.ceil(f));
    }

    /* renamed from: G */
    public static void m2849G(AssetFileDescriptor assetFileDescriptor) {
        if (assetFileDescriptor.getStartOffset() < 0) {
            throw new IllegalArgumentException("AssetFileDescriptor offset should be >= 0");
        }
        if (assetFileDescriptor.getLength() != -1 && assetFileDescriptor.getLength() < 0) {
            throw new IllegalArgumentException("AssetFileDescriptor should have valid length");
        }
        if (assetFileDescriptor.getDeclaredLength() != -1 && assetFileDescriptor.getDeclaredLength() < 0) {
            throw new IllegalArgumentException("AssetFileDescriptor should have valid declared length");
        }
        if (assetFileDescriptor.getLength() == -1 && assetFileDescriptor.getStartOffset() != 0) {
            throw new UnsupportedOperationException("AssetFileDescriptor offset should be 0 for unknown length");
        }
        if (assetFileDescriptor.getLength() == -1) {
            throw new UnsupportedOperationException("AssetFileDescriptor should have known length");
        }
    }

    /* renamed from: H */
    public static final InterfaceC1218SG m2850H(InterfaceC1537XB interfaceC1537XB) {
        return new C14179zG1(((C6548fC) interfaceC1537XB).f44761R);
    }

    /* renamed from: I */
    public static final C9141Jb0 m2851I(Context context) {
        return new C9141Jb0(new C0077B9(context), new C0142C9(Build.VERSION.SDK_INT >= 31 ? C12596pc0.f54936a.m33317a(context) : 0));
    }

    /* renamed from: J */
    public static void m2852J(Context context, String str, String str2) {
        Object m34972o;
        String string;
        SharedPreferences sharedPreferences = context.getSharedPreferences("app_widget_event_ctx", 0);
        Ms2 ms2 = null;
        String string2 = sharedPreferences.getString("base_url", null);
        if (string2 != null && (string = sharedPreferences.getString("auth_token", null)) != null) {
            String str3 = JsonUtils.EMPTY_JSON;
            String string3 = sharedPreferences.getString("global_props_json", JsonUtils.EMPTY_JSON);
            if (string3 != null) {
                str3 = string3;
            }
            if (string2.length() != 0 && string.length() != 0) {
                ms2 = new Ms2(string2, string, str3);
            }
        }
        if (ms2 == null) {
            return;
        }
        try {
            m34972o = new JSONObject(ms2.f9714c);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (C11574jI1.m31478a(m34972o) != null) {
            m34972o = new JSONObject();
        }
        JSONObject jSONObject = (JSONObject) m34972o;
        jSONObject.put("identifier", str);
        jSONObject.put("emitter", "mobile_client");
        jSONObject.put("widget_type", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("group_name", "user_behaviors");
        jSONObject2.put("name", "feature_used");
        jSONObject2.put("timestamp", System.currentTimeMillis());
        jSONObject2.put("props_ver", "v1");
        jSONObject2.put("props", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("events", new JSONArray().put(jSONObject2));
        String jSONObject4 = jSONObject3.toString();
        AbstractC10379bz0.m10864p(jSONObject4, "toString(...)");
        new C8974Fz0(new C11547j72(5, ms2, jSONObject4)).start();
    }

    /* renamed from: K */
    public static C10465cZ0 m2853K(FB1 fb1) {
        if (fb1 instanceof C11400iD0) {
            C11400iD0 c11400iD0 = (C11400iD0) fb1;
            String str = c11400iD0.f46995f;
            String str2 = c11400iD0.f46996g;
            AbstractC10379bz0.m10865q(str, "name");
            AbstractC10379bz0.m10865q(str2, "desc");
            return new C10465cZ0(str.concat(str2));
        }
        if (!(fb1 instanceof C11237hD0)) {
            throw new NoWhenBranchMatchedException();
        }
        C11237hD0 c11237hD0 = (C11237hD0) fb1;
        String str3 = c11237hD0.f46169f;
        String str4 = c11237hD0.f46170g;
        AbstractC10379bz0.m10865q(str3, "name");
        AbstractC10379bz0.m10865q(str4, "desc");
        return new C10465cZ0(str3 + '#' + str4);
    }

    /* renamed from: L */
    public static String[] m2854L() {
        ArrayList arrayList = new ArrayList();
        for (Locale locale : Locale.getAvailableLocales()) {
            arrayList.add(locale.toLanguageTag());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: M */
    public static Drawable m2855M(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (f5413k) {
                return m2861S(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return context2.getDrawable(i);
        } catch (NoClassDefFoundError unused2) {
            f5413k = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
        return resources.getDrawable(i, theme);
    }

    /* renamed from: N */
    public static final Intent m2856N(InterfaceC8077s3 interfaceC8077s3, C12604pe2 c12604pe2, int i, Function1 function1) {
        if (interfaceC8077s3 instanceof KZ1) {
            KZ1 kz1 = (KZ1) interfaceC8077s3;
            Intent m2859Q = m2859Q(kz1, (C11371i31) function1.invoke(kz1.f8046b));
            if (m2859Q.getData() == null) {
                m2859Q.setData(AbstractC1676ZI.m8938q(c12604pe2, i, 5, ""));
            }
            return m2859Q;
        }
        if (!(interfaceC8077s3 instanceof FI0)) {
            throw new IllegalStateException(("Cannot create fill-in Intent for action type: " + interfaceC8077s3).toString());
        }
        ComponentName componentName = c12604pe2.f54966n;
        if (componentName == null) {
            throw new IllegalArgumentException("In order to use LambdaAction, actionBroadcastReceiver must be provided");
        }
        Intent putExtra = new Intent().setComponent(componentName).setAction("ACTION_TRIGGER_LAMBDA").putExtra("EXTRA_ACTION_KEY", (String) null).putExtra("EXTRA_APPWIDGET_ID", c12604pe2.f54954b);
        Intent intent = new Intent(c12604pe2.f54953a, (Class<?>) InvisibleActionTrampolineActivity.class);
        intent.setData(AbstractC1676ZI.m8938q(c12604pe2, i, 2, ""));
        intent.putExtra("ACTION_TYPE", "BROADCAST");
        intent.putExtra("ACTION_INTENT", putExtra);
        return intent;
    }

    /* renamed from: O */
    public static int m2857O(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i6 = f5406d[i5];
        if (i2 == 2) {
            i6 /= 2;
        } else if (i2 == 0) {
            i6 /= 4;
        }
        int i7 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? f5407e[i4 - 1] : f5408f[i4 - 1]) * 12) / i6) + i7) * 4;
        }
        int i8 = i2 == 3 ? i3 == 2 ? f5409g[i4 - 1] : f5410h[i4 - 1] : f5411i[i4 - 1];
        if (i2 == 3) {
            return AbstractC9327Mm1.m4798e(i8, 144, i6, i7);
        }
        return AbstractC9327Mm1.m4798e(i3 == 1 ? 72 : 144, i8, i6, i7);
    }

    /* renamed from: P */
    public static final PendingIntent m2858P(InterfaceC8077s3 interfaceC8077s3, C12604pe2 c12604pe2, int i, Function1 function1) {
        Context context = c12604pe2.f54953a;
        if (interfaceC8077s3 instanceof KZ1) {
            KZ1 kz1 = (KZ1) interfaceC8077s3;
            Intent m2859Q = m2859Q(kz1, (C11371i31) function1.invoke(kz1.f8046b));
            if (m2859Q.getData() == null) {
                m2859Q.setData(AbstractC1676ZI.m8938q(c12604pe2, i, 5, ""));
            }
            return PendingIntent.getActivity(context, 0, m2859Q, 201326592, null);
        }
        if (!(interfaceC8077s3 instanceof FI0)) {
            throw new IllegalStateException(("Cannot create PendingIntent for action type: " + interfaceC8077s3).toString());
        }
        ComponentName componentName = c12604pe2.f54966n;
        if (componentName == null) {
            throw new IllegalArgumentException("In order to use LambdaAction, actionBroadcastReceiver must be provided");
        }
        Intent putExtra = new Intent().setComponent(componentName).setAction("ACTION_TRIGGER_LAMBDA").putExtra("EXTRA_ACTION_KEY", (String) null).putExtra("EXTRA_APPWIDGET_ID", c12604pe2.f54954b);
        putExtra.setData(AbstractC1676ZI.m8938q(c12604pe2, i, 5, null));
        return PendingIntent.getBroadcast(context, 0, putExtra, 201326592);
    }

    /* renamed from: Q */
    public static final Intent m2859Q(KZ1 kz1, C11371i31 c11371i31) {
        if (!(kz1 instanceof KZ1)) {
            throw new IllegalStateException(("Action type not defined in app widget package: " + kz1).toString());
        }
        Intent intent = kz1.f8045a;
        Map unmodifiableMap = Collections.unmodifiableMap(c11371i31.f46843a);
        ArrayList arrayList = new ArrayList(unmodifiableMap.size());
        for (Map.Entry entry : unmodifiableMap.entrySet()) {
            arrayList.add(new Pair(((C1072Q3) entry.getKey()).f12172a, entry.getValue()));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        intent.putExtras(C10987fk0.m29569i((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        return intent;
    }

    /* renamed from: R */
    public static String m2860R(InterfaceC6726hw interfaceC6726hw, C12369oA0 c12369oA0) {
        if (interfaceC6726hw.mo3887b(c12369oA0)) {
            return null;
        }
        return interfaceC6726hw.getDescription();
    }

    /* renamed from: S */
    public static Drawable m2861S(Context context, int i, Resources.Theme theme) {
        if (theme != null) {
            C8290vF c8290vF = new C8290vF(context);
            c8290vF.f58931b = theme;
            c8290vF.m35102a(theme.getResources().getConfiguration());
            context = c8290vF;
        }
        return AbstractC12602pe0.m33386y(i, context);
    }

    /* renamed from: T */
    public static String[] m2862T(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        String[] m2854L = m2854L();
        for (String str : strArr) {
            NQ0 m5990v = QF0.m5990v(str);
            m5990v.m4976b();
            ULocale.Builder builder = new ULocale.Builder();
            builder.setLocale(m5990v.f10121a);
            builder.clearExtensions();
            String m2869a = m2869a(builder.build().toLanguageTag(), m2854L);
            if (m2869a != null && !m2869a.isEmpty()) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: U */
    public static final void m2863U(C13132sr2 c13132sr2, String str, Boolean bool) {
        C12493ow0 c12493ow0 = QB0.f12289a;
        c13132sr2.m34444U(str, bool == null ? C10255bC0.INSTANCE : new YB0(bool, false, null));
    }

    /* renamed from: V */
    public static final void m2864V(C13132sr2 c13132sr2, String str, String str2) {
        AbstractC10379bz0.m10865q(str, "key");
        c13132sr2.m34444U(str, QB0.m5934b(str2));
    }

    /* renamed from: W */
    public static String m2865W(AssetFileDescriptor assetFileDescriptor, int i, boolean z) {
        try {
            m2849G(assetFileDescriptor);
            int length = (int) assetFileDescriptor.getLength();
            if (assetFileDescriptor.getLength() <= i) {
                i = length;
            } else if (!z) {
                throw new LengthLimitExceededException("AssetFileDescriptor.getLength() should be <= " + i);
            }
            byte[] bArr = new byte[i];
            ParcelFileDescriptor parcelFileDescriptor = assetFileDescriptor.getParcelFileDescriptor();
            try {
                FileDescriptor fileDescriptor = parcelFileDescriptor.getFileDescriptor();
                FileInputStream m31038h = AbstractC7152a.m31038h(new FileInputStream(fileDescriptor), fileDescriptor);
                int i2 = 0;
                while (i2 < i) {
                    int read = m31038h.read(bArr, i2, i - i2);
                    if (read < 0) {
                        break;
                    }
                    i2 += read;
                }
                if (i2 != i) {
                    throw new IOException("Couldn't read " + i + " bytes from the AssetFileDescriptor");
                }
                parcelFileDescriptor.close();
                if (z) {
                    i--;
                    while (true) {
                        if (i < 0) {
                            i = -1;
                            break;
                        }
                        if ((bArr[i] & (-64)) != -128) {
                            break;
                        }
                        i--;
                    }
                }
                String str = new String(bArr, 0, i, StandardCharsets.UTF_8);
                assetFileDescriptor.close();
                return str;
            } finally {
            }
        } catch (Throwable th) {
            assetFileDescriptor.close();
            throw th;
        }
    }

    /* renamed from: X */
    public static InterfaceC11202h11 m2866X(InterfaceC11202h11 interfaceC11202h11, boolean z, InterfaceC9072Hu0 interfaceC9072Hu0, boolean z2, InterfaceC13254te0 interfaceC13254te0) {
        InterfaceC11202h11 m34970m;
        if (interfaceC9072Hu0 instanceof InterfaceC9396Nu0) {
            m34970m = new C11751kP1(z, null, (InterfaceC9396Nu0) interfaceC9072Hu0, z2, interfaceC13254te0);
        } else if (interfaceC9072Hu0 == null) {
            m34970m = new C11751kP1(z, null, null, z2, interfaceC13254te0);
        } else {
            m34970m = AbstractC13426uh0.m34970m(C10713e11.f43760a, new C11914lP1(interfaceC9072Hu0, z, z2, interfaceC13254te0));
        }
        return interfaceC11202h11.then(m34970m);
    }

    /* renamed from: Y */
    public static final void m2867Y(C11628jg1 c11628jg1, int i, Object obj) {
        c11628jg1.f50230j[(c11628jg1.f50231k - c11628jg1.f50226f[c11628jg1.f50227g - 1].f13697c) + i] = obj;
    }

    /* renamed from: Z */
    public static final void m2868Z(C11628jg1 c11628jg1, int i, Object obj, int i2, Object obj2) {
        int i3 = c11628jg1.f50231k - c11628jg1.f50226f[c11628jg1.f50227g - 1].f13697c;
        Object[] objArr = c11628jg1.f50230j;
        objArr[i + i3] = obj;
        objArr[i3 + i2] = obj2;
    }

    /* renamed from: a */
    public static String m2869a(String str, String[] strArr) {
        while (Arrays.asList(strArr).indexOf(str) <= -1) {
            int lastIndexOf = str.lastIndexOf("-");
            if (lastIndexOf < 0) {
                return "";
            }
            if (lastIndexOf >= 2 && str.charAt(lastIndexOf - 2) == '-') {
                lastIndexOf -= 2;
            }
            str = str.substring(0, lastIndexOf);
        }
        return str;
    }

    /* renamed from: a0 */
    public static final void m2870a0(int i, int i2, AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(aq1.mo110f(i4));
            }
            i3 >>>= 1;
        }
        String mo113i = aq1.mo113i();
        AbstractC10379bz0.m10865q(mo113i, "serialName");
        throw new MissingFieldException(arrayList, arrayList.size() == 1 ? AbstractC8432xM.m35722h(new StringBuilder("Field '"), (String) arrayList.get(0), "' is required for type with serial name '", mo113i, "', but it was missing") : "Fields " + arrayList + " are required for type with serial name '" + mo113i + "', but they were missing", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2871b(p000.C11021fv1 r11, kotlin.jvm.functions.Function2 r12, p000.InterfaceC1537XB r13, int r14) {
        /*
            fC r13 = (p000.C6548fC) r13
            r0 = -149765515(0xfffffffff712c275, float:-2.9766383E33)
            r13.m29340a0(r0)
            Hx0 r0 = r13.f44788x
            sn1 r1 = r13.m29361l()
            r2 = 201(0xc9, float:2.82E-43)
            hf1 r3 = p000.AbstractC6613gC.f45429b
            r13.m29333U(r2, r3)
            java.lang.Object r2 = r13.m29325L()
            Z81 r3 = p000.C1472WB.f16785a
            boolean r3 = p000.AbstractC10379bz0.m10859k(r2, r3)
            r4 = 0
            if (r3 == 0) goto L24
            r2 = r4
            goto L2b
        L24:
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>"
            p000.AbstractC10379bz0.m10863o(r2, r3)
            El2 r2 = (p000.El2) r2
        L2b:
            dv1 r3 = r11.f45302a
            El2 r5 = r3.m28942c(r11, r2)
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L3a
            r13.m29358j0(r5)
        L3a:
            boolean r6 = r13.f44762S
            r7 = 1
            r8 = 0
            if (r6 == 0) goto L54
            boolean r2 = r11.f45307f
            if (r2 != 0) goto L4a
            boolean r2 = r1.containsKey(r3)
            if (r2 != 0) goto L50
        L4a:
            rn1 r1 = (p000.C12956rn1) r1
            rn1 r1 = r1.m33959b(r3, r5)
        L50:
            r13.f44753J = r7
        L52:
            r2 = r8
            goto L93
        L54:
            fW1 r6 = r13.f44750G
            int r9 = r6.f45019g
            int[] r10 = r6.f45014b
            java.lang.Object r6 = r6.m29452b(r9, r10)
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            p000.AbstractC10379bz0.m10863o(r6, r9)
            sn1 r6 = (p000.InterfaceC13119sn1) r6
            boolean r9 = r13.m29314A()
            if (r9 == 0) goto L6d
            if (r2 != 0) goto L78
        L6d:
            boolean r9 = r11.f45307f
            if (r9 != 0) goto L86
            boolean r9 = r1.containsKey(r3)
            if (r9 != 0) goto L78
            goto L86
        L78:
            if (r2 == 0) goto L7f
            boolean r2 = r13.f44787w
            if (r2 != 0) goto L7f
            goto L84
        L7f:
            boolean r2 = r13.f44787w
            if (r2 == 0) goto L84
            goto L8c
        L84:
            r1 = r6
            goto L8c
        L86:
            rn1 r1 = (p000.C12956rn1) r1
            rn1 r1 = r1.m33959b(r3, r5)
        L8c:
            boolean r2 = r13.f44789y
            if (r2 != 0) goto L92
            if (r6 == r1) goto L52
        L92:
            r2 = r7
        L93:
            if (r2 == 0) goto L9c
            boolean r3 = r13.f44762S
            if (r3 != 0) goto L9c
            r13.m29323J(r1)
        L9c:
            boolean r3 = r13.f44787w
            r0.m3384c(r3)
            r13.f44787w = r2
            r13.f44754K = r1
            r2 = 202(0xca, float:2.83E-43)
            hf1 r3 = p000.AbstractC6613gC.f45430c
            r13.m29331S(r3, r2, r8, r1)
            int r1 = r14 >> 3
            r1 = r1 & 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r12.invoke(r13, r1)
            r13.m29367p(r8)
            r13.m29367p(r8)
            int r0 = r0.m3383b()
            if (r0 == 0) goto Lc4
            goto Lc5
        Lc4:
            r7 = r8
        Lc5:
            r13.f44787w = r7
            r13.f44754K = r4
            ND1 r13 = r13.m29369r()
            if (r13 == 0) goto Ld7
            yd r0 = new yd
            r1 = 3
            r0.<init>(r11, r12, r14, r1)
            r13.f9985d = r0
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC9028Gz0.m2871b(fv1, kotlin.jvm.functions.Function2, XB, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [g11] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* renamed from: b0 */
    public static final void m2872b0(InterfaceC0620JQ interfaceC0620JQ, Object obj, Function1 function1) {
        C7954qN c7954qN;
        if (!interfaceC0620JQ.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
        }
        AbstractC11039g11 parent$ui = interfaceC0620JQ.getNode().getParent$ui();
        LayoutNode m3494s0 = IK1.m3494s0(interfaceC0620JQ);
        while (m3494s0 != null) {
            if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 262144) != 0) {
                while (parent$ui != null) {
                    if ((parent$ui.getKindSet$ui() & 262144) != 0) {
                        AbstractC0766LQ abstractC0766LQ = parent$ui;
                        ?? r4 = 0;
                        while (abstractC0766LQ != 0) {
                            if (abstractC0766LQ instanceof InterfaceC14232ze2) {
                                InterfaceC14232ze2 interfaceC14232ze2 = (InterfaceC14232ze2) abstractC0766LQ;
                                if (!(obj.equals(interfaceC14232ze2.mo708c()) ? ((Boolean) function1.invoke(interfaceC14232ze2)).booleanValue() : true)) {
                                    return;
                                }
                            } else {
                                if (((abstractC0766LQ.getKindSet$ui() & 262144) != 0) && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                                    int i = 0;
                                    abstractC0766LQ = abstractC0766LQ;
                                    r4 = r4;
                                    while (abstractC11039g11 != null) {
                                        if ((abstractC11039g11.getKindSet$ui() & 262144) != 0) {
                                            i++;
                                            r4 = r4;
                                            if (i == 1) {
                                                abstractC0766LQ = abstractC11039g11;
                                            } else {
                                                if (r4 == 0) {
                                                    r4 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC0766LQ != 0) {
                                                    r4.m8107b(abstractC0766LQ);
                                                    abstractC0766LQ = 0;
                                                }
                                                r4.m8107b(abstractC11039g11);
                                            }
                                        }
                                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                                        abstractC0766LQ = abstractC0766LQ;
                                        r4 = r4;
                                    }
                                    if (i == 1) {
                                    }
                                }
                            }
                            abstractC0766LQ = IK1.m3465M(r4);
                        }
                    }
                    parent$ui = parent$ui.getParent$ui();
                }
            }
            m3494s0 = m3494s0.m9509w();
            parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, sn1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, kotlin.jvm.functions.Function2] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2873c(p000.C11021fv1[] r8, kotlin.jvm.functions.Function2 r9, p000.InterfaceC1537XB r10, int r11) {
        /*
            fC r10 = (p000.C6548fC) r10
            r0 = 415205898(0x18bf8a0a, float:4.9511727E-24)
            r10.m29340a0(r0)
            Hx0 r0 = r10.f44788x
            sn1 r1 = r10.m29361l()
            r2 = 201(0xc9, float:2.82E-43)
            hf1 r3 = p000.AbstractC6613gC.f45429b
            r10.m29333U(r2, r3)
            boolean r2 = r10.f44762S
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L29
            rn1 r2 = p000.C12956rn1.f56457d
            rn1 r2 = p000.QF0.m5968V(r8, r1, r2)
            rn1 r1 = r10.m29356i0(r1, r2)
            r10.f44753J = r3
        L27:
            r2 = r4
            goto L76
        L29:
            fW1 r2 = r10.f44750G
            int r5 = r2.f45019g
            java.lang.Object r2 = r2.m29458h(r5, r4)
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            p000.AbstractC10379bz0.m10863o(r2, r5)
            sn1 r2 = (p000.InterfaceC13119sn1) r2
            fW1 r6 = r10.f44750G
            int r7 = r6.f45019g
            java.lang.Object r6 = r6.m29458h(r7, r3)
            p000.AbstractC10379bz0.m10863o(r6, r5)
            sn1 r6 = (p000.InterfaceC13119sn1) r6
            rn1 r5 = p000.QF0.m5968V(r8, r1, r6)
            boolean r7 = r10.m29314A()
            if (r7 == 0) goto L67
            boolean r7 = r10.f44789y
            if (r7 != 0) goto L67
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L5a
            goto L67
        L5a:
            int r1 = r10.f44776l
            fW1 r5 = r10.f44750G
            int r5 = r5.m29469s()
            int r5 = r5 + r1
            r10.f44776l = r5
            r1 = r2
            goto L27
        L67:
            rn1 r1 = r10.m29356i0(r1, r5)
            boolean r5 = r10.f44789y
            if (r5 != 0) goto L75
            boolean r2 = p000.AbstractC10379bz0.m10859k(r1, r2)
            if (r2 != 0) goto L27
        L75:
            r2 = r3
        L76:
            if (r2 == 0) goto L7f
            boolean r5 = r10.f44762S
            if (r5 != 0) goto L7f
            r10.m29323J(r1)
        L7f:
            boolean r5 = r10.f44787w
            r0.m3384c(r5)
            r10.f44787w = r2
            r10.f44754K = r1
            r2 = 202(0xca, float:2.83E-43)
            hf1 r5 = p000.AbstractC6613gC.f45430c
            r10.m29331S(r5, r2, r4, r1)
            int r1 = r11 >> 3
            r1 = r1 & 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r9.invoke(r10, r1)
            r10.m29367p(r4)
            r10.m29367p(r4)
            int r0 = r0.m3383b()
            if (r0 == 0) goto La7
            goto La8
        La7:
            r3 = r4
        La8:
            r10.f44787w = r3
            r0 = 0
            r10.f44754K = r0
            ND1 r10 = r10.m29369r()
            if (r10 == 0) goto Lbb
            yd r0 = new yd
            r1 = 4
            r0.<init>(r8, r9, r11, r1)
            r10.f9985d = r0
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC9028Gz0.m2873c(fv1[], kotlin.jvm.functions.Function2, XB, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [g11] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [g11] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* renamed from: c0 */
    public static final void m2874c0(InterfaceC14232ze2 interfaceC14232ze2, Function1 function1) {
        C7954qN c7954qN;
        if (!interfaceC14232ze2.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
        }
        AbstractC11039g11 parent$ui = interfaceC14232ze2.getNode().getParent$ui();
        LayoutNode m3494s0 = IK1.m3494s0(interfaceC14232ze2);
        while (m3494s0 != null) {
            if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 262144) != 0) {
                while (parent$ui != null) {
                    if ((parent$ui.getKindSet$ui() & 262144) != 0) {
                        AbstractC0766LQ abstractC0766LQ = parent$ui;
                        ?? r5 = 0;
                        while (abstractC0766LQ != 0) {
                            boolean z = true;
                            if (abstractC0766LQ instanceof InterfaceC14232ze2) {
                                InterfaceC14232ze2 interfaceC14232ze22 = (InterfaceC14232ze2) abstractC0766LQ;
                                if (AbstractC10379bz0.m10859k(interfaceC14232ze2.mo708c(), interfaceC14232ze22.mo708c()) && interfaceC14232ze2.getClass() == interfaceC14232ze22.getClass()) {
                                    z = ((Boolean) function1.invoke(interfaceC14232ze22)).booleanValue();
                                }
                                if (!z) {
                                    return;
                                }
                            } else {
                                if (((abstractC0766LQ.getKindSet$ui() & 262144) != 0) && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                                    int i = 0;
                                    abstractC0766LQ = abstractC0766LQ;
                                    r5 = r5;
                                    while (abstractC11039g11 != null) {
                                        if ((abstractC11039g11.getKindSet$ui() & 262144) != 0) {
                                            i++;
                                            r5 = r5;
                                            if (i == 1) {
                                                abstractC0766LQ = abstractC11039g11;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC0766LQ != 0) {
                                                    r5.m8107b(abstractC0766LQ);
                                                    abstractC0766LQ = 0;
                                                }
                                                r5.m8107b(abstractC11039g11);
                                            }
                                        }
                                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                                        abstractC0766LQ = abstractC0766LQ;
                                        r5 = r5;
                                    }
                                    if (i == 1) {
                                    }
                                }
                            }
                            abstractC0766LQ = IK1.m3465M(r5);
                        }
                    }
                    parent$ui = parent$ui.getParent$ui();
                }
            }
            m3494s0 = m3494s0.m9509w();
            parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
        }
    }

    /* renamed from: d */
    public static final void m2875d(Object obj, Object obj2, Function1 function1, InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        boolean m29349f = c6548fC.m29349f(obj) | c6548fC.m29349f(obj2);
        Object m29325L = c6548fC.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = new C0901NU(function1);
            c6548fC.m29358j0(m29325L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [g11] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: d0 */
    public static final void m2876d0(InterfaceC0620JQ interfaceC0620JQ, String str, Function1 function1) {
        if (!interfaceC0620JQ.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitSubtreeIf called on an unattached node");
        }
        X31 x31 = new X31(new AbstractC11039g11[16]);
        AbstractC11039g11 child$ui = interfaceC0620JQ.getNode().getChild$ui();
        if (child$ui == null) {
            IK1.m3463K(x31, interfaceC0620JQ.getNode());
        } else {
            x31.m8107b(child$ui);
        }
        while (true) {
            int i = x31.f17380c;
            if (i == 0) {
                return;
            }
            AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) x31.m8116l(i - 1);
            if ((abstractC11039g11.getAggregateChildKindSet$ui() & 262144) != 0) {
                for (AbstractC11039g11 abstractC11039g112 = abstractC11039g11; abstractC11039g112 != null && abstractC11039g112.isAttached(); abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                    if ((abstractC11039g112.getKindSet$ui() & 262144) != 0) {
                        AbstractC0766LQ abstractC0766LQ = abstractC11039g112;
                        ?? r6 = 0;
                        while (abstractC0766LQ != 0) {
                            if (abstractC0766LQ instanceof InterfaceC14232ze2) {
                                InterfaceC14232ze2 interfaceC14232ze2 = (InterfaceC14232ze2) abstractC0766LQ;
                                EnumC14070ye2 enumC14070ye2 = str.equals(interfaceC14232ze2.mo708c()) ? (EnumC14070ye2) function1.invoke(interfaceC14232ze2) : EnumC14070ye2.f61311a;
                                if (enumC14070ye2 == EnumC14070ye2.f61313c) {
                                    return;
                                }
                                if (enumC14070ye2 == EnumC14070ye2.f61312b) {
                                    break;
                                }
                            } else if ((abstractC0766LQ.getKindSet$ui() & 262144) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                AbstractC11039g11 abstractC11039g113 = abstractC0766LQ.f8682b;
                                int i2 = 0;
                                abstractC0766LQ = abstractC0766LQ;
                                r6 = r6;
                                while (abstractC11039g113 != null) {
                                    if ((abstractC11039g113.getKindSet$ui() & 262144) != 0) {
                                        i2++;
                                        r6 = r6;
                                        if (i2 == 1) {
                                            abstractC0766LQ = abstractC11039g113;
                                        } else {
                                            if (r6 == 0) {
                                                r6 = new X31(new AbstractC11039g11[16]);
                                            }
                                            if (abstractC0766LQ != 0) {
                                                r6.m8107b(abstractC0766LQ);
                                                abstractC0766LQ = 0;
                                            }
                                            r6.m8107b(abstractC11039g113);
                                        }
                                    }
                                    abstractC11039g113 = abstractC11039g113.getChild$ui();
                                    abstractC0766LQ = abstractC0766LQ;
                                    r6 = r6;
                                }
                                if (i2 == 1) {
                                }
                            }
                            abstractC0766LQ = IK1.m3465M(r6);
                        }
                    }
                }
            }
            IK1.m3463K(x31, abstractC11039g11);
        }
    }

    /* renamed from: e */
    public static final void m2877e(Object obj, Function1 function1, InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        boolean m29349f = c6548fC.m29349f(obj);
        Object m29325L = c6548fC.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = new C0901NU(function1);
            c6548fC.m29358j0(m29325L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, ze2] */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [g11] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* renamed from: e0 */
    public static final void m2878e0(InterfaceC14232ze2 interfaceC14232ze2, Function1 function1) {
        AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) interfaceC14232ze2;
        if (!abstractC11039g11.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitSubtreeIf called on an unattached node");
        }
        X31 x31 = new X31(new AbstractC11039g11[16]);
        AbstractC11039g11 child$ui = abstractC11039g11.getNode().getChild$ui();
        if (child$ui == null) {
            IK1.m3463K(x31, abstractC11039g11.getNode());
        } else {
            x31.m8107b(child$ui);
        }
        while (true) {
            int i = x31.f17380c;
            if (i == 0) {
                return;
            }
            AbstractC11039g11 abstractC11039g112 = (AbstractC11039g11) x31.m8116l(i - 1);
            if ((abstractC11039g112.getAggregateChildKindSet$ui() & 262144) != 0) {
                for (AbstractC11039g11 abstractC11039g113 = abstractC11039g112; abstractC11039g113 != null && abstractC11039g113.isAttached(); abstractC11039g113 = abstractC11039g113.getChild$ui()) {
                    if ((abstractC11039g113.getKindSet$ui() & 262144) != 0) {
                        AbstractC0766LQ abstractC0766LQ = abstractC11039g113;
                        ?? r7 = 0;
                        while (abstractC0766LQ != 0) {
                            if (abstractC0766LQ instanceof InterfaceC14232ze2) {
                                InterfaceC14232ze2 interfaceC14232ze22 = (InterfaceC14232ze2) abstractC0766LQ;
                                EnumC14070ye2 enumC14070ye2 = (AbstractC10379bz0.m10859k(interfaceC14232ze2.mo708c(), interfaceC14232ze22.mo708c()) && interfaceC14232ze2.getClass() == interfaceC14232ze22.getClass()) ? (EnumC14070ye2) function1.invoke(interfaceC14232ze22) : EnumC14070ye2.f61311a;
                                if (enumC14070ye2 == EnumC14070ye2.f61313c) {
                                    return;
                                }
                                if (enumC14070ye2 == EnumC14070ye2.f61312b) {
                                    break;
                                }
                            } else if ((abstractC0766LQ.getKindSet$ui() & 262144) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                AbstractC11039g11 abstractC11039g114 = abstractC0766LQ.f8682b;
                                int i2 = 0;
                                abstractC0766LQ = abstractC0766LQ;
                                r7 = r7;
                                while (abstractC11039g114 != null) {
                                    if ((abstractC11039g114.getKindSet$ui() & 262144) != 0) {
                                        i2++;
                                        r7 = r7;
                                        if (i2 == 1) {
                                            abstractC0766LQ = abstractC11039g114;
                                        } else {
                                            if (r7 == 0) {
                                                r7 = new X31(new AbstractC11039g11[16]);
                                            }
                                            if (abstractC0766LQ != 0) {
                                                r7.m8107b(abstractC0766LQ);
                                                abstractC0766LQ = 0;
                                            }
                                            r7.m8107b(abstractC11039g114);
                                        }
                                    }
                                    abstractC11039g114 = abstractC11039g114.getChild$ui();
                                    abstractC0766LQ = abstractC0766LQ;
                                    r7 = r7;
                                }
                                if (i2 == 1) {
                                }
                            }
                            abstractC0766LQ = IK1.m3465M(r7);
                        }
                    }
                }
            }
            IK1.m3463K(x31, abstractC11039g112);
        }
    }

    /* renamed from: f */
    public static final void m2879f(Object[] objArr, Function1 function1, InterfaceC1537XB interfaceC1537XB) {
        boolean z = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            z |= ((C6548fC) interfaceC1537XB).m29349f(obj);
        }
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        if (z || m29325L == C1472WB.f16785a) {
            c6548fC.m29358j0(new C0901NU(function1));
        }
    }

    /* renamed from: f0 */
    public static final void m2880f0(int i, int i2) {
        if (!(i > 0 && i2 > 0)) {
            AbstractC13634vw0.m35244a("both minLines " + i + " and maxLines " + i2 + " must be greater than zero");
        }
        if (i <= i2) {
            return;
        }
        AbstractC13634vw0.m35244a("minLines " + i + " must be less than or equal to maxLines " + i2);
    }

    /* renamed from: g */
    public static final void m2881g(InterfaceC11202h11 interfaceC11202h11, C11637jj1 c11637jj1, InterfaceC1537XB interfaceC1537XB, int i) {
        C1081QC c1081qc;
        boolean z;
        boolean z2;
        AbstractC10379bz0.m10865q(c11637jj1, "overlayMetricsManager");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1454573129);
        int i2 = i | (c6548fC.m29353h(c11637jj1) ? 32 : 16);
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            V31 m31687n = AbstractC11621je0.m31687n(C11963lj1.f51767d, c6548fC);
            N30 m10839V = AbstractC10379bz0.m10839V(c6548fC);
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(interfaceC11202h11, 1.0f);
            W81 w81 = AbstractC0785Lh.f8813c;
            C0117Bn c0117Bn = C14046yV0.f61203n;
            C1734aA m8779a = AbstractC1655Yz.m8779a(w81, c0117Bn, c6548fC, 0);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m9425d);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc2 = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc2);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, m8779a, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            Integer valueOf = Integer.valueOf(hashCode);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            C90.m1064P(c6548fC, valueOf, c0039Ab3);
            C6734i3 c6734i3 = C1276TB.f14539h;
            C90.m1070V(c6548fC, c6734i3);
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m9425d2 = AbstractC1783b.m9425d(c10713e11, 1.0f);
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.f8816f, C14046yV0.f61201l, c6548fC, 54);
            int hashCode2 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, m9425d2);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc2);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m30281a, c0039Ab);
            C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode2, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
            String m7515l0 = Uv2.m7515l0(c6548fC, 2131952185);
            long j = C8604zz.f62150c;
            V82.m7584b(m7515l0, null, j, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m10839V.f9849d, c6548fC, 384, 0, 65530);
            SJ1 m6991a = TJ1.m6991a(AbstractC13372uJ1.MAX_BIND_PARAMETER_CNT);
            C1056Pq c1056Pq = AbstractC1191Rq.Companion;
            float f = 1;
            InterfaceC11202h11 m2910I = H02.m2910I(AbstractC1676ZI.m8930i(m2900y(R81.m6242s(AbstractC1783b.m9426e(c10713e11, 36), m6991a), C1056Pq.m5712a(c1056Pq, Uv2.m7484S(new C8604zz(AbstractC14007yB2.m36028e(452984831)), new C8604zz(AbstractC14007yB2.m36028e(230078134))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14), m6991a, 4), f, C1056Pq.m5712a(c1056Pq, Uv2.m7484S(new C8604zz(AbstractC14007yB2.m36028e(1308622847)), new C8604zz(AbstractC14007yB2.m36028e(1301911961))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14), m6991a), 14, 6);
            boolean m29353h = c6548fC.m29353h(c11637jj1);
            Object m29325L = c6548fC.m29325L();
            if (m29353h || m29325L == C1472WB.f16785a) {
                m29325L = new C6552fG(c11637jj1, 5);
                c6548fC.m29358j0(m29325L);
            }
            InterfaceC11202h11 m34117r = AbstractC13019s81.m34117r(m2910I, false, null, null, (InterfaceC13254te0) m29325L, 15);
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61195f);
            int hashCode3 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l3 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(c6548fC, m34117r);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c1081qc = c1081qc2;
                c6548fC.m29359k(c1081qc);
            } else {
                c1081qc = c1081qc2;
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d, c0039Ab);
            C90.m1074Z(c6548fC, m29361l3, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode3, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E3, c0039Ab4);
            C1081QC c1081qc3 = c1081qc;
            V82.m7584b(Uv2.m7515l0(c6548fC, 2131952183), c10713e11, j, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m10839V.f9853h, c6548fC, 432, 0, 65528);
            c6548fC = c6548fC;
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
            float f2 = 12;
            m2892q(c6548fC, AbstractC1783b.m9426e(c10713e11, f2));
            if (((List) m31687n.getValue()).isEmpty()) {
                c6548fC.m29337Y(-1475545589);
                InterfaceC11202h11 m9426e = AbstractC1783b.m9426e(AbstractC1783b.m9425d(c10713e11, 1.0f), 108);
                C13870xO0 c13870xO0 = AbstractC12185n30.f52896a;
                SJ1 sj1 = AbstractC12840r30.f55919d;
                InterfaceC11202h11 m2909H = H02.m2909H(m2901z(AbstractC1676ZI.m8930i(m9426e, f, c13870xO0, sj1), C8604zz.m36408b(0.08f, AbstractC11370i30.f46824g), sj1), AbstractC13492v30.f58824g);
                C1734aA m8779a2 = AbstractC1655Yz.m8779a(w81, C14046yV0.f61204o, c6548fC, 48);
                int hashCode4 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l4 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E4 = AbstractC13426uh0.m34941E(c6548fC, m2909H);
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc3);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, m8779a2, c0039Ab);
                C90.m1074Z(c6548fC, m29361l4, c0039Ab2);
                AbstractC8323vk.m35207r(hashCode4, c6548fC, c0039Ab3, c6548fC, c6734i3);
                C90.m1074Z(c6548fC, m34941E4, c0039Ab4);
                C90.m1081d(AbstractC1609YI.m8497F(2131231145, c6548fC, 0), Uv2.m7515l0(c6548fC, 2131951797), AbstractC1783b.m9433l(c10713e11, 18), null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new C1054Po(C8604zz.m36408b(0.5f, j), 5), c6548fC, 1573256, 56);
                V82.m7584b(Uv2.m7515l0(c6548fC, 2131952184), H02.m2913L(AbstractC1783b.m9425d(c10713e11, 1.0f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), AbstractC14007yB2.m36029f(4287466893L), 0L, null, 0L, null, new J62(3), 0L, 0, false, 0, 0, m10839V.f9851f, c6548fC, 432, 0, 65016);
                c6548fC = c6548fC;
                c6548fC.m29367p(true);
                c6548fC.m29367p(false);
                z = true;
            } else {
                c6548fC.m29337Y(-1474336837);
                InterfaceC11202h11 m2911J = H02.m2911J(AbstractC1783b.m9425d(c10713e11, 1.0f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 18, 1);
                C1734aA m8779a3 = AbstractC1655Yz.m8779a(w81, c0117Bn, c6548fC, 0);
                int hashCode5 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l5 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E5 = AbstractC13426uh0.m34941E(c6548fC, m2911J);
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc3);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, m8779a3, c0039Ab);
                C90.m1074Z(c6548fC, m29361l5, c0039Ab2);
                AbstractC8323vk.m35207r(hashCode5, c6548fC, c0039Ab3, c6548fC, c6734i3);
                C90.m1074Z(c6548fC, m34941E5, c0039Ab4);
                c6548fC.m29337Y(525854740);
                int i3 = 0;
                for (Object obj : (List) m31687n.getValue()) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        Uv2.m7523p0();
                        throw null;
                    }
                    m2889n((C11800kj1) obj, c6548fC, 0);
                    if (i3 < Uv2.m7475H((List) m31687n.getValue())) {
                        c6548fC.m29337Y(-1097229109);
                        AbstractC1977bq.m10732a(m2900y(AbstractC1783b.m9426e(H02.m2911J(AbstractC1783b.m9425d(c10713e11, 1.0f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, 1), f), AbstractC12185n30.f52897b, null, 6), c6548fC, 6);
                        z2 = false;
                    } else {
                        z2 = false;
                        c6548fC.m29337Y(-1102921701);
                    }
                    c6548fC.m29367p(z2);
                    i3 = i4;
                }
                c6548fC.m29367p(false);
                z = true;
                c6548fC.m29367p(true);
                c6548fC.m29367p(false);
            }
            c6548fC.m29367p(z);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C6719hq(interfaceC11202h11, c11637jj1, i, 7);
        }
    }

    /* renamed from: g0 */
    public static final void m2882g0(ReactContext reactContext, String str) {
        AbstractC10379bz0.m10865q(str, "message");
        if (reactContext != null && reactContext.hasActiveReactInstance()) {
            ((RCTLog) reactContext.getJSModule(RCTLog.class)).logIfNoNativeHook("warn", str);
        }
        AbstractC13498v50.m35073s("ReactNative", str);
    }

    /* renamed from: h */
    public static final void m2883h(InterfaceC1537XB interfaceC1537XB, Object obj, Function2 function2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        InterfaceC0481HG interfaceC0481HG = c6548fC.f44761R;
        boolean m29349f = c6548fC.m29349f(obj);
        Object m29325L = c6548fC.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = new JI0(interfaceC0481HG, function2);
            c6548fC.m29358j0(m29325L);
        }
    }

    /* renamed from: i */
    public static final void m2884i(Object obj, Object obj2, Function2 function2, InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        InterfaceC0481HG interfaceC0481HG = c6548fC.f44761R;
        boolean m29349f = c6548fC.m29349f(obj) | c6548fC.m29349f(obj2);
        Object m29325L = c6548fC.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = new JI0(interfaceC0481HG, function2);
            c6548fC.m29358j0(m29325L);
        }
    }

    /* renamed from: j */
    public static final void m2885j(Object[] objArr, Function2 function2, InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        InterfaceC0481HG interfaceC0481HG = c6548fC.f44761R;
        boolean z = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            z |= c6548fC.m29349f(obj);
        }
        Object m29325L = c6548fC.m29325L();
        if (z || m29325L == C1472WB.f16785a) {
            c6548fC.m29358j0(new JI0(interfaceC0481HG, function2));
        }
    }

    /* renamed from: k */
    public static final void m2886k(InterfaceC11202h11 interfaceC11202h11, C13866xM0 c13866xM0, C13273tk1 c13273tk1, InterfaceC0719Kh interfaceC0719Kh, InterfaceC7587l7 interfaceC7587l7, InterfaceC10083a90 interfaceC10083a90, boolean z, C8083s9 c8083s9, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC;
        InterfaceC0719Kh interfaceC0719Kh2;
        InterfaceC7587l7 interfaceC7587l72;
        C8083s9 c8083s92;
        int i3;
        InterfaceC0719Kh interfaceC0719Kh3;
        InterfaceC7587l7 interfaceC7587l73;
        C8083s9 m1954a;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(53695811);
        if ((i & 6) == 0) {
            i2 = (c6548fC2.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC2.m29349f(c13866xM0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC2.m29349f(c13273tk1) ? 256 : 128;
        }
        int i4 = i2 | 3072;
        if ((i & 24576) == 0) {
            i4 = i2 | 11264;
        }
        int i5 = 196608 | i4;
        if ((1572864 & i) == 0) {
            i5 |= c6548fC2.m29349f(interfaceC10083a90) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i5 |= c6548fC2.m29351g(z) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i5 |= 33554432;
        }
        if ((805306368 & i) == 0) {
            i5 |= c6548fC2.m29353h(function1) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if (c6548fC2.m29327O(i5 & 1, (306783379 & i5) != 306783378)) {
            c6548fC2.m29332T();
            if ((i & 1) == 0 || c6548fC2.m29376y()) {
                i3 = i5 & (-234938369);
                interfaceC0719Kh3 = AbstractC0785Lh.f8813c;
                interfaceC7587l73 = C14046yV0.f61203n;
                m1954a = AbstractC8889Ej1.m1954a(c6548fC2);
            } else {
                c6548fC2.m29330R();
                i3 = i5 & (-234938369);
                interfaceC0719Kh3 = interfaceC0719Kh;
                interfaceC7587l73 = interfaceC7587l7;
                m1954a = c8083s9;
            }
            c6548fC2.m29368q();
            int i6 = i3 >> 3;
            c6548fC = c6548fC2;
            Uv2.m7502f(interfaceC11202h11, c13866xM0, c13273tk1, true, interfaceC10083a90, z, m1954a, interfaceC7587l73, interfaceC0719Kh3, null, null, function1, c6548fC, (i3 & 14) | 24576 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (458752 & i6) | (i6 & 3670016) | ((i3 << 12) & 1879048192), (i3 >> 18) & 7168, 6400);
            c8083s92 = m1954a;
            interfaceC7587l72 = interfaceC7587l73;
            interfaceC0719Kh2 = interfaceC0719Kh3;
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
            interfaceC0719Kh2 = interfaceC0719Kh;
            interfaceC7587l72 = interfaceC7587l7;
            c8083s92 = c8083s9;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C11414iK0(interfaceC11202h11, c13866xM0, c13273tk1, interfaceC0719Kh2, interfaceC7587l72, interfaceC10083a90, z, c8083s92, function1, i, 0);
        }
    }

    /* renamed from: l */
    public static final void m2887l(InterfaceC11202h11 interfaceC11202h11, C13866xM0 c13866xM0, InterfaceC12947rk1 interfaceC12947rk1, InterfaceC0573Ih interfaceC0573Ih, InterfaceC7718n7 interfaceC7718n7, InterfaceC10083a90 interfaceC10083a90, boolean z, C8083s9 c8083s9, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-1884325601);
        if ((i & 6) == 0) {
            i2 = (c6548fC2.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC2.m29349f(c13866xM0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC2.m29349f(interfaceC12947rk1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC2.m29351g(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC2.m29349f(interfaceC0573Ih) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC2.m29349f(interfaceC7718n7) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= c6548fC2.m29349f(interfaceC10083a90) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= c6548fC2.m29351g(z) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= c6548fC2.m29349f(c8083s9) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= c6548fC2.m29353h(function1) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if (c6548fC2.m29327O(i2 & 1, (306783379 & i2) != 306783378)) {
            c6548fC2.m29332T();
            if ((i & 1) != 0 && !c6548fC2.m29376y()) {
                c6548fC2.m29330R();
            }
            c6548fC2.m29368q();
            int i3 = i2 >> 3;
            c6548fC = c6548fC2;
            Uv2.m7502f(interfaceC11202h11, c13866xM0, interfaceC12947rk1, false, interfaceC10083a90, z, c8083s9, null, null, interfaceC7718n7, interfaceC0573Ih, function1, c6548fC, (i2 & 14) | 24576 | (i2 & 112) | (i2 & 896) | (i2 & 7168) | (458752 & i3) | (3670016 & i3) | (i3 & 29360128), ((i2 >> 12) & 112) | ((i2 >> 6) & 896) | ((i2 >> 18) & 7168), 1792);
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C11414iK0(interfaceC11202h11, c13866xM0, interfaceC12947rk1, interfaceC0573Ih, interfaceC7718n7, interfaceC10083a90, z, c8083s9, function1, i, 1);
        }
    }

    /* renamed from: m */
    public static final void m2888m(final InterfaceC11202h11 interfaceC11202h11, final C13866xM0 c13866xM0, InterfaceC12947rk1 interfaceC12947rk1, InterfaceC0573Ih interfaceC0573Ih, InterfaceC7718n7 interfaceC7718n7, final InterfaceC10083a90 interfaceC10083a90, boolean z, final Function1 function1, InterfaceC1537XB interfaceC1537XB, final int i) {
        final InterfaceC12947rk1 interfaceC12947rk12;
        final InterfaceC0573Ih interfaceC0573Ih2;
        final InterfaceC7718n7 interfaceC7718n72;
        final boolean z2;
        int i2;
        boolean z3;
        InterfaceC7718n7 interfaceC7718n73;
        InterfaceC12947rk1 interfaceC12947rk13;
        InterfaceC0573Ih interfaceC0573Ih3;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1724297413);
        int i3 = i | (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | (c6548fC.m29349f(c13866xM0) ? 32 : 16) | 208256 | (c6548fC.m29349f(interfaceC10083a90) ? 1048576 : 524288) | 12582912 | (c6548fC.m29353h(function1) ? 67108864 : 33554432);
        if (c6548fC.m29327O(i3 & 1, (38347923 & i3) != 38347922)) {
            c6548fC.m29332T();
            if ((i & 1) == 0 || c6548fC.m29376y()) {
                float f = 0;
                C13273tk1 c13273tk1 = new C13273tk1(f, f, f, f);
                V81 v81 = AbstractC0785Lh.f8811a;
                i2 = i3 & (-57345);
                z3 = true;
                interfaceC7718n73 = C14046yV0.f61200k;
                interfaceC12947rk13 = c13273tk1;
                interfaceC0573Ih3 = v81;
            } else {
                c6548fC.m29330R();
                i2 = i3 & (-57345);
                interfaceC12947rk13 = interfaceC12947rk1;
                interfaceC0573Ih3 = interfaceC0573Ih;
                interfaceC7718n73 = interfaceC7718n7;
                z3 = z;
            }
            c6548fC.m29368q();
            m2887l(interfaceC11202h11, c13866xM0, interfaceC12947rk13, interfaceC0573Ih3, interfaceC7718n73, interfaceC10083a90, z3, AbstractC8889Ej1.m1954a(c6548fC), function1, c6548fC, (33554430 & i2) | ((i2 << 3) & 1879048192));
            interfaceC12947rk12 = interfaceC12947rk13;
            interfaceC0573Ih2 = interfaceC0573Ih3;
            interfaceC7718n72 = interfaceC7718n73;
            z2 = z3;
        } else {
            c6548fC.m29330R();
            interfaceC12947rk12 = interfaceC12947rk1;
            interfaceC0573Ih2 = interfaceC0573Ih;
            interfaceC7718n72 = interfaceC7718n7;
            z2 = z;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(c13866xM0, interfaceC12947rk12, interfaceC0573Ih2, interfaceC7718n72, interfaceC10083a90, z2, function1, i) { // from class: jK0

                /* renamed from: b */
                public final /* synthetic */ C13866xM0 f49933b;

                /* renamed from: c */
                public final /* synthetic */ InterfaceC12947rk1 f49934c;

                /* renamed from: d */
                public final /* synthetic */ InterfaceC0573Ih f49935d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC7718n7 f49936e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC10083a90 f49937f;

                /* renamed from: g */
                public final /* synthetic */ boolean f49938g;

                /* renamed from: h */
                public final /* synthetic */ Function1 f49939h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(1);
                    AbstractC9028Gz0.m2888m(InterfaceC11202h11.this, this.f49933b, this.f49934c, this.f49935d, this.f49936e, this.f49937f, this.f49938g, this.f49939h, (InterfaceC1537XB) obj, m1345r0);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: n */
    public static final void m2889n(C11800kj1 c11800kj1, InterfaceC1537XB interfaceC1537XB, int i) {
        Long l;
        long j;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-838329299);
        int i2 = i | (c6548fC.m29349f(c11800kj1) ? 4 : 2);
        if (c6548fC.m29327O(i2 & 1, (i2 & 3) != 2)) {
            N30 m10839V = AbstractC10379bz0.m10839V(c6548fC);
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(c10713e11, 1.0f);
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.m4472g(10), C14046yV0.f61201l, c6548fC, 54);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m9425d);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m30281a, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
            C90.m1070V(c6548fC, C1276TB.f14539h);
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            AbstractC11317hl1 m8497F = AbstractC1609YI.m8497F(2131231137, c6548fC, 0);
            String m7515l0 = Uv2.m7515l0(c6548fC, 2131951797);
            long j2 = C8604zz.f62150c;
            C90.m1081d(m8497F, m7515l0, AbstractC1783b.m9433l(c10713e11, 20), null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new C1054Po(C8604zz.m36408b(0.5f, j2), 5), c6548fC, 1573256, 56);
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
            }
            C10762eK0 c10762eK0 = new C10762eK0(1.0f, true);
            String str = c11800kj1.f51086c;
            long j3 = c11800kj1.f51087d;
            Long l2 = c11800kj1.f51088e;
            V82.m7584b(str, c10762eK0, j2, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m10839V.f9853h, c6548fC, 384, 0, 65528);
            if (c11800kj1.f51089f != EnumC12126mj1.f52656b || l2 == null) {
                l = null;
                j = j3;
            } else {
                j = Math.min(j3, l2.longValue());
                l = Long.valueOf(Math.max(j3, l2.longValue()));
            }
            c6548fC = c6548fC;
            m2890o(j, l, AbstractC1783b.m9437p(c10713e11, 56), c6548fC, 384);
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C2025ca(c11800kj1, i, 5);
        }
    }

    /* renamed from: o */
    public static final void m2890o(long j, Long l, InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-1168633962);
        int i2 = i | (c6548fC2.m29347e(j) ? 4 : 2) | (c6548fC2.m29349f(l) ? 32 : 16);
        if (c6548fC2.m29327O(i2 & 1, (i2 & 147) != 146)) {
            N30 m10839V = AbstractC10379bz0.m10839V(c6548fC2);
            Object m29325L = c6548fC2.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = new SimpleDateFormat("HH:mm", Locale.getDefault());
                c6548fC2.m29358j0(m29325L);
            }
            SimpleDateFormat simpleDateFormat = (SimpleDateFormat) m29325L;
            if (l != null) {
                c6548fC2.m29337Y(230826496);
                C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8813c, C14046yV0.f61205p, c6548fC2, 48);
                int hashCode = Long.hashCode(c6548fC2.f44763T);
                InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
                InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, interfaceC11202h11);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc = C1276TB.f14533b;
                c6548fC2.m29344c0();
                if (c6548fC2.f44762S) {
                    c6548fC2.m29359k(c1081qc);
                } else {
                    c6548fC2.m29364m0();
                }
                C0039Ab c0039Ab = C1276TB.f14537f;
                C90.m1074Z(c6548fC2, m8779a, c0039Ab);
                C0039Ab c0039Ab2 = C1276TB.f14536e;
                C90.m1074Z(c6548fC2, m29361l, c0039Ab2);
                Integer valueOf = Integer.valueOf(hashCode);
                C0039Ab c0039Ab3 = C1276TB.f14538g;
                C90.m1064P(c6548fC2, valueOf, c0039Ab3);
                C6734i3 c6734i3 = C1276TB.f14539h;
                C90.m1070V(c6548fC2, c6734i3);
                C0039Ab c0039Ab4 = C1276TB.f14535d;
                C90.m1074Z(c6548fC2, m34941E, c0039Ab4);
                C0184Cn c0184Cn = C14046yV0.f61201l;
                float f = 4;
                C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.m4472g(f), c0184Cn, c6548fC2, 54);
                int hashCode2 = Long.hashCode(c6548fC2.f44763T);
                InterfaceC13119sn1 m29361l2 = c6548fC2.m29361l();
                C10713e11 c10713e11 = C10713e11.f43760a;
                InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC2, c10713e11);
                c6548fC2.m29344c0();
                if (c6548fC2.f44762S) {
                    c6548fC2.m29359k(c1081qc);
                } else {
                    c6548fC2.m29364m0();
                }
                C90.m1074Z(c6548fC2, m30281a, c0039Ab);
                C90.m1074Z(c6548fC2, m29361l2, c0039Ab2);
                AbstractC8323vk.m35207r(hashCode2, c6548fC2, c0039Ab3, c6548fC2, c6734i3);
                C90.m1074Z(c6548fC2, m34941E2, c0039Ab4);
                String format = simpleDateFormat.format(new Date(j));
                AbstractC10379bz0.m10864p(format, "format(...)");
                V82.m7584b(format, null, AbstractC14007yB2.m36029f(4287466893L), 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m10839V.f9853h, c6548fC2, 384, 0, 65530);
                float f2 = 6;
                InterfaceC11202h11 m9433l = AbstractC1783b.m9433l(c10713e11, f2);
                long j2 = C8604zz.f62150c;
                SJ1 sj1 = TJ1.f14627a;
                AbstractC1977bq.m10732a(m2901z(m9433l, j2, sj1), c6548fC2, 0);
                c6548fC2.m29367p(true);
                InterfaceC11202h11 m9426e = AbstractC1783b.m9426e(AbstractC1783b.m9425d(c10713e11, 1.0f), 18);
                InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
                int hashCode3 = Long.hashCode(c6548fC2.f44763T);
                InterfaceC13119sn1 m29361l3 = c6548fC2.m29361l();
                InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(c6548fC2, m9426e);
                c6548fC2.m29344c0();
                if (c6548fC2.f44762S) {
                    c6548fC2.m29359k(c1081qc);
                } else {
                    c6548fC2.m29364m0();
                }
                C90.m1074Z(c6548fC2, m10735d, c0039Ab);
                C90.m1074Z(c6548fC2, m29361l3, c0039Ab2);
                AbstractC8323vk.m35207r(hashCode3, c6548fC2, c0039Ab3, c6548fC2, c6734i3);
                C90.m1074Z(c6548fC2, m34941E3, c0039Ab4);
                float f3 = 2;
                AbstractC1977bq.m10732a(m2900y(R81.m6242s(AbstractC1783b.m9424c(AbstractC1783b.m9437p(H02.m2913L(TA1.f14520b.m6959e(C14046yV0.f61196g), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11), f3), 1.0f), TJ1.m6991a(1)), C1056Pq.m5715d(AbstractC1191Rq.Companion, Uv2.m7484S(new C8604zz(AbstractC14007yB2.m36029f(4294967295L)), new C8604zz(AbstractC14007yB2.m36029f(4288256409L)))), null, 6), c6548fC2, 0);
                c6548fC2.m29367p(true);
                C11578jK1 m30281a2 = AbstractC11415iK1.m30281a(AbstractC0785Lh.m4472g(f), c0184Cn, c6548fC2, 54);
                int hashCode4 = Long.hashCode(c6548fC2.f44763T);
                InterfaceC13119sn1 m29361l4 = c6548fC2.m29361l();
                InterfaceC11202h11 m34941E4 = AbstractC13426uh0.m34941E(c6548fC2, c10713e11);
                c6548fC2.m29344c0();
                if (c6548fC2.f44762S) {
                    c6548fC2.m29359k(c1081qc);
                } else {
                    c6548fC2.m29364m0();
                }
                C90.m1074Z(c6548fC2, m30281a2, c0039Ab);
                C90.m1074Z(c6548fC2, m29361l4, c0039Ab2);
                AbstractC8323vk.m35207r(hashCode4, c6548fC2, c0039Ab3, c6548fC2, c6734i3);
                C90.m1074Z(c6548fC2, m34941E4, c0039Ab4);
                String format2 = simpleDateFormat.format(new Date(l.longValue()));
                AbstractC10379bz0.m10864p(format2, "format(...)");
                V82.m7584b(format2, null, AbstractC14007yB2.m36029f(4287466893L), 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m10839V.f9853h, c6548fC2, 384, 0, 65530);
                c6548fC = c6548fC2;
                AbstractC1977bq.m10732a(m2901z(AbstractC1783b.m9433l(c10713e11, f2), AbstractC14007yB2.m36029f(4294929226L), sj1), c6548fC, 0);
                c6548fC.m29367p(true);
                c6548fC.m29367p(true);
                c6548fC.m29367p(false);
            } else {
                c6548fC2.m29337Y(232665540);
                String format3 = simpleDateFormat.format(new Date(j));
                AbstractC10379bz0.m10864p(format3, "format(...)");
                V82.m7584b(format3, interfaceC11202h11, AbstractC14007yB2.m36029f(4287466893L), 0L, null, 0L, null, new J62(6), 0L, 0, false, 0, 0, m10839V.f9853h, c6548fC2, 432, 0, 65016);
                c6548fC = c6548fC2;
                c6548fC.m29367p(false);
            }
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1534X8(j, l, interfaceC11202h11, i);
        }
    }

    /* renamed from: p */
    public static final void m2891p(InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB) {
        C11628jg1 c11628jg1 = ((C6548fC) interfaceC1537XB).f44756M.f18325b.f55853f;
        c11628jg1.m31730a0(C8989Gf1.f5169d);
        m2867Y(c11628jg1, 0, interfaceC13254te0);
    }

    /* renamed from: q */
    public static final void m2892q(InterfaceC1537XB interfaceC1537XB, InterfaceC11202h11 interfaceC11202h11) {
        C6741i9 c6741i9 = C6741i9.f46942j;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        int hashCode = Long.hashCode(c6548fC.f44763T);
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, interfaceC11202h11);
        InterfaceC13119sn1 m29361l = c6548fC.m29361l();
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        AbstractC0392G abstractC0392G = c6548fC.f44765a;
        c6548fC.m29344c0();
        if (c6548fC.f44762S) {
            c6548fC.m29359k(c1081qc);
        } else {
            c6548fC.m29364m0();
        }
        C90.m1074Z(interfaceC1537XB, c6741i9, C1276TB.f14537f);
        C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
        C90.m1070V(interfaceC1537XB, C1276TB.f14539h);
        C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
        C90.m1064P(interfaceC1537XB, Integer.valueOf(hashCode), C1276TB.f14538g);
        c6548fC.m29367p(true);
    }

    /* renamed from: r */
    public static final C9576Rc0 m2893r(C9576Rc0 c9576Rc0, String str) {
        return c9576Rc0.m6438a(C12352o41.m32908e(str));
    }

    /* renamed from: s */
    public static final C10924fJ1 m2894s(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof C10924fJ1) {
                return (C10924fJ1) childAt;
            }
        }
        C10924fJ1 c10924fJ1 = new C10924fJ1(viewGroup.getContext());
        viewGroup.addView(c10924fJ1);
        return c10924fJ1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.ViewParent] */
    /* renamed from: t */
    public static final ViewGroup m2895t(View view) {
        while (!(view instanceof ViewGroup)) {
            ?? parent = view.getParent();
            if (!(parent instanceof View)) {
                throw new IllegalArgumentException(AbstractC9327Mm1.m4810q(view, "Couldn't find a valid parent for ", ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
            }
            view = parent;
        }
        return (ViewGroup) view;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0084 -> B:13:0x0067). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0087 -> B:13:0x0067). Please report as a decompilation issue!!! */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m2896u(java.util.List r6, p000.C1480WJ r7, p000.AbstractC0017AF r8) {
        /*
            boolean r0 = r8 instanceof p000.C0220DJ
            if (r0 == 0) goto L13
            r0 = r8
            DJ r0 = (p000.C0220DJ) r0
            int r1 = r0.f2570i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2570i = r1
            goto L18
        L13:
            DJ r0 = new DJ
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f2569h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f2570i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.util.Iterator r6 = r0.f2568g
            java.io.Serializable r7 = r0.f2567f
            YE1 r7 = (p000.YE1) r7
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L30
            goto L67
        L30:
            r8 = move-exception
            goto L80
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.io.Serializable r6 = r0.f2567f
            java.util.List r6 = (java.util.List) r6
            p000.AbstractC13426uh0.m34954S(r8)
            goto L5c
        L42:
            p000.AbstractC13426uh0.m34954S(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            FJ r2 = new FJ
            r5 = 0
            r2.<init>(r6, r8, r5)
            r0.f2567f = r8
            r0.f2570i = r4
            java.lang.Object r6 = r7.m7895a(r2, r0)
            if (r6 != r1) goto L5b
            goto L95
        L5b:
            r6 = r8
        L5c:
            YE1 r7 = new YE1
            r7.<init>()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L67:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L8d
            java.lang.Object r8 = r6.next()
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r0.f2567f = r7     // Catch: java.lang.Throwable -> L30
            r0.f2568g = r6     // Catch: java.lang.Throwable -> L30
            r0.f2570i = r3     // Catch: java.lang.Throwable -> L30
            java.lang.Object r8 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L30
            if (r8 != r1) goto L67
            goto L95
        L80:
            java.lang.Object r2 = r7.f18428a
            if (r2 != 0) goto L87
            r7.f18428a = r8
            goto L67
        L87:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            p000.C90.m1089h(r2, r8)
            goto L67
        L8d:
            java.lang.Object r6 = r7.f18428a
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            if (r6 != 0) goto L96
            Ti2 r1 = p000.Ti2.f14964a
        L95:
            return r1
        L96:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC9028Gz0.m2896u(java.util.List, WJ, AF):java.lang.Object");
    }

    /* renamed from: v */
    public static final void m2897v(C1592Y2 c1592y2, QP1 qp1) {
        KP1 kp1 = qp1.f12459d;
        O31 o31 = kp1.f7900a;
        Object m5135g = kp1.f7900a.m5135g(UP1.f15433y);
        if (m5135g == null) {
            m5135g = null;
        }
        C12720qJ1 c12720qJ1 = (C12720qJ1) m5135g;
        if (QF0.m5972d(qp1)) {
            if (c12720qJ1 != null && c12720qJ1.f55431a == 8) {
                return;
            }
            Object m5135g2 = o31.m5135g(JP1.f7129y);
            if (m5135g2 == null) {
                m5135g2 = null;
            }
            C8543z2 c8543z2 = (C8543z2) m5135g2;
            if (c8543z2 != null) {
                c1592y2.m8361b(new C1267T2(R.id.accessibilityActionPageUp, c8543z2.f61602a));
            }
            Object m5135g3 = o31.m5135g(JP1.f7102A);
            if (m5135g3 == null) {
                m5135g3 = null;
            }
            C8543z2 c8543z22 = (C8543z2) m5135g3;
            if (c8543z22 != null) {
                c1592y2.m8361b(new C1267T2(R.id.accessibilityActionPageDown, c8543z22.f61602a));
            }
            Object m5135g4 = o31.m5135g(JP1.f7130z);
            if (m5135g4 == null) {
                m5135g4 = null;
            }
            C8543z2 c8543z23 = (C8543z2) m5135g4;
            if (c8543z23 != null) {
                c1592y2.m8361b(new C1267T2(R.id.accessibilityActionPageLeft, c8543z23.f61602a));
            }
            Object m5135g5 = o31.m5135g(JP1.f7103B);
            C8543z2 c8543z24 = (C8543z2) (m5135g5 != null ? m5135g5 : null);
            if (c8543z24 != null) {
                c1592y2.m8361b(new C1267T2(R.id.accessibilityActionPageRight, c8543z24.f61602a));
            }
        }
    }

    /* renamed from: w */
    public static final C10694dv0 m2898w(C11183gv0 c11183gv0, float f, C10531cv0 c10531cv0, InterfaceC1537XB interfaceC1537XB) {
        return m2899x(c11183gv0, Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), Float.valueOf(f), AbstractC13100sh0.f57139b, c10531cv0, interfaceC1537XB, 33208, 0);
    }

    /* renamed from: x */
    public static final C10694dv0 m2899x(C11183gv0 c11183gv0, Number number, Number number2, C12278nf2 c12278nf2, C10531cv0 c10531cv0, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        C11183gv0 c11183gv02;
        Number number3;
        Number number4;
        C10531cv0 c10531cv02;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29325L == z81) {
            c11183gv02 = c11183gv0;
            number3 = number;
            number4 = number2;
            c10531cv02 = c10531cv0;
            C10694dv0 c10694dv0 = new C10694dv0(c11183gv02, number3, number4, c12278nf2, c10531cv02);
            c6548fC.m29358j0(c10694dv0);
            m29325L = c10694dv0;
        } else {
            c11183gv02 = c11183gv0;
            number3 = number;
            number4 = number2;
            c10531cv02 = c10531cv0;
        }
        C10694dv0 c10694dv02 = (C10694dv0) m29325L;
        boolean z = (((57344 & i) ^ 24576) > 16384 && c6548fC.m29353h(c10531cv02)) || (i & 24576) == 16384;
        Object m29325L2 = c6548fC.m29325L();
        if (z || m29325L2 == z81) {
            m29325L2 = new C11346hv0(number3, c10694dv02, number4, c10531cv02);
            c6548fC.m29358j0(m29325L2);
        }
        m2891p((InterfaceC13254te0) m29325L2, c6548fC);
        boolean m29353h = c6548fC.m29353h(c11183gv02);
        Object m29325L3 = c6548fC.m29325L();
        if (m29353h || m29325L3 == z81) {
            m29325L3 = new C1201S(14, c11183gv02, c10694dv02);
            c6548fC.m29358j0(m29325L3);
        }
        m2877e(c10694dv02, (Function1) m29325L3, c6548fC);
        return c10694dv02;
    }

    /* renamed from: y */
    public static InterfaceC11202h11 m2900y(InterfaceC11202h11 interfaceC11202h11, AbstractC1191Rq abstractC1191Rq, AS1 as1, int i) {
        if ((i & 2) != 0) {
            as1 = AbstractC6490eM.f44028d;
        }
        return interfaceC11202h11.then(new C8388wl(0L, abstractC1191Rq, as1, 1));
    }

    /* renamed from: z */
    public static final InterfaceC11202h11 m2901z(InterfaceC11202h11 interfaceC11202h11, long j, AS1 as1) {
        return interfaceC11202h11.then(new C8388wl(j, null, as1, 2));
    }
}
