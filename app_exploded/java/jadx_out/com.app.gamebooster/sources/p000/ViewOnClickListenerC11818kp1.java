package p000;

import android.app.Activity;
import android.view.View;
import androidx.media3.common.Player;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import com.applovin.impl.C2535b2;
import com.applovin.impl.C2545c2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;

/* renamed from: kp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC11818kp1 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f51168a;

    /* renamed from: b */
    public final /* synthetic */ Object f51169b;

    /* renamed from: c */
    public final /* synthetic */ Object f51170c;

    /* renamed from: d */
    public final /* synthetic */ Object f51171d;

    /* renamed from: e */
    public final /* synthetic */ Object f51172e;

    public /* synthetic */ ViewOnClickListenerC11818kp1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f51168a = i;
        this.f51169b = obj;
        this.f51170c = obj2;
        this.f51171d = obj3;
        this.f51172e = obj4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f51168a) {
            case 0:
                AbstractC11981lp1 abstractC11981lp1 = (AbstractC11981lp1) this.f51169b;
                Player player = (Player) this.f51170c;
                TrackGroup trackGroup = (TrackGroup) this.f51171d;
                C11655jp1 c11655jp1 = (C11655jp1) this.f51172e;
                if (player.isCommandAvailable(29)) {
                    player.setTrackSelectionParameters(player.getTrackSelectionParameters().buildUpon().setOverrideForType(new TrackSelectionOverride(trackGroup, AbstractC12315ns0.m32846u(Integer.valueOf(c11655jp1.f50384b)))).setTrackTypeDisabled(c11655jp1.f50383a.getType(), false).build());
                    abstractC11981lp1.mo9064c(c11655jp1.f50385c);
                    abstractC11981lp1.f51858j.f53508k.dismiss();
                    break;
                }
                break;
            case 1:
                ((C2535b2) this.f51169b).m11812a((AbstractC2770b) this.f51170c, (C2782l) this.f51171d, (Activity) this.f51172e, view);
                break;
            default:
                ((C2545c2) this.f51169b).m11886a((AbstractC2770b) this.f51170c, (C2782l) this.f51171d, (Activity) this.f51172e, view);
                break;
        }
    }
}
