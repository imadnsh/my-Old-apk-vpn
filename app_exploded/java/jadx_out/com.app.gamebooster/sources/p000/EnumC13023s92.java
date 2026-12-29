package p000;

import com.adjust.sdk.Constants;
import java.util.HashMap;

/* renamed from: s92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public enum EnumC13023s92 {
    Normal(Constants.NORMAL),
    Bold("bold"),
    w100("100"),
    w200("200"),
    w300("300"),
    /* JADX INFO: Fake field, exist only in values array */
    w400("400"),
    w500("500"),
    w600("600"),
    /* JADX INFO: Fake field, exist only in values array */
    w700("700"),
    w800("800"),
    w900("900"),
    Bolder("bolder"),
    Lighter("lighter");


    /* renamed from: m */
    public static final HashMap f56749m = new HashMap();

    /* renamed from: a */
    public final String f56751a;

    static {
        for (EnumC13023s92 enumC13023s92 : values()) {
            f56749m.put(enumC13023s92.f56751a, enumC13023s92);
        }
    }

    EnumC13023s92(String str) {
        this.f56751a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f56751a;
    }
}
