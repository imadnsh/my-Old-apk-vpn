package p000;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.security.identity.IdentityCredential;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import com.adjust.sdk.Constants;
import com.app.gamebooster.turbomodule.localnotifications.NativeLocalNotificationsModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.C5142d;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.vungle.ads.internal.executor.FutureC5932b;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DispatchException;
import org.json.JSONObject;

/* renamed from: pe0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC12602pe0 implements A71 {

    /* renamed from: a */
    public static X81 f54944a = null;

    /* renamed from: b */
    public static final C7894pV f54945b = new C7894pV("UNDEFINED", 2);

    /* renamed from: c */
    public static final C7894pV f54946c = new C7894pV("REUSABLE_CLAIMED", 2);

    /* renamed from: d */
    public static final C8579za f54947d = new C8579za(17);

    /* renamed from: e */
    public static final C10434cJ1 f54948e = new C10434cJ1(0.16f, 0.1f, 0.08f, 0.1f);

    /* renamed from: f */
    public static final C12101mb0 f54949f = new C12101mb0(24);

    /* renamed from: g */
    public static int f54950g = 1;

    /* renamed from: A */
    public static ArrayList m33326A(MaterialToolbar materialToolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < materialToolbar.getChildCount(); i++) {
            View childAt = materialToolbar.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: B */
    public static final C8803Cu1 m33327B(C9773Ut1 c9773Ut1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c9773Ut1, "<this>");
        int i = c9773Ut1.f15802c;
        if ((i & 16) == 16) {
            return c9773Ut1.f15823x;
        }
        if ((i & 32) == 32) {
            return qu1.m6044d(c9773Ut1.f15824y);
        }
        return null;
    }

    /* renamed from: C */
    public static final boolean m33328C(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        AbstractC11967lk2 mo6344v0 = abstractC13206tI0.mo6344v0();
        if (mo6344v0 instanceof T10) {
            return true;
        }
        return (mo6344v0 instanceof W80) && (((W80) mo6344v0).mo7854z0() instanceof T10);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: D */
    public static final boolean m33329D(C9279Lp1 c9279Lp1) {
        MotionEvent m4548a;
        ?? r0 = c9279Lp1.f8964a;
        int size = ((Collection) r0).size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (((C9765Up1) r0.get(i)).f15752i == 2) {
                i++;
            } else {
                MotionEvent m4548a2 = c9279Lp1.m4548a();
                if ((m4548a2 == null || !m4548a2.isFromSource(8194)) && ((m4548a = c9279Lp1.m4548a()) == null || !m4548a.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: E */
    public static boolean m33330E(byte b) {
        return b > -65;
    }

    /* renamed from: F */
    public static final void m33331F() {
        if (f54944a == null) {
            synchronized (AbstractC12602pe0.class) {
                f54944a = new X81(18);
            }
        }
    }

    /* renamed from: G */
    public static boolean m33332G(double d) {
        return !Double.isNaN(d) && Math.abs(d) < 1.0E-5d;
    }

    /* renamed from: H */
    public static final void m33333H(double[] dArr, double[] dArr2, double[] dArr3) {
        AbstractC10379bz0.m10865q(dArr, "out");
        AbstractC10379bz0.m10865q(dArr2, "a");
        double d = dArr2[0];
        double d2 = dArr2[1];
        double d3 = dArr2[2];
        double d4 = dArr2[3];
        double d5 = dArr2[4];
        double d6 = dArr2[5];
        double d7 = dArr2[6];
        double d8 = dArr2[7];
        double d9 = dArr2[8];
        double d10 = dArr2[9];
        double d11 = dArr2[10];
        double d12 = dArr2[11];
        double d13 = dArr2[12];
        double d14 = dArr2[13];
        double d15 = dArr2[14];
        double d16 = dArr2[15];
        double d17 = dArr3[0];
        double d18 = dArr3[1];
        double d19 = dArr3[2];
        double d20 = dArr3[3];
        dArr[0] = (d20 * d13) + (d19 * d9) + (d18 * d5) + (d17 * d);
        dArr[1] = (d20 * d14) + (d19 * d10) + (d18 * d6) + (d17 * d2);
        dArr[2] = (d20 * d15) + (d19 * d11) + (d18 * d7) + (d17 * d3);
        double d21 = d19 * d12;
        double d22 = d20 * d16;
        dArr[3] = d22 + d21 + (d18 * d8) + (d17 * d4);
        double d23 = dArr3[4];
        double d24 = dArr3[5];
        double d25 = dArr3[6];
        double d26 = dArr3[7];
        dArr[4] = (d26 * d13) + (d25 * d9) + (d24 * d5) + (d23 * d);
        dArr[5] = (d26 * d14) + (d25 * d10) + (d24 * d6) + (d23 * d2);
        dArr[6] = (d26 * d15) + (d25 * d11) + (d24 * d7) + (d23 * d3);
        double d27 = d25 * d12;
        double d28 = d26 * d16;
        dArr[7] = d28 + d27 + (d24 * d8) + (d23 * d4);
        double d29 = dArr3[8];
        double d30 = dArr3[9];
        double d31 = dArr3[10];
        double d32 = dArr3[11];
        dArr[8] = (d32 * d13) + (d31 * d9) + (d30 * d5) + (d29 * d);
        dArr[9] = (d32 * d14) + (d31 * d10) + (d30 * d6) + (d29 * d2);
        dArr[10] = (d32 * d15) + (d31 * d11) + (d30 * d7) + (d29 * d3);
        double d33 = d31 * d12;
        double d34 = d32 * d16;
        dArr[11] = d34 + d33 + (d30 * d8) + (d29 * d4);
        double d35 = dArr3[12];
        double d36 = dArr3[13];
        double d37 = dArr3[14];
        double d38 = dArr3[15];
        double d39 = d9 * d37;
        double d40 = d13 * d38;
        dArr[12] = d40 + d39 + (d5 * d36) + (d * d35);
        double d41 = d10 * d37;
        double d42 = d14 * d38;
        dArr[13] = d42 + d41 + (d6 * d36) + (d2 * d35);
        double d43 = d11 * d37;
        double d44 = d15 * d38;
        dArr[14] = d44 + d43 + (d7 * d36) + (d3 * d35);
        double d45 = d37 * d12;
        double d46 = d38 * d16;
        dArr[15] = d46 + d45 + (d36 * d8) + (d35 * d4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: I */
    public static final void m33334I(AbstractC11039g11 abstractC11039g11, InterfaceC13254te0 interfaceC13254te0) {
        C12436od1 ownerScope$ui = abstractC11039g11.getOwnerScope$ui();
        if (ownerScope$ui == null) {
            ownerScope$ui = new C12436od1((InterfaceC12271nd1) abstractC11039g11);
            abstractC11039g11.setOwnerScope$ui(ownerScope$ui);
        }
        C9321Mj1 snapshotObserver = IK1.m3495t0(abstractC11039g11).getSnapshotObserver();
        snapshotObserver.f9584a.m32751c(ownerScope$ui, C7952qL.f55460K, interfaceC13254te0);
    }

    /* renamed from: J */
    public static final C8803Cu1 m33335J(C8803Cu1 c8803Cu1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c8803Cu1, "<this>");
        int i = c8803Cu1.f2272c;
        if ((i & 256) == 256) {
            return c8803Cu1.f2282m;
        }
        if ((i & 512) == 512) {
            return qu1.m6044d(c8803Cu1.f2283n);
        }
        return null;
    }

    /* renamed from: K */
    public static final void m33336K(Context context, Intent intent) {
        Object obj;
        NativeLocalNotificationsModule nativeLocalNotificationsModule;
        String action;
        boolean commit;
        Object obj2 = AbstractC8997Gj1.f5199a;
        if (intent == null || (action = intent.getAction()) == null || !E12.m1735v0(action, "com.app.gamebooster.action.OWNED_LOCAL_NOTIFICATION_TAP:", false)) {
            obj = C10729e62.f43834a;
        } else {
            intent.setAction(null);
            if (AbstractC10379bz0.m10859k(intent.getStringExtra("app_notification_installation_secret"), AbstractC8997Gj1.m2781d(context))) {
                String m2783f = AbstractC8997Gj1.m2783f(intent.getStringExtra("app_notification_owner_user_id"));
                String m2783f2 = AbstractC8997Gj1.m2783f(intent.getStringExtra("app_notification_id"));
                String m2783f3 = AbstractC8997Gj1.m2783f(intent.getStringExtra("app_notification_source"));
                String m2783f4 = AbstractC8997Gj1.m2783f(intent.getStringExtra("app_notification_type"));
                String m2783f5 = AbstractC8997Gj1.m2783f(intent.getStringExtra("app_notification_title"));
                String m2783f6 = AbstractC8997Gj1.m2783f(intent.getStringExtra("app_notification_body"));
                String stringExtra = intent.getStringExtra("app_notification_deeplink");
                long longExtra = intent.getLongExtra("app_notification_delivered_at_ms", 0L);
                long currentTimeMillis = System.currentTimeMillis();
                if (m2783f == null || m2783f2 == null || !AbstractC8207tz.m34790L0(AbstractC8997Gj1.f5200b, m2783f3) || !AbstractC8207tz.m34790L0(AbstractC8997Gj1.f5201c, m2783f4) || m2783f5 == null || m2783f6 == null || stringExtra == null || !AbstractC8997Gj1.m2782e(stringExtra) || longExtra <= 0) {
                    AbstractC8997Gj1.m2779b(context);
                    obj = C11055g62.f45380a;
                } else {
                    String jSONObject = new JSONObject().put("ownerUserId", m2783f).put("notificationId", m2783f2).put("source", m2783f3).put("type", m2783f4).put(C5126m4.i.f35925G0, m2783f5).put("body", m2783f6).put(Constants.DEEPLINK, stringExtra).put("deliveredAtMs", longExtra).put("tappedAtMs", currentTimeMillis).toString();
                    AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
                    synchronized (AbstractC8997Gj1.f5199a) {
                        commit = context.getApplicationContext().getSharedPreferences("owned_local_notification_taps", 0).edit().putString("pending_payload_v1", jSONObject).commit();
                    }
                    obj = commit ? new C10892f62(currentTimeMillis) : C11055g62.f45380a;
                }
            } else {
                obj = C11055g62.f45380a;
            }
        }
        if (obj.equals(C10729e62.f43834a)) {
            return;
        }
        if (!(obj instanceof C10892f62)) {
            if (!obj.equals(C11055g62.f45380a)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        C10401c61 c10401c61 = NativeLocalNotificationsModule.Companion;
        double d = ((C10892f62) obj).f44653a;
        c10401c61.getClass();
        WeakReference weakReference = NativeLocalNotificationsModule.activeInstance;
        if (weakReference == null || (nativeLocalNotificationsModule = (NativeLocalNotificationsModule) weakReference.get()) == null) {
            return;
        }
        try {
            WritableMap createMap = Arguments.createMap();
            createMap.putDouble("sequence", d);
            nativeLocalNotificationsModule.emitOnPendingNotificationTap(createMap);
        } catch (Exception unused) {
        }
    }

    /* renamed from: L */
    public static final C8803Cu1 m33337L(C11833ku1 c11833ku1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c11833ku1, "<this>");
        AbstractC10379bz0.m10865q(qu1, "typeTable");
        int i = c11833ku1.f51208c;
        if ((i & 32) == 32) {
            return c11833ku1.f51215j;
        }
        if ((i & 64) == 64) {
            return qu1.m6044d(c11833ku1.f51216k);
        }
        return null;
    }

    /* renamed from: M */
    public static final C8803Cu1 m33338M(C13140su1 c13140su1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c13140su1, "<this>");
        int i = c13140su1.f57336c;
        if ((i & 32) == 32) {
            return c13140su1.f57343j;
        }
        if ((i & 64) == 64) {
            return qu1.m6044d(c13140su1.f57344k);
        }
        return null;
    }

    /* renamed from: N */
    public static final String m33339N(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "<this>");
        String m32911b = c12352o41.m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        if (!AbstractC10103aH0.f19923a.contains(m32911b)) {
            int i = 0;
            while (true) {
                if (i < m32911b.length()) {
                    char charAt = m32911b.charAt(i);
                    if (!Character.isLetterOrDigit(charAt) && charAt != '_') {
                        break;
                    }
                    i++;
                } else if (m32911b.length() != 0 && Character.isJavaIdentifierStart(m32911b.codePointAt(0))) {
                    String m32911b2 = c12352o41.m32911b();
                    AbstractC10379bz0.m10864p(m32911b2, "asString(...)");
                    return m32911b2;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        String m32911b3 = c12352o41.m32911b();
        AbstractC10379bz0.m10864p(m32911b3, "asString(...)");
        sb.append("`".concat(m32911b3));
        sb.append('`');
        return sb.toString();
    }

    /* renamed from: O */
    public static final String m33340O(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C12352o41 c12352o41 = (C12352o41) it.next();
            if (sb.length() > 0) {
                sb.append(".");
            }
            sb.append(m33339N(c12352o41));
        }
        return sb.toString();
    }

    /* renamed from: P */
    public static final String m33341P(String str, String str2, String str3, String str4, String str5) {
        AbstractC10379bz0.m10865q(str, "lowerRendered");
        AbstractC10379bz0.m10865q(str2, "lowerPrefix");
        AbstractC10379bz0.m10865q(str3, "upperRendered");
        AbstractC10379bz0.m10865q(str4, "upperPrefix");
        AbstractC10379bz0.m10865q(str5, "foldedPrefix");
        if (!E12.m1735v0(str, str2, false) || !E12.m1735v0(str3, str4, false)) {
            return null;
        }
        String substring = str.substring(str2.length());
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        String substring2 = str3.substring(str4.length());
        AbstractC10379bz0.m10864p(substring2, "substring(...)");
        String concat = str5.concat(substring);
        if (substring.equals(substring2)) {
            return concat;
        }
        if (!m33352a0(substring, substring2)) {
            return null;
        }
        return concat + '!';
    }

    /* renamed from: Q */
    public static final void m33342Q(double[] dArr) {
        AbstractC10379bz0.m10865q(dArr, "matrix");
        dArr[14] = 0.0d;
        dArr[13] = 0.0d;
        dArr[12] = 0.0d;
        dArr[11] = 0.0d;
        dArr[9] = 0.0d;
        dArr[8] = 0.0d;
        dArr[7] = 0.0d;
        dArr[6] = 0.0d;
        dArr[4] = 0.0d;
        dArr[3] = 0.0d;
        dArr[2] = 0.0d;
        dArr[1] = 0.0d;
        dArr[15] = 1.0d;
        dArr[10] = 1.0d;
        dArr[5] = 1.0d;
        dArr[0] = 1.0d;
    }

    /* renamed from: R */
    public static final void m33343R(InterfaceC8489yF interfaceC8489yF, Object obj) {
        if (!(interfaceC8489yF instanceof C0231DU)) {
            interfaceC8489yF.resumeWith(obj);
            return;
        }
        C0231DU c0231du = (C0231DU) interfaceC8489yF;
        AbstractC0685KG abstractC0685KG = c0231du.f2698d;
        Throwable m31478a = C11574jI1.m31478a(obj);
        Object c1339ua = m31478a == null ? obj : new C1339UA(false, m31478a);
        AbstractC0017AF abstractC0017AF = c0231du.f2699e;
        if (m33347V(abstractC0685KG, abstractC0017AF.get$context())) {
            c0231du.f2700f = c1339ua;
            c0231du.f4274c = 1;
            m33346U(abstractC0685KG, abstractC0017AF.get$context(), c0231du);
            return;
        }
        AbstractC13815x20 m8152a = X92.m8152a();
        if (m8152a.f60072b >= 4294967296L) {
            c0231du.f2700f = c1339ua;
            c0231du.f4274c = 1;
            m8152a.m35636l0(c0231du);
            return;
        }
        m8152a.m35637n0(true);
        try {
            ZA0 za0 = (ZA0) abstractC0017AF.get$context().get(V81.f16067h);
            if (za0 == null || za0.isActive()) {
                Object obj2 = c0231du.f2701g;
                InterfaceC0481HG interfaceC0481HG = abstractC0017AF.get$context();
                Object m3118V = AbstractC0492HP.m3118V(interfaceC0481HG, obj2);
                Mi2 m4009E0 = m3118V != AbstractC0492HP.f5749i ? AbstractC0677K8.m4009E0(abstractC0017AF, interfaceC0481HG, m3118V) : null;
                try {
                    abstractC0017AF.resumeWith(obj);
                } finally {
                    if (m4009E0 == null || m4009E0.m4765k0()) {
                        AbstractC0492HP.m3111O(interfaceC0481HG, m3118V);
                    }
                }
            } else {
                c0231du.resumeWith(AbstractC13426uh0.m34972o(za0.mo8855g()));
            }
            while (m8152a.m35638p0()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: S */
    public static final C8803Cu1 m33344S(C11833ku1 c11833ku1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c11833ku1, "<this>");
        AbstractC10379bz0.m10865q(qu1, "typeTable");
        int i = c11833ku1.f51208c;
        if ((i & 8) == 8) {
            C8803Cu1 c8803Cu1 = c11833ku1.f51212g;
            AbstractC10379bz0.m10864p(c8803Cu1, "getReturnType(...)");
            return c8803Cu1;
        }
        if ((i & 16) == 16) {
            return qu1.m6044d(c11833ku1.f51213h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    /* renamed from: T */
    public static final C8803Cu1 m33345T(C13140su1 c13140su1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c13140su1, "<this>");
        AbstractC10379bz0.m10865q(qu1, "typeTable");
        int i = c13140su1.f57336c;
        if ((i & 8) == 8) {
            C8803Cu1 c8803Cu1 = c13140su1.f57340g;
            AbstractC10379bz0.m10864p(c8803Cu1, "getReturnType(...)");
            return c8803Cu1;
        }
        if ((i & 16) == 16) {
            return qu1.m6044d(c13140su1.f57341h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    /* renamed from: U */
    public static final void m33346U(AbstractC0685KG abstractC0685KG, InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        try {
            abstractC0685KG.mo3536g0(interfaceC0481HG, runnable);
        } catch (Throwable th) {
            throw new DispatchException(th, abstractC0685KG, interfaceC0481HG);
        }
    }

    /* renamed from: V */
    public static final boolean m33347V(AbstractC0685KG abstractC0685KG, InterfaceC0481HG interfaceC0481HG) {
        try {
            return abstractC0685KG.mo4093i0(interfaceC0481HG);
        } catch (Throwable th) {
            throw new DispatchException(th, abstractC0685KG, interfaceC0481HG);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* renamed from: X */
    public static final List m33348X(C9773Ut1 c9773Ut1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c9773Ut1, "<this>");
        List list = c9773Ut1.f15807h;
        boolean isEmpty = list.isEmpty();
        ?? r0 = list;
        if (isEmpty) {
            r0 = 0;
        }
        if (r0 == 0) {
            List list2 = c9773Ut1.f15808i;
            AbstractC10379bz0.m10864p(list2, "getSupertypeIdList(...)");
            List<Integer> list3 = list2;
            r0 = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
            for (Integer num : list3) {
                AbstractC10379bz0.m10862n(num);
                r0.add(qu1.m6044d(num.intValue()));
            }
        }
        return r0;
    }

    /* renamed from: Y */
    public static final C8803Cu1 m33349Y(C8695Au1 c8695Au1, QU1 qu1) {
        int i = c8695Au1.f646b;
        if ((i & 2) == 2) {
            return c8695Au1.f648d;
        }
        if ((i & 4) == 4) {
            return qu1.m6044d(c8695Au1.f649e);
        }
        return null;
    }

    /* renamed from: Z */
    public static final C8803Cu1 m33350Z(C9235Ku1 c9235Ku1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c9235Ku1, "<this>");
        AbstractC10379bz0.m10865q(qu1, "typeTable");
        int i = c9235Ku1.f8264c;
        if ((i & 4) == 4) {
            C8803Cu1 c8803Cu1 = c9235Ku1.f8267f;
            AbstractC10379bz0.m10864p(c8803Cu1, "getType(...)");
            return c8803Cu1;
        }
        if ((i & 8) == 8) {
            return qu1.m6044d(c9235Ku1.f8268g);
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }

    /* renamed from: a */
    public static final void m33351a(Function1 function1, InterfaceC11202h11 interfaceC11202h11, Function1 function12, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6734i3 c6734i3;
        InterfaceC2015cR interfaceC2015cR;
        EnumC10270bJ0 enumC10270bJ0;
        XN0 xn0;
        int i3;
        InterfaceC13119sn1 interfaceC13119sn1;
        C6734i3 c6734i32 = C6734i3.f46813w;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-180024211);
        AbstractC0392G abstractC0392G = c6548fC.f44765a;
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        int i4 = i2 | 384;
        if ((i & 3072) == 0) {
            i4 |= c6548fC.m29353h(c6734i32) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= c6548fC.m29353h(function12) ? 16384 : 8192;
        }
        if (c6548fC.m29327O(i4 & 1, (i4 & 9363) != 9362)) {
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, interfaceC11202h11.then(C9138Ja0.f7242a).then(C11449ib0.f47200a).then(C11775kb0.f51013a).then(C11123gb0.f45676a));
            InterfaceC2015cR interfaceC2015cR2 = (InterfaceC2015cR) c6548fC.m29357j(AbstractC1277TC.f14551h);
            EnumC10270bJ0 enumC10270bJ02 = (EnumC10270bJ0) c6548fC.m29357j(AbstractC1277TC.f14557n);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            XN0 xn02 = (XN0) c6548fC.m29357j(AQ0.f216a);
            HL1 hl1 = (HL1) c6548fC.m29357j(DQ0.f2662a);
            c6548fC.m29337Y(1314774735);
            int i5 = i4 & 14;
            int hashCode2 = Long.hashCode(c6548fC.f44763T);
            Context context = (Context) c6548fC.m29357j(AbstractC1010P8.f11357b);
            C6417dC m33904L = AbstractC12937rh0.m33904L(c6548fC);
            InterfaceC13213tL1 interfaceC13213tL1 = (InterfaceC13213tL1) c6548fC.m29357j(AbstractC13539vL1.f58995a);
            View view = (View) c6548fC.m29357j(AbstractC1010P8.f11361f);
            boolean m29353h = c6548fC.m29353h(context) | ((((i5 & 14) ^ 6) > 4 && c6548fC.m29349f(function1)) || (i5 & 6) == 4) | c6548fC.m29353h(m33904L) | c6548fC.m29353h(interfaceC13213tL1) | c6548fC.m29345d(hashCode2) | c6548fC.m29353h(view);
            Object m29325L = c6548fC.m29325L();
            if (m29353h || m29325L == C1472WB.f16785a) {
                c6734i3 = c6734i32;
                interfaceC2015cR = interfaceC2015cR2;
                enumC10270bJ0 = enumC10270bJ02;
                xn0 = xn02;
                i3 = hashCode;
                interfaceC13119sn1 = m29361l;
                C0172Cb c0172Cb = new C0172Cb(context, function1, m33904L, interfaceC13213tL1, hashCode2, view);
                c6548fC.m29358j0(c0172Cb);
                m29325L = c0172Cb;
            } else {
                c6734i3 = c6734i32;
                interfaceC2015cR = interfaceC2015cR2;
                enumC10270bJ0 = enumC10270bJ02;
                xn0 = xn02;
                i3 = hashCode;
                interfaceC13119sn1 = m29361l;
            }
            InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) m29325L;
            if (!(abstractC0392G instanceof C13757wi2)) {
                AbstractC12937rh0.m33894B();
                throw null;
            }
            c6548fC.m29335W();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(interfaceC13254te0);
            } else {
                c6548fC.m29364m0();
            }
            InterfaceC1340UB.f15274S8.getClass();
            C90.m1074Z(c6548fC, interfaceC13119sn1, C1276TB.f14536e);
            C90.m1074Z(c6548fC, m34941E, C0039Ab.f322l);
            C90.m1074Z(c6548fC, interfaceC2015cR, C0039Ab.f323m);
            C90.m1074Z(c6548fC, xn0, C0039Ab.f324n);
            C90.m1074Z(c6548fC, hl1, C0039Ab.f325o);
            C90.m1074Z(c6548fC, enumC10270bJ0, C0039Ab.f326p);
            C90.m1064P(c6548fC, Integer.valueOf(i3), C1276TB.f14538g);
            C90.m1074Z(c6548fC, function12, C0039Ab.f320j);
            C90.m1074Z(c6548fC, c6734i3, C0039Ab.f321k);
            c6548fC.m29367p(true);
            c6548fC.m29367p(false);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0105Bb(function1, interfaceC11202h11, function12, i, 0);
        }
    }

    /* renamed from: a0 */
    public static final boolean m33352a0(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "lower");
        AbstractC10379bz0.m10865q(str2, "upper");
        if (str.equals(E12.m1732s0(str2, "?", ""))) {
            return true;
        }
        if (E12.m1724k0(str2, "?", false) && AbstractC10379bz0.m10859k(str.concat("?"), str2)) {
            return true;
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(str);
        sb.append(")?");
        return AbstractC10379bz0.m10859k(sb.toString(), str2);
    }

    /* renamed from: b */
    public static final void m33353b(Function1 function1, InterfaceC11202h11 interfaceC11202h11, Function1 function12, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        int i3;
        int i4;
        C6734i3 c6734i3 = C6734i3.f46813w;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1783766393);
        if ((i & 6) == 0) {
            i3 = (c6548fC.m29353h(function1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c6548fC.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 = i3 | 384;
        } else {
            i4 = i3 | (c6548fC.m29353h(function12) ? 256 : 128);
        }
        if (c6548fC.m29327O(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                function12 = c6734i3;
            }
            m33351a(function1, interfaceC11202h11, function12, c6548fC, (i4 & 14) | 3072 | (i4 & 112) | ((i4 << 6) & 57344));
        } else {
            c6548fC.m29330R();
        }
        Function1 function13 = function12;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C6545f9(function1, interfaceC11202h11, function13, i, i2, 1);
        }
    }

    /* renamed from: b0 */
    public static final C8803Cu1 m33354b0(C8911Eu1 c8911Eu1, QU1 qu1) {
        int i = c8911Eu1.f3799c;
        if ((i & 4) == 4) {
            C8803Cu1 c8803Cu1 = c8911Eu1.f3803g;
            AbstractC10379bz0.m10864p(c8803Cu1, "getUnderlyingType(...)");
            return c8803Cu1;
        }
        if ((i & 8) == 8) {
            return qu1.m6044d(c8911Eu1.f3804h);
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
    }

    /* renamed from: c */
    public static final void m33355c(InterfaceC11202h11 interfaceC11202h11, InterfaceC7869p7 interfaceC7869p7, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        int i3;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(380139498);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= c6548fC.m29349f(interfaceC7869p7) ? 32 : 16;
        }
        int i6 = i3 | 384;
        if (c6548fC.m29327O(i6 & 1, (i6 & 1171) != 1170)) {
            if (i4 != 0) {
                interfaceC11202h11 = C10713e11.f43760a;
            }
            if (i5 != 0) {
                interfaceC7869p7 = C14046yV0.f61191b;
            }
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, interfaceC7869p7);
            boolean m29349f = c6548fC.m29349f(m10735d);
            Object m29325L = c6548fC.m29325L();
            if (m29349f || m29325L == C1472WB.f16785a) {
                m29325L = new C6719hq(0, m10735d, c8352wB);
                c6548fC.m29358j0(m29325L);
            }
            AbstractC10369bv2.m10783e(interfaceC11202h11, (Function2) m29325L, c6548fC, i6 & 14);
        } else {
            c6548fC.m29330R();
        }
        InterfaceC11202h11 interfaceC11202h112 = interfaceC11202h11;
        InterfaceC7869p7 interfaceC7869p72 = interfaceC7869p7;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C7431iq(interfaceC11202h112, interfaceC7869p72, c8352wB, i, i2);
        }
    }

    /* renamed from: c0 */
    public static final void m33356c0() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: d */
    public static final C8803Cu1 m33357d(C8803Cu1 c8803Cu1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c8803Cu1, "<this>");
        int i = c8803Cu1.f2272c;
        if ((i & 1024) == 1024) {
            return c8803Cu1.f2284o;
        }
        if ((i & 2048) == 2048) {
            return qu1.m6044d(c8803Cu1.f2285p);
        }
        return null;
    }

    /* renamed from: d0 */
    public static final List m33358d0(int i, int i2, ArrayList arrayList, List list) {
        if (arrayList.isEmpty()) {
            return C12994s00.f56619a;
        }
        ArrayList m34826v1 = AbstractC8207tz.m34826v1(list);
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            IL0 il0 = (IL0) arrayList.get(i3);
            int index = il0.getIndex();
            if (i <= index && index <= i2) {
                m34826v1.add(il0);
            }
        }
        AbstractC8471xz.m35964w0(m34826v1, f54947d);
        return m34826v1;
    }

    /* renamed from: e */
    public static final En2 m33359e(LayoutNode layoutNode) {
        En2 en2 = layoutNode.f20678p;
        if (en2 != null) {
            return en2;
        }
        throw AbstractC0804Lz.m4600q("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* renamed from: e0 */
    public static final List m33360e0(C9073Hu1 c9073Hu1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c9073Hu1, "<this>");
        List list = c9073Hu1.f6075h;
        boolean isEmpty = list.isEmpty();
        ?? r0 = list;
        if (isEmpty) {
            r0 = 0;
        }
        if (r0 == 0) {
            List list2 = c9073Hu1.f6076i;
            AbstractC10379bz0.m10864p(list2, "getUpperBoundIdList(...)");
            List<Integer> list3 = list2;
            r0 = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
            for (Integer num : list3) {
                AbstractC10379bz0.m10862n(num);
                r0.add(qu1.m6044d(num.intValue()));
            }
        }
        return r0;
    }

    /* renamed from: f */
    public static final void m33361f(double[] dArr, double d, double d2, double d3) {
        dArr[12] = d;
        dArr[13] = d2;
        dArr[14] = d3;
    }

    /* renamed from: f0 */
    public static final double[] m33362f0(double[] dArr, double[] dArr2, double d) {
        AbstractC10379bz0.m10865q(dArr, "a");
        AbstractC10379bz0.m10865q(dArr2, FutureC5932b.f41786b);
        return new double[]{(dArr2[0] * d) + (dArr[0] * 1.0d), (dArr2[1] * d) + (dArr[1] * 1.0d), (d * dArr2[2]) + (1.0d * dArr[2])};
    }

    /* renamed from: g */
    public static String m33363g(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    /* renamed from: g0 */
    public static final double m33364g0(double[] dArr, double[] dArr2) {
        AbstractC10379bz0.m10865q(dArr, "a");
        AbstractC10379bz0.m10865q(dArr2, FutureC5932b.f41786b);
        return (dArr[2] * dArr2[2]) + (dArr[1] * dArr2[1]) + (dArr[0] * dArr2[0]);
    }

    /* renamed from: h */
    public static void m33365h(long j, ParsableByteArray parsableByteArray, Yc2[] yc2Arr) {
        int i;
        while (true) {
            if (parsableByteArray.bytesLeft() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (parsableByteArray.bytesLeft() == 0) {
                    i = -1;
                    break;
                }
                int readUnsignedByte = parsableByteArray.readUnsignedByte();
                i2 += readUnsignedByte;
                if (readUnsignedByte != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (parsableByteArray.bytesLeft() == 0) {
                    i3 = -1;
                    break;
                }
                int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                i3 += readUnsignedByte2;
                if (readUnsignedByte2 != 255) {
                    break;
                }
            }
            int position = parsableByteArray.getPosition() + i3;
            if (i3 == -1 || i3 > parsableByteArray.bytesLeft()) {
                Log.m10132w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                position = parsableByteArray.limit();
            } else if (i == 4 && i3 >= 8) {
                int readUnsignedByte3 = parsableByteArray.readUnsignedByte();
                int readUnsignedShort = parsableByteArray.readUnsignedShort();
                int readInt = readUnsignedShort == 49 ? parsableByteArray.readInt() : 0;
                int readUnsignedByte4 = parsableByteArray.readUnsignedByte();
                if (readUnsignedShort == 47) {
                    parsableByteArray.skipBytes(1);
                }
                boolean z = readUnsignedByte3 == 181 && (readUnsignedShort == 49 || readUnsignedShort == 47) && readUnsignedByte4 == 3;
                if (readUnsignedShort == 49) {
                    z &= readInt == 1195456820;
                }
                if (z) {
                    m33367i(j, parsableByteArray, yc2Arr);
                }
            }
            parsableByteArray.setPosition(position);
        }
    }

    /* renamed from: h0 */
    public static final double m33366h0(double[] dArr) {
        AbstractC10379bz0.m10865q(dArr, "a");
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = (d2 * d2) + (d * d);
        double d4 = dArr[2];
        return Math.sqrt((d4 * d4) + d3);
    }

    /* renamed from: i */
    public static void m33367i(long j, ParsableByteArray parsableByteArray, Yc2[] yc2Arr) {
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        if ((readUnsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(1);
            int i = (readUnsignedByte & 31) * 3;
            int position = parsableByteArray.getPosition();
            for (Yc2 yc2 : yc2Arr) {
                parsableByteArray.setPosition(position);
                yc2.mo3879b(parsableByteArray, i, 0);
                Assertions.checkState(j != C1848C.TIME_UNSET);
                yc2.mo3878a(j, 1, i, 0, null);
            }
        }
    }

    /* renamed from: i0 */
    public static final double[] m33368i0(double d, double[] dArr) {
        AbstractC10379bz0.m10865q(dArr, "vector");
        double d2 = 1;
        if (m33332G(d)) {
            d = m33366h0(dArr);
        }
        double d3 = d2 / d;
        return new double[]{dArr[0] * d3, dArr[1] * d3, dArr[2] * d3};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* renamed from: j */
    public static final List m33369j(C9773Ut1 c9773Ut1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c9773Ut1, "<this>");
        List list = c9773Ut1.f15812m;
        boolean isEmpty = list.isEmpty();
        ?? r0 = list;
        if (isEmpty) {
            r0 = 0;
        }
        if (r0 == 0) {
            List list2 = c9773Ut1.f15813n;
            AbstractC10379bz0.m10864p(list2, "getContextReceiverTypeIdList(...)");
            List<Integer> list3 = list2;
            r0 = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
            for (Integer num : list3) {
                AbstractC10379bz0.m10862n(num);
                r0.add(qu1.m6044d(num.intValue()));
            }
        }
        return r0;
    }

    /* renamed from: j0 */
    public static final C8803Cu1 m33370j0(C9235Ku1 c9235Ku1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c9235Ku1, "<this>");
        int i = c9235Ku1.f8264c;
        if ((i & 16) == 16) {
            return c9235Ku1.f8269h;
        }
        if ((i & 32) == 32) {
            return qu1.m6044d(c9235Ku1.f8270i);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* renamed from: k */
    public static final List m33371k(C11833ku1 c11833ku1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c11833ku1, "<this>");
        List list = c11833ku1.f51217l;
        boolean isEmpty = list.isEmpty();
        ?? r0 = list;
        if (isEmpty) {
            r0 = 0;
        }
        if (r0 == 0) {
            List list2 = c11833ku1.f51218m;
            AbstractC10379bz0.m10864p(list2, "getContextReceiverTypeIdList(...)");
            List<Integer> list3 = list2;
            r0 = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
            for (Integer num : list3) {
                AbstractC10379bz0.m10862n(num);
                r0.add(qu1.m6044d(num.intValue()));
            }
        }
        return r0;
    }

    /* renamed from: k0 */
    public static BiometricPrompt.CryptoObject m33372k0(C1320Ts c1320Ts) {
        IdentityCredential identityCredential;
        if (c1320Ts == null) {
            return null;
        }
        Cipher cipher = (Cipher) c1320Ts.f15039c;
        if (cipher != null) {
            return AbstractC0953OH.m5186b(cipher);
        }
        Signature signature = (Signature) c1320Ts.f15038b;
        if (signature != null) {
            return AbstractC0953OH.m5185a(signature);
        }
        Mac mac = (Mac) c1320Ts.f15040d;
        if (mac != null) {
            return AbstractC0953OH.m5187c(mac);
        }
        if (Build.VERSION.SDK_INT < 30 || (identityCredential = (IdentityCredential) c1320Ts.f15041e) == null) {
            return null;
        }
        return AbstractC1019PH.m5578a(identityCredential);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* renamed from: l */
    public static final List m33373l(C13140su1 c13140su1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c13140su1, "<this>");
        List list = c13140su1.f57345l;
        boolean isEmpty = list.isEmpty();
        ?? r0 = list;
        if (isEmpty) {
            r0 = 0;
        }
        if (r0 == 0) {
            List list2 = c13140su1.f57346m;
            AbstractC10379bz0.m10864p(list2, "getContextReceiverTypeIdList(...)");
            List<Integer> list3 = list2;
            r0 = new ArrayList(AbstractC8272uz.m35021t0(list3, 10));
            for (Integer num : list3) {
                AbstractC10379bz0.m10862n(num);
                r0.add(qu1.m6044d(num.intValue()));
            }
        }
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public static long[] m33374m(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    /* renamed from: n */
    public static Handler m33375n(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC7595lF.m32166b(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e) {
            e = e;
            AbstractC6925S.m30742A("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e2) {
            e = e2;
            AbstractC6925S.m30742A("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e3) {
            e = e3;
            AbstractC6925S.m30742A("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    /* renamed from: o */
    public static C1320Ts m33376o() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyGenParameterSpec.Builder m4915b = AbstractC0888NH.m4915b("androidxBiometric", 3);
            AbstractC0888NH.m4917d(m4915b);
            AbstractC0888NH.m4918e(m4915b);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            AbstractC0888NH.m4916c(keyGenerator, AbstractC0888NH.m4914a(m4915b));
            keyGenerator.generateKey();
            SecretKey secretKey = (SecretKey) keyStore.getKey("androidxBiometric", null);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, secretKey);
            return new C1320Ts(cipher);
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableKeyException | CertificateException | NoSuchPaddingException e) {
            AbstractC6925S.m30742A("CryptoObjectUtils", "Failed to create fake crypto object.", e);
            return null;
        }
    }

    /* renamed from: p */
    public static C0577Il m33377p(Sl2 sl2) {
        long j = 0;
        long j2 = 0;
        String str = "";
        String str2 = str;
        String str3 = str2;
        while (true) {
            int m6783g = sl2.m6783g();
            if (m6783g == 0) {
                return new C0577Il(j, str, str2, j2, str3);
            }
            int i = m6783g >>> 3;
            int i2 = m6783g & 7;
            switch (i) {
                case 1:
                    Sl2.m6778b(i, 0, i2);
                    j = sl2.m6785i();
                    break;
                case 2:
                    Sl2.m6778b(i, 0, i2);
                    j2 = sl2.m6785i();
                    break;
                case 3:
                    Sl2.m6778b(i, 0, i2);
                    sl2.m6785i();
                    break;
                case 4:
                    Sl2.m6778b(i, 2, i2);
                    str = sl2.m6782f();
                    break;
                case 5:
                    Sl2.m6778b(i, 0, i2);
                    sl2.m6785i();
                    break;
                case 6:
                    Sl2.m6778b(i, 2, i2);
                    str2 = sl2.m6782f();
                    break;
                case 7:
                    Sl2.m6778b(i, 0, i2);
                    sl2.m6785i();
                    break;
                case 8:
                    Sl2.m6778b(i, 2, i2);
                    str3 = sl2.m6782f();
                    break;
                default:
                    sl2.m6786j(i2);
                    break;
            }
        }
    }

    /* renamed from: q */
    public static Y81 m33378q(Sl2 sl2) {
        while (true) {
            int m6783g = sl2.m6783g();
            if (m6783g == 0) {
                return new Y81(28);
            }
            int i = m6783g >>> 3;
            int i2 = m6783g & 7;
            if (i == 1) {
                Sl2.m6778b(i, 2, i2);
                sl2.m6782f();
            } else if (i == 2) {
                Sl2.m6778b(i, 2, i2);
                sl2.m6782f();
            } else if (i == 3) {
                Sl2.m6778b(i, 0, i2);
                sl2.m6785i();
            } else if (i == 4) {
                Sl2.m6778b(i, 2, i2);
                sl2.m6780d();
            } else if (i != 6) {
                sl2.m6786j(i2);
            } else {
                Sl2.m6778b(i, 2, i2);
                Sl2 m6781e = sl2.m6781e();
                while (true) {
                    int m6783g2 = m6781e.m6783g();
                    if (m6783g2 != 0) {
                        int i3 = m6783g2 >>> 3;
                        int i4 = m6783g2 & 7;
                        if (i3 != 1) {
                            m6781e.m6786j(i4);
                        } else {
                            Sl2.m6778b(i3, 2, i4);
                            m6781e.m6780d();
                        }
                    }
                }
            }
        }
    }

    /* renamed from: r */
    public static void m33379r(Sl2 sl2, HashMap hashMap) {
        int i;
        int i2;
        Sl2 sl22;
        int i3 = 0;
        C11943lc2 c11943lc2 = null;
        int i4 = 0;
        while (true) {
            int m6783g = sl2.m6783g();
            if (m6783g == 0) {
                if (c11943lc2 != null) {
                    hashMap.put(Integer.valueOf(i4), c11943lc2);
                    return;
                }
                return;
            }
            int i5 = m6783g >>> 3;
            int i6 = m6783g & 7;
            int i7 = 1;
            if (i5 == 1) {
                i = i3;
                Sl2.m6778b(i5, i, i6);
                i4 = (int) sl2.m6785i();
            } else if (i5 != 2) {
                sl2.m6786j(i6);
                i = i3;
            } else {
                Sl2.m6778b(i5, 2, i6);
                Sl2 m6781e = sl2.m6781e();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                int i8 = i3;
                String str = "";
                while (true) {
                    int m6783g2 = m6781e.m6783g();
                    if (m6783g2 != 0) {
                        int i9 = m6783g2 >>> 3;
                        int i10 = m6783g2 & 7;
                        switch (i9) {
                            case 1:
                                i2 = i3;
                                sl22 = m6781e;
                                Sl2.m6778b(i9, i2, i10);
                                i8 = (int) sl22.m6785i();
                                break;
                            case 2:
                                sl22 = m6781e;
                                Sl2.m6778b(i9, 2, i10);
                                str = sl22.m6782f();
                                i2 = 0;
                                break;
                            case 3:
                                Sl2.m6778b(i9, 2, i10);
                                Sl2 m6781e2 = m6781e.m6781e();
                                String str2 = "";
                                long j = 0;
                                while (true) {
                                    int m6783g3 = m6781e2.m6783g();
                                    if (m6783g3 == 0) {
                                        sl22 = m6781e;
                                        arrayList.add(new C10755eG1(str2, j));
                                        i2 = 0;
                                        break;
                                    } else {
                                        int i11 = m6783g3 >>> 3;
                                        Sl2 sl23 = m6781e;
                                        int i12 = m6783g3 & 7;
                                        if (i11 == i7) {
                                            Sl2.m6778b(i11, 2, i12);
                                            str2 = m6781e2.m6782f();
                                        } else if (i11 != 2) {
                                            m6781e2.m6786j(i12);
                                        } else {
                                            Sl2.m6778b(i11, 0, i12);
                                            j = m6781e2.m6785i();
                                        }
                                        m6781e = sl23;
                                        i7 = 1;
                                    }
                                }
                            case 4:
                                Sl2.m6778b(i9, 2, i10);
                                arrayList4.add(m33377p(m6781e.m6781e()));
                                sl22 = m6781e;
                                i2 = 0;
                                break;
                            case 5:
                                Sl2.m6778b(i9, 2, i10);
                                arrayList5.add(m33378q(m6781e.m6781e()));
                                sl22 = m6781e;
                                i2 = 0;
                                break;
                            case 6:
                                Sl2.m6778b(i9, i3, i10);
                                m6781e.m6785i();
                                i2 = i3;
                                sl22 = m6781e;
                                break;
                            case 7:
                                Sl2.m6778b(i9, 2, i10);
                                arrayList2.add(m6781e.m6782f());
                                sl22 = m6781e;
                                i2 = 0;
                                break;
                            case 8:
                                Sl2.m6778b(i9, i3, i10);
                                m6781e.m6785i();
                                i2 = i3;
                                sl22 = m6781e;
                                break;
                            case 9:
                                Sl2.m6778b(i9, 2, i10);
                                arrayList3.add(m6781e.m6782f());
                                sl22 = m6781e;
                                i2 = 0;
                                break;
                            default:
                                m6781e.m6786j(i10);
                                sl22 = m6781e;
                                i2 = 0;
                                break;
                        }
                        i3 = i2;
                        m6781e = sl22;
                        i7 = 1;
                    } else {
                        i = i3;
                        c11943lc2 = new C11943lc2(i8, str, arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
                    }
                }
            }
            i3 = i;
        }
    }

    /* renamed from: s */
    public static final void m33380s(double[] dArr, WW0 ww0) {
        char c;
        AbstractC10379bz0.m10865q(dArr, Snapshot.TRANSFORM_MATRIX);
        AbstractC10379bz0.m10865q(ww0, C5142d.f36183E);
        R81.m6234k(dArr.length == 16);
        double[] dArr2 = ww0.f16996a;
        double[] dArr3 = ww0.f16997b;
        double[] dArr4 = ww0.f16998c;
        double[] dArr5 = ww0.f16999d;
        double[] dArr6 = ww0.f17000e;
        if (m33332G(dArr[15])) {
            return;
        }
        double[][] dArr7 = new double[4][];
        for (int i = 0; i < 4; i++) {
            dArr7[i] = new double[4];
        }
        double[] dArr8 = new double[16];
        for (int i2 = 0; i2 < 4; i2++) {
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = (i2 * 4) + i3;
                double d = dArr[i4] / dArr[15];
                dArr7[i2][i3] = d;
                if (i3 == 3) {
                    d = 0.0d;
                }
                dArr8[i4] = d;
            }
        }
        dArr8[15] = 1.0d;
        if (m33332G(m33382u(dArr8))) {
            return;
        }
        if (m33332G(dArr7[0][3]) && m33332G(dArr7[1][3]) && m33332G(dArr7[2][3])) {
            dArr2[2] = 0.0d;
            dArr2[1] = 0.0d;
            dArr2[0] = 0.0d;
            dArr2[3] = 1.0d;
            c = 2;
        } else {
            double[] dArr9 = {dArr7[0][3], dArr7[1][3], dArr7[2][3], dArr7[3][3]};
            double m33382u = m33382u(dArr8);
            if (m33332G(m33382u)) {
                c = 2;
            } else {
                double d2 = dArr8[0];
                double d3 = dArr8[1];
                double d4 = dArr8[2];
                double d5 = dArr8[3];
                double d6 = dArr8[4];
                double d7 = dArr8[5];
                double d8 = dArr8[6];
                double d9 = dArr8[7];
                double d10 = dArr8[8];
                double d11 = dArr8[9];
                double d12 = dArr8[10];
                double d13 = dArr8[11];
                double d14 = dArr8[12];
                double d15 = dArr8[13];
                double d16 = dArr8[14];
                double d17 = dArr8[15];
                double d18 = d8 * d13;
                double d19 = d9 * d12;
                double d20 = d9 * d11;
                double d21 = d7 * d13;
                double d22 = d8 * d11;
                double d23 = d7 * d12;
                double d24 = ((d23 * d17) + ((((d20 * d16) + ((d18 * d15) - (d19 * d15))) - (d21 * d16)) - (d22 * d17))) / m33382u;
                double d25 = d5 * d12;
                double d26 = d4 * d13;
                double d27 = d5 * d11;
                double d28 = d3 * d13;
                double d29 = d4 * d11;
                double d30 = (d29 * d17) + (d28 * d16) + (((d25 * d15) - (d26 * d15)) - (d27 * d16));
                double d31 = d3 * d12;
                double d32 = d4 * d9;
                double d33 = d5 * d8;
                double d34 = d5 * d7;
                double d35 = d3 * d9;
                double d36 = d4 * d7;
                double d37 = d3 * d8;
                double d38 = ((d37 * d17) + ((((d34 * d16) + ((d32 * d15) - (d33 * d15))) - (d35 * d16)) - (d36 * d17))) / m33382u;
                double d39 = (((d36 * d13) + ((d35 * d12) + (((d33 * d11) - (d32 * d11)) - (d34 * d12)))) - (d37 * d13)) / m33382u;
                double d40 = (d19 * d14) - (d18 * d14);
                double d41 = d9 * d10;
                double d42 = d6 * d13;
                double d43 = (d42 * d16) + (d40 - (d41 * d16));
                double d44 = d8 * d10;
                double d45 = (d44 * d17) + d43;
                double d46 = d6 * d12;
                double d47 = (d26 * d14) - (d25 * d14);
                double d48 = d5 * d10;
                double d49 = (d48 * d16) + d47;
                double d50 = d2 * d13;
                double d51 = d4 * d10;
                double d52 = d2 * d12;
                double d53 = ((d52 * d17) + ((d49 - (d50 * d16)) - (d51 * d17))) / m33382u;
                double d54 = d5 * d6;
                double d55 = d9 * d2;
                double d56 = d4 * d6;
                double d57 = d8 * d2;
                double d58 = (((d56 * d17) + ((d55 * d16) + (((d33 * d14) - (d32 * d14)) - (d54 * d16)))) - (d57 * d17)) / m33382u;
                double d59 = ((d57 * d13) + ((((d54 * d12) + ((d32 * d10) - (d33 * d10))) - (d55 * d12)) - (d56 * d13))) / m33382u;
                double d60 = ((d41 * d15) + ((d21 * d14) - (d20 * d14))) - (d42 * d15);
                double d61 = d7 * d10;
                double d62 = d6 * d11;
                double d63 = ((d62 * d17) + (d60 - (d61 * d17))) / m33382u;
                double d64 = d3 * d10;
                double d65 = (d64 * d17) + (d50 * d15) + (((d27 * d14) - (d28 * d14)) - (d48 * d15));
                double d66 = d2 * d11;
                double d67 = d3 * d6;
                double d68 = d2 * d7;
                c = 2;
                dArr8 = new double[]{d24, (d30 - (d31 * d17)) / m33382u, d38, d39, (d45 - (d46 * d17)) / m33382u, d53, d58, d59, d63, (d65 - (d66 * d17)) / m33382u, ((d17 * d68) + ((((d54 * d15) + ((d35 * d14) - (d34 * d14))) - (d55 * d15)) - (d67 * d17))) / m33382u, (((d67 * d13) + ((d55 * d11) + (((d34 * d10) - (d35 * d10)) - (d54 * d11)))) - (d13 * d68)) / m33382u, (((d61 * d16) + ((d46 * d15) + (((d22 * d14) - (d23 * d14)) - (d44 * d15)))) - (d62 * d16)) / m33382u, ((d66 * d16) + ((((d51 * d15) + ((d31 * d14) - (d29 * d14))) - (d52 * d15)) - (d64 * d16))) / m33382u, (((d67 * d16) + ((d15 * d57) + (((d36 * d14) - (d14 * d37)) - (d56 * d15)))) - (d16 * d68)) / m33382u, ((d68 * d12) + ((((d56 * d11) + ((d37 * d10) - (d36 * d10))) - (d57 * d11)) - (d67 * d12))) / m33382u};
            }
            double d69 = dArr8[0];
            double d70 = dArr8[4];
            double d71 = dArr8[8];
            double d72 = dArr8[12];
            double d73 = dArr8[1];
            double d74 = dArr8[5];
            double d75 = dArr8[9];
            double d76 = dArr8[13];
            double d77 = dArr8[c];
            double d78 = dArr8[6];
            double d79 = dArr8[10];
            double d80 = dArr8[14];
            double d81 = dArr8[3];
            double d82 = dArr8[7];
            double d83 = dArr8[11];
            double d84 = dArr8[15];
            double[] dArr10 = new double[16];
            dArr10[0] = d69;
            dArr10[1] = d70;
            dArr10[c] = d71;
            dArr10[3] = d72;
            dArr10[4] = d73;
            dArr10[5] = d74;
            dArr10[6] = d75;
            dArr10[7] = d76;
            dArr10[8] = d77;
            dArr10[9] = d78;
            dArr10[10] = d79;
            dArr10[11] = d80;
            dArr10[12] = d81;
            dArr10[13] = d82;
            dArr10[14] = d83;
            dArr10[15] = d84;
            double d85 = dArr9[0];
            double d86 = dArr9[1];
            double d87 = dArr9[c];
            double d88 = dArr9[3];
            dArr2[0] = (dArr10[12] * d88) + (dArr10[8] * d87) + (dArr10[4] * d86) + (dArr10[0] * d85);
            dArr2[1] = (dArr10[13] * d88) + (dArr10[9] * d87) + (dArr10[5] * d86) + (dArr10[1] * d85);
            dArr2[c] = (dArr10[14] * d88) + (dArr10[10] * d87) + (dArr10[6] * d86) + (dArr10[c] * d85);
            dArr2[3] = (d88 * dArr10[15]) + (d87 * dArr10[11]) + (d86 * dArr10[7]) + (d85 * dArr10[3]);
        }
        for (int i5 = 0; i5 < 3; i5++) {
            dArr5[i5] = dArr7[3][i5];
        }
        double[][] dArr11 = new double[3][];
        for (int i6 = 0; i6 < 3; i6++) {
            dArr11[i6] = new double[3];
        }
        for (int i7 = 0; i7 < 3; i7++) {
            double[] dArr12 = dArr11[i7];
            double[] dArr13 = dArr7[i7];
            dArr12[0] = dArr13[0];
            dArr12[1] = dArr13[1];
            dArr12[c] = dArr13[c];
        }
        double m33366h0 = m33366h0(dArr11[0]);
        dArr3[0] = m33366h0;
        double[] m33368i0 = m33368i0(m33366h0, dArr11[0]);
        dArr11[0] = m33368i0;
        double m33364g0 = m33364g0(m33368i0, dArr11[1]);
        dArr4[0] = m33364g0;
        double[] m33362f0 = m33362f0(dArr11[1], dArr11[0], -m33364g0);
        dArr11[1] = m33362f0;
        double m33366h02 = m33366h0(m33362f0);
        dArr3[1] = m33366h02;
        dArr11[1] = m33368i0(m33366h02, dArr11[1]);
        dArr4[0] = dArr4[0] / dArr3[1];
        double m33364g02 = m33364g0(dArr11[0], dArr11[c]);
        dArr4[1] = m33364g02;
        double[] m33362f02 = m33362f0(dArr11[c], dArr11[0], -m33364g02);
        dArr11[c] = m33362f02;
        double m33364g03 = m33364g0(dArr11[1], m33362f02);
        dArr4[c] = m33364g03;
        double[] m33362f03 = m33362f0(dArr11[c], dArr11[1], -m33364g03);
        dArr11[c] = m33362f03;
        double m33366h03 = m33366h0(m33362f03);
        dArr3[c] = m33366h03;
        double[] m33368i02 = m33368i0(m33366h03, dArr11[c]);
        dArr11[c] = m33368i02;
        double d89 = dArr4[1];
        double d90 = dArr3[c];
        dArr4[1] = d89 / d90;
        dArr4[c] = dArr4[c] / d90;
        double[] dArr14 = dArr11[1];
        AbstractC10379bz0.m10865q(dArr14, "a");
        double d91 = dArr14[1];
        double d92 = m33368i02[c];
        double d93 = dArr14[c];
        double d94 = m33368i02[1];
        double d95 = m33368i02[0];
        double d96 = dArr14[0];
        double[] dArr15 = new double[3];
        dArr15[0] = (d91 * d92) - (d93 * d94);
        dArr15[1] = (d93 * d95) - (d92 * d96);
        dArr15[c] = (d96 * d94) - (d91 * d95);
        if (m33364g0(dArr11[0], dArr15) < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            for (int i8 = 0; i8 < 3; i8++) {
                dArr3[i8] = dArr3[i8] * (-1.0d);
                double[] dArr16 = dArr11[i8];
                dArr16[0] = dArr16[0] * (-1.0d);
                dArr16[1] = dArr16[1] * (-1.0d);
                dArr16[c] = dArr16[c] * (-1.0d);
            }
        }
        double[] dArr17 = dArr11[c];
        dArr6[0] = Math.round((-Math.atan2(dArr17[1], dArr17[c])) * 57.29577951308232d * 1000.0d) * 0.001d;
        double[] dArr18 = dArr11[c];
        double d97 = -dArr18[0];
        double d98 = dArr18[1];
        double d99 = dArr18[c];
        dArr6[1] = Math.round((-Math.atan2(d97, Math.sqrt((d99 * d99) + (d98 * d98)))) * 57.29577951308232d * 1000.0d) * 0.001d;
        dArr6[c] = Math.round((-Math.atan2(dArr11[1][0], dArr11[0][0])) * 57.29577951308232d * 1000.0d) * 0.001d;
    }

    /* renamed from: t */
    public static boolean m33381t(String str, String str2) {
        AbstractC10379bz0.m10865q(str, "current");
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i < str.length()) {
                    char charAt = str.charAt(i);
                    int i4 = i3 + 1;
                    if (i3 == 0 && charAt != '(') {
                        break;
                    }
                    if (charAt != '(') {
                        if (charAt == ')' && i2 - 1 == 0 && i3 != str.length() - 1) {
                            break;
                        }
                    } else {
                        i2++;
                    }
                    i++;
                    i3 = i4;
                } else if (i2 == 0) {
                    String substring = str.substring(1, str.length() - 1);
                    AbstractC10379bz0.m10864p(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return AbstractC10379bz0.m10859k(AbstractC13814x12.m35628n1(substring).toString(), str2);
                }
            }
        }
        return false;
    }

    /* renamed from: u */
    public static final double m33382u(double[] dArr) {
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = dArr[2];
        double d4 = dArr[3];
        double d5 = dArr[4];
        double d6 = dArr[5];
        double d7 = dArr[6];
        double d8 = dArr[7];
        double d9 = dArr[8];
        double d10 = dArr[9];
        double d11 = dArr[10];
        double d12 = dArr[11];
        double d13 = dArr[12];
        double d14 = dArr[13];
        double d15 = dArr[14];
        double d16 = dArr[15];
        double d17 = d4 * d7;
        double d18 = d3 * d8;
        double d19 = d4 * d6;
        double d20 = d2 * d8;
        double m4797d = AbstractC9327Mm1.m4797d(d20, d11, d13, (((d17 * d10) * d13) - ((d18 * d10) * d13)) - ((d19 * d11) * d13));
        double d21 = d3 * d6;
        double d22 = d2 * d7;
        double m4797d2 = AbstractC9327Mm1.m4797d(d18, d9, d14, (AbstractC9327Mm1.m4797d(d21, d12, d13, m4797d) - ((d22 * d12) * d13)) - ((d17 * d9) * d14));
        double d23 = d4 * d5;
        double d24 = d8 * d;
        double d25 = d3 * d5;
        double d26 = d7 * d;
        double d27 = d2 * d5;
        double d28 = d * d6;
        return AbstractC9327Mm1.m4797d(d28, d11, d16, (AbstractC9327Mm1.m4797d(d25, d10, d16, AbstractC9327Mm1.m4797d(d22, d9, d16, (AbstractC9327Mm1.m4797d(d27, d12, d15, AbstractC9327Mm1.m4797d(d24, d10, d15, (AbstractC9327Mm1.m4797d(d19, d9, d15, AbstractC9327Mm1.m4797d(d26, d12, d14, (AbstractC9327Mm1.m4797d(d23, d11, d14, m4797d2) - ((d24 * d11) * d14)) - ((d25 * d12) * d14))) - ((d20 * d9) * d15)) - ((d23 * d10) * d15))) - ((d28 * d12) * d15)) - ((d21 * d9) * d16))) - ((d26 * d10) * d16)) - ((d27 * d11) * d16));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e6  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int m33383v(p000.LJ1 r18, p000.FH1 r19, p000.F00 r20, int r21) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC12602pe0.m33383v(LJ1, FH1, F00, int):int");
    }

    /* renamed from: w */
    public static final C8803Cu1 m33384w(C8911Eu1 c8911Eu1, QU1 qu1) {
        int i = c8911Eu1.f3799c;
        if ((i & 16) == 16) {
            C8803Cu1 c8803Cu1 = c8911Eu1.f3805i;
            AbstractC10379bz0.m10864p(c8803Cu1, "getExpandedType(...)");
            return c8803Cu1;
        }
        if ((i & 32) == 32) {
            return qu1.m6044d(c8911Eu1.f3806j);
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
    }

    /* renamed from: x */
    public static final C8803Cu1 m33385x(C8803Cu1 c8803Cu1, QU1 qu1) {
        AbstractC10379bz0.m10865q(c8803Cu1, "<this>");
        int i = c8803Cu1.f2272c;
        if ((i & 4) == 4) {
            return c8803Cu1.f2276g;
        }
        if ((i & 8) == 8) {
            return qu1.m6044d(c8803Cu1.f2277h);
        }
        return null;
    }

    /* renamed from: y */
    public static Drawable m33386y(int i, Context context) {
        return XH1.m8178b().m8181c(i, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    public static final C7473jU m33387z(AppCompatActivity appCompatActivity) {
        if (appCompatActivity instanceof InterfaceC10431cI0) {
            return ((InterfaceC10431cI0) appCompatActivity).mo4618a();
        }
        C7473jU c7473jU = C8364wN.f59684g;
        if (c7473jU != null) {
            return c7473jU;
        }
        throw new IllegalStateException("KoinApplication has not been started");
    }

    /* renamed from: W */
    public abstract void m33388W(boolean z);
}
