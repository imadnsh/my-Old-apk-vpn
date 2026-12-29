package p000;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.media3.common.Player;
import androidx.media3.common.TrackGroup;
import androidx.recyclerview.widget.AbstractC1898j;
import androidx.recyclerview.widget.AbstractC1905q;
import java.util.ArrayList;
import java.util.List;

/* renamed from: lp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11981lp1 extends AbstractC1898j {

    /* renamed from: i */
    public List f51857i = new ArrayList();

    /* renamed from: j */
    public final /* synthetic */ C12307np1 f51858j;

    public AbstractC11981lp1(C12307np1 c12307np1) {
        this.f51858j = c12307np1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    /* renamed from: a */
    public void onBindViewHolder(C11329hp1 c11329hp1, int i) {
        Player player = this.f51858j.f53507j0;
        if (player == null) {
            return;
        }
        if (i == 0) {
            mo9063b(c11329hp1);
            return;
        }
        C11655jp1 c11655jp1 = (C11655jp1) this.f51857i.get(i - 1);
        TrackGroup mediaTrackGroup = c11655jp1.f50383a.getMediaTrackGroup();
        boolean z = player.getTrackSelectionParameters().overrides.get(mediaTrackGroup) != null && c11655jp1.f50383a.isTrackSelected(c11655jp1.f50384b);
        c11329hp1.f46615b.setText(c11655jp1.f50385c);
        c11329hp1.f46616c.setVisibility(z ? 0 : 4);
        c11329hp1.itemView.setOnClickListener(new ViewOnClickListenerC11818kp1(this, player, mediaTrackGroup, c11655jp1, 0));
    }

    /* renamed from: b */
    public abstract void mo9063b(C11329hp1 c11329hp1);

    /* renamed from: c */
    public abstract void mo9064c(String str);

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final int getItemCount() {
        if (this.f51857i.isEmpty()) {
            return 0;
        }
        return this.f51857i.size() + 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1898j
    public final AbstractC1905q onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C11329hp1(LayoutInflater.from(this.f51858j.getContext()).inflate(2131558752, viewGroup, false));
    }
}
