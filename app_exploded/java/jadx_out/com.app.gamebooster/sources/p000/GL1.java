package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.common.C1848C;
import com.adjust.sdk.Constants;
import com.google.android.gms.internal.playcore_hsdp.zzg;
import com.google.android.play.core.hsdp.service.HsdpShimActivity;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GL1 implements InterfaceC13112sl0 {

    /* renamed from: a */
    public boolean f4902a;

    /* renamed from: b */
    public boolean f4903b;

    /* renamed from: c */
    public boolean f4904c;

    /* renamed from: d */
    public final Object f4905d;

    /* renamed from: e */
    public final Object f4906e;

    /* renamed from: f */
    public final Object f4907f;

    /* renamed from: g */
    public final Object f4908g;

    /* renamed from: h */
    public Object f4909h;

    public GL1(Context context, zzg zzgVar, zzg zzgVar2, boolean z, boolean z2, boolean z3) {
        boolean z4 = false;
        if (z3 && (context instanceof Activity)) {
            z4 = true;
        }
        C12555pI1 c12555pI1 = context instanceof Activity ? new C12555pI1((Activity) context) : null;
        this.f4909h = null;
        this.f4905d = context;
        this.f4906e = zzgVar;
        this.f4907f = zzgVar2;
        this.f4902a = z;
        this.f4903b = z2;
        this.f4904c = z4;
        this.f4908g = c12555pI1;
    }

    /* renamed from: f */
    public static void m2555f(String str, InterfaceC12786ql0 interfaceC12786ql0, Map map, RB2 rb2, Activity activity) {
        int m32555b = AbstractC12163mv2.m32555b(activity, activity.getResources().getConfiguration().screenWidthDp);
        int m32556c = AbstractC12163mv2.m32556c(activity);
        C12214nC2 c12214nC2 = (C12214nC2) rb2;
        Activity activity2 = c12214nC2.f53027b;
        String packageName = activity2.getPackageName();
        IBinder windowToken = activity2.getWindow().getDecorView().getWindowToken();
        if (windowToken == null) {
            throw new IllegalStateException("Window token is null, cannot open HPOA service.");
        }
        BinderC11399iC2 binderC11399iC2 = new BinderC11399iC2(c12214nC2, str, packageName, windowToken, m32555b, m32556c, interfaceC12786ql0, map);
        GB2 gb2 = c12214nC2.f53026a;
        if (gb2 == null) {
            AbstractC6925S.m30751h("HpoaClientImpl", "HPOA service is not available");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(RemoteConfigConstants.RequestFieldKey.APP_ID, str);
        bundle.putString("callerId", packageName);
        bundle.putBinder("windowToken", windowToken);
        gb2.m2505a(new RunnableC8478y4(c12214nC2, bundle, binderC11399iC2, false, 10));
    }

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m2556xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* renamed from: a */
    public void m2557a(String str) {
        C13029sB2 c13029sB2 = (C13029sB2) ((InterfaceC12706qC2) ((zzg) this.f4907f).zza());
        if (((C13844xB2) c13029sB2.f56794c.get(str)) == null) {
            AbstractC6925S.m30769z("HsdpClientImpl", "No active overlay for target package: " + str + ". Please call show() first.");
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("callingPackage", c13029sB2.f56792a.getPackageName());
            bundle.putString("targetPackage", str);
            bundle.putString("sdkVersion", "2.0.0");
            bundle.putLong("requestTimestampMs", SystemClock.elapsedRealtime());
            c13029sB2.f56793b.m2505a(new RunnableC11357hy2(14, c13029sB2, bundle));
        }
        m2560d();
    }

    /* renamed from: b */
    public void m2558b(String str, String str2, InterfaceC12786ql0 interfaceC12786ql0, Map map, boolean z) {
        zzg zzgVar = (zzg) this.f4906e;
        Context context = (Context) this.f4905d;
        Intent m8275d = Xo2.m8275d(str, str2, context.getPackageName(), map);
        if (!this.f4903b) {
            Activity activity = (Activity) context;
            if (((C12555pI1) this.f4908g) == null) {
                throw new IllegalStateException("hsdpLoadingPanel cannot be null when using activity-based HSDP.");
            }
            m8275d.addFlags(C1848C.BUFFER_FLAG_LAST_SAMPLE);
            m8275d.addFlags(262144);
            if (activity.getPackageManager().resolveActivity(m8275d, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) != null) {
                m2561e();
                Log.i("HsdpDeepLinkServiceImpl", "HSDP Activity found.");
                m2556xcc933c3a(activity, m8275d, 0);
                interfaceC12786ql0.onDeepLinkStarted();
                m2555f(str, interfaceC12786ql0, map, (RB2) zzgVar.zza(), activity);
                return;
            }
            if (!this.f4902a) {
                m2556xcc933c3a(activity, Xo2.m8274c(str, str2, map), 0);
                return;
            } else {
                Log.i("HsdpDeepLinkServiceImpl", "HSDP Activity not found. Ignoring error and still showing HPOA affordance.");
                m2555f(str, interfaceC12786ql0, map, (RB2) zzgVar.zza(), activity);
                return;
            }
        }
        Uri data = m8275d.getData();
        if (data == null) {
            Bundle bundle = new Bundle();
            bundle.putString("errorMessage", "Deeplink URL is null.");
            interfaceC12786ql0.onError(bundle);
            return;
        }
        String uri = data.toString();
        if (context instanceof Activity) {
            zzg zzgVar2 = (zzg) this.f4907f;
            Activity activity2 = (Activity) context;
            InterfaceC10094aC2 interfaceC10094aC2 = (InterfaceC10094aC2) ((C13029sB2) ((InterfaceC12706qC2) zzgVar2.zza())).f56793b.f4834k;
            if (interfaceC10094aC2 == null || !interfaceC10094aC2.asBinder().isBinderAlive()) {
                m2561e();
            }
            ((C13029sB2) ((InterfaceC12706qC2) zzgVar2.zza())).m34138a(str, uri, activity2.getWindow().getDecorView().getWindowToken(), AbstractC12163mv2.m32555b(activity2, activity2.getResources().getConfiguration().screenWidthDp), AbstractC12163mv2.m32556c(activity2), z, !this.f4904c ? new C13355uB2(this, interfaceC12786ql0, activity2, str, str2, map) : new C13681wB2(this, interfaceC12786ql0, activity2, str, str2, map));
            return;
        }
        Intent intent = new Intent(context, (Class<?>) HsdpShimActivity.class);
        intent.putExtra("target_package_name", str);
        intent.putExtra(Constants.REFERRER, str2);
        intent.putExtra("auto_trigger", z);
        intent.putExtra("deeplink_url", uri);
        if (map != null) {
            Bundle bundle2 = new Bundle();
            for (Map.Entry entry : map.entrySet()) {
                bundle2.putString((String) entry.getKey(), (String) entry.getValue());
            }
            intent.putExtra("extra_query_params_bundle", bundle2);
        }
        intent.addFlags(262144);
        intent.addFlags(268435456);
        Log.i("HsdpDeepLinkServiceImpl", "Starting HSDP Shim Activity.");
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    /* renamed from: c */
    public void m2559c() {
        HL1 hl1 = (HL1) this.f4905d;
        if (((ZN0) hl1.getLifecycle()).f19234d != FN0.f4189b) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f4902a) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        ((C6552fG) this.f4906e).invoke();
        hl1.getLifecycle().mo3078a(new C1726a3(this, 1));
        this.f4902a = true;
    }

    /* renamed from: d */
    public void m2560d() {
        if (this.f4904c) {
            Context context = (Context) this.f4905d;
            C12555pI1 c12555pI1 = (C12555pI1) this.f4908g;
            Activity activity = (Activity) context;
            if (c12555pI1 == null) {
                throw new IllegalStateException("hsdpLoadingPanel cannot be null when loading panel is enabled.");
            }
            c12555pI1.m33209u();
            if (((C13192tB2) this.f4909h) != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks((C13192tB2) this.f4909h);
                this.f4909h = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02b4  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m2561e() {
        /*
            Method dump skipped, instructions count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.GL1.m2561e():void");
    }

    public GL1(HL1 hl1, C6552fG c6552fG) {
        this.f4905d = hl1;
        this.f4906e = c6552fG;
        this.f4907f = new C10737e91();
        this.f4908g = new LinkedHashMap();
        this.f4904c = true;
    }
}
