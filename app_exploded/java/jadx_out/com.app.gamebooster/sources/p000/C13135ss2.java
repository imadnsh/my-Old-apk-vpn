package p000;

import androidx.media3.common.util.ParsableByteArray;
import java.util.regex.Pattern;

/* renamed from: ss2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13135ss2 {

    /* renamed from: c */
    public static final Pattern f57287c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: d */
    public static final Pattern f57288d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* renamed from: a */
    public final ParsableByteArray f57289a = new ParsableByteArray();

    /* renamed from: b */
    public final StringBuilder f57290b = new StringBuilder();

    /* renamed from: a */
    public static String m34450a(ParsableByteArray parsableByteArray, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int position = parsableByteArray.getPosition();
        int limit = parsableByteArray.limit();
        while (position < limit && !z) {
            char c = (char) parsableByteArray.getData()[position];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                position++;
                sb.append(c);
            }
        }
        parsableByteArray.skipBytes(position - parsableByteArray.getPosition());
        return sb.toString();
    }

    /* renamed from: b */
    public static String m34451b(ParsableByteArray parsableByteArray, StringBuilder sb) {
        m34452c(parsableByteArray);
        if (parsableByteArray.bytesLeft() == 0) {
            return null;
        }
        String m34450a = m34450a(parsableByteArray, sb);
        if (!"".equals(m34450a)) {
            return m34450a;
        }
        return "" + ((char) parsableByteArray.readUnsignedByte());
    }

    /* renamed from: c */
    public static void m34452c(ParsableByteArray parsableByteArray) {
        while (true) {
            for (boolean z = true; parsableByteArray.bytesLeft() > 0 && z; z = false) {
                char c = (char) parsableByteArray.getData()[parsableByteArray.getPosition()];
                if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
                    parsableByteArray.skipBytes(1);
                } else {
                    int position = parsableByteArray.getPosition();
                    int limit = parsableByteArray.limit();
                    byte[] data = parsableByteArray.getData();
                    int i = position + 2;
                    if (i <= limit) {
                        int i2 = position + 1;
                        if (data[position] == 47 && data[i2] == 42) {
                            while (true) {
                                int i3 = i + 1;
                                if (i3 >= limit) {
                                    break;
                                }
                                if (((char) data[i]) == '*' && ((char) data[i3]) == '/') {
                                    i += 2;
                                    limit = i;
                                } else {
                                    i = i3;
                                }
                            }
                            parsableByteArray.skipBytes(limit - parsableByteArray.getPosition());
                        }
                    }
                }
            }
            return;
        }
    }
}
