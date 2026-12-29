package p000;

import android.view.View;
import android.widget.PopupWindow;
import androidx.media3.common.Player;
import androidx.media3.common.util.RepeatModeUtil;
import androidx.media3.common.util.Util;

/* renamed from: ap1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnClickListenerC10187ap1 implements Player.Listener, InterfaceC9086Ia2, View.OnClickListener, PopupWindow.OnDismissListener {

    /* renamed from: a */
    public final /* synthetic */ C12307np1 f21538a;

    public ViewOnClickListenerC10187ap1(C12307np1 c12307np1) {
        this.f21538a = c12307np1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C12307np1 c12307np1 = this.f21538a;
        Player player = c12307np1.f53507j0;
        if (player == null) {
            return;
        }
        c12307np1.f53488a.m34434g();
        if (c12307np1.f53514n == view) {
            if (player.isCommandAvailable(9)) {
                player.seekToNext();
                return;
            }
            return;
        }
        if (c12307np1.f53512m == view) {
            if (player.isCommandAvailable(7)) {
                player.seekToPrevious();
                return;
            }
            return;
        }
        if (c12307np1.f53518p == view) {
            if (player.getPlaybackState() == 4 || !player.isCommandAvailable(12)) {
                return;
            }
            player.seekForward();
            return;
        }
        if (c12307np1.f53520q == view) {
            if (player.isCommandAvailable(11)) {
                player.seekBack();
                return;
            }
            return;
        }
        if (c12307np1.f53516o == view) {
            Util.handlePlayPauseButtonAction(player, c12307np1.f53517o0);
            return;
        }
        if (c12307np1.f53526t == view) {
            if (player.isCommandAvailable(15)) {
                player.setRepeatMode(RepeatModeUtil.getNextRepeatMode(player.getRepeatMode(), c12307np1.f53527t0));
                return;
            }
            return;
        }
        if (c12307np1.f53528u == view) {
            if (player.isCommandAvailable(14)) {
                player.setShuffleModeEnabled(!player.getShuffleModeEnabled());
                return;
            }
            return;
        }
        if (c12307np1.f53538z == view) {
            c12307np1.f53488a.m34433f();
            c12307np1.m32820e(c12307np1.f53498f, c12307np1.f53538z);
            return;
        }
        if (c12307np1.f53465A == view) {
            c12307np1.f53488a.m34433f();
            c12307np1.m32820e(c12307np1.f53500g, c12307np1.f53465A);
        } else if (c12307np1.f53466B == view) {
            c12307np1.f53488a.m34433f();
            c12307np1.m32820e(c12307np1.f53504i, c12307np1.f53466B);
        } else if (c12307np1.f53532w == view) {
            c12307np1.f53488a.m34433f();
            c12307np1.m32820e(c12307np1.f53502h, c12307np1.f53532w);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C12307np1 c12307np1 = this.f21538a;
        if (c12307np1.f53539z0) {
            c12307np1.f53488a.m34434g();
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onEvents(Player player, Player.Events events) {
        boolean containsAny = events.containsAny(4, 5, 13);
        C12307np1 c12307np1 = this.f21538a;
        if (containsAny) {
            c12307np1.m32828m();
        }
        if (events.containsAny(4, 5, 7, 13)) {
            c12307np1.m32830o();
        }
        if (events.containsAny(8, 13)) {
            c12307np1.m32831p();
        }
        if (events.containsAny(9, 13)) {
            c12307np1.m32833r();
        }
        if (events.containsAny(8, 9, 11, 0, 16, 17, 13)) {
            c12307np1.m32827l();
        }
        if (events.containsAny(11, 0, 13)) {
            c12307np1.m32834s();
        }
        if (events.containsAny(12, 13)) {
            c12307np1.m32829n();
        }
        if (events.containsAny(2, 13)) {
            c12307np1.m32835t();
        }
    }
}
