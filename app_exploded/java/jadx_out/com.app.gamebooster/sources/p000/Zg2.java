package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Zg2 {

    /* renamed from: b */
    public static final /* synthetic */ Zg2[] f19499b;

    /* renamed from: c */
    public static final /* synthetic */ C13486v10 f19500c;

    /* renamed from: a */
    public final int f19501a;

    static {
        Zg2[] zg2Arr = {new Zg2("Int8Array", 0), new Zg2("Int16Array", 1), new Zg2("Int32Array", 2), new Zg2("Uint8Array", 3), new Zg2("Uint8ClampedArray", 4), new Zg2("Uint16Array", 5), new Zg2("Uint32Array", 6), new Zg2("Float32Array", 7), new Zg2("Float64Array", 8), new Zg2("BigInt64Array", 9), new Zg2("BigUint64Array", 10)};
        f19499b = zg2Arr;
        f19500c = LV1.m4405s(zg2Arr);
    }

    public Zg2(String str, int i) {
        int i2 = AbstractC12602pe0.f54950g;
        AbstractC12602pe0.f54950g = i2 + 1;
        this.f19501a = i2;
    }

    public static Zg2 valueOf(String str) {
        return (Zg2) Enum.valueOf(Zg2.class, str);
    }

    public static Zg2[] values() {
        return (Zg2[]) f19499b.clone();
    }
}
