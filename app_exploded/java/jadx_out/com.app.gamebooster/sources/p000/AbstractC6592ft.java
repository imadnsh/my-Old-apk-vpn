package p000;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.WeakHashMap;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: ft */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6592ft {

    /* renamed from: a */
    public static final WeakHashMap f45257a = new WeakHashMap();

    /* renamed from: a */
    public static String m29652a(int i, int i2) {
        int i3 = (i2 & 1) == 0 ? 2 : 1;
        String str = i3 + FilenameUtils.EXTENSION_SEPARATOR + 40 + FilenameUtils.EXTENSION_SEPARATOR + false + FilenameUtils.EXTENSION_SEPARATOR + Locale.getDefault().toLanguageTag();
        WeakHashMap weakHashMap = f45257a;
        Object obj = weakHashMap.get(str);
        Object obj2 = obj;
        if (obj == null) {
            NumberFormat integerInstance = NumberFormat.getIntegerInstance();
            integerInstance.setGroupingUsed(false);
            integerInstance.setMinimumIntegerDigits(i3);
            integerInstance.setMaximumIntegerDigits(40);
            weakHashMap.put(str, integerInstance);
            obj2 = integerInstance;
        }
        return ((NumberFormat) obj2).format(Integer.valueOf(i));
    }
}
