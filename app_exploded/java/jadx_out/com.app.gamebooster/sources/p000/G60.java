package p000;

import java.lang.reflect.Field;
import java.util.Locale;
import org.apache.commons.p027io.FilenameUtils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class G60 implements H60 {

    /* renamed from: a */
    public static final C14152z60 f4777a;

    /* renamed from: b */
    public static final D60 f4778b;

    /* renamed from: c */
    public static final /* synthetic */ G60[] f4779c;

    static {
        C14152z60 c14152z60 = new C14152z60();
        f4777a = c14152z60;
        G60 g60 = new G60() { // from class: A60
            @Override // p000.H60
            public final String translateName(Field field) {
                return G60.m2490b(field.getName());
            }
        };
        G60 g602 = new G60() { // from class: B60
            @Override // p000.H60
            public final String translateName(Field field) {
                return G60.m2490b(G60.m2489a(field.getName(), ' '));
            }
        };
        G60 g603 = new G60() { // from class: C60
            @Override // p000.H60
            public final String translateName(Field field) {
                return G60.m2489a(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        D60 d60 = new D60();
        f4778b = d60;
        f4779c = new G60[]{c14152z60, g60, g602, g603, d60, new G60() { // from class: E60
            @Override // p000.H60
            public final String translateName(Field field) {
                return G60.m2489a(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        }, new G60() { // from class: F60
            @Override // p000.H60
            public final String translateName(Field field) {
                return G60.m2489a(field.getName(), FilenameUtils.EXTENSION_SEPARATOR).toLowerCase(Locale.ENGLISH);
            }
        }};
    }

    /* renamed from: a */
    public static String m2489a(String str, char c) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(c);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static String m2490b(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char charAt = str.charAt(i);
            if (!Character.isLetter(charAt)) {
                i++;
            } else if (!Character.isUpperCase(charAt)) {
                char upperCase = Character.toUpperCase(charAt);
                if (i == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i) + upperCase + str.substring(i + 1);
            }
        }
        return str;
    }

    public static G60 valueOf(String str) {
        return (G60) Enum.valueOf(G60.class, str);
    }

    public static G60[] values() {
        return (G60[]) f4779c.clone();
    }
}
