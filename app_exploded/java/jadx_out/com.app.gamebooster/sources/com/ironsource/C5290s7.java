package com.ironsource;

import android.text.TextUtils;
import com.ironsource.InterfaceC5363u7;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.ironsource.s7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5290s7 {

    /* renamed from: a */
    private static final int f37250a = 15000;

    /* renamed from: b */
    private static final String f37251b = "GET";

    /* renamed from: c */
    private static final String f37252c = "POST";

    /* renamed from: d */
    private static final String f37253d = "UTF-8";

    /* renamed from: e */
    public static final String f37254e = "ERROR:";

    /* renamed from: f */
    private static final String f37255f = "Bad Request - 400";

    /* renamed from: g */
    private static final ExecutorService f37256g = Executors.newSingleThreadExecutor();

    /* renamed from: com.ironsource.s7$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f37257a;

        /* renamed from: b */
        final /* synthetic */ String f37258b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC5344t7 f37259c;

        public a(String str, String str2, InterfaceC5344t7 interfaceC5344t7) {
            this.f37257a = str;
            this.f37258b = str2;
            this.f37259c = interfaceC5344t7;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpURLConnection httpURLConnection;
            OutputStream outputStream = null;
            try {
                httpURLConnection = C5290s7.m23681b(this.f37257a);
                try {
                    try {
                        outputStream = IronSourceNetworkBridge.urlConnectionGetOutputStream(httpURLConnection);
                        C5290s7.m23679a(this.f37258b, outputStream);
                        int httpUrlConnectionGetResponseCode = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
                        boolean z = httpUrlConnectionGetResponseCode == 200;
                        if (!z) {
                            IronLog.INTERNAL.error("invalid response code " + httpUrlConnectionGetResponseCode + " sending request");
                        }
                        this.f37259c.mo21577a(z);
                    } catch (Exception e) {
                        e = e;
                        C3327C4.m17884d().m17887a(e);
                        IronLog.INTERNAL.error("exception while sending request " + e.getMessage());
                        this.f37259c.mo21577a(false);
                        C5290s7.m23678a(outputStream, httpURLConnection, (BufferedReader) null);
                    }
                } catch (Throwable th) {
                    th = th;
                    C5290s7.m23678a(outputStream, httpURLConnection, (BufferedReader) null);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                httpURLConnection = null;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = null;
                C5290s7.m23678a(outputStream, httpURLConnection, (BufferedReader) null);
                throw th;
            }
            C5290s7.m23678a(outputStream, httpURLConnection, (BufferedReader) null);
        }
    }

    /* renamed from: a */
    public static String m23674a(String str) throws Exception {
        return m23675a(str, (C5176p.c) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static HttpURLConnection m23681b(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setReadTimeout(f37250a);
        httpURLConnection.setConnectTimeout(f37250a);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        return httpURLConnection;
    }

    /* renamed from: a */
    public static String m23675a(String str, C5176p.c cVar) {
        HttpURLConnection httpURLConnection;
        BufferedReader bufferedReader;
        Exception e;
        BufferedReader bufferedReader2;
        Throwable th;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setReadTimeout(f37250a);
                httpURLConnection.setConnectTimeout(f37250a);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                if (IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection) == 400) {
                    if (cVar != null) {
                        cVar.mo22937a("Bad Request - 400");
                    }
                    m23678a((OutputStream) null, httpURLConnection, (BufferedReader) null);
                    return null;
                }
                bufferedReader2 = new BufferedReader(new InputStreamReader(IronSourceNetworkBridge.urlConnectionGetInputStream(httpURLConnection)));
                try {
                    String m23673a = m23673a(bufferedReader2);
                    m23678a((OutputStream) null, httpURLConnection, bufferedReader2);
                    return m23673a;
                } catch (Exception e2) {
                    e = e2;
                    try {
                        C3327C4.m17884d().m17887a(e);
                        m23678a((OutputStream) null, httpURLConnection, bufferedReader2);
                        return null;
                    } catch (Throwable th2) {
                        bufferedReader = bufferedReader2;
                        th = th2;
                        BufferedReader bufferedReader3 = bufferedReader;
                        th = th;
                        bufferedReader2 = bufferedReader3;
                        m23678a((OutputStream) null, httpURLConnection, bufferedReader2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    m23678a((OutputStream) null, httpURLConnection, bufferedReader2);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                e = e;
                bufferedReader2 = null;
                C3327C4.m17884d().m17887a(e);
                m23678a((OutputStream) null, httpURLConnection, bufferedReader2);
                return null;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
                BufferedReader bufferedReader32 = bufferedReader;
                th = th;
                bufferedReader2 = bufferedReader32;
                m23678a((OutputStream) null, httpURLConnection, bufferedReader2);
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            httpURLConnection = null;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
            bufferedReader = null;
        }
    }

    /* renamed from: a */
    public static void m23680a(String str, String str2, InterfaceC5344t7 interfaceC5344t7) {
        f37256g.submit(new a(str, str2, interfaceC5344t7));
    }

    /* renamed from: a */
    public static String m23676a(String str, String str2, C5176p.c cVar) {
        InterfaceC5363u7 m23672a = m23672a(str, str2);
        if (m23672a instanceof InterfaceC5363u7.a) {
            InterfaceC5363u7.a aVar = (InterfaceC5363u7.a) m23672a;
            if (aVar.mo24355b()) {
                return null;
            }
            cVar.mo22937a(aVar.mo24354a());
            return null;
        }
        return ((InterfaceC5363u7.b) m23672a).m24369d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* renamed from: a */
    public static InterfaceC5363u7 m23672a(String str, String str2) {
        OutputStream outputStream;
        Exception e;
        Exception e2;
        BufferedReader bufferedReader;
        ?? r1 = 0;
        r1 = 0;
        r1 = 0;
        try {
            try {
                str = m23681b(str);
                try {
                    str.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                    outputStream = IronSourceNetworkBridge.urlConnectionGetOutputStream(str);
                } catch (Exception e3) {
                    e = e3;
                    outputStream = null;
                } catch (Throwable th) {
                    th = th;
                    outputStream = null;
                }
            } catch (Throwable th2) {
                r1 = str2;
                th = th2;
            }
            try {
                m23679a(str2, outputStream);
                int httpUrlConnectionGetResponseCode = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(str);
                if (httpUrlConnectionGetResponseCode == 200) {
                    bufferedReader = new BufferedReader(new InputStreamReader(IronSourceNetworkBridge.urlConnectionGetInputStream(str)));
                    try {
                        String m23673a = m23673a(bufferedReader);
                        if (m23673a != null) {
                            InterfaceC5363u7.b bVar = new InterfaceC5363u7.b(m23673a);
                            m23678a(outputStream, (HttpURLConnection) str, bufferedReader);
                            return bVar;
                        }
                        InterfaceC5363u7.a.c cVar = new InterfaceC5363u7.a.c();
                        m23678a(outputStream, (HttpURLConnection) str, bufferedReader);
                        return cVar;
                    } catch (Exception e4) {
                        e2 = e4;
                        C3327C4.m17884d().m17887a(e2);
                        IronLog.INTERNAL.error("exception while sending request " + e2.getMessage());
                        InterfaceC5363u7.a.C8646a c8646a = new InterfaceC5363u7.a.C8646a(e2);
                        m23678a(outputStream, (HttpURLConnection) str, bufferedReader);
                        return c8646a;
                    }
                }
                InterfaceC5363u7.a.b bVar2 = new InterfaceC5363u7.a.b(httpUrlConnectionGetResponseCode, str.getResponseMessage());
                m23678a(outputStream, (HttpURLConnection) str, (BufferedReader) null);
                return bVar2;
            } catch (Exception e5) {
                e = e5;
                e2 = e;
                bufferedReader = null;
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error("exception while sending request " + e2.getMessage());
                InterfaceC5363u7.a.C8646a c8646a2 = new InterfaceC5363u7.a.C8646a(e2);
                m23678a(outputStream, (HttpURLConnection) str, bufferedReader);
                return c8646a2;
            } catch (Throwable th3) {
                th = th3;
                m23678a(outputStream, (HttpURLConnection) str, (BufferedReader) r1);
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            str = 0;
            outputStream = null;
        } catch (Throwable th4) {
            th = th4;
            str = 0;
            outputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m23679a(String str, OutputStream outputStream) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
        bufferedWriter.write(str);
        bufferedWriter.flush();
        bufferedWriter.close();
    }

    /* renamed from: a */
    private static String m23673a(BufferedReader bufferedReader) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            sb.append(readLine);
        }
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(sb2)) {
            return null;
        }
        return sb2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static void m23678a(OutputStream outputStream, HttpURLConnection httpURLConnection, BufferedReader bufferedReader) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error("exception while closing output stream " + e.getMessage());
            }
        }
        if (httpURLConnection != null) {
            IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
        }
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog.INTERNAL.error("exception while closing reader " + e2.getMessage());
            }
        }
    }
}
