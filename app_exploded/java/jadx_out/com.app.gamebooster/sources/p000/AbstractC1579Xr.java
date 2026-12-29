package p000;

/* renamed from: Xr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1579Xr {

    /* renamed from: a */
    public final C1181Rh f18019a;

    /* renamed from: b */
    public int f18020b;

    public AbstractC1579Xr(int i) {
        switch (i) {
            case 1:
                this.f18019a = new C1181Rh();
                break;
            default:
                this.f18019a = new C1181Rh();
                break;
        }
    }

    /* renamed from: a */
    public void m8278a(char[] cArr) {
        AbstractC10379bz0.m10865q(cArr, "array");
        synchronized (this) {
            int i = this.f18020b;
            if (cArr.length + i < AbstractC6514ei.f44307a) {
                this.f18020b = i + cArr.length;
                this.f18019a.addLast(cArr);
            }
        }
    }

    /* renamed from: b */
    public char[] m8279b(int i) {
        char[] cArr;
        synchronized (this) {
            C1181Rh c1181Rh = this.f18019a;
            cArr = null;
            char[] cArr2 = (char[]) (c1181Rh.isEmpty() ? null : c1181Rh.removeLast());
            if (cArr2 != null) {
                this.f18020b -= cArr2.length;
                cArr = cArr2;
            }
        }
        return cArr == null ? new char[i] : cArr;
    }
}
