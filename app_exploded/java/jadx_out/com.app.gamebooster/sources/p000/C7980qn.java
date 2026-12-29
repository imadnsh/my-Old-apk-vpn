package p000;

import android.os.Build;

/* renamed from: qn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7980qn extends AbstractC1405VD {

    /* renamed from: b */
    public final /* synthetic */ int f55769b;

    /* renamed from: c */
    public final int f55770c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7980qn(AbstractC7457jE abstractC7457jE, int i) {
        super(abstractC7457jE);
        this.f55769b = i;
        switch (i) {
            case 2:
                AbstractC10379bz0.m10865q(abstractC7457jE, "tracker");
                super(abstractC7457jE);
                this.f55770c = 7;
                break;
            case 3:
                AbstractC10379bz0.m10865q(abstractC7457jE, "tracker");
                super(abstractC7457jE);
                this.f55770c = 7;
                break;
            case 4:
                AbstractC10379bz0.m10865q(abstractC7457jE, "tracker");
                super(abstractC7457jE);
                this.f55770c = 9;
                break;
            default:
                AbstractC10379bz0.m10865q(abstractC7457jE, "tracker");
                this.f55770c = 6;
                break;
        }
    }

    @Override // p000.AbstractC1405VD
    /* renamed from: a */
    public final int mo7599a() {
        switch (this.f55769b) {
        }
        return this.f55770c;
    }

    @Override // p000.AbstractC1405VD
    /* renamed from: b */
    public final boolean mo7600b(C12655pv2 c12655pv2) {
        switch (this.f55769b) {
            case 0:
                return c12655pv2.f55196j.f54648b;
            case 1:
                return c12655pv2.f55196j.f54650d;
            case 2:
                return c12655pv2.f55196j.f54647a == 2;
            case 3:
                int i = c12655pv2.f55196j.f54647a;
                return i == 3 || (Build.VERSION.SDK_INT >= 30 && i == 6);
            default:
                return c12655pv2.f55196j.f54651e;
        }
    }

    @Override // p000.AbstractC1405VD
    /* renamed from: c */
    public final boolean mo7601c(Object obj) {
        boolean booleanValue;
        switch (this.f55769b) {
            case 0:
                booleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                booleanValue = ((Boolean) obj).booleanValue();
                break;
            case 2:
                C12201n81 c12201n81 = (C12201n81) obj;
                AbstractC10379bz0.m10865q(c12201n81, "value");
                return (c12201n81.f52956a && c12201n81.f52957b) ? false : true;
            case 3:
                C12201n81 c12201n812 = (C12201n81) obj;
                AbstractC10379bz0.m10865q(c12201n812, "value");
                return !c12201n812.f52956a || c12201n812.f52958c;
            default:
                booleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !booleanValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7980qn(C8060rn c8060rn) {
        super(c8060rn);
        this.f55769b = 1;
        AbstractC10379bz0.m10865q(c8060rn, "tracker");
        this.f55770c = 5;
    }
}
