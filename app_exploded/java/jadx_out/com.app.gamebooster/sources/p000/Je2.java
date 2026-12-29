package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Je2 extends Ie2 {

    /* renamed from: d */
    public final /* synthetic */ int f7321d;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f7321d) {
            case 0:
                int i = this.f6515c;
                this.f6515c = i + 2;
                Object[] objArr = this.f6513a;
                return new JV0(0, objArr[i], objArr[i + 1]);
            case 1:
                int i2 = this.f6515c;
                this.f6515c = i2 + 2;
                return this.f6513a[i2];
            default:
                int i3 = this.f6515c;
                this.f6515c = i3 + 2;
                return this.f6513a[i3 + 1];
        }
    }
}
