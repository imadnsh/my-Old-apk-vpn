package com.ironsource.mediationsdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.C3292A5;
import com.ironsource.C3327C4;
import com.ironsource.C3415H2;
import com.ironsource.C3451J2;
import com.ironsource.C4936ca;
import com.ironsource.C5115lf;
import com.ironsource.C5266r2;
import com.ironsource.C5285s2;
import com.ironsource.C5366ua;
import com.ironsource.InterfaceC5083k2;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5161e {

    /* renamed from: a */
    private final String f36361a = "1";

    /* renamed from: b */
    private final String f36362b = "102";

    /* renamed from: c */
    private final String f36363c = "102";

    /* renamed from: d */
    private final String f36364d = "GenericNotifications";

    /* renamed from: e */
    private C5162f f36365e;

    /* renamed from: f */
    private IronSource.EnumC5137a f36366f;

    /* renamed from: g */
    private C3451J2 f36367g;

    /* renamed from: h */
    private InterfaceC5083k2 f36368h;

    /* renamed from: i */
    private ISBannerSize f36369i;

    public C5161e(C5162f c5162f) {
        this.f36365e = c5162f;
    }

    @Deprecated
    /* renamed from: a */
    public void m22707a(Context context, Map<String, Object> map, List<String> list, C5285s2 c5285s2, int i, C5366ua c5366ua, ISBannerSize iSBannerSize) {
        this.f36369i = iSBannerSize;
        m22706a(context, map, list, c5285s2, i, c5366ua);
    }

    /* renamed from: com.ironsource.mediationsdk.e$a */
    public static class a implements Runnable {

        /* renamed from: a */
        protected InterfaceC5083k2 f36370a;

        /* renamed from: b */
        protected C5142d.a f36371b;

        /* renamed from: c */
        protected int f36372c;

        /* renamed from: d */
        protected String f36373d;

        /* renamed from: e */
        protected long f36374e;

        /* renamed from: f */
        protected int f36375f;

        /* renamed from: h */
        private int f36377h;

        /* renamed from: k */
        private final URL f36380k;

        /* renamed from: l */
        private final JSONObject f36381l;

        /* renamed from: m */
        private final boolean f36382m;

        /* renamed from: n */
        private final int f36383n;

        /* renamed from: o */
        private final long f36384o;

        /* renamed from: p */
        private final boolean f36385p;

        /* renamed from: q */
        private final boolean f36386q;

        /* renamed from: r */
        private final boolean f36387r;

        /* renamed from: i */
        protected String f36378i = "";

        /* renamed from: j */
        protected int f36379j = 0;

        /* renamed from: g */
        protected String f36376g = m22714a((Integer) null);

        public a(InterfaceC5083k2 interfaceC5083k2, URL url, JSONObject jSONObject, boolean z, C3451J2 c3451j2) {
            this.f36370a = interfaceC5083k2;
            this.f36380k = url;
            this.f36381l = jSONObject;
            this.f36382m = z;
            this.f36383n = c3451j2.m18673g();
            this.f36384o = c3451j2.m18679m();
            this.f36385p = c3451j2.m18681o();
            this.f36386q = c3451j2.m18682p();
            this.f36377h = c3451j2.m18670d();
            this.f36387r = c3451j2.m18680n();
        }

        /* renamed from: a */
        private void m22718a(long j, long j2) {
            long time = j - (new Date().getTime() - j2);
            if (time > 0) {
                SystemClock.sleep(time);
            }
        }

        /* renamed from: b */
        public boolean m22723b() {
            long time;
            IronLog ironLog;
            int httpUrlConnectionGetResponseCode;
            this.f36374e = new Date().getTime();
            try {
                this.f36377h = this.f36379j == 1015 ? 1 : this.f36377h;
                this.f36375f = 0;
                HttpURLConnection httpURLConnection = null;
                while (true) {
                    int i = this.f36375f;
                    int i2 = this.f36383n;
                    if (i >= i2) {
                        this.f36375f = i2 - 1;
                        this.f36376g = m22714a(Integer.valueOf(this.f36372c));
                        return false;
                    }
                    try {
                        time = new Date().getTime();
                        String str = "Auction Handler: auction trial " + (this.f36375f + 1) + " out of " + this.f36383n + " max trials";
                        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, str, 0);
                        IronSourceUtils.m23073i(str);
                        httpURLConnection = m22716a(this.f36380k, this.f36384o);
                        ironLog = IronLog.INTERNAL;
                        ironLog.verbose("parameters for auction url: " + this.f36380k.getQuery());
                        ironLog.verbose("parameters for auction POST data: " + this.f36381l);
                        m22719a(httpURLConnection, this.f36381l, this.f36385p);
                        httpUrlConnectionGetResponseCode = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                    } catch (SocketTimeoutException e) {
                        C3327C4.m17884d().m17887a(e);
                        if (httpURLConnection != null) {
                            IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                        }
                        this.f36372c = 1006;
                        this.f36373d = "Connection timed out";
                        IronLog.INTERNAL.error("Auction socket timeout exception " + e.getMessage());
                    } catch (Throwable th) {
                        C3327C4.m17884d().m17887a(th);
                        IronLog.INTERNAL.error("getting exception " + th);
                        if (httpURLConnection != null) {
                            IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                        }
                        this.f36372c = 1000;
                        this.f36373d = th.getMessage();
                        this.f36376g = m22714a(Integer.valueOf(this.f36372c));
                        return false;
                    }
                    if (httpUrlConnectionGetResponseCode == 200 || httpUrlConnectionGetResponseCode == 204) {
                        try {
                            m22722a(m22715a(httpURLConnection), this.f36382m, this.f36386q);
                            IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                            return true;
                        } catch (JSONException e2) {
                            C3327C4.m17884d().m17887a(e2);
                            if (e2.getMessage() != null && e2.getMessage().equalsIgnoreCase("decryption error")) {
                                this.f36372c = 1003;
                                this.f36373d = "Auction decryption error";
                            } else if (e2.getMessage() == null || !e2.getMessage().equalsIgnoreCase("decompression error")) {
                                this.f36372c = 1002;
                                this.f36373d = "Auction parsing error";
                            } else {
                                this.f36372c = 1008;
                                this.f36373d = "Auction decompression error";
                            }
                            this.f36376g = m22714a(Integer.valueOf(this.f36372c));
                            IronLog.INTERNAL.error("Auction handle response exception " + e2.getMessage());
                            IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                            return false;
                        }
                    }
                    this.f36372c = 1001;
                    String str2 = "Auction response code not valid, error code response from server - " + httpUrlConnectionGetResponseCode;
                    this.f36373d = str2;
                    ironLog.error(str2);
                    IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                    if (this.f36375f < this.f36383n - 1) {
                        m22718a(this.f36384o, time);
                    }
                    this.f36375f++;
                }
            } catch (Exception e3) {
                C3327C4.m17884d().m17887a(e3);
                this.f36372c = 1007;
                this.f36373d = e3.getMessage();
                this.f36375f = 0;
                this.f36376g = m22714a(Integer.valueOf(this.f36372c));
                IronLog.INTERNAL.error("Auction request exception " + e3.getMessage());
                return false;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean m22723b = m22723b();
            InterfaceC5083k2 interfaceC5083k2 = this.f36370a;
            if (interfaceC5083k2 == null) {
                return;
            }
            mo17876a(m22723b, interfaceC5083k2, new Date().getTime() - this.f36374e);
        }

        /* renamed from: a */
        private String m22713a() {
            if (this.f36377h == 2) {
                return C3292A5.m17585b().m17588d();
            }
            return C3292A5.m17585b().m17587c();
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x006a  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void m22719a(java.net.HttpURLConnection r8, org.json.JSONObject r9, boolean r10) throws java.lang.Exception {
            /*
                r7 = this;
                java.io.OutputStream r8 = com.safedk.android.internal.partials.IronSourceNetworkBridge.urlConnectionGetOutputStream(r8)
                java.io.OutputStreamWriter r0 = new java.io.OutputStreamWriter
                java.lang.String r1 = "UTF-8"
                r0.<init>(r8, r1)
                java.io.BufferedWriter r1 = new java.io.BufferedWriter
                r1.<init>(r0)
                int r2 = r7.f36377h
                r3 = 2
                if (r2 != r3) goto L4a
                com.ironsource.A5 r2 = com.ironsource.C3292A5.m17585b()     // Catch: org.json.JSONException -> L1e
                java.lang.String r2 = r2.m17586a()     // Catch: org.json.JSONException -> L1e
                goto L4c
            L1e:
                r2 = move-exception
                com.ironsource.C4 r4 = com.ironsource.C3327C4.m17884d()
                r4.m17887a(r2)
                java.lang.String r4 = r2.getLocalizedMessage()
                r7.f36378i = r4
                r4 = 1015(0x3f7, float:1.422E-42)
                r7.f36379j = r4
                r4 = 1
                r7.f36377h = r4
                com.ironsource.mediationsdk.logger.IronLog r4 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "get encrypted session key exception "
                r5.<init>(r6)
                java.lang.String r2 = r2.getMessage()
                r5.append(r2)
                java.lang.String r2 = r5.toString()
                r4.error(r2)
            L4a:
                java.lang.String r2 = ""
            L4c:
                java.lang.String r9 = r9.toString()
                java.lang.String r4 = r7.m22713a()
                if (r10 == 0) goto L62
                com.ironsource.mediationsdk.logger.IronLog r10 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
                java.lang.String r5 = "compressing and encrypting auction request"
                r10.verbose(r5)
                java.lang.String r9 = com.ironsource.C4936ca.m21301a(r4, r9)
                goto L66
            L62:
                java.lang.String r9 = com.ironsource.C4936ca.m21309e(r4, r9)
            L66:
                int r10 = r7.f36377h
                if (r10 != r3) goto L76
                java.lang.Object[] r9 = new java.lang.Object[]{r2, r9}
                java.lang.String r10 = "{\"sk\" : \"%1$s\", \"ct\" : \"%2$s\"}"
                java.lang.String r9 = java.lang.String.format(r10, r9)
                goto L81
            L76:
                java.lang.Object[] r9 = new java.lang.Object[]{r9}
                java.lang.String r10 = "{\"request\" : \"%1$s\"}"
                java.lang.String r9 = java.lang.String.format(r10, r9)
            L81:
                r1.write(r9)
                r1.flush()
                r1.close()
                r0.close()
                r8.close()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C5161e.a.m22719a(java.net.HttpURLConnection, org.json.JSONObject, boolean):void");
        }

        /* renamed from: a */
        private HttpURLConnection m22716a(URL url, long j) throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            httpURLConnection.setReadTimeout((int) j);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            return httpURLConnection;
        }

        /* renamed from: a */
        public JSONObject m22721a(JSONObject jSONObject, boolean z) throws JSONException {
            String str;
            String m22713a = m22713a();
            if (this.f36377h == 2) {
                str = "ct";
            } else {
                str = C5115lf.f35640n;
            }
            String string = jSONObject.getString(str);
            if (z) {
                return m22720b(m22713a, string);
            }
            return m22717a(m22713a, string);
        }

        /* renamed from: a */
        public void m22722a(String str, boolean z, boolean z2) throws JSONException {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
                if (z) {
                    jsonObjectInit = m22721a(jsonObjectInit, z2);
                }
                C5142d.a m22569a = C5142d.m22568b().m22569a(jsonObjectInit);
                this.f36371b = m22569a;
                this.f36372c = m22569a.m22589c();
                this.f36373d = this.f36371b.m22590d();
                return;
            }
            throw new JSONException("empty response");
        }

        /* renamed from: a */
        private JSONObject m22717a(String str, String str2) throws JSONException {
            String m21304b = C4936ca.m21304b(str, str2);
            if (!TextUtils.isEmpty(m21304b)) {
                return IronSourceNetworkBridge.jsonObjectInit(m21304b);
            }
            throw new JSONException("decryption error");
        }

        /* renamed from: a */
        private String m22715a(HttpURLConnection httpURLConnection) throws IOException {
            InputStreamReader inputStreamReader = new InputStreamReader(IronSourceNetworkBridge.urlConnectionGetInputStream(httpURLConnection));
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    bufferedReader.close();
                    inputStreamReader.close();
                    return sb.toString();
                }
            }
        }

        /* renamed from: b */
        private JSONObject m22720b(String str, String str2) throws JSONException {
            IronLog.INTERNAL.verbose("decrypting and decompressing auction response");
            String m21307d = C4936ca.m21307d(str, str2);
            if (m21307d != null) {
                return IronSourceNetworkBridge.jsonObjectInit(m21307d);
            }
            throw new JSONException("decompression error");
        }

        /* renamed from: a */
        public void mo17876a(boolean z, InterfaceC5083k2 interfaceC5083k2, long j) {
            if (z) {
                interfaceC5083k2.mo19015a(this.f36371b.m22594h(), this.f36371b.m22587a(), this.f36371b.m22591e(), this.f36371b.m22592f(), this.f36371b.m22588b(), this.f36375f + 1, j, this.f36379j, this.f36378i);
            } else {
                interfaceC5083k2.mo19014a(this.f36372c, this.f36373d, this.f36375f + 1, this.f36376g, j);
            }
        }

        /* renamed from: a */
        private String m22714a(Integer num) {
            return C5266r2.f37143a.m23534a(this.f36387r, num);
        }
    }

    /* renamed from: a */
    public void m22705a(Context context, C5164h c5164h, InterfaceC5083k2 interfaceC5083k2) {
        try {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(this.f36365e.mo22725a(context, c5164h, interfaceC5083k2));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("execute auction exception " + e.getMessage());
            if (interfaceC5083k2 != null) {
                interfaceC5083k2.mo19014a(1000, e.getMessage(), 0, C5266r2.f37143a.m23534a(this.f36365e.mo22726a(), 1000), 0L);
            }
        }
    }

    @Deprecated
    public C5161e(IronSource.EnumC5137a enumC5137a, C3451J2 c3451j2, InterfaceC5083k2 interfaceC5083k2) {
        this.f36366f = enumC5137a;
        this.f36367g = c3451j2;
        this.f36368h = interfaceC5083k2;
    }

    @Deprecated
    /* renamed from: a */
    public void m22706a(Context context, Map<String, Object> map, List<String> list, C5285s2 c5285s2, int i, C5366ua c5366ua) {
        C5161e c5161e;
        boolean m23071g;
        try {
            m23071g = IronSourceUtils.m23071g();
            c5161e = this;
        } catch (Exception e) {
            e = e;
            c5161e = this;
        }
        try {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(c5161e.f36368h, new URL(c5161e.f36367g.m18666a(false)), c5161e.m22704a(map, list, c5285s2, i, m23071g, c5366ua), m23071g, c5161e.f36367g));
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            C3327C4.m17884d().m17887a(exc);
            IronLog.INTERNAL.error("execute auction exception " + exc.getMessage());
            c5161e.f36368h.mo19014a(1000, exc.getMessage(), 0, C5266r2.f37143a.m23534a(c5161e.f36367g.m18680n(), 1000), 0L);
        }
    }

    /* renamed from: a */
    public void m22709a(C3415H2 c3415h2, int i, C3415H2 c3415h22, String str) {
        Iterator<String> it = c3415h2.m18507b().iterator();
        while (it.hasNext()) {
            C3415H2 c3415h23 = c3415h2;
            int i2 = i;
            String str2 = str;
            C5142d.m22568b().m22574a("reportImpression", c3415h23.m18508c(), C5142d.m22568b().m22571a(it.next(), i2, c3415h23, "", "", str2));
            i = i2;
            c3415h2 = c3415h23;
            str = str2;
        }
        C3415H2 c3415h24 = c3415h2;
        int i3 = i;
        String str3 = str;
        if (c3415h22 != null) {
            Iterator<String> it2 = c3415h22.m18507b().iterator();
            while (it2.hasNext()) {
                C5142d.m22568b().m22574a("reportImpression", "GenericNotifications", C5142d.m22568b().m22571a(it2.next(), i3, c3415h24, "", "102", str3));
            }
        }
    }

    /* renamed from: a */
    public void m22708a(C3415H2 c3415h2, int i, C3415H2 c3415h22) {
        Iterator<String> it = c3415h2.m18513h().iterator();
        while (it.hasNext()) {
            C3415H2 c3415h23 = c3415h2;
            int i2 = i;
            C5142d.m22568b().m22574a("reportLoadSuccess", c3415h23.m18508c(), C5142d.m22568b().m22571a(it.next(), i2, c3415h23, "", "", ""));
            i = i2;
            c3415h2 = c3415h23;
        }
        C3415H2 c3415h24 = c3415h2;
        int i3 = i;
        if (c3415h22 != null) {
            Iterator<String> it2 = c3415h22.m18513h().iterator();
            while (it2.hasNext()) {
                C5142d.m22568b().m22574a("reportLoadSuccess", "GenericNotifications", C5142d.m22568b().m22571a(it2.next(), i3, c3415h24, "", "102", ""));
            }
        }
    }

    /* renamed from: a */
    public void m22711a(CopyOnWriteArrayList<AbstractC5181u> copyOnWriteArrayList, ConcurrentHashMap<String, C3415H2> concurrentHashMap, int i, C3415H2 c3415h2, C3415H2 c3415h22) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<AbstractC5181u> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().mo21203c());
        }
        m22710a(arrayList, concurrentHashMap, i, c3415h2, c3415h22);
    }

    /* renamed from: a */
    public void m22710a(ArrayList<String> arrayList, ConcurrentHashMap<String, C3415H2> concurrentHashMap, int i, C3415H2 c3415h2, C3415H2 c3415h22) {
        int m18515j = c3415h22.m18515j();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!next.equals(c3415h22.m18508c())) {
                C3415H2 c3415h23 = concurrentHashMap.get(next);
                int m18515j2 = c3415h23.m18515j();
                String m18514i = c3415h23.m18514i();
                String str = m18515j2 < m18515j ? "1" : "102";
                IronLog.INTERNAL.verbose("instance=" + c3415h23.m18508c() + ", instancePriceOrder= " + m18515j2 + ", loseReasonCode=" + str + ", winnerInstance=" + c3415h22.m18508c() + ", winnerInstancePriceOrder=" + m18515j);
                Iterator<String> it2 = c3415h23.m18512g().iterator();
                while (it2.hasNext()) {
                    C5142d.m22568b().m22574a("reportAuctionLose", c3415h23.m18508c(), C5142d.m22568b().m22571a(it2.next(), i, c3415h22, m18514i, str, ""));
                }
            }
        }
        if (c3415h2 != null) {
            Iterator<String> it3 = c3415h2.m18512g().iterator();
            while (it3.hasNext()) {
                C5142d.m22568b().m22574a("reportAuctionLose", "GenericNotifications", C5142d.m22568b().m22571a(it3.next(), i, c3415h22, "", "102", ""));
            }
        }
    }

    /* renamed from: a */
    private JSONObject m22704a(Map<String, Object> map, List<String> list, C5285s2 c5285s2, int i, boolean z, C5366ua c5366ua) throws JSONException {
        C5164h c5164h = new C5164h(this.f36366f);
        c5164h.m22743a(map);
        c5164h.m22742a(list);
        c5164h.m22737a(c5285s2);
        c5164h.m22733a(i);
        c5164h.m22735a(this.f36369i);
        c5164h.m22738a(c5366ua);
        c5164h.m22747b(z);
        return C5142d.m22568b().m22573a(c5164h);
    }

    /* renamed from: a */
    public boolean m22712a() {
        return this.f36365e.mo22727b();
    }
}
