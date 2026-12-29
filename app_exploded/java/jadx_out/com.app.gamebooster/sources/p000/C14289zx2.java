package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.C3327C4;
import com.ironsource.C3368E9;
import com.ironsource.C3526N5;
import com.ironsource.C4957dc;
import com.ironsource.C5126m4;
import com.ironsource.EnumC3404G9;
import com.ironsource.EnumC3544O5;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.controller.ControllerActivity;
import com.ironsource.sdk.controller.InterfaceC5317k;
import com.safedk.android.utils.Logger;
import com.unity3d.ironsourceads.internal.services.InlineStoreActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import org.json.JSONObject;

/* renamed from: zx2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14289zx2 {

    /* renamed from: a */
    public final InterfaceC5317k.a f62140a;

    /* renamed from: b */
    public final InterfaceC5317k.b f62141b;

    public C14289zx2() {
        InterfaceC5317k.a aVar = new InterfaceC5317k.a();
        InterfaceC5317k.b bVar = new InterfaceC5317k.b();
        this.f62140a = aVar;
        this.f62141b = bVar;
    }

    /* renamed from: d */
    public static /* synthetic */ void m36401d(EnumC3544O5 enumC3544O5, EnumC3404G9 enumC3404G9) {
        m36402e(enumC3544O5, enumC3404G9, new LinkedHashMap());
    }

    /* renamed from: e */
    public static void m36402e(EnumC3544O5 enumC3544O5, EnumC3404G9 enumC3404G9, LinkedHashMap linkedHashMap) {
        try {
            linkedHashMap.put(IronSourceConstants.EVENTS_EXT1, "strategy:" + enumC3404G9.m18428c());
            C4957dc.f34873x.m21537d().mo20263q().mo17760a(new C3526N5(enumC3544O5, new JSONObject(AbstractC10949fW0.m29448u0(linkedHashMap))));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
        }
    }

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m36403xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* renamed from: a */
    public final AbstractC11656jp2 m36404a(Context context, C3368E9 c3368e9) {
        AbstractC10379bz0.m10865q(context, "context");
        try {
            m36401d(EnumC3544O5.f29308c7, c3368e9.m18211g());
            if (TextUtils.isEmpty(c3368e9.m18212h())) {
                m36402e(EnumC3544O5.f29326e7, c3368e9.m18211g(), AbstractC10949fW0.m29439l0(new Pair("reason", "storeUrl is empty")));
                return new C13636vw2("storeUrl is empty");
            }
            if (!(context instanceof Activity)) {
                m36402e(EnumC3544O5.f29326e7, c3368e9.m18211g(), AbstractC10949fW0.m29439l0(new Pair("reason", "context is not an Activity")));
                return new C13636vw2("context is not an Activity");
            }
            Intent m36406c = m36406c(c3368e9);
            if (m36406c.resolveActivity(context.getPackageManager()) == null) {
                m36402e(EnumC3544O5.f29326e7, c3368e9.m18211g(), AbstractC10949fW0.m29439l0(new Pair("reason", "Failed to resolve for packageManager")));
                return new C13636vw2("Failed to resolve for packageManager");
            }
            int i = AbstractC11354hx2.f46720a[c3368e9.m18211g().ordinal()];
            C13799ww2 c13799ww2 = C13799ww2.f60027c;
            if (i == 1) {
                m36403xcc933c3a((Activity) context, m36406c, 794006778);
                m36401d(EnumC3544O5.f29317d7, EnumC3404G9.f28527d);
                return c13799ww2;
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Activity activity = (Activity) context;
            Intent mo21850a = this.f62141b.mo21850a(activity);
            mo21850a.putExtra("inline_store_intent", m36406c);
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, mo21850a);
            m36401d(EnumC3544O5.f29335f7, EnumC3404G9.f28526c);
            return c13799ww2;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            String m35202m = AbstractC8323vk.m35202m("Failed to open inline store: ", e.getMessage());
            IronLog.INTERNAL.error(e.toString());
            m36402e(EnumC3544O5.f29326e7, c3368e9.m18211g(), AbstractC10949fW0.m29439l0(new Pair("reason", m35202m)));
            return new C13636vw2(m35202m);
        }
    }

    /* renamed from: b */
    public final AbstractC11656jp2 m36405b(Context context, EnumC3404G9 enumC3404G9) {
        Intent intent;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(enumC3404G9, C5126m4.f.f35843e);
        try {
            m36401d(EnumC3544O5.f29362i7, enumC3404G9);
            if (!(context instanceof Activity)) {
                m36402e(EnumC3544O5.f29380k7, enumC3404G9, AbstractC10949fW0.m29439l0(new Pair("reason", "context is not an Activity")));
                return new C13636vw2("context is not an Activity");
            }
            int i = AbstractC11354hx2.f46720a[enumC3404G9.ordinal()];
            if (i == 1) {
                intent = new Intent(context, (Class<?>) ControllerActivity.class);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                intent = new Intent(context, (Class<?>) InlineStoreActivity.class);
            }
            intent.addFlags(603979776);
            intent.putExtra("destroy_inline_store", true);
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533((Activity) context, intent);
            m36401d(EnumC3544O5.f29371j7, enumC3404G9);
            return C13799ww2.f60027c;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            String m35202m = AbstractC8323vk.m35202m("Failed to destroy inline store: ", e.getMessage());
            IronLog.INTERNAL.error(e.toString());
            m36402e(EnumC3544O5.f29380k7, enumC3404G9, AbstractC10949fW0.m29439l0(new Pair("reason", m35202m)));
            return new C13636vw2(m35202m);
        }
    }

    /* renamed from: c */
    public final Intent m36406c(C3368E9 c3368e9) {
        Intent mo21755a = this.f62140a.mo21755a();
        mo21755a.setPackage(c3368e9.m18210f());
        mo21755a.setData(Uri.parse(c3368e9.m18212h()));
        JSONObject m18209e = c3368e9.m18209e();
        if (m18209e != null) {
            Iterator<String> keys = m18209e.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = m18209e.get(next);
                if (obj instanceof String) {
                    mo21755a.putExtra(next, (String) obj);
                } else if (obj instanceof Boolean) {
                    mo21755a.putExtra(next, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Integer) {
                    mo21755a.putExtra(next, ((Number) obj).intValue());
                } else if (obj instanceof Long) {
                    mo21755a.putExtra(next, ((Number) obj).longValue());
                } else if (obj instanceof Float) {
                    mo21755a.putExtra(next, ((Number) obj).floatValue());
                } else if (obj instanceof Double) {
                    mo21755a.putExtra(next, ((Number) obj).doubleValue());
                } else {
                    mo21755a.putExtra(next, obj.toString());
                }
            }
        }
        return mo21755a;
    }
}
