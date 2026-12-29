package com.ironsource;

import android.net.Uri;
import android.util.Pair;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.s8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5291s8 {

    /* renamed from: a */
    private static final String f37260a = "POST";

    /* renamed from: b */
    private static final String f37261b = "GET";

    /* renamed from: c */
    private static final String f37262c = "ISHttpService";

    /* renamed from: com.ironsource.s8$a */
    public static class a {

        /* renamed from: h */
        private static final int f37263h = 15000;

        /* renamed from: i */
        private static final int f37264i = 15000;

        /* renamed from: j */
        private static final String f37265j = "UTF-8";

        /* renamed from: a */
        final String f37266a;

        /* renamed from: b */
        final String f37267b;

        /* renamed from: c */
        final String f37268c;

        /* renamed from: d */
        final int f37269d;

        /* renamed from: e */
        final int f37270e;

        /* renamed from: f */
        final String f37271f;

        /* renamed from: g */
        ArrayList<Pair<String, String>> f37272g;

        /* renamed from: com.ironsource.s8$a$a, reason: collision with other inner class name */
        public static class C8641a {

            /* renamed from: b */
            String f37274b;

            /* renamed from: d */
            String f37276d;

            /* renamed from: a */
            List<Pair<String, String>> f37273a = new ArrayList();

            /* renamed from: c */
            String f37275c = "POST";

            /* renamed from: e */
            int f37277e = 15000;

            /* renamed from: f */
            int f37278f = 15000;

            /* renamed from: g */
            String f37279g = "UTF-8";

            /* renamed from: a */
            public C8641a m23695a(String str) {
                this.f37276d = str;
                return this;
            }

            /* renamed from: b */
            public C8641a m23699b(String str) {
                this.f37279g = str;
                return this;
            }

            /* renamed from: c */
            public C8641a m23700c(String str) {
                this.f37274b = str;
                return this;
            }

            /* renamed from: d */
            public C8641a m23701d(String str) {
                this.f37275c = str;
                return this;
            }

            /* renamed from: a */
            public C8641a m23693a(int i) {
                this.f37277e = i;
                return this;
            }

            /* renamed from: b */
            public C8641a m23698b(int i) {
                this.f37278f = i;
                return this;
            }

            /* renamed from: a */
            public C8641a m23694a(Pair<String, String> pair) {
                this.f37273a.add(pair);
                return this;
            }

            /* renamed from: a */
            public C8641a m23696a(List<Pair<String, String>> list) {
                this.f37273a.addAll(list);
                return this;
            }

            /* renamed from: a */
            public a m23697a() {
                return new a(this);
            }
        }

        public a(C8641a c8641a) {
            this.f37266a = c8641a.f37274b;
            this.f37267b = c8641a.f37275c;
            this.f37268c = c8641a.f37276d;
            this.f37272g = new ArrayList<>(c8641a.f37273a);
            this.f37269d = c8641a.f37277e;
            this.f37270e = c8641a.f37278f;
            this.f37271f = c8641a.f37279g;
        }

        /* renamed from: a */
        public boolean m23692a() {
            return "POST".equals(this.f37267b);
        }
    }

    /* renamed from: a */
    public static C5038he m23684a(String str, String str2, List<Pair<String, String>> list) throws Exception {
        Uri build = Uri.parse(str).buildUpon().encodedQuery(str2).build();
        a.C8641a c8641a = new a.C8641a();
        c8641a.m23700c(build.toString()).m23695a(str2).m23701d("GET").m23696a(list);
        return m23690b(c8641a.m23697a());
    }

    /* renamed from: b */
    public static C5038he m23691b(String str, String str2, List<Pair<String, String>> list) throws Exception {
        a.C8641a c8641a = new a.C8641a();
        c8641a.m23700c(str).m23695a(str2).m23701d("POST").m23696a(list);
        return m23690b(c8641a.m23697a());
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:183)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:242)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0067: MOVE (r8 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:46:0x0067 */
    /* renamed from: b */
    public static com.ironsource.C5038he m23690b(com.ironsource.C5291s8.a r9) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C5291s8.m23690b(com.ironsource.s8$a):com.ironsource.he");
    }

    /* renamed from: a */
    private static void m23686a(HttpURLConnection httpURLConnection, a aVar) throws Exception {
        if (aVar.m23692a()) {
            byte[] bytes = aVar.f37268c.getBytes(aVar.f37271f);
            httpURLConnection.setRequestProperty("Content-Length", Integer.toString(bytes.length));
            m23688a(httpURLConnection, bytes);
        }
    }

    /* renamed from: a */
    private static void m23687a(HttpURLConnection httpURLConnection, List<Pair<String, String>> list) throws ProtocolException {
        for (Pair<String, String> pair : list) {
            httpURLConnection.setRequestProperty((String) pair.first, (String) pair.second);
        }
    }

    /* renamed from: a */
    private static void m23688a(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        httpURLConnection.setDoOutput(true);
        DataOutputStream dataOutputStream = new DataOutputStream(IronSourceNetworkBridge.urlConnectionGetOutputStream(httpURLConnection));
        try {
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
        } finally {
            dataOutputStream.close();
        }
    }

    /* renamed from: a */
    private static boolean m23689a(String str, String str2) {
        return (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) ? false : true;
    }

    /* renamed from: a */
    private static HttpURLConnection m23685a(a aVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(aVar.f37266a).openConnection();
        httpURLConnection.setConnectTimeout(aVar.f37269d);
        httpURLConnection.setReadTimeout(aVar.f37270e);
        httpURLConnection.setRequestMethod(aVar.f37267b);
        return httpURLConnection;
    }
}
