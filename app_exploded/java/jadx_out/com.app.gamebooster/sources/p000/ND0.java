package p000;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ND0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ND0[] $VALUES;
    public static final C0884a Companion;
    public static final ND0 NOT_REQUIRED;
    public static final ND0 REQUIRED;
    public static final ND0 UNKNOWN;

    /* renamed from: ND0$a */
    public static final class C0884a {
        public /* synthetic */ C0884a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static ND0 m4902a(Boolean bool) {
            if (bool == null) {
                return ND0.UNKNOWN;
            }
            if (bool.equals(Boolean.FALSE)) {
                return ND0.NOT_REQUIRED;
            }
            if (bool.equals(Boolean.TRUE)) {
                return ND0.REQUIRED;
            }
            throw new NoWhenBranchMatchedException();
        }

        private C0884a() {
        }
    }

    static {
        ND0 nd0 = new ND0("UNKNOWN", 0);
        UNKNOWN = nd0;
        ND0 nd02 = new ND0("NOT_REQUIRED", 1);
        NOT_REQUIRED = nd02;
        ND0 nd03 = new ND0("REQUIRED", 2);
        REQUIRED = nd03;
        ND0[] nd0Arr = {nd0, nd02, nd03};
        $VALUES = nd0Arr;
        $ENTRIES = LV1.m4405s(nd0Arr);
        Companion = new C0884a(null);
    }

    private ND0(String str, int i) {
    }

    public static ND0 valueOf(String str) {
        return (ND0) Enum.valueOf(ND0.class, str);
    }

    public static ND0[] values() {
        return (ND0[]) $VALUES.clone();
    }
}
