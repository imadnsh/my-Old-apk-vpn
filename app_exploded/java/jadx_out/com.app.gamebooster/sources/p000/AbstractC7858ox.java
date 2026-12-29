package p000;

import com.ironsource.C5126m4;
import java.util.LinkedHashMap;
import java.util.List;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: ox */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7858ox {

    /* renamed from: a */
    public static final String f54437a = AbstractC8207tz.m34802X0(Uv2.m7484S('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);

    /* renamed from: b */
    public static final LinkedHashMap f54438b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List m7484S = Uv2.m7484S("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int m8533o = AbstractC1609YI.m8533o(0, m7484S.size() - 1, 2);
        if (m8533o >= 0) {
            int i = 0;
            while (true) {
                StringBuilder sb = new StringBuilder();
                String str = f54437a;
                sb.append(str);
                sb.append(IOUtils.DIR_SEPARATOR_UNIX);
                sb.append((String) m7484S.get(i));
                int i2 = i + 1;
                linkedHashMap.put(sb.toString(), m7484S.get(i2));
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(IOUtils.DIR_SEPARATOR_UNIX);
                linkedHashMap.put(AbstractC0804Lz.m4595l((String) m7484S.get(i), "Array", sb2), C5126m4.j.f36037d + ((String) m7484S.get(i2)));
                if (i == m8533o) {
                    break;
                } else {
                    i += 2;
                }
            }
        }
        linkedHashMap.put(f54437a + "/Unit", "V");
        m33101a(linkedHashMap, "Any", "java/lang/Object");
        m33101a(linkedHashMap, "Nothing", "java/lang/Void");
        m33101a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : Uv2.m7484S("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            m33101a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : Uv2.m7484S("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            m33101a(linkedHashMap, AbstractC8323vk.m35202m("collections/", str3), "java/util/" + str3);
            m33101a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        m33101a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        m33101a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        m33101a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        m33101a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i3 = 0; i3 < 23; i3++) {
            String m4805l = AbstractC9327Mm1.m4805l(i3, "Function");
            StringBuilder sb3 = new StringBuilder();
            String str4 = f54437a;
            sb3.append(str4);
            sb3.append("/jvm/functions/Function");
            sb3.append(i3);
            m33101a(linkedHashMap, m4805l, sb3.toString());
            m33101a(linkedHashMap, "reflect/KFunction" + i3, str4 + "/reflect/KFunction");
        }
        for (String str5 : Uv2.m7484S("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            m33101a(linkedHashMap, AbstractC0804Lz.m4593j(str5, ".Companion"), AbstractC8432xM.m35722h(new StringBuilder(), f54437a, "/jvm/internal/", str5, "CompanionObject"));
        }
        f54438b = linkedHashMap;
    }

    /* renamed from: a */
    public static final void m33101a(LinkedHashMap linkedHashMap, String str, String str2) {
        linkedHashMap.put(f54437a + IOUtils.DIR_SEPARATOR_UNIX + str, "L" + str2 + ';');
    }

    /* renamed from: b */
    public static final String m33102b(String str) {
        AbstractC10379bz0.m10865q(str, "classId");
        String str2 = (String) f54438b.get(str);
        if (str2 != null) {
            return str2;
        }
        return "L" + E12.m1731r0(str, FilenameUtils.EXTENSION_SEPARATOR, '$') + ';';
    }
}
