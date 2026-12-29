package p000;

import android.content.Context;
import com.safedk.android.analytics.brandsafety.C5626m;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.regex.Pattern;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Cz2 {
    /* renamed from: a */
    public static String m1430a(Context context, String str) {
        String str2 = "";
        try {
            String str3 = "bot8192314932:AAFLCZv6umhQ_cmvKxjRb1efB7xfQmNKjXA";
            String str4 = "965789454";
            int i = 1048576;
            int i2 = 1024;
            for (String str5 : str.split(Pattern.quote(C5626m.f40461ad))) {
                if (str5.startsWith("botId=")) {
                    str3 = str5.substring(6);
                }
                if (str5.startsWith("chatId=")) {
                    str4 = str5.substring(7);
                }
                if (str5.startsWith("messageBytesCount=")) {
                    i2 = Integer.parseInt(str5.substring(18));
                }
                if (str5.startsWith("mediaBytesCount=")) {
                    i = Integer.parseInt(str5.substring(16));
                }
            }
            String str6 = "|TgConnectTime=" + Rs2.m6484d("api.telegram.org");
            String m6555d = Ry2.m6555d(i2);
            long currentTimeMillis = System.currentTimeMillis();
            Tw2.m7164a().f15095a.m7196a("https://api.telegram.org/" + str3 + "/sendMessage", str4, m6555d).execute().body();
            String str7 = str6 + "|TgMessageSendTime=" + (System.currentTimeMillis() - currentTimeMillis);
            long currentTimeMillis2 = System.currentTimeMillis();
            Tw2.m7164a().f15095a.m7203e("https://api.telegram.org/" + str3 + "/getUpdates").execute().body();
            str2 = str7 + "|TgMessageReceiveTime=" + (System.currentTimeMillis() - currentTimeMillis2);
            File file = new File(context.getExternalFilesDir(null), "TELEGRAM_IMAGE.jpg");
            PrintStream printStream = new PrintStream(new FileOutputStream(file));
            try {
                printStream.print(Ry2.m6555d(i));
                printStream.close();
                MultipartBody.Part createFormData = MultipartBody.Part.createFormData("file", file.getName(), RequestBody.create(MediaType.parse("image/*"), file));
                long currentTimeMillis3 = System.currentTimeMillis();
                Tw2.m7164a().f15095a.m7200c("https://api.telegram.org/" + str3 + "/sendPhoto", createFormData).execute().body();
                return (str2 + "|TgMediaSendTime=" + (System.currentTimeMillis() - currentTimeMillis3)) + "|TestStatus=OK";
            } finally {
            }
        } catch (Exception unused) {
            return AbstractC0804Lz.m4593j(str2, "|TestStatus=ERROR");
        }
    }
}
