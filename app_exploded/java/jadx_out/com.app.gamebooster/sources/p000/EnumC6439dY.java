package p000;

import java.util.concurrent.TimeUnit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: dY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC6439dY {

    /* renamed from: b */
    public static final EnumC6439dY f43419b;

    /* renamed from: c */
    public static final EnumC6439dY f43420c;

    /* renamed from: d */
    public static final EnumC6439dY f43421d;

    /* renamed from: e */
    public static final EnumC6439dY f43422e;

    /* renamed from: f */
    public static final EnumC6439dY f43423f;

    /* renamed from: g */
    public static final EnumC6439dY f43424g;

    /* renamed from: h */
    public static final EnumC6439dY f43425h;

    /* renamed from: i */
    public static final /* synthetic */ EnumC6439dY[] f43426i;

    /* renamed from: a */
    public final TimeUnit f43427a;

    static {
        EnumC6439dY enumC6439dY = new EnumC6439dY("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
        f43419b = enumC6439dY;
        EnumC6439dY enumC6439dY2 = new EnumC6439dY("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
        f43420c = enumC6439dY2;
        EnumC6439dY enumC6439dY3 = new EnumC6439dY("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
        f43421d = enumC6439dY3;
        EnumC6439dY enumC6439dY4 = new EnumC6439dY("SECONDS", 3, TimeUnit.SECONDS);
        f43422e = enumC6439dY4;
        EnumC6439dY enumC6439dY5 = new EnumC6439dY("MINUTES", 4, TimeUnit.MINUTES);
        f43423f = enumC6439dY5;
        EnumC6439dY enumC6439dY6 = new EnumC6439dY("HOURS", 5, TimeUnit.HOURS);
        f43424g = enumC6439dY6;
        EnumC6439dY enumC6439dY7 = new EnumC6439dY("DAYS", 6, TimeUnit.DAYS);
        f43425h = enumC6439dY7;
        EnumC6439dY[] enumC6439dYArr = {enumC6439dY, enumC6439dY2, enumC6439dY3, enumC6439dY4, enumC6439dY5, enumC6439dY6, enumC6439dY7};
        f43426i = enumC6439dYArr;
        LV1.m4405s(enumC6439dYArr);
    }

    public EnumC6439dY(String str, int i, TimeUnit timeUnit) {
        this.f43427a = timeUnit;
    }

    public static EnumC6439dY valueOf(String str) {
        return (EnumC6439dY) Enum.valueOf(EnumC6439dY.class, str);
    }

    public static EnumC6439dY[] values() {
        return (EnumC6439dY[]) f43426i.clone();
    }
}
