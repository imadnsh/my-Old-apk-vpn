package p000;

import androidx.media3.common.Player;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Assertions;

/* renamed from: Zo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10033Zo1 extends AbstractC11981lp1 {

    /* renamed from: k */
    public final /* synthetic */ C12307np1 f19599k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10033Zo1(C12307np1 c12307np1) {
        super(c12307np1);
        this.f19599k = c12307np1;
    }

    @Override // p000.AbstractC11981lp1
    /* renamed from: b */
    public final void mo9063b(C11329hp1 c11329hp1) {
        c11329hp1.f46615b.setText(2131951858);
        c11329hp1.f46616c.setVisibility(m9065d(((Player) Assertions.checkNotNull(this.f19599k.f53507j0)).getTrackSelectionParameters()) ? 4 : 0);
        c11329hp1.itemView.setOnClickListener(new ViewOnClickListenerC7924pv(this, 13));
    }

    @Override // p000.AbstractC11981lp1
    /* renamed from: c */
    public final void mo9064c(String str) {
        this.f19599k.f53498f.f45855j[1] = str;
    }

    /* renamed from: d */
    public final boolean m9065d(TrackSelectionParameters trackSelectionParameters) {
        for (int i = 0; i < this.f51857i.size(); i++) {
            if (trackSelectionParameters.overrides.containsKey(((C11655jp1) this.f51857i.get(i)).f50383a.getMediaTrackGroup())) {
                return true;
            }
        }
        return false;
    }
}
