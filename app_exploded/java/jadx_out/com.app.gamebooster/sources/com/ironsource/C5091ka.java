package com.ironsource;

import com.adjust.sdk.Constants;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* renamed from: com.ironsource.ka */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5091ka {

    /* renamed from: com.ironsource.ka$a */
    public class a extends GZIPOutputStream {

        /* renamed from: a */
        final /* synthetic */ int f35411a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(OutputStream outputStream, int i) throws IOException {
            super(outputStream);
            this.f35411a = i;
            if (i < 0 || i > 9) {
                return;
            }
            ((GZIPOutputStream) this).def.setLevel(i);
        }
    }

    /* renamed from: a */
    public static byte[] m22204a(String str, int i) throws Exception {
        byte[] bArr = new byte[0];
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
            a aVar = new a(byteArrayOutputStream, i);
            aVar.write(str.getBytes());
            aVar.close();
            bArr = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return bArr;
        } catch (OutOfMemoryError e) {
            C3327C4.m17884d().m17887a(e);
            String str2 = "Error while compressing:" + e.getMessage();
            IronLog.INTERNAL.error(str2);
            m22205b(str2);
            return bArr;
        }
    }

    /* renamed from: b */
    private static void m22205b(String str) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
            jsonObjectInit.put(IronSourceConstants.EVENTS_EXT1, str);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29192O4, jsonObjectInit));
    }

    /* renamed from: a */
    public static byte[] m22203a(String str) throws Exception {
        return m22204a(str, -1);
    }

    /* renamed from: a */
    public static String m22202a(byte[] bArr) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(gZIPInputStream, Constants.ENCODING));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    bufferedReader.close();
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return sb.toString();
                }
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("exception while decompressing " + e);
            return null;
        } catch (OutOfMemoryError e2) {
            C3327C4.m17884d().m17887a(e2);
            String str = "Error while decompressing:" + e2.getMessage();
            IronLog.INTERNAL.error(str);
            m22205b(str);
            return null;
        }
    }
}
