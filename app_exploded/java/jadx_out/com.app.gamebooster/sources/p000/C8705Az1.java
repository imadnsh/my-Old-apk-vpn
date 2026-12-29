package p000;

/* renamed from: Az1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8705Az1 extends TC1 {

    /* renamed from: a */
    public final boolean f730a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8705Az1(S92 s92) {
        super(s92);
        AbstractC10379bz0.m10865q(s92, "context");
        this.f730a = Y51.m8403J(s92);
    }

    @Override // p000.TC1, p000.InterfaceC10217az1
    public boolean getRemoveClippedSubviews() {
        return super.getRemoveClippedSubviews();
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f730a) {
            setLeft(0);
            setTop(i2);
            setRight(i3 - i);
            setBottom(i4);
        }
    }

    @Override // p000.TC1
    public void setRemoveClippedSubviews(boolean z) {
        if (this.f730a) {
            super.setRemoveClippedSubviews(false);
        } else {
            super.setRemoveClippedSubviews(z);
        }
    }
}
