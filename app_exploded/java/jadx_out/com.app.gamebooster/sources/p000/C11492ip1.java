package p000;

import android.widget.ImageView;
import java.util.List;

/* renamed from: ip1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11492ip1 extends AbstractC11981lp1 {

    /* renamed from: k */
    public final /* synthetic */ C12307np1 f49567k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11492ip1(C12307np1 c12307np1) {
        super(c12307np1);
        this.f49567k = c12307np1;
    }

    @Override // p000.AbstractC11981lp1, androidx.recyclerview.widget.AbstractC1898j
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(C11329hp1 c11329hp1, int i) {
        super.onBindViewHolder(c11329hp1, i);
        if (i > 0) {
            C11655jp1 c11655jp1 = (C11655jp1) this.f51857i.get(i - 1);
            c11329hp1.f46616c.setVisibility(c11655jp1.f50383a.isTrackSelected(c11655jp1.f50384b) ? 0 : 4);
        }
    }

    @Override // p000.AbstractC11981lp1
    /* renamed from: b */
    public final void mo9063b(C11329hp1 c11329hp1) {
        boolean z;
        c11329hp1.f46615b.setText(2131951859);
        int i = 0;
        while (true) {
            if (i >= this.f51857i.size()) {
                z = true;
                break;
            }
            C11655jp1 c11655jp1 = (C11655jp1) this.f51857i.get(i);
            if (c11655jp1.f50383a.isTrackSelected(c11655jp1.f50384b)) {
                z = false;
                break;
            }
            i++;
        }
        c11329hp1.f46616c.setVisibility(z ? 0 : 4);
        c11329hp1.itemView.setOnClickListener(new ViewOnClickListenerC7924pv(this, 15));
    }

    @Override // p000.AbstractC11981lp1
    /* renamed from: c */
    public final void mo9064c(String str) {
    }

    /* renamed from: d */
    public final void m31333d(List list) {
        C12307np1 c12307np1 = this.f49567k;
        ImageView imageView = c12307np1.f53532w;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= ((C11081gG1) list).f45493d) {
                break;
            }
            C11655jp1 c11655jp1 = (C11655jp1) ((C11081gG1) list).get(i);
            if (c11655jp1.f50383a.isTrackSelected(c11655jp1.f50384b)) {
                z = true;
                break;
            }
            i++;
        }
        if (imageView != null) {
            imageView.setImageDrawable(z ? c12307np1.f53491b0 : c12307np1.f53493c0);
            imageView.setContentDescription(z ? c12307np1.f53495d0 : c12307np1.f53497e0);
        }
        this.f51857i = list;
    }
}
