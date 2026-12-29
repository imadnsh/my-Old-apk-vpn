package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class S80 {

    /* renamed from: a */
    public final /* synthetic */ int f13695a;

    /* renamed from: b */
    public final int f13696b;

    /* renamed from: c */
    public final int f13697c;

    public /* synthetic */ S80(int i, int i2, int i3, byte b) {
        this.f13695a = i3;
        this.f13696b = i;
        this.f13697c = i2;
    }

    /* renamed from: a */
    public static Q80 m6660a(S80 s80) {
        return new Q80(s80.f13696b + s80.f13697c, 1, 0, (byte) 0);
    }

    /* renamed from: b */
    public static Q80 m6661b() {
        return new Q80(0, 1, 0, (byte) 0);
    }

    /* renamed from: c */
    public abstract void mo263c(C0997Ow c0997Ow, InterfaceC8521yh interfaceC8521yh, C11602jW1 c11602jW1, C13366uG1 c13366uG1, InterfaceC9691Tf1 interfaceC9691Tf1);

    /* renamed from: d */
    public abstract Object mo5911d(int i);

    /* renamed from: e */
    public C1009P7 mo6662e(C0997Ow c0997Ow) {
        return null;
    }

    public String toString() {
        switch (this.f13695a) {
            case 1:
                String mo8168i = IF1.f6249a.mo3768b(getClass()).mo8168i();
                return mo8168i == null ? "" : mo8168i;
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S80(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, 1, (byte) 0);
        this.f13695a = 1;
    }
}
