package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: lo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC11977lo0 {

    /* renamed from: a */
    public static final /* synthetic */ EnumC11977lo0[] f51839a = {new EnumC11977lo0("BESTFIT", 0), new EnumC11977lo0("BASIC", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    EnumC11977lo0 EF5;

    public static EnumC11977lo0 valueOf(String str) {
        return (EnumC11977lo0) Enum.valueOf(EnumC11977lo0.class, str);
    }

    public static EnumC11977lo0[] values() {
        return (EnumC11977lo0[]) f51839a.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "best fit";
        }
        if (ordinal == 1) {
            return "basic";
        }
        throw new IllegalArgumentException();
    }
}
