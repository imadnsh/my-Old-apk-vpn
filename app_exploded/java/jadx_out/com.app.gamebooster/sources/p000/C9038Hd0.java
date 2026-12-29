package p000;

import android.view.View;
import java.util.ArrayList;

/* renamed from: Hd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9038Hd0 implements InterfaceC10155ae2 {

    /* renamed from: a */
    public final /* synthetic */ View f5912a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f5913b;

    public C9038Hd0(View view, ArrayList arrayList) {
        this.f5912a = view;
        this.f5913b = arrayList;
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: a */
    public final void mo2961a() {
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: c */
    public final void mo2963c() {
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: d */
    public final void mo2964d(AbstractC10481ce2 abstractC10481ce2) {
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: e */
    public final void mo2965e(AbstractC10481ce2 abstractC10481ce2) {
        abstractC10481ce2.mo11090B(this);
        this.f5912a.setVisibility(8);
        ArrayList arrayList = this.f5913b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((View) arrayList.get(i)).setVisibility(0);
        }
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: f */
    public final void mo2966f(AbstractC10481ce2 abstractC10481ce2) {
        abstractC10481ce2.mo11090B(this);
        abstractC10481ce2.m11103a(this);
    }
}
