package p000;

import android.content.Context;
import androidx.media3.common.C1848C;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.speedchecker.android.sdk.Public.EDebug;
import java.io.File;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Ou2 {

    /* renamed from: a */
    public static DatagramSocket f11253a;

    /* renamed from: a */
    public static String m5430a(String str) {
        try {
            String str2 = "";
            String[] split = str.split(Pattern.quote(C5626m.f40461ad));
            long j = C1848C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
            int i = 2112;
            long j2 = 48000;
            double d = 0.7083d;
            for (String str3 : split) {
                if (str3.startsWith("host=")) {
                    str2 = str3.substring(5);
                } else if (str3.startsWith("port=")) {
                    i = Integer.parseInt(str3.substring(5));
                } else if (str3.startsWith("sampleRate=")) {
                    j2 = Long.parseLong(str3.substring(11));
                } else if (str3.startsWith("bitsPerSample=")) {
                    d = Double.parseDouble(str3.substring(14));
                } else if (str3.startsWith("callDuration=")) {
                    j = Long.parseLong(str3.substring(13));
                }
            }
            return m5431b(str2, Long.valueOf(j), Integer.valueOf(i), (int) ((d / 8.0d) * (j2 / 50)));
        } catch (Exception unused) {
            return "|ERROR";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04d4  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m5431b(java.lang.String r24, java.lang.Long r25, final java.lang.Integer r26, final int r27) {
        /*
            Method dump skipped, instructions count: 1262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Ou2.m5431b(java.lang.String, java.lang.Long, java.lang.Integer, int):java.lang.String");
    }

    /* renamed from: c */
    public static void m5432c(DatagramSocket datagramSocket) {
        try {
            DatagramPacket datagramPacket = new DatagramPacket(new byte[1024], 1024);
            datagramSocket.receive(datagramPacket);
            new String(datagramPacket.getData());
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }

    /* renamed from: d */
    public static void m5433d(DatagramSocket datagramSocket, InetAddress inetAddress, int i, String str) {
        EDebug.m27038l("VOIP::sendMessage -> " + str);
        try {
            byte[] bytes = str.getBytes();
            datagramSocket.send(new DatagramPacket(bytes, bytes.length, inetAddress, i));
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }

    /* renamed from: e */
    public static final void m5434e(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        AbstractC10379bz0.m10864p(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        if (databasePath.exists()) {
            C13996y80.m35989h().m35991e(Pu2.f12035a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            AbstractC10379bz0.m10864p(databasePath2, "context.getDatabasePath(WORK_DATABASE_NAME)");
            File file = new File(C7822oe.f54117a.m33028a(context), "androidx.work.workdb");
            String[] strArr = Pu2.f12036b;
            int m29786e0 = AbstractC11112gW0.m29786e0(strArr.length);
            if (m29786e0 < 16) {
                m29786e0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
            for (String str : strArr) {
                linkedHashMap.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
            }
            for (Map.Entry entry : AbstractC10949fW0.m29442o0(linkedHashMap, new Pair(databasePath2, file)).entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        C13996y80.m35989h().m35996m(Pu2.f12035a, "Over-writing contents of " + file3);
                    }
                    C13996y80.m35989h().m35991e(Pu2.f12035a, file2.renameTo(file3) ? "Migrated " + file2 + "to " + file3 : "Renaming " + file2 + " to " + file3 + " failed");
                }
            }
        }
    }
}
