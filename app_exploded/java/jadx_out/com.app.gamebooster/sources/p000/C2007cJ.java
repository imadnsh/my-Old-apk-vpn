package p000;

import java.io.Serializable;
import kotlin.jvm.functions.Function1;

/* renamed from: cJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2007cJ extends AbstractC13426uh0 {

    /* renamed from: f */
    public final /* synthetic */ int f22374f;

    /* renamed from: g */
    public final /* synthetic */ Object f22375g;

    /* renamed from: h */
    public final /* synthetic */ Serializable f22376h;

    public /* synthetic */ C2007cJ(Object obj, Serializable serializable, int i) {
        this.f22374f = i;
        this.f22375g = obj;
        this.f22376h = serializable;
    }

    @Override // p000.AbstractC13426uh0
    /* renamed from: O */
    public final Object mo11021O() {
        switch (this.f22374f) {
            case 0:
                return Boolean.valueOf(((boolean[]) this.f22376h)[0]);
            case 1:
                return (InterfaceC7703mt) ((YE1) this.f22376h).f18428a;
            default:
                SC0 sc0 = (SC0) ((YE1) this.f22376h).f18428a;
                return sc0 == null ? SC0.f13739d : sc0;
        }
    }

    @Override // p000.AbstractC13426uh0
    /* renamed from: g */
    public void mo11022g(Object obj) {
        switch (this.f22374f) {
            case 1:
                InterfaceC7703mt interfaceC7703mt = (InterfaceC7703mt) obj;
                AbstractC10379bz0.m10865q(interfaceC7703mt, "current");
                YE1 ye1 = (YE1) this.f22376h;
                if (ye1.f18428a == null && ((Boolean) ((Function1) this.f22375g).invoke(interfaceC7703mt)).booleanValue()) {
                    ye1.f18428a = interfaceC7703mt;
                    break;
                }
                break;
        }
    }

    @Override // p000.AbstractC13426uh0
    /* renamed from: i */
    public final boolean mo11023i(Object obj) {
        switch (this.f22374f) {
            case 0:
                boolean[] zArr = (boolean[]) this.f22376h;
                if (((Boolean) ((Function1) this.f22375g).invoke(obj)).booleanValue()) {
                    zArr[0] = true;
                }
                return !zArr[0];
            case 1:
                AbstractC10379bz0.m10865q((InterfaceC7703mt) obj, "current");
                return ((YE1) this.f22376h).f18428a == null;
            default:
                InterfaceC6464dx interfaceC6464dx = (InterfaceC6464dx) obj;
                YE1 ye1 = (YE1) this.f22376h;
                AbstractC10379bz0.m10865q(interfaceC6464dx, "javaClassDescriptor");
                String m8409P = Y51.m8409P(interfaceC6464dx, (String) this.f22375g);
                if (WC0.f16788b.contains(m8409P)) {
                    ye1.f18428a = SC0.f13736a;
                } else if (WC0.f16790d.contains(m8409P)) {
                    ye1.f18428a = SC0.f13737b;
                } else if (WC0.f16789c.contains(m8409P)) {
                    ye1.f18428a = SC0.f13738c;
                } else if (WC0.f16787a.contains(m8409P)) {
                    ye1.f18428a = SC0.f13740e;
                }
                return ye1.f18428a == null;
        }
    }

    public C2007cJ(YE1 ye1, Function1 function1) {
        this.f22374f = 1;
        this.f22376h = ye1;
        this.f22375g = function1;
    }
}
