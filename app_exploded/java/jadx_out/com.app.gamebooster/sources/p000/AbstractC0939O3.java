package p000;

import android.view.MenuInflater;
import android.view.View;

/* renamed from: O3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0939O3 {

    /* renamed from: a */
    public final /* synthetic */ int f10609a = 0;

    /* renamed from: b */
    public boolean f10610b;

    /* renamed from: c */
    public Object f10611c;

    public /* synthetic */ AbstractC0939O3() {
    }

    /* renamed from: a */
    public Integer mo5113a(AbstractC0939O3 abstractC0939O3) {
        AbstractC10379bz0.m10865q(abstractC0939O3, "visibility");
        GV0 gv0 = Hp2.f6003a;
        if (this == abstractC0939O3) {
            return 0;
        }
        GV0 gv02 = Hp2.f6003a;
        Integer num = (Integer) gv02.get(this);
        Integer num2 = (Integer) gv02.get(abstractC0939O3);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    /* renamed from: b */
    public abstract void mo5114b();

    /* renamed from: c */
    public abstract View mo5115c();

    /* renamed from: d */
    public String mo1646d() {
        return (String) this.f10611c;
    }

    /* renamed from: e */
    public abstract MenuC12588pZ0 mo5116e();

    /* renamed from: f */
    public abstract MenuInflater mo5117f();

    /* renamed from: g */
    public abstract CharSequence mo5118g();

    /* renamed from: j */
    public abstract CharSequence mo5119j();

    /* renamed from: k */
    public abstract void mo5120k();

    /* renamed from: l */
    public abstract boolean mo5121l();

    /* renamed from: m */
    public AbstractC0939O3 mo5122m() {
        return this;
    }

    /* renamed from: n */
    public abstract void mo5123n(View view);

    /* renamed from: o */
    public abstract void mo5124o(int i);

    /* renamed from: p */
    public abstract void mo5125p(CharSequence charSequence);

    /* renamed from: q */
    public abstract void mo5126q(int i);

    /* renamed from: r */
    public abstract void mo5127r(CharSequence charSequence);

    /* renamed from: s */
    public abstract void mo5128s(boolean z);

    public String toString() {
        switch (this.f10609a) {
            case 1:
                return mo1646d();
            default:
                return super.toString();
        }
    }

    public AbstractC0939O3(String str, boolean z) {
        this.f10611c = str;
        this.f10610b = z;
    }
}
