package p000;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC11672jv0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC11672jv0[] $VALUES;
    public static final C7501a Companion;
    public static final EnumC11672jv0 IAM;
    public static final EnumC11672jv0 NOTIFICATION;
    private final String nameValue;

    /* renamed from: jv0$a */
    public static final class C7501a {
        public /* synthetic */ C7501a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7501a() {
        }
    }

    static {
        EnumC11672jv0 enumC11672jv0 = new EnumC11672jv0("IAM", 0, "iam");
        IAM = enumC11672jv0;
        EnumC11672jv0 enumC11672jv02 = new EnumC11672jv0("NOTIFICATION", 1, "notification");
        NOTIFICATION = enumC11672jv02;
        EnumC11672jv0[] enumC11672jv0Arr = {enumC11672jv0, enumC11672jv02};
        $VALUES = enumC11672jv0Arr;
        $ENTRIES = LV1.m4405s(enumC11672jv0Arr);
        Companion = new C7501a(null);
    }

    private EnumC11672jv0(String str, int i, String str2) {
        this.nameValue = str2;
    }

    public static EnumC11672jv0 valueOf(String str) {
        return (EnumC11672jv0) Enum.valueOf(EnumC11672jv0.class, str);
    }

    public static EnumC11672jv0[] values() {
        return (EnumC11672jv0[]) $VALUES.clone();
    }

    /* renamed from: a */
    public final boolean m31818a(String str) {
        return AbstractC10379bz0.m10859k(this.nameValue, str);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.nameValue;
    }
}
