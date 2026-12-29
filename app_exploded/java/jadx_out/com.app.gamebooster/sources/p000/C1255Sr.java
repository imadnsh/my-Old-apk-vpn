package p000;

/* renamed from: Sr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1255Sr {

    /* renamed from: a */
    public final /* synthetic */ int f14159a;

    /* renamed from: a */
    public final int m6793a(Object obj) {
        switch (this.f14159a) {
            case 0:
                return ((byte[]) obj).length;
            default:
                return ((int[]) obj).length;
        }
    }

    /* renamed from: b */
    public final int m6794b() {
        switch (this.f14159a) {
            case 0:
                return 1;
            default:
                return 4;
        }
    }

    /* renamed from: c */
    public final String m6795c() {
        switch (this.f14159a) {
            case 0:
                return "ByteArrayPool";
            default:
                return "IntegerArrayPool";
        }
    }
}
