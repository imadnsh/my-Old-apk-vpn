package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.SystemClock;
import androidx.media3.common.C1848C;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ῐ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC4638 {

    /* renamed from: ﾒ */
    public static final String f33631 = StringFog.decrypt("nh1+c1Mdrns=\n", "0HgKJid0wgg=\n");

    /* renamed from: ﾇ */
    public static C4413 m20926(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod(StringFog.decrypt("bwWP\n", "KEDbtTeVl1w=\n"));
            String str2 = AbstractC3929.f31263;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            String m20929 = m20929(httpURLConnection, (String) null);
            int httpUrlConnectionGetResponseCode = IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
            String responseMessage = httpURLConnection.getResponseMessage();
            if (httpUrlConnectionGetResponseCode >= 400) {
                IronSourceNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
            }
            return new C4413(m20929, httpUrlConnectionGetResponseCode, responseMessage, SystemClock.elapsedRealtime() - elapsedRealtime);
        } catch (Throwable th) {
            String str3 = f33631;
            AbstractC4050.m20627(str3, str3, StringFog.decrypt("m4dtr4ZoeniwkXauk2hueKrVbaWFPWxuqs8/\n", "3vUfwPRICR0=\n") + th.getLocalizedMessage(), th, null, false);
            return null;
        }
    }

    /* renamed from: ﾒ */
    public static String m20929(HttpURLConnection httpURLConnection, String str) {
        InputStream inputStream;
        BufferedReader bufferedReader;
        String str2 = null;
        if (str != null) {
            C3898y c3898y = C4384.f32684.f32687;
            if (c3898y == null) {
                AbstractC4050.m20620(f33631, StringFog.decrypt("BJ5AumEhhn80/3GFIDSIZD2+ZockecluMLFqhDVijWgyrX2bNWKbaCKva4UyJ8lrPq0kmSQznGgi\nq02PfA==\n", "Ud8E60FC6Q0=\n") + str);
                return null;
            }
            try {
                if (IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection) == 200) {
                    String m20930 = m20930(httpURLConnection, str, c3898y);
                    if (m20930 != null) {
                        return m20930;
                    }
                    AbstractC4050.m20620(f33631, StringFog.decrypt("FHdNhVqj9ZwxWWenH/H0iiJEcKQOuP+BYVBovRa09NRhRGynCr7+nCQWa7seqLCGMhZnoRa9sMcy\nQnuxG7ywji1EbLUeqLCMLlh6oRe09MY=\n", "QTYJ1HrRkO8=\n"));
                    return null;
                }
            } catch (IOException e) {
                String str3 = f33631;
                AbstractC4050.m20621(str3, str3, StringFog.decrypt("4cDmUxYZeruTxvpHHFdqttbG/gMfFmCy1sG5AwwEYLDUheVPGB5n/sHA9EdDVw==\n", "s6WVI3l3Cd4=\n") + e.getMessage(), false);
            }
        }
        try {
            inputStream = IronSourceNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            try {
                StringBuffer stringBuffer = new StringBuffer();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if (stringBuffer.length() > 0) {
                        stringBuffer.append('\r');
                    }
                    stringBuffer.append(readLine);
                }
                str2 = stringBuffer.toString();
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                try {
                    String str4 = f33631;
                    AbstractC4050.m20627(str4, str4, StringFog.decrypt("k71ztngjl2Wiu2i3bSOCZaW/brd5Zg==\n", "1s8B2QoD8AA=\n"), th3, null, false);
                    return str2;
                } finally {
                    m20933(inputStream);
                    m20933(bufferedReader);
                }
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            Throwable th32 = th;
            String str42 = f33631;
            AbstractC4050.m20627(str42, str42, StringFog.decrypt("k71ztngjl2Wiu2i3bSOCZaW/brd5Zg==\n", "1s8B2QoD8AA=\n"), th32, null, false);
            return str2;
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0124  */
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ironsource.adqualitysdk.sdk.p016i.C4853 m20928(java.net.HttpURLConnection r18, org.json.JSONObject r19, java.lang.String r20, com.ironsource.adqualitysdk.sdk.p016i.C3836d0 r21, android.content.Context r22) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.AbstractC4638.m20928(java.net.HttpURLConnection, org.json.JSONObject, java.lang.String, com.ironsource.adqualitysdk.sdk.i.d0, android.content.Context):com.ironsource.adqualitysdk.sdk.i.ｔ");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006d A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:3:0x0001, B:29:0x0007, B:31:0x000d, B:7:0x003e, B:8:0x0042, B:11:0x005a, B:13:0x006d, B:14:0x0070, B:27:0x0087, B:26:0x0084, B:35:0x0019, B:21:0x007e, B:10:0x0054), top: B:2:0x0001, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003e A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:3:0x0001, B:29:0x0007, B:31:0x000d, B:7:0x003e, B:8:0x0042, B:11:0x005a, B:13:0x006d, B:14:0x0070, B:27:0x0087, B:26:0x0084, B:35:0x0019, B:21:0x007e, B:10:0x0054), top: B:2:0x0001, inners: #0, #2, #3 }] */
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ironsource.adqualitysdk.sdk.p016i.C4413 m20927(org.json.JSONObject r9, java.lang.String r10, com.ironsource.adqualitysdk.sdk.p016i.C3836d0 r11, android.content.Context r12, boolean r13) {
        /*
            r1 = 0
            java.net.HttpURLConnection r2 = m20932(r10)     // Catch: java.lang.Throwable -> L12
            if (r13 == 0) goto L3a
            com.ironsource.adqualitysdk.sdk.i.ｔ r10 = m20928(r2, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L17
            if (r10 == 0) goto L3a
            byte[] r11 = r10.f34369     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L17
            java.lang.String r10 = r10.f34368     // Catch: java.lang.Throwable -> L12 java.lang.Exception -> L17
            goto L3c
        L12:
            r0 = move-exception
            r9 = r0
            r5 = r9
            goto L88
        L17:
            r0 = move-exception
            r10 = r0
            java.lang.String r11 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4638.f33631     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r12.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.String r13 = "+G6rcl3jtkvSbuhzT/qyUthk6G9Ws6RD1GytZAizt1HUbq8gVP+jS9M66A==\n"
            java.lang.String r0 = "vQDIACSTwiI=\n"
            java.lang.String r13 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r13, r0)     // Catch: java.lang.Throwable -> L12
            r12.append(r13)     // Catch: java.lang.Throwable -> L12
            java.lang.String r10 = r10.getMessage()     // Catch: java.lang.Throwable -> L12
            r12.append(r10)     // Catch: java.lang.Throwable -> L12
            java.lang.String r10 = r12.toString()     // Catch: java.lang.Throwable -> L12
            r12 = 0
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC4050.m20621(r11, r11, r10, r12)     // Catch: java.lang.Throwable -> L12
        L3a:
            r10 = r1
            r11 = r10
        L3c:
            if (r11 != 0) goto L42
            byte[] r11 = m20934(r2, r9)     // Catch: java.lang.Throwable -> L12
        L42:
            java.lang.String r9 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC3929.f31263     // Catch: java.lang.Throwable -> L12
            long r12 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L12
            r2.connect()     // Catch: java.lang.Throwable -> L12
            java.io.DataOutputStream r9 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L12
            java.io.OutputStream r0 = com.safedk.android.internal.partials.IronSourceNetworkBridge.urlConnectionGetOutputStream(r2)     // Catch: java.lang.Throwable -> L12
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L12
            r9.write(r11)     // Catch: java.lang.Throwable -> L7c
            r9.flush()     // Catch: java.lang.Throwable -> L7c
            r9.close()     // Catch: java.lang.Throwable -> L12
            java.lang.String r4 = m20929(r2, r10)     // Catch: java.lang.Throwable -> L12
            int r5 = com.safedk.android.internal.partials.IronSourceNetworkBridge.httpUrlConnectionGetResponseCode(r2)     // Catch: java.lang.Throwable -> L12
            java.lang.String r6 = r2.getResponseMessage()     // Catch: java.lang.Throwable -> L12
            r9 = 400(0x190, float:5.6E-43)
            if (r5 < r9) goto L70
            com.safedk.android.internal.partials.IronSourceNetworkBridge.httpUrlConnectionDisconnect(r2)     // Catch: java.lang.Throwable -> L12
        L70:
            com.ironsource.adqualitysdk.sdk.i.ᓹ r3 = new com.ironsource.adqualitysdk.sdk.i.ᓹ     // Catch: java.lang.Throwable -> L12
            long r9 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L12
            long r7 = r9 - r12
            r3.<init>(r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L12
            return r3
        L7c:
            r0 = move-exception
            r10 = r0
            r9.close()     // Catch: java.lang.Throwable -> L82
            goto L87
        L82:
            r0 = move-exception
            r9 = r0
            r10.addSuppressed(r9)     // Catch: java.lang.Throwable -> L12
        L87:
            throw r10     // Catch: java.lang.Throwable -> L12
        L88:
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4638.f33631
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "qbWuI6c36sqCo7UisjfpwJ+z/D6wZuzKn7PmbA==\n"
            java.lang.String r11 = "7MfcTNUXma8=\n"
            java.lang.String r10 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r10, r11)
            r9.append(r10)
            java.lang.String r10 = r5.getLocalizedMessage()
            r9.append(r10)
            java.lang.String r4 = r9.toString()
            r6 = 0
            r7 = 0
            r3 = r2
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC4050.m20627(r2, r3, r4, r5, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.AbstractC4638.m20927(org.json.JSONObject, java.lang.String, com.ironsource.adqualitysdk.sdk.i.d0, android.content.Context, boolean):com.ironsource.adqualitysdk.sdk.i.ᓹ");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] m20934(java.net.HttpURLConnection r3, org.json.JSONObject r4) {
        /*
            java.lang.String r4 = m20931(r4)
            java.lang.String r0 = "uvE6MHY=\n"
            java.lang.String r1 = "76V8HU6kwbw=\n"
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r0, r1)
            byte[] r0 = r4.getBytes(r0)
            int r4 = r4.length()
            r1 = 256(0x100, float:3.59E-43)
            if (r4 <= r1) goto L5e
            java.lang.String r4 = "95e5SKG7UdjxlrRToLxLkg==\n"
            java.lang.String r1 = "tPjXPMTVJfU=\n"
            java.lang.String r4 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r4, r1)
            java.lang.String r1 = "PrjINw==\n"
            java.lang.String r2 = "WcKhR3f8veY=\n"
            java.lang.String r1 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r1, r2)
            r3.setRequestProperty(r4, r1)
            r3 = 0
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            r4.<init>()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            java.util.zip.GZIPOutputStream r1 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            r1.write(r0)     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r1.flush()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            r1.close()     // Catch: java.lang.Throwable -> L48 java.lang.Exception -> L4a
            byte[] r3 = r4.toByteArray()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L46
            return r3
        L44:
            r4 = move-exception
            goto L56
        L46:
            r4 = move-exception
            goto L4c
        L48:
            r3 = move-exception
            goto L58
        L4a:
            r3 = move-exception
            goto L4e
        L4c:
            r1 = r3
            r3 = r4
        L4e:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L54
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L54
            throw r4     // Catch: java.lang.Throwable -> L54
        L54:
            r4 = move-exception
            r3 = r1
        L56:
            r1 = r3
            r3 = r4
        L58:
            if (r1 == 0) goto L5d
            r1.close()     // Catch: java.lang.Exception -> L5d
        L5d:
            throw r3
        L5e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.AbstractC4638.m20934(java.net.HttpURLConnection, org.json.JSONObject):byte[]");
    }

    /* renamed from: ﾒ */
    public static HttpURLConnection m20932(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(StringFog.decrypt("2+md3g==\n", "i6bOilVfKEQ=\n"));
        httpURLConnection.setRequestProperty(StringFog.decrypt("84SQrqCcG4zkko6/\n", "sOv+2sXyb6E=\n"), StringFog.decrypt("NT+Dzsh7d1E9IJ2Ny2t5S29vkMrAamVAIHKG1sc1Lg==\n", "VE/zoqEYFiU=\n"));
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout(60000);
        httpURLConnection.setReadTimeout(60000);
        return httpURLConnection;
    }

    /* renamed from: ﾒ */
    public static String m20930(HttpURLConnection httpURLConnection, String str, C3898y c3898y) {
        Throwable th;
        InputStream inputStream;
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            inputStream = IronSourceNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
            try {
                int contentLength = httpURLConnection.getContentLength();
                if (contentLength <= 0) {
                    contentLength = 65536;
                }
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(contentLength);
                try {
                    byte[] bArr = new byte[C1848C.DEFAULT_BUFFER_SEGMENT_SIZE];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, read);
                    }
                    byte[] m20581 = c3898y.m20581(byteArrayOutputStream2.toByteArray(), str);
                    if (m20581 == null) {
                        AbstractC4050.m20620(f33631, StringFog.decrypt("u8Oed91Zg1ic+6pSr1iVS4HsqUPdT4NPm/C0Q5kdiE6C7g==\n", "7oLaJv095js=\n"));
                        m20933(inputStream);
                        m20933(byteArrayOutputStream2);
                        return null;
                    }
                    String str2 = new String(m20581, StringFog.decrypt("6Xb5Ciw=\n", "vCK/JxQCtXQ=\n"));
                    m20933(inputStream);
                    m20933(byteArrayOutputStream2);
                    return str2;
                } catch (Throwable th3) {
                    th2 = th3;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        String str3 = f33631;
                        AbstractC4050.m20620(str3, StringFog.decrypt("Z18DOTYTzzhCcSkbc0HOLlFsPhhiCMUlEngmAXoEznES\n", "Mh5HaBZhqks=\n") + th2.getMessage());
                        AbstractC4050.m20627(str3, str3, StringFog.decrypt("r0mLniPAPjCeT5CfNs89MIlJgIEliTcyykmcgiGPNyaP\n", "6jv58VHgWVU=\n"), th2, null, false);
                        return null;
                    } finally {
                        m20933(inputStream);
                        m20933(byteArrayOutputStream);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                byteArrayOutputStream = null;
                String str32 = f33631;
                AbstractC4050.m20620(str32, StringFog.decrypt("Z18DOTYTzzhCcSkbc0HOLlFsPhhiCMUlEngmAXoEznES\n", "Mh5HaBZhqks=\n") + th2.getMessage());
                AbstractC4050.m20627(str32, str32, StringFog.decrypt("r0mLniPAPjCeT5CfNs89MIlJgIEliTcyykmcgiGPNyaP\n", "6jv58VHgWVU=\n"), th2, null, false);
                return null;
            }
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
        }
    }

    /* renamed from: ﾒ */
    public static void m20933(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ﾒ */
    public static String m20931(JSONObject jSONObject) {
        String str;
        String jSONObject2 = jSONObject.toString();
        String str2 = AbstractC4251.f32238;
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(AbstractC4251.f32237.getBytes(StringFog.decrypt("dfCB0Vg=\n", "IKTH/GAIIlE=\n")), mac.getAlgorithm()));
            str = AbstractC4116.m20652(mac.doFinal(jSONObject2.replaceAll(" ", "").replaceAll(IOUtils.LINE_SEPARATOR_UNIX, "").getBytes(StringFog.decrypt("JH5jYUk=\n", "cSolTHFUdXM=\n"))));
        } catch (Exception e) {
            AbstractC4050.m20618(AbstractC4251.f32238, StringFog.decrypt("7UGyFWUvZA==\n", "qDPAehcVRAo=\n") + e.getLocalizedMessage());
            str = null;
        }
        String substring = jSONObject2.substring(0, jSONObject2.lastIndexOf(125));
        StringBuilder sb = new StringBuilder();
        sb.append(substring);
        return AbstractC4697.m20998("LeM=\n", "D57WzZJ2uH4=\n", AbstractC4229.m20707("LMu75rn2Ww==\n", "AOnTlZvMeVc=\n", sb, str));
    }
}
