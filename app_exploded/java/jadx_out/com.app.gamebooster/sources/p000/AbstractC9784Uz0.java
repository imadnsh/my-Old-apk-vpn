package p000;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.p027io.IOUtils;

/* renamed from: Uz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC9784Uz0 {

    /* renamed from: a */
    public static final Pattern f15933a = Pattern.compile("\\b((?:seg-\\d+(?:_\\d+)?|\\d+)\\.js)");

    /* renamed from: a */
    public static final String m7548a(String str, ReadableArray readableArray) {
        String str2;
        String string;
        StringBuilder sb = new StringBuilder(str);
        sb.append(", stack:\n");
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = readableArray.getMap(i);
            if (map != null) {
                sb.append(map.getString("methodName"));
                sb.append("@");
                if (map.hasKey("file") && !map.isNull("file") && map.getType("file") == ReadableType.String && (string = map.getString("file")) != null) {
                    Matcher matcher = f15933a.matcher(string);
                    if (matcher.find()) {
                        str2 = AbstractC0804Lz.m4593j(matcher.group(1), ":");
                        sb.append(str2);
                        if (map.hasKey("lineNumber") || map.isNull("lineNumber") || map.getType("lineNumber") != ReadableType.Number) {
                            sb.append(-1);
                        } else {
                            sb.append(map.getInt("lineNumber"));
                        }
                        if (map.hasKey("column") && !map.isNull("column") && map.getType("column") == ReadableType.Number) {
                            sb.append(":");
                            sb.append(map.getInt("column"));
                        }
                        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                    }
                }
                str2 = "";
                sb.append(str2);
                if (map.hasKey("lineNumber")) {
                }
                sb.append(-1);
                if (map.hasKey("column")) {
                    sb.append(":");
                    sb.append(map.getInt("column"));
                }
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }
}
