package com.adapty.internal.utils;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.domain.ProfileInteractor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.J90;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.utils.LifecycleAwareRequestRunner$handleRequestCrossPlacementInfo$1", m28806f = "LifecycleAwareRequestRunner.kt", m28807l = {120}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LifecycleAwareRequestRunner$handleRequestCrossPlacementInfo$1 extends P32 implements Function2 {
    final /* synthetic */ long $now;
    int label;
    final /* synthetic */ LifecycleAwareRequestRunner this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.LifecycleAwareRequestRunner$handleRequestCrossPlacementInfo$1$1", m28806f = "LifecycleAwareRequestRunner.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "LTi2;", "", "it", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.utils.LifecycleAwareRequestRunner$handleRequestCrossPlacementInfo$1$1 */
    public static final class C21841 extends P32 implements InterfaceC9040He0 {
        int label;
        final /* synthetic */ LifecycleAwareRequestRunner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21841(LifecycleAwareRequestRunner lifecycleAwareRequestRunner, InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
            this.this$0 = lifecycleAwareRequestRunner;
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
            return new C21841(this.this$0, interfaceC8489yF).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            CacheRepository cacheRepository;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            cacheRepository = this.this$0.cacheRepository;
            cacheRepository.clearLastRequestedCrossPlacementInfoTime();
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifecycleAwareRequestRunner$handleRequestCrossPlacementInfo$1(LifecycleAwareRequestRunner lifecycleAwareRequestRunner, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = lifecycleAwareRequestRunner;
        this.$now = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new LifecycleAwareRequestRunner$handleRequestCrossPlacementInfo$1(this.this$0, this.$now, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((LifecycleAwareRequestRunner$handleRequestCrossPlacementInfo$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CacheRepository cacheRepository;
        ProfileInteractor profileInteractor;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            cacheRepository = this.this$0.cacheRepository;
            cacheRepository.saveLastRequestedCrossPlacementInfoTime(this.$now);
            profileInteractor = this.this$0.profileInteractor;
            J90 j90 = new J90(ProfileInteractor.syncCrossPlacementInfo$default(profileInteractor, null, 1, null), new C21841(this.this$0, null));
            this.label = 1;
            if (C90.m1105r(j90, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
