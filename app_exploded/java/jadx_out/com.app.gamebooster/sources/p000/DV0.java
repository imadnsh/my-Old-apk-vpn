package p000;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DV0 extends FV0 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: e */
    public final /* synthetic */ int f2705e;

    public DV0(GV0 gv0, int i) {
        this.f2705e = i;
        AbstractC10379bz0.m10865q(gv0, AdaptyImmutableMapTypeAdapterFactory.MAP);
        this.f4284d = gv0;
        this.f4282b = -1;
        this.f4283c = gv0.f5036h;
        m2297e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2705e) {
            case 0:
                m2294b();
                int i = this.f4281a;
                GV0 gv0 = (GV0) this.f4284d;
                if (i >= gv0.f5034f) {
                    throw new NoSuchElementException();
                }
                this.f4281a = i + 1;
                this.f4282b = i;
                EV0 ev0 = new EV0(gv0, i);
                m2297e();
                return ev0;
            case 1:
                m2294b();
                int i2 = this.f4281a;
                GV0 gv02 = (GV0) this.f4284d;
                if (i2 >= gv02.f5034f) {
                    throw new NoSuchElementException();
                }
                this.f4281a = i2 + 1;
                this.f4282b = i2;
                Object obj = gv02.f5029a[i2];
                m2297e();
                return obj;
            default:
                m2294b();
                int i3 = this.f4281a;
                GV0 gv03 = (GV0) this.f4284d;
                if (i3 >= gv03.f5034f) {
                    throw new NoSuchElementException();
                }
                this.f4281a = i3 + 1;
                this.f4282b = i3;
                Object[] objArr = gv03.f5030b;
                AbstractC10379bz0.m10862n(objArr);
                Object obj2 = objArr[this.f4282b];
                m2297e();
                return obj2;
        }
    }
}
