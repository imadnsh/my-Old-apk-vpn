package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class QV1 {

    /* renamed from: a */
    public static final QV1 f12504a;

    /* renamed from: b */
    public static final QV1 f12505b;

    /* renamed from: c */
    public static final /* synthetic */ QV1[] f12506c;

    static {
        QV1 qv1 = new QV1("THUMB", 0);
        f12504a = qv1;
        QV1 qv12 = new QV1("TRACK", 1);
        f12505b = qv12;
        f12506c = new QV1[]{qv1, qv12};
    }

    public static QV1 valueOf(String str) {
        return (QV1) Enum.valueOf(QV1.class, str);
    }

    public static QV1[] values() {
        return (QV1[]) f12506c.clone();
    }
}
