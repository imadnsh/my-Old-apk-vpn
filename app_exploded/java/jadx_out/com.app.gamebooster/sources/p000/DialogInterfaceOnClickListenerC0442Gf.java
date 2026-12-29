package p000;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: Gf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class DialogInterfaceOnClickListenerC0442Gf implements InterfaceC0848Mf, DialogInterface.OnClickListener {

    /* renamed from: a */
    public DialogInterfaceC1008P6 f5163a;

    /* renamed from: b */
    public C0508Hf f5164b;

    /* renamed from: c */
    public CharSequence f5165c;

    /* renamed from: d */
    public final /* synthetic */ C0913Nf f5166d;

    public DialogInterfaceOnClickListenerC0442Gf(C0913Nf c0913Nf) {
        this.f5166d = c0913Nf;
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: a */
    public final boolean mo2748a() {
        DialogInterfaceC1008P6 dialogInterfaceC1008P6 = this.f5163a;
        if (dialogInterfaceC1008P6 != null) {
            return dialogInterfaceC1008P6.isShowing();
        }
        return false;
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: b */
    public final int mo2749b() {
        return 0;
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: c */
    public final void mo2750c(int i) {
        AbstractC6925S.m30751h("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // p000.InterfaceC0848Mf
    public final void dismiss() {
        DialogInterfaceC1008P6 dialogInterfaceC1008P6 = this.f5163a;
        if (dialogInterfaceC1008P6 != null) {
            dialogInterfaceC1008P6.dismiss();
            this.f5163a = null;
        }
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: e */
    public final CharSequence mo2751e() {
        return this.f5165c;
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: f */
    public final Drawable mo2752f() {
        return null;
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: g */
    public final void mo2753g(CharSequence charSequence) {
        this.f5165c = charSequence;
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: h */
    public final void mo2754h(int i) {
        AbstractC6925S.m30751h("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: i */
    public final void mo2755i(int i) {
        AbstractC6925S.m30751h("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: j */
    public final void mo2756j(int i, int i2) {
        if (this.f5164b == null) {
            return;
        }
        C0913Nf c0913Nf = this.f5166d;
        C0942O6 c0942o6 = new C0942O6(c0913Nf.getPopupContext());
        CharSequence charSequence = this.f5165c;
        if (charSequence != null) {
            c0942o6.setTitle(charSequence);
        }
        C0508Hf c0508Hf = this.f5164b;
        int selectedItemPosition = c0913Nf.getSelectedItemPosition();
        C0675K6 c0675k6 = c0942o6.f10645a;
        c0675k6.f7651o = c0508Hf;
        c0675k6.f7652p = this;
        c0675k6.f7655s = selectedItemPosition;
        c0675k6.f7654r = true;
        DialogInterfaceC1008P6 create = c0942o6.create();
        this.f5163a = create;
        AlertController$RecycleListView alertController$RecycleListView = create.f11343f.f9881f;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.f5163a.show();
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: k */
    public final int mo2757k() {
        return 0;
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: l */
    public final void mo2758l(ListAdapter listAdapter) {
        this.f5164b = (C0508Hf) listAdapter;
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: n */
    public final void mo2759n(Drawable drawable) {
        AbstractC6925S.m30751h("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C0913Nf c0913Nf = this.f5166d;
        c0913Nf.setSelection(i);
        if (c0913Nf.getOnItemClickListener() != null) {
            c0913Nf.performItemClick(null, i, this.f5164b.getItemId(i));
        }
        dismiss();
    }
}
