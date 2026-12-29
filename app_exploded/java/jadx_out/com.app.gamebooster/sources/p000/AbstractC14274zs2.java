package p000;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.HorizontalTextInVerticalContextSpan;
import androidx.media3.common.text.RubySpan;
import androidx.media3.common.text.SpanUtil;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.vungle.ads.internal.executor.FutureC5932b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.p027io.IOUtils;

/* renamed from: zs2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC14274zs2 {

    /* renamed from: a */
    public static final Pattern f62091a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b */
    public static final Pattern f62092b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c */
    public static final Map f62093c;

    /* renamed from: d */
    public static final Map f62094d;

    static {
        HashMap hashMap = new HashMap();
        AbstractC13186t92.m34597o(255, 255, 255, hashMap, "white");
        AbstractC13186t92.m34597o(0, 255, 0, hashMap, "lime");
        AbstractC13186t92.m34597o(0, 255, 255, hashMap, "cyan");
        AbstractC13186t92.m34597o(255, 0, 0, hashMap, "red");
        AbstractC13186t92.m34597o(255, 255, 0, hashMap, "yellow");
        AbstractC13186t92.m34597o(255, 0, 255, hashMap, "magenta");
        AbstractC13186t92.m34597o(0, 0, 255, hashMap, "blue");
        AbstractC13186t92.m34597o(0, 0, 0, hashMap, "black");
        f62093c = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        AbstractC13186t92.m34597o(255, 255, 255, hashMap2, "bg_white");
        AbstractC13186t92.m34597o(0, 255, 0, hashMap2, "bg_lime");
        AbstractC13186t92.m34597o(0, 255, 255, hashMap2, "bg_cyan");
        AbstractC13186t92.m34597o(255, 0, 0, hashMap2, "bg_red");
        AbstractC13186t92.m34597o(255, 255, 0, hashMap2, "bg_yellow");
        AbstractC13186t92.m34597o(255, 0, 255, hashMap2, "bg_magenta");
        AbstractC13186t92.m34597o(0, 0, 255, hashMap2, "bg_blue");
        AbstractC13186t92.m34597o(0, 0, 0, hashMap2, "bg_black");
        f62094d = Collections.unmodifiableMap(hashMap2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static void m36360a(String str, C13787ws2 c13787ws2, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        char c;
        int i;
        int i2;
        int i3;
        int i4 = c13787ws2.f59998b;
        int length = spannableStringBuilder.length();
        String str2 = c13787ws2.f59997a;
        str2.getClass();
        int i5 = -1;
        switch (str2.hashCode()) {
            case 0:
                if (str2.equals("")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 98:
                if (str2.equals(FutureC5932b.f41786b)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 99:
                if (str2.equals("c")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 105:
                if (str2.equals("i")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case ASSET_FAILED_STATUS_CODE_VALUE:
                if (str2.equals("u")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                if (str2.equals("v")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 3314158:
                if (str2.equals("lang")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 3511770:
                if (str2.equals("ruby")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 5:
            case 6:
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(1), i4, length, 33);
                break;
            case 2:
                for (String str3 : c13787ws2.f60000d) {
                    Map map = f62093c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i4, length, 33);
                    } else {
                        Map map2 = f62094d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i4, length, 33);
                        }
                    }
                }
                break;
            case 3:
                spannableStringBuilder.setSpan(new StyleSpan(2), i4, length, 33);
                break;
            case 4:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, length, 33);
                break;
            case 7:
                int m36362c = m36362c(list2, str, c13787ws2);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, C13624vs2.f59378c);
                int i6 = c13787ws2.f59998b;
                int i7 = 0;
                int i8 = 0;
                while (i7 < arrayList.size()) {
                    if ("rt".equals(((C13624vs2) arrayList.get(i7)).f59379a.f59997a)) {
                        C13624vs2 c13624vs2 = (C13624vs2) arrayList.get(i7);
                        int m36362c2 = m36362c(list2, str, c13624vs2.f59379a);
                        if (m36362c2 == i5) {
                            m36362c2 = m36362c != i5 ? m36362c : 1;
                        }
                        int i9 = c13624vs2.f59379a.f59998b - i8;
                        int i10 = c13624vs2.f59380b - i8;
                        CharSequence subSequence = spannableStringBuilder.subSequence(i9, i10);
                        spannableStringBuilder.delete(i9, i10);
                        spannableStringBuilder.setSpan(new RubySpan(subSequence.toString(), m36362c2), i6, i9, 33);
                        i8 = subSequence.length() + i8;
                        i6 = i9;
                    }
                    i7++;
                    i5 = -1;
                }
                break;
            default:
                return;
        }
        ArrayList m36361b = m36361b(list2, str, c13787ws2);
        for (int i11 = 0; i11 < m36361b.size(); i11++) {
            C13298ts2 c13298ts2 = ((C13950xs2) m36361b.get(i11)).f60721b;
            int i12 = c13298ts2.f58051l;
            if (i12 == -1 && c13298ts2.f58052m == -1) {
                i = -1;
            } else {
                i = (c13298ts2.f58052m == 1 ? (char) 2 : (char) 0) | (i12 == 1 ? (char) 1 : (char) 0);
            }
            if (i != -1) {
                int i13 = c13298ts2.f58051l;
                if (i13 == -1 && c13298ts2.f58052m == -1) {
                    i3 = -1;
                    i2 = 1;
                } else {
                    i2 = 1;
                    i3 = (i13 == 1 ? 1 : 0) | (c13298ts2.f58052m == 1 ? 2 : 0);
                }
                SpanUtil.addOrReplaceSpan(spannableStringBuilder, new StyleSpan(i3), i4, length, 33);
            } else {
                i2 = 1;
            }
            if (c13298ts2.f58049j == i2) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i4, length, 33);
            }
            if (c13298ts2.f58050k == i2) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i4, length, 33);
            }
            if (c13298ts2.f58046g) {
                if (!c13298ts2.f58046g) {
                    throw new IllegalStateException("Font color not defined");
                }
                SpanUtil.addOrReplaceSpan(spannableStringBuilder, new ForegroundColorSpan(c13298ts2.f58045f), i4, length, 33);
            }
            if (c13298ts2.f58048i) {
                if (!c13298ts2.f58048i) {
                    throw new IllegalStateException("Background color not defined.");
                }
                SpanUtil.addOrReplaceSpan(spannableStringBuilder, new BackgroundColorSpan(c13298ts2.f58047h), i4, length, 33);
            }
            if (c13298ts2.f58044e != null) {
                SpanUtil.addOrReplaceSpan(spannableStringBuilder, new TypefaceSpan(c13298ts2.f58044e), i4, length, 33);
            }
            int i14 = c13298ts2.f58053n;
            if (i14 == 1) {
                SpanUtil.addOrReplaceSpan(spannableStringBuilder, new AbsoluteSizeSpan((int) c13298ts2.f58054o, true), i4, length, 33);
            } else if (i14 == 2) {
                SpanUtil.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(c13298ts2.f58054o), i4, length, 33);
            } else if (i14 == 3) {
                SpanUtil.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(c13298ts2.f58054o / 100.0f), i4, length, 33);
            }
            if (c13298ts2.f58056q) {
                spannableStringBuilder.setSpan(new HorizontalTextInVerticalContextSpan(), i4, length, 33);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static ArrayList m36361b(List list, String str, C13787ws2 c13787ws2) {
        int size;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            C13298ts2 c13298ts2 = (C13298ts2) list.get(i);
            String str2 = c13787ws2.f59997a;
            Set set = c13787ws2.f60000d;
            String str3 = c13787ws2.f59999c;
            if (c13298ts2.f58040a.isEmpty() && c13298ts2.f58041b.isEmpty() && c13298ts2.f58042c.isEmpty() && c13298ts2.f58043d.isEmpty()) {
                size = TextUtils.isEmpty(str2);
            } else {
                int m34761a = C13298ts2.m34761a(C13298ts2.m34761a(C13298ts2.m34761a(0, c13298ts2.f58040a, 1073741824, str), c13298ts2.f58041b, 2, str2), c13298ts2.f58043d, 4, str3);
                size = (m34761a == -1 || !set.containsAll(c13298ts2.f58042c)) ? 0 : m34761a + (c13298ts2.f58042c.size() * 4);
            }
            if (size > 0) {
                arrayList.add(new C13950xs2(size, c13298ts2));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: c */
    public static int m36362c(List list, String str, C13787ws2 c13787ws2) {
        ArrayList m36361b = m36361b(list, str, c13787ws2);
        for (int i = 0; i < m36361b.size(); i++) {
            int i2 = ((C13950xs2) m36361b.get(i)).f60721b.f58055p;
            if (i2 != -1) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public static C13461us2 m36363d(String str, Matcher matcher, ParsableByteArray parsableByteArray, ArrayList arrayList) {
        C14112ys2 c14112ys2 = new C14112ys2();
        try {
            c14112ys2.f61462a = Bs2.m890b((String) Assertions.checkNotNull(matcher.group(1)));
            c14112ys2.f61463b = Bs2.m890b((String) Assertions.checkNotNull(matcher.group(2)));
            m36364e((String) Assertions.checkNotNull(matcher.group(3)), c14112ys2);
            StringBuilder sb = new StringBuilder();
            String readLine = parsableByteArray.readLine();
            while (!TextUtils.isEmpty(readLine)) {
                if (sb.length() > 0) {
                    sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                }
                sb.append(readLine.trim());
                readLine = parsableByteArray.readLine();
            }
            c14112ys2.f61464c = m36365f(str, sb.toString(), arrayList);
            return new C13461us2(c14112ys2.m36224a().build(), c14112ys2.f61462a, c14112ys2.f61463b);
        } catch (NumberFormatException unused) {
            Log.m10132w("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x008a, code lost:
    
        if (r6.equals("center") == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ce, code lost:
    
        if (r7.equals("start") == false) goto L54;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m36364e(java.lang.String r18, p000.C14112ys2 r19) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC14274zs2.m36364e(java.lang.String, ys2):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x00ff. Please report as an issue. */
    /* renamed from: f */
    public static SpannedString m36365f(String str, String str2, List list) {
        String substring;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            String str3 = "";
            if (i3 >= str2.length()) {
                while (!arrayDeque.isEmpty()) {
                    m36360a(str, (C13787ws2) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                m36360a(str, new C13787ws2("", 0, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            char charAt = str2.charAt(i3);
            if (charAt == '&') {
                i3++;
                int indexOf = str2.indexOf(59, i3);
                int indexOf2 = str2.indexOf(32, i3);
                if (indexOf == -1) {
                    indexOf = indexOf2;
                } else if (indexOf2 != -1) {
                    indexOf = Math.min(indexOf, indexOf2);
                }
                if (indexOf != -1) {
                    substring = str2.substring(i3, indexOf);
                    substring.getClass();
                    switch (substring) {
                        case "gt":
                            spannableStringBuilder.append('>');
                            break;
                        case "lt":
                            spannableStringBuilder.append('<');
                            break;
                        case "amp":
                            spannableStringBuilder.append('&');
                            break;
                        case "nbsp":
                            spannableStringBuilder.append(' ');
                            break;
                        default:
                            Log.m10132w("WebvttCueParser", "ignoring unsupported entity: '&" + substring + ";'");
                            break;
                    }
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i3 = indexOf + 1;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            } else if (charAt != '<') {
                spannableStringBuilder.append(charAt);
                i3++;
            } else {
                int i4 = i3 + 1;
                if (i4 < str2.length()) {
                    int i5 = str2.charAt(i4) == '/' ? 1 : i2;
                    int indexOf3 = str2.indexOf(62, i4);
                    i4 = indexOf3 == -1 ? str2.length() : indexOf3 + 1;
                    int i6 = i4 - 2;
                    int i7 = str2.charAt(i6) == '/' ? 1 : i2;
                    int i8 = i3 + (i5 != 0 ? 2 : 1);
                    if (i7 == 0) {
                        i6 = i4 - 1;
                    }
                    String substring2 = str2.substring(i8, i6);
                    if (!substring2.trim().isEmpty()) {
                        String trim = substring2.trim();
                        Assertions.checkArgument(!trim.isEmpty());
                        String str4 = Util.splitAtFirst(trim, "[ \\.]")[i2];
                        str4.getClass();
                        switch (str4.hashCode()) {
                            case 98:
                                if (str4.equals(FutureC5932b.f41786b)) {
                                    i = i2;
                                    break;
                                }
                                i = -1;
                                break;
                            case 99:
                                if (str4.equals("c")) {
                                    i = 1;
                                    break;
                                }
                                i = -1;
                                break;
                            case 105:
                                if (str4.equals("i")) {
                                    i = 2;
                                    break;
                                }
                                i = -1;
                                break;
                            case ASSET_FAILED_STATUS_CODE_VALUE:
                                if (str4.equals("u")) {
                                    i = 3;
                                    break;
                                }
                                i = -1;
                                break;
                            case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                                if (str4.equals("v")) {
                                    i = 4;
                                    break;
                                }
                                i = -1;
                                break;
                            case 3650:
                                if (str4.equals("rt")) {
                                    i = 5;
                                    break;
                                }
                                i = -1;
                                break;
                            case 3314158:
                                if (str4.equals("lang")) {
                                    i = 6;
                                    break;
                                }
                                i = -1;
                                break;
                            case 3511770:
                                if (str4.equals("ruby")) {
                                    i = 7;
                                    break;
                                }
                                i = -1;
                                break;
                            default:
                                i = -1;
                                break;
                        }
                        switch (i) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                if (i5 != 0) {
                                    while (!arrayDeque.isEmpty()) {
                                        C13787ws2 c13787ws2 = (C13787ws2) arrayDeque.pop();
                                        m36360a(str, c13787ws2, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new C13624vs2(c13787ws2, spannableStringBuilder.length()));
                                        }
                                        if (c13787ws2.f59997a.equals(str4)) {
                                            break;
                                        }
                                    }
                                    break;
                                } else if (i7 == 0) {
                                    int length = spannableStringBuilder.length();
                                    String trim2 = substring2.trim();
                                    Assertions.checkArgument(!trim2.isEmpty());
                                    int indexOf4 = trim2.indexOf(" ");
                                    if (indexOf4 != -1) {
                                        str3 = trim2.substring(indexOf4).trim();
                                        trim2 = trim2.substring(i2, indexOf4);
                                    }
                                    String[] split = Util.split(trim2, "\\.");
                                    String str5 = split[i2];
                                    HashSet hashSet = new HashSet();
                                    for (int i9 = 1; i9 < split.length; i9++) {
                                        hashSet.add(split[i9]);
                                    }
                                    arrayDeque.push(new C13787ws2(str5, length, str3, hashSet));
                                    break;
                                }
                                break;
                        }
                    }
                    i3 = i4;
                }
                i3 = i4;
            }
            i2 = 0;
        }
    }

    /* renamed from: g */
    public static void m36366g(String str, C14112ys2 c14112ys2) {
        String substring;
        int i;
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            substring = str.substring(indexOf + 1);
            substring.getClass();
            i = 2;
            switch (substring) {
                case "center":
                case "middle":
                    i = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i = 0;
                    break;
                default:
                    Log.m10132w("WebvttCueParser", "Invalid anchor value: ".concat(substring));
                    i = Integer.MIN_VALUE;
                    break;
            }
            c14112ys2.f61468g = i;
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            c14112ys2.f61466e = Bs2.m889a(str);
            c14112ys2.f61467f = 0;
        } else {
            c14112ys2.f61466e = Integer.parseInt(str);
            c14112ys2.f61467f = 1;
        }
    }
}
