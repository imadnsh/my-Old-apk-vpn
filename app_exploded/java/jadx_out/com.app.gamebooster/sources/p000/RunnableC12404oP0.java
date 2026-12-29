package p000;

/* renamed from: oP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC12404oP0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f53969a;

    /* renamed from: b */
    public final /* synthetic */ C12894rP0 f53970b;

    public /* synthetic */ RunnableC12404oP0(C12894rP0 c12894rP0, int i) {
        this.f53969a = i;
        this.f53970b = c12894rP0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53969a) {
            case 0:
                C0297EX c0297ex = this.f53970b.f56122c;
                if (c0297ex != null) {
                    c0297ex.setListSelectionHidden(true);
                    c0297ex.requestLayout();
                    break;
                }
                break;
            default:
                C12894rP0 c12894rP0 = this.f53970b;
                C0297EX c0297ex2 = c12894rP0.f56122c;
                if (c0297ex2 != null && c0297ex2.isAttachedToWindow() && c12894rP0.f56122c.getCount() > c12894rP0.f56122c.getChildCount() && c12894rP0.f56122c.getChildCount() <= c12894rP0.f56132m) {
                    c12894rP0.f56145z.setInputMethodMode(2);
                    c12894rP0.show();
                    break;
                }
                break;
        }
    }
}
