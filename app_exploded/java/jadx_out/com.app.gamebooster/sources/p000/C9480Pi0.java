package p000;

/* renamed from: Pi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9480Pi0 extends AbstractC12607pf2 {

    /* renamed from: a */
    public final /* synthetic */ int f11803a;

    public /* synthetic */ C9480Pi0(int i) {
        this.f11803a = i;
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        switch (this.f11803a) {
            case 0:
                if (c12541pC0.peek() != EnumC13193tC0.f57615i) {
                    return Double.valueOf(c12541pC0.nextDouble());
                }
                c12541pC0.nextNull();
                return null;
            case 1:
                if (c12541pC0.peek() != EnumC13193tC0.f57615i) {
                    return Float.valueOf((float) c12541pC0.nextDouble());
                }
                c12541pC0.nextNull();
                return null;
            default:
                c12541pC0.skipValue();
                return null;
        }
    }

    public String toString() {
        switch (this.f11803a) {
            case 2:
                return "AnonymousOrNonStaticLocalClassAdapter";
            default:
                return super.toString();
        }
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        switch (this.f11803a) {
            case 0:
                Number number = (Number) obj;
                if (number != null) {
                    double doubleValue = number.doubleValue();
                    C9696Ti0.m7071a(doubleValue);
                    hc0.mo1829G(doubleValue);
                    break;
                } else {
                    hc0.mo1836i();
                    break;
                }
            case 1:
                Number number2 = (Number) obj;
                if (number2 != null) {
                    float floatValue = number2.floatValue();
                    C9696Ti0.m7071a(floatValue);
                    if (!(number2 instanceof Float)) {
                        number2 = Float.valueOf(floatValue);
                    }
                    hc0.mo1832M(number2);
                    break;
                } else {
                    hc0.mo1836i();
                    break;
                }
            default:
                hc0.mo1836i();
                break;
        }
    }
}
