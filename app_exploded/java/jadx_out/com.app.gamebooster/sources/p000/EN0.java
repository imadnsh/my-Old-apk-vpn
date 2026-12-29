package p000;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EN0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EN0[] $VALUES;
    public static final CN0 Companion;
    public static final EN0 ON_ANY;
    public static final EN0 ON_CREATE;
    public static final EN0 ON_DESTROY;
    public static final EN0 ON_PAUSE;
    public static final EN0 ON_RESUME;
    public static final EN0 ON_START;
    public static final EN0 ON_STOP;

    static {
        EN0 en0 = new EN0("ON_CREATE", 0);
        ON_CREATE = en0;
        EN0 en02 = new EN0("ON_START", 1);
        ON_START = en02;
        EN0 en03 = new EN0("ON_RESUME", 2);
        ON_RESUME = en03;
        EN0 en04 = new EN0("ON_PAUSE", 3);
        ON_PAUSE = en04;
        EN0 en05 = new EN0("ON_STOP", 4);
        ON_STOP = en05;
        EN0 en06 = new EN0("ON_DESTROY", 5);
        ON_DESTROY = en06;
        EN0 en07 = new EN0("ON_ANY", 6);
        ON_ANY = en07;
        EN0[] en0Arr = {en0, en02, en03, en04, en05, en06, en07};
        $VALUES = en0Arr;
        $ENTRIES = LV1.m4405s(en0Arr);
        Companion = new CN0();
    }

    public static EN0 valueOf(String str) {
        return (EN0) Enum.valueOf(EN0.class, str);
    }

    public static EN0[] values() {
        return (EN0[]) $VALUES.clone();
    }

    /* renamed from: a */
    public final FN0 m1874a() {
        switch (DN0.f2630a[ordinal()]) {
            case 1:
            case 2:
                return FN0.f4190c;
            case 3:
            case 4:
                return FN0.f4191d;
            case 5:
                return FN0.f4192e;
            case 6:
                return FN0.f4188a;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
