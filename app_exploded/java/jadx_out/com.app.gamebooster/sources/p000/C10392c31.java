package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Buffer;
import okio.BufferedSource;

/* renamed from: c31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10392c31 {

    /* renamed from: a */
    public final BufferedSource f22243a;

    /* renamed from: b */
    public long f22244b;

    public C10392c31(BufferedSource bufferedSource, String str) {
        this.f22243a = bufferedSource;
    }

    /* renamed from: b */
    public static LinkedHashMap m10941b(Buffer buffer) {
        List list;
        Collection collection;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String readUtf8 = buffer.readUtf8();
        Pattern compile = Pattern.compile("\r\n");
        AbstractC10379bz0.m10864p(compile, "compile(...)");
        AbstractC10379bz0.m10865q(readUtf8, "input");
        AbstractC13814x12.m35610V0(0);
        Matcher matcher = compile.matcher(readUtf8);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int i = 0;
            do {
                arrayList.add(readUtf8.subSequence(i, matcher.start()).toString());
                i = matcher.end();
            } while (matcher.find());
            arrayList.add(readUtf8.subSequence(i, readUtf8.length()).toString());
            list = arrayList;
        } else {
            list = Uv2.m7483R(readUtf8.toString());
        }
        if (!list.isEmpty()) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    collection = AbstractC8207tz.m34820p1(list, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        collection = C12994s00.f56619a;
        for (String str : (String[]) collection.toArray(new String[0])) {
            int m35597I0 = AbstractC13814x12.m35597I0(str, ":", 0, false, 6);
            if (m35597I0 != -1) {
                String substring = str.substring(0, m35597I0);
                AbstractC10379bz0.m10864p(substring, "substring(...)");
                int length = substring.length() - 1;
                int i2 = 0;
                boolean z = false;
                while (i2 <= length) {
                    boolean z2 = AbstractC10379bz0.m10869u(substring.charAt(!z ? i2 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i2++;
                    } else {
                        z = true;
                    }
                }
                String obj = substring.subSequence(i2, length + 1).toString();
                String substring2 = str.substring(m35597I0 + 1);
                AbstractC10379bz0.m10864p(substring2, "substring(...)");
                int length2 = substring2.length() - 1;
                int i3 = 0;
                boolean z3 = false;
                while (i3 <= length2) {
                    boolean z4 = AbstractC10379bz0.m10869u(substring2.charAt(!z3 ? i3 : length2), 32) <= 0;
                    if (z3) {
                        if (!z4) {
                            break;
                        }
                        length2--;
                    } else if (z4) {
                        i3++;
                    } else {
                        z3 = true;
                    }
                }
                linkedHashMap.put(obj, substring2.subSequence(i3, length2 + 1).toString());
            }
        }
        return linkedHashMap;
    }

    /* renamed from: a */
    public final void m10942a(LinkedHashMap linkedHashMap, long j, boolean z, C0520Hr c0520Hr) {
        if (linkedHashMap == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f22244b > 16 || z) {
            this.f22244b = currentTimeMillis;
            long parseLong = Long.parseLong((String) linkedHashMap.getOrDefault("Content-Length", "0"));
            if ("application/javascript".equals(linkedHashMap.get("Content-Type"))) {
                long j2 = 1024;
                c0520Hr.f6013f.m3164M("Downloading", Integer.valueOf((int) (j / j2)), Integer.valueOf((int) (parseLong / j2)));
            }
        }
    }
}
