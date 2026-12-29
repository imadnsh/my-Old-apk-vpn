package p000;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import androidx.work.impl.WorkDatabase;
import com.adjust.sdk.InstallReferrer;
import com.adjust.sdk.InstallReferrerReadListener;
import com.adjust.sdk.Util;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.gms.internal.playcore_hsdp.zzc;
import com.reactnativecommunity.webview.C5503a;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.UUID;

/* renamed from: Mu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC0863Mu implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f9735a;

    /* renamed from: b */
    public final /* synthetic */ Object f9736b;

    /* renamed from: c */
    public final /* synthetic */ Object f9737c;

    /* renamed from: d */
    public final /* synthetic */ Object f9738d;

    /* renamed from: e */
    public final /* synthetic */ Object f9739e;

    public /* synthetic */ RunnableC0863Mu(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.f9735a = i;
        this.f9736b = obj;
        this.f9737c = obj2;
        this.f9738d = obj3;
        this.f9739e = obj4;
    }

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m4838xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        InstallReferrerReadListener installReferrerReadListener;
        C12655pv2 m34478l;
        switch (this.f9735a) {
            case 0:
                ViewOnKeyListenerC0995Ou viewOnKeyListenerC0995Ou = (ViewOnKeyListenerC0995Ou) ((C13893xZ1) this.f9739e).f60442b;
                C13566vZ0 c13566vZ0 = (C13566vZ0) this.f9737c;
                C0929Nu c0929Nu = (C0929Nu) this.f9736b;
                if (c0929Nu != null) {
                    viewOnKeyListenerC0995Ou.f11210A = true;
                    c0929Nu.f10527b.m33300c(false);
                    viewOnKeyListenerC0995Ou.f11210A = false;
                }
                if (c13566vZ0.isEnabled() && c13566vZ0.hasSubMenu()) {
                    ((MenuC12588pZ0) this.f9738d).m33306q(c13566vZ0, null, 4);
                    return;
                }
                return;
            case 1:
                InstallReferrer installReferrer = (InstallReferrer) this.f9739e;
                try {
                    installReferrer.invokeI(this.f9736b, (Method) this.f9737c, (Object[]) this.f9738d);
                    return;
                } catch (Throwable th) {
                    installReferrerReadListener = installReferrer.referrerCallback;
                    installReferrerReadListener.onFail(Util.formatString("invoke error (%s) thrown by (%s)", th.getMessage(), th.getClass().getCanonicalName()));
                    return;
                }
            case 2:
                C12657pw1 c12657pw1 = (C12657pw1) this.f9736b;
                C12657pw1 c12657pw12 = (C12657pw1) this.f9739e;
                C5503a c5503a = c12657pw12.f55218h;
                if (c5503a == null) {
                    return;
                }
                WritableMap m25042a = c5503a.m25042a(c12657pw1, (String) this.f9737c);
                m25042a.putString("data", (String) this.f9738d);
                if (c12657pw12.f55217g == null) {
                    c12657pw12.m33450a(c12657pw1, new C13152sy1(LV1.m4350F(c12657pw1), C8699Aw1.m391a(c12657pw1), m25042a, 8, false));
                    return;
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putMap("nativeEvent", m25042a);
                writableNativeMap.putString("messagingModuleName", c12657pw12.f55216f);
                c12657pw12.f55217g.onMessage(writableNativeMap);
                return;
            case 3:
                C12812qt2.m33720i((View) this.f9736b, (C13464ut2) this.f9737c, (C12157mt2) this.f9738d);
                ((ValueAnimator) this.f9739e).start();
                return;
            case 4:
                C12246nS1 c12246nS1 = (C12246nS1) this.f9738d;
                UUID uuid = (UUID) this.f9736b;
                String uuid2 = uuid.toString();
                C13996y80 m35989h = C13996y80.m35989h();
                String str = C11674jv2.f50489c;
                StringBuilder sb = new StringBuilder("Updating progress for ");
                sb.append(uuid);
                sb.append(" (");
                C8093sJ c8093sJ = (C8093sJ) this.f9737c;
                sb.append(c8093sJ);
                sb.append(")");
                m35989h.m35991e(str, sb.toString());
                C11674jv2 c11674jv2 = (C11674jv2) this.f9739e;
                WorkDatabase workDatabase = c11674jv2.f50490a;
                WorkDatabase workDatabase2 = c11674jv2.f50490a;
                workDatabase.beginTransaction();
                try {
                    m34478l = ((C13144sv2) workDatabase2.workSpecDao()).m34478l(uuid2);
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                if (m34478l == null) {
                    throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                if (m34478l.f55188b == Vu2.f16572b) {
                    ((RQ1) workDatabase2.workProgressDao()).m6390h(new C11348hv2(uuid2, c8093sJ));
                } else {
                    C13996y80.m35989h().m35996m(str, "Ignoring setProgressAsync(...). WorkSpec (" + uuid2 + ") is not in a RUNNING state.");
                }
                c12246nS1.m32702h(null);
                workDatabase2.setTransactionSuccessful();
                return;
            case 5:
                m4838xcc933c3a((Activity) this.f9736b, Xo2.m8274c((String) this.f9737c, (String) this.f9738d, (Map) this.f9739e), 0);
                return;
            default:
                C13029sB2 c13029sB2 = (C13029sB2) this.f9736b;
                String str2 = (String) this.f9737c;
                String str3 = (String) this.f9738d;
                Bundle bundle = (Bundle) this.f9739e;
                c13029sB2.getClass();
                try {
                    InterfaceC10094aC2 interfaceC10094aC2 = (InterfaceC10094aC2) c13029sB2.f56793b.f4834k;
                    if (interfaceC10094aC2 == null) {
                        return;
                    }
                    String packageName = c13029sB2.f56792a.getPackageName();
                    BinderC12048mB2 binderC12048mB2 = c13029sB2.f56795d;
                    UB2 ub2 = (UB2) interfaceC10094aC2;
                    Parcel zza = ub2.zza();
                    zza.writeString(packageName);
                    zza.writeString(str2);
                    zza.writeString(str3);
                    zzc.zzc(zza, bundle);
                    zzc.zzd(zza, binderC12048mB2);
                    ub2.zzb(2, zza);
                    return;
                } catch (DeadObjectException e) {
                    AbstractC6925S.m30752i("HsdpClientImpl", "hsdpService is dead", e);
                    return;
                } catch (RemoteException e2) {
                    AbstractC6925S.m30752i("HsdpClientImpl", "Failed to call hsdpService.show", e2);
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC0863Mu(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f9735a = i;
        this.f9739e = obj;
        this.f9736b = obj2;
        this.f9737c = obj3;
        this.f9738d = obj4;
    }
}
