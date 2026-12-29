package p000;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.adapty.internal.utils.UtilsKt;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Public.Model.Client;
import com.speedchecker.android.sdk.Public.Model.Location;
import com.speedchecker.android.sdk.Public.Model.UserObject;
import com.speedchecker.android.sdk.Public.Model.UserObjectWrapper;
import com.speedchecker.android.sdk.Public.Server;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import retrofit2.Response;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Nx2 {
    /* renamed from: a */
    public static Server m5069a(Context context, Boolean bool) {
        Response<List<Server>> execute;
        String str = AbstractC10684dr2.m28923a(context).f60832m;
        Config m35549a = AbstractC13802wx2.m35549a(context, null);
        if (m35549a != null && m35549a.getServersUrl(context) != null) {
            str = m35549a.getServersUrl(context);
        }
        if (bool.booleanValue()) {
            str = AbstractC0804Lz.m4593j(str, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
        }
        UserObjectWrapper userObjectWrapper = new UserObjectWrapper(new UserObject(Dz2.m1692h(context).m1714x(), new Client(AbstractC10684dr2.f43665a), new Location(context)));
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, "?packageName=");
        m4816w.append(context.getPackageName());
        String sb = m4816w.toString();
        C10381bz2.m10882t().getClass();
        TelephonyManager m10876A = C10381bz2.m10876A(context);
        if (m10876A != null) {
            String networkOperator = m10876A.getNetworkOperator();
            if (networkOperator != null && !networkOperator.isEmpty()) {
                sb = AbstractC8323vk.m35212w(sb, "&mnc=", networkOperator);
            }
            StringBuilder m4816w2 = AbstractC9327Mm1.m4816w(sb, "&activeConnection=");
            m4816w2.append(Sw2.m6820E(context, m10876A));
            sb = m4816w2.toString();
        }
        try {
            execute = Tw2.m7164a().f15095a.m7195a(sb, userObjectWrapper).execute();
        } catch (Exception unused) {
        }
        if (execute.isSuccessful()) {
            return m5070b(context, execute.body());
        }
        if (execute.errorBody().string().contains("ISP mismatch")) {
            return new Server();
        }
        return null;
    }

    /* renamed from: b */
    public static Server m5070b(Context context, List list) {
        Server server;
        if (list.size() == 1) {
            server = (Server) list.get(0);
        } else {
            Iterator it = list.iterator();
            long j = 100000;
            Server server2 = null;
            while (it.hasNext()) {
                Server server3 = (Server) it.next();
                long longValue = AbstractC10684dr2.f43665a == 57 ? Rs2.m6484d(server3.Domain).longValue() : (int) Rs2.m6485e(server3.Domain, 3, 2, 2, 0.2d).min;
                if (longValue > 0 && longValue < j) {
                    j = longValue;
                    server2 = server3;
                }
            }
            server = server2;
        }
        if (!Sw2.m6824I(context)) {
            try {
                C10381bz2.m10882t().getClass();
                TelephonyManager m10876A = C10381bz2.m10876A(context);
                if (m10876A != null) {
                    server.UserISP = m10876A.getNetworkOperatorName();
                }
            } catch (Exception unused) {
            }
        }
        if (server != null && server.Domain.contains("loadingtest.com")) {
            try {
                String body = Tw2.m7164a().f15095a.m7199c(AbstractC5606d.f39678u + server.Domain + "/cdn-cgi/trace").execute().body();
                HashMap hashMap = new HashMap();
                for (String str : body.split("\\r?\\n")) {
                    String[] split = str.split("=");
                    if (split.length == 2) {
                        hashMap.put(split[0], split[1]);
                    }
                }
                String str2 = (String) hashMap.get("colo");
                String str3 = (String) hashMap.get("loc");
                if (str2 != null) {
                    server.Location.City = (String) Mw2.f9759a.get(str2);
                    if (str3 == null) {
                        str3 = (String) Mw2.f9760b.get(str2);
                    }
                    server.Location.Country = new Locale("", str3).getDisplayCountry(new Locale(UtilsKt.DEFAULT_PLACEMENT_LOCALE));
                    server.Location.CountryCode = str3;
                }
            } catch (Exception unused2) {
            }
        }
        return server;
    }

    /* renamed from: c */
    public static Response m5071c(Context context) {
        String str = AbstractC10684dr2.m28923a(context).f60832m;
        Config m35549a = AbstractC13802wx2.m35549a(context, null);
        if (m35549a != null && m35549a.getServersUrl(context) != null) {
            str = m35549a.getServersUrl(context);
        }
        UserObjectWrapper userObjectWrapper = new UserObjectWrapper(new UserObject(Dz2.m1692h(context).m1714x(), new Client(AbstractC10684dr2.f43665a), new Location(context)));
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, "?packageName=");
        m4816w.append(context.getPackageName());
        String sb = m4816w.toString();
        C10381bz2.m10882t().getClass();
        TelephonyManager m10876A = C10381bz2.m10876A(context);
        if (m10876A != null) {
            String networkOperator = m10876A.getNetworkOperator();
            if (networkOperator != null && !networkOperator.isEmpty()) {
                sb = AbstractC8323vk.m35212w(sb, "&mnc=", networkOperator);
            }
            StringBuilder m4816w2 = AbstractC9327Mm1.m4816w(sb, "&activeConnection=");
            m4816w2.append(Sw2.m6820E(context, m10876A));
            sb = m4816w2.toString();
        }
        try {
            return Tw2.m7164a().f15095a.m7195a(sb, userObjectWrapper).execute();
        } catch (Exception unused) {
            return null;
        }
    }
}
