package p000;

import android.os.Build;
import java.util.HashSet;

/* renamed from: Fe */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0370Fe implements InterfaceC6614gD {

    /* renamed from: c */
    public static final HashSet f4432c = new HashSet();

    /* renamed from: a */
    public final String f4433a;

    /* renamed from: b */
    public final String f4434b;

    public AbstractC0370Fe(String str, String str2) {
        this.f4433a = str;
        this.f4434b = str2;
        f4432c.add(this);
    }

    /* renamed from: a */
    public abstract boolean mo1933a();

    /* renamed from: b */
    public boolean mo2325b() {
        HashSet hashSet = AbstractC0241De.f2795a;
        String str = this.f4434b;
        if (hashSet.contains(str)) {
            return true;
        }
        String str2 = Build.TYPE;
        if (!"eng".equals(str2) && !"userdebug".equals(str2)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(":dev");
        return hashSet.contains(sb.toString());
    }
}
