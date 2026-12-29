package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q20 {

    /* renamed from: a */
    public static final Q20 f12160a;

    /* renamed from: b */
    public static final Q20 f12161b;

    /* renamed from: c */
    public static final Q20 f12162c;

    /* renamed from: d */
    public static final /* synthetic */ Q20[] f12163d;

    static {
        Q20 q20 = new Q20("NOT_RUN", 0);
        f12160a = q20;
        Q20 q202 = new Q20("CANCELLED", 1);
        f12161b = q202;
        Q20 q203 = new Q20("STARTED", 2);
        f12162c = q203;
        f12163d = new Q20[]{q20, q202, q203};
    }

    public static Q20 valueOf(String str) {
        return (Q20) Enum.valueOf(Q20.class, str);
    }

    public static Q20[] values() {
        return (Q20[]) f12163d.clone();
    }
}
