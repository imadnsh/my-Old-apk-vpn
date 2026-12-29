package p000;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Bs2 {

    /* renamed from: a */
    public static final Pattern f1361a = Pattern.compile("^NOTE([ \t].*)?$");

    /* renamed from: a */
    public static float m889a(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* renamed from: b */
    public static long m890b(String str) {
        String[] splitAtFirst = Util.splitAtFirst(str, "\\.");
        long j = 0;
        for (String str2 : Util.split(splitAtFirst[0], ":")) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (splitAtFirst.length == 2) {
            j2 += Long.parseLong(splitAtFirst[1]);
        }
        return j2 * 1000;
    }

    /* renamed from: c */
    public static void m891c(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        String readLine = parsableByteArray.readLine();
        if (readLine == null || !readLine.startsWith("WEBVTT")) {
            parsableByteArray.setPosition(position);
            throw ParserException.createForMalformedContainer("Expected WEBVTT. Got " + parsableByteArray.readLine(), null);
        }
    }
}
