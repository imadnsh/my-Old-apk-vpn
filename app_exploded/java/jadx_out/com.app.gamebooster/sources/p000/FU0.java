package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class FU0 implements HU0 {

    /* renamed from: a */
    public final /* synthetic */ int f4275a;

    /* renamed from: b */
    public final /* synthetic */ IU0 f4276b;

    /* renamed from: c */
    public final /* synthetic */ float f4277c;

    public /* synthetic */ FU0(IU0 iu0, float f, int i) {
        this.f4275a = i;
        this.f4276b = iu0;
        this.f4277c = f;
    }

    @Override // p000.HU0
    public final void run() {
        switch (this.f4275a) {
            case 0:
                IU0 iu0 = this.f4276b;
                C13393uU0 c13393uU0 = iu0.f6399a;
                float f = this.f4277c;
                if (c13393uU0 != null) {
                    SU0 su0 = iu0.f6400b;
                    su0.m6735i(su0.f13919j, AbstractC14135z01.m36263f(c13393uU0.f58477l, c13393uU0.f58478m, f));
                    break;
                } else {
                    iu0.f6404f.add(new FU0(iu0, f, 0));
                    break;
                }
            case 1:
                IU0 iu02 = this.f4276b;
                C13393uU0 c13393uU02 = iu02.f6399a;
                float f2 = this.f4277c;
                if (c13393uU02 != null) {
                    iu02.m3577u((int) AbstractC14135z01.m36263f(c13393uU02.f58477l, c13393uU02.f58478m, f2));
                    break;
                } else {
                    iu02.f6404f.add(new FU0(iu02, f2, 1));
                    break;
                }
            default:
                this.f4276b.m3579w(this.f4277c);
                break;
        }
    }
}
