package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.AnimationRunner;
import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LTi2;", "invoke", "()V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AnimationRunner$State$nextPrimitive$advance$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ long $delay;
    final /* synthetic */ long $elapsed;
    final /* synthetic */ AnimationPrimitive<T> $primitive;
    final /* synthetic */ AnimationRunner.State<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimationRunner$State$nextPrimitive$advance$1(long j, long j2, AnimationPrimitive<T> animationPrimitive, AnimationRunner.State<T> state) {
        super(0);
        this.$elapsed = j;
        this.$delay = j2;
        this.$primitive = animationPrimitive;
        this.this$0 = state;
    }

    @Override // p000.InterfaceC13254te0
    public /* bridge */ /* synthetic */ Object invoke() {
        m36477invoke();
        return Ti2.f14964a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m36477invoke() {
        long durationMillis = this.$elapsed + this.$delay + this.$primitive.getDurationMillis();
        if (this.this$0.getAnim().getRepeatMode() == Animation.RepeatMode.PingPong) {
            this.this$0.setReversePhase(!r2.getReversePhase());
            if (this.this$0.getReversePhase()) {
                this.this$0.setNextStartTime(durationMillis + r2.getAnim().getPingPongDelayMillis());
                return;
            } else {
                AnimationRunner.State<T> state = this.this$0;
                state.setRepeatCount(state.getRepeatCount() + 1);
                this.this$0.setNextStartTime(durationMillis + r2.getAnim().getRepeatDelayMillis());
                return;
            }
        }
        if (this.this$0.getAnim().getRepeatMode() != Animation.RepeatMode.Normal) {
            AnimationRunner.State<T> state2 = this.this$0;
            state2.setRepeatCount(state2.getRepeatCount() + 1);
            this.this$0.setNextStartTime(durationMillis + r2.getAnim().getRepeatDelayMillis());
            return;
        }
        if (this.this$0.getNeedsReset()) {
            this.this$0.setNeedsReset(false);
            this.this$0.setNextStartTime(durationMillis);
            return;
        }
        this.this$0.setNeedsReset(true);
        AnimationRunner.State<T> state3 = this.this$0;
        state3.setRepeatCount(state3.getRepeatCount() + 1);
        this.this$0.setNextStartTime(durationMillis + r2.getAnim().getRepeatDelayMillis());
    }
}
