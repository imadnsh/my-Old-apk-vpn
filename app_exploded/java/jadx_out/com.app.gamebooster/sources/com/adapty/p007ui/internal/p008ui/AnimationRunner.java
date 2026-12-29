package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.adapty.p007ui.internal.p008ui.attributes.AnimationKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C5266r2;
import com.ironsource.mediationsdk.C5142d;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8272uz;
import p000.AbstractC9327Mm1;
import p000.GD0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\r\u000eB\u0019\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\fR\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/AnimationRunner;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "animations", "", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "(Ljava/util/List;)V", "elapsed", "", "states", "Lcom/adapty/ui/internal/ui/AnimationRunner$State;", C5142d.f36182D, "Lcom/adapty/ui/internal/ui/AnimationRunner$Step;", "State", "Step", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AnimationRunner<T> {
    private final List<Animation<T>> animations;
    private long elapsed;
    private final List<State<T>> states;

    @Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ6\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/AnimationRunner$Step;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lcom/adapty/ui/internal/ui/AnimationPrimitive;", "primitive", "Lkotlin/Function0;", "LTi2;", "markPlayed", "<init>", "(Lcom/adapty/ui/internal/ui/AnimationPrimitive;Lte0;)V", "component1", "()Lcom/adapty/ui/internal/ui/AnimationPrimitive;", "component2", "()Lte0;", "copy", "(Lcom/adapty/ui/internal/ui/AnimationPrimitive;Lte0;)Lcom/adapty/ui/internal/ui/AnimationRunner$Step;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/adapty/ui/internal/ui/AnimationPrimitive;", "getPrimitive", "Lte0;", "getMarkPlayed", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class Step<T> {
        public static final int $stable = 0;
        private final InterfaceC13254te0 markPlayed;
        private final AnimationPrimitive<T> primitive;

        public Step(AnimationPrimitive<T> animationPrimitive, InterfaceC13254te0 interfaceC13254te0) {
            AbstractC10379bz0.m10865q(animationPrimitive, "primitive");
            AbstractC10379bz0.m10865q(interfaceC13254te0, "markPlayed");
            this.primitive = animationPrimitive;
            this.markPlayed = interfaceC13254te0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Step copy$default(Step step, AnimationPrimitive animationPrimitive, InterfaceC13254te0 interfaceC13254te0, int i, Object obj) {
            if ((i & 1) != 0) {
                animationPrimitive = step.primitive;
            }
            if ((i & 2) != 0) {
                interfaceC13254te0 = step.markPlayed;
            }
            return step.copy(animationPrimitive, interfaceC13254te0);
        }

        public final AnimationPrimitive<T> component1() {
            return this.primitive;
        }

        /* renamed from: component2, reason: from getter */
        public final InterfaceC13254te0 getMarkPlayed() {
            return this.markPlayed;
        }

        public final Step<T> copy(AnimationPrimitive<T> primitive, InterfaceC13254te0 markPlayed) {
            AbstractC10379bz0.m10865q(primitive, "primitive");
            AbstractC10379bz0.m10865q(markPlayed, "markPlayed");
            return new Step<>(primitive, markPlayed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Step)) {
                return false;
            }
            Step step = (Step) other;
            return AbstractC10379bz0.m10859k(this.primitive, step.primitive) && AbstractC10379bz0.m10859k(this.markPlayed, step.markPlayed);
        }

        public final InterfaceC13254te0 getMarkPlayed() {
            return this.markPlayed;
        }

        public final AnimationPrimitive<T> getPrimitive() {
            return this.primitive;
        }

        public int hashCode() {
            return this.markPlayed.hashCode() + (this.primitive.hashCode() * 31);
        }

        public String toString() {
            return "Step(primitive=" + this.primitive + ", markPlayed=" + this.markPlayed + ")";
        }
    }

    public AnimationRunner(List<Animation<T>> list) {
        AbstractC10379bz0.m10865q(list, "animations");
        this.animations = list;
        List<Animation<T>> list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new State((Animation) it.next(), r3.getStartDelayMillis(), 0, false, false, 28, null));
        }
        this.states = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00de, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adapty.ui.internal.ui.AnimationRunner.Step<T> next() {
        /*
            r9 = this;
        L0:
            java.util.List<com.adapty.ui.internal.ui.AnimationRunner$State<T>> r0 = r9.states
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        Ld:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L25
            java.lang.Object r2 = r0.next()
            com.adapty.ui.internal.ui.AnimationRunner$State r2 = (com.adapty.ui.internal.ui.AnimationRunner.State) r2
            long r3 = r9.elapsed
            kotlin.Pair r2 = r2.nextPrimitive(r3)
            if (r2 == 0) goto Ld
            r1.add(r2)
            goto Ld
        L25:
            boolean r0 = r1.isEmpty()
            r2 = 0
            if (r0 != 0) goto L94
            java.util.Iterator r0 = r1.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto L38
            r1 = r2
            goto L69
        L38:
            java.lang.Object r1 = r0.next()
            boolean r3 = r0.hasNext()
            if (r3 != 0) goto L43
            goto L69
        L43:
            r3 = r1
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r3 = r3.f51157a
            com.adapty.ui.internal.ui.AnimationPrimitive r3 = (com.adapty.p007ui.internal.p008ui.AnimationPrimitive) r3
            long r3 = r3.getDelayMillis()
        L4e:
            java.lang.Object r5 = r0.next()
            r6 = r5
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r6 = r6.f51157a
            com.adapty.ui.internal.ui.AnimationPrimitive r6 = (com.adapty.p007ui.internal.p008ui.AnimationPrimitive) r6
            long r6 = r6.getDelayMillis()
            int r8 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r8 <= 0) goto L63
            r1 = r5
            r3 = r6
        L63:
            boolean r5 = r0.hasNext()
            if (r5 != 0) goto L4e
        L69:
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 != 0) goto L6e
            return r2
        L6e:
            java.lang.Object r0 = r1.f51157a
            com.adapty.ui.internal.ui.AnimationPrimitive r0 = (com.adapty.p007ui.internal.p008ui.AnimationPrimitive) r0
            java.lang.Object r1 = r1.f51158b
            te0 r1 = (p000.InterfaceC13254te0) r1
            long r2 = r9.elapsed
            long r4 = r0.getDelayMillis()
            long r4 = r4 + r2
            r9.elapsed = r4
            r1.invoke()
            long r1 = r9.elapsed
            int r3 = r0.getDurationMillis()
            long r3 = (long) r3
            long r1 = r1 + r3
            r9.elapsed = r1
            com.adapty.ui.internal.ui.AnimationRunner$Step r1 = new com.adapty.ui.internal.ui.AnimationRunner$Step
            com.adapty.ui.internal.ui.AnimationRunner$next$2 r2 = com.adapty.p007ui.internal.p008ui.AnimationRunner$next$2.INSTANCE
            r1.<init>(r0, r2)
            return r1
        L94:
            java.util.List<com.adapty.ui.internal.ui.AnimationRunner$State<T>> r0 = r9.states
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto La4
            r1 = r2
            goto Lce
        La4:
            java.lang.Object r1 = r0.next()
            com.adapty.ui.internal.ui.AnimationRunner$State r1 = (com.adapty.ui.internal.ui.AnimationRunner.State) r1
            long r3 = r1.getNextStartTime()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
        Lb2:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Lce
            java.lang.Object r3 = r0.next()
            com.adapty.ui.internal.ui.AnimationRunner$State r3 = (com.adapty.ui.internal.ui.AnimationRunner.State) r3
            long r3 = r3.getNextStartTime()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            int r4 = r1.compareTo(r3)
            if (r4 <= 0) goto Lb2
            r1 = r3
            goto Lb2
        Lce:
            if (r1 == 0) goto Lde
            long r0 = r1.longValue()
            long r3 = r9.elapsed
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 <= 0) goto Lde
            r9.elapsed = r0
            goto L0
        Lde:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.AnimationRunner.next():com.adapty.ui.internal.ui.AnimationRunner$Step");
    }

    @Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0082\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0015\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u000fJ\u0010\u0010\u001e\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u000fJN\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b$\u0010\u001cJ\u001a\u0010&\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010(\u001a\u0004\b)\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010-R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u00101R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\u000f\"\u0004\b4\u00105R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00102\u001a\u0004\b6\u0010\u000f\"\u0004\b7\u00105¨\u00068"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/AnimationRunner$State;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "anim", "", "nextStartTime", "", "repeatCount", "", "reversePhase", "needsReset", "<init>", "(Lcom/adapty/ui/internal/ui/attributes/Animation;JIZZ)V", "canRepeat", "()Z", "elapsed", "Lkotlin/Pair;", "Lcom/adapty/ui/internal/ui/AnimationPrimitive;", "Lkotlin/Function0;", "LTi2;", "nextPrimitive", "(J)Lkotlin/Pair;", "component1", "()Lcom/adapty/ui/internal/ui/attributes/Animation;", "component2", "()J", "component3", "()I", "component4", "component5", "copy", "(Lcom/adapty/ui/internal/ui/attributes/Animation;JIZZ)Lcom/adapty/ui/internal/ui/AnimationRunner$State;", "", "toString", "()Ljava/lang/String;", "hashCode", C5266r2.f37146d, "equals", "(Ljava/lang/Object;)Z", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "getAnim", "J", "getNextStartTime", "setNextStartTime", "(J)V", "I", "getRepeatCount", "setRepeatCount", "(I)V", "Z", "getReversePhase", "setReversePhase", "(Z)V", "getNeedsReset", "setNeedsReset", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class State<T> {
        private final Animation<T> anim;
        private boolean needsReset;
        private long nextStartTime;
        private int repeatCount;
        private boolean reversePhase;

        public State(Animation<T> animation, long j, int i, boolean z, boolean z2) {
            AbstractC10379bz0.m10865q(animation, "anim");
            this.anim = animation;
            this.nextStartTime = j;
            this.repeatCount = i;
            this.reversePhase = z;
            this.needsReset = z2;
        }

        public static /* synthetic */ State copy$default(State state, Animation animation, long j, int i, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                animation = state.anim;
            }
            if ((i2 & 2) != 0) {
                j = state.nextStartTime;
            }
            if ((i2 & 4) != 0) {
                i = state.repeatCount;
            }
            if ((i2 & 8) != 0) {
                z = state.reversePhase;
            }
            if ((i2 & 16) != 0) {
                z2 = state.needsReset;
            }
            boolean z3 = z2;
            int i3 = i;
            return state.copy(animation, j, i3, z, z3);
        }

        public final boolean canRepeat() {
            return this.anim.getRepeatMaxCount() == Integer.MAX_VALUE || this.repeatCount < this.anim.getRepeatMaxCount();
        }

        public final Animation<T> component1() {
            return this.anim;
        }

        /* renamed from: component2, reason: from getter */
        public final long getNextStartTime() {
            return this.nextStartTime;
        }

        /* renamed from: component3, reason: from getter */
        public final int getRepeatCount() {
            return this.repeatCount;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getReversePhase() {
            return this.reversePhase;
        }

        /* renamed from: component5, reason: from getter */
        public final boolean getNeedsReset() {
            return this.needsReset;
        }

        public final State<T> copy(Animation<T> anim, long nextStartTime, int repeatCount, boolean reversePhase, boolean needsReset) {
            AbstractC10379bz0.m10865q(anim, "anim");
            return new State<>(anim, nextStartTime, repeatCount, reversePhase, needsReset);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return AbstractC10379bz0.m10859k(this.anim, state.anim) && this.nextStartTime == state.nextStartTime && this.repeatCount == state.repeatCount && this.reversePhase == state.reversePhase && this.needsReset == state.needsReset;
        }

        public final Animation<T> getAnim() {
            return this.anim;
        }

        public final boolean getNeedsReset() {
            return this.needsReset;
        }

        public final long getNextStartTime() {
            return this.nextStartTime;
        }

        public final int getRepeatCount() {
            return this.repeatCount;
        }

        public final boolean getReversePhase() {
            return this.reversePhase;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int m2519a = GD0.m2519a(this.repeatCount, AbstractC9327Mm1.m4799f(this.anim.hashCode() * 31, 31, this.nextStartTime), 31);
            boolean z = this.reversePhase;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (m2519a + i) * 31;
            boolean z2 = this.needsReset;
            return i2 + (z2 ? 1 : z2 ? 1 : 0);
        }

        public final Pair<AnimationPrimitive<T>, InterfaceC13254te0> nextPrimitive(long elapsed) {
            if (!canRepeat()) {
                return null;
            }
            long j = this.nextStartTime - elapsed;
            long j2 = j < 0 ? 0L : j;
            AnimationPrimitive animationPrimitive = new AnimationPrimitive((this.anim.getRepeatMode() == Animation.RepeatMode.PingPong && this.reversePhase) ? this.anim.getStart() : (this.anim.getRepeatMode() == Animation.RepeatMode.Normal && this.needsReset) ? this.anim.getStart() : this.anim.getEnd(), this.needsReset ? 0 : this.anim.getDurationMillis(), j2, AnimationKt.getEasing(this.anim), this.needsReset);
            return new Pair<>(animationPrimitive, new AnimationRunner$State$nextPrimitive$advance$1(elapsed, j2, animationPrimitive, this));
        }

        public final void setNeedsReset(boolean z) {
            this.needsReset = z;
        }

        public final void setNextStartTime(long j) {
            this.nextStartTime = j;
        }

        public final void setRepeatCount(int i) {
            this.repeatCount = i;
        }

        public final void setReversePhase(boolean z) {
            this.reversePhase = z;
        }

        public String toString() {
            return "State(anim=" + this.anim + ", nextStartTime=" + this.nextStartTime + ", repeatCount=" + this.repeatCount + ", reversePhase=" + this.reversePhase + ", needsReset=" + this.needsReset + ")";
        }

        public /* synthetic */ State(Animation animation, long j, int i, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(animation, j, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2);
        }
    }
}
