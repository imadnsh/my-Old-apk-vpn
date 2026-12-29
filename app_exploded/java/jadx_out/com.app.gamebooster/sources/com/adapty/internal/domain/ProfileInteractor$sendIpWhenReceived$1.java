package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.data.cloud.Response;
import com.adapty.internal.utils.UtilsKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C6556fK;
import p000.C90;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.J90;
import p000.P32;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"", "value", "LTi2;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ProfileInteractor$sendIpWhenReceived$1 extends EI0 implements Function1 {
    final /* synthetic */ ProfileInteractor this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1", m28806f = "ProfileInteractor.kt", m28807l = {194}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1 */
    public static final class C21561 extends P32 implements Function2 {
        final /* synthetic */ String $value;
        int label;
        final /* synthetic */ ProfileInteractor this$0;

        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1$1", m28806f = "ProfileInteractor.kt", m28807l = {188}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "Lcom/adapty/internal/data/cloud/Response;", "Lcom/adapty/internal/data/models/ProfileDto;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends P32 implements Function2 {
            final /* synthetic */ String $value;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ProfileInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ProfileInteractor profileInteractor, String str, InterfaceC8489yF interfaceC8489yF) {
                super(2, interfaceC8489yF);
                this.this$0 = profileInteractor;
                this.$value = str;
            }

            @Override // p000.AbstractC7556km
            public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$value, interfaceC8489yF);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                return ((AnonymousClass1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                CloudRepository cloudRepository;
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                int i = this.label;
                if (i == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    A90 a90 = (A90) this.L$0;
                    cloudRepository = this.this$0.cloudRepository;
                    Response updateProfile$default = CloudRepository.updateProfile$default(cloudRepository, null, null, this.$value, 3, null);
                    this.label = 1;
                    if (a90.emit(updateProfile$default, this) == enumC1281TG) {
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

        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1$3", m28806f = "ProfileInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "LTi2;", "", "it", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends P32 implements InterfaceC9040He0 {
            int label;

            public AnonymousClass3(InterfaceC8489yF interfaceC8489yF) {
                super(3, interfaceC8489yF);
            }

            @Override // p000.InterfaceC9040He0
            public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
                return new AnonymousClass3(interfaceC8489yF).invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                return Ti2.f14964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21561(String str, ProfileInteractor profileInteractor, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$value = str;
            this.this$0 = profileInteractor;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C21561(this.$value, this.this$0, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C21561) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            CacheRepository cacheRepository;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            Ti2 ti2 = Ti2.f14964a;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                String str = this.$value;
                cacheRepository = this.this$0.cacheRepository;
                if (AbstractC10379bz0.m10859k(str, cacheRepository.getLastSentIp())) {
                    return ti2;
                }
                final InterfaceC13999y90 retryIfNecessary$default = UtilsKt.retryIfNecessary$default(new C6556fK(new AnonymousClass1(this.this$0, this.$value, null)), -1L, null, 2, null);
                final ProfileInteractor profileInteractor = this.this$0;
                final String str2 = this.$value;
                J90 j90 = new J90(new InterfaceC13999y90() { // from class: com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1$invokeSuspend$$inlined$map$1

                    @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                    /* renamed from: com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements A90 {
                        final /* synthetic */ A90 $this_unsafeFlow;
                        final /* synthetic */ String $value$inlined;
                        final /* synthetic */ ProfileInteractor this$0;

                        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1$invokeSuspend$$inlined$map$1$2", m28806f = "ProfileInteractor.kt", m28807l = {223}, m28808m = "emit")
                        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                        /* renamed from: com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends AbstractC0017AF {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                                super(interfaceC8489yF);
                            }

                            @Override // p000.AbstractC7556km
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(A90 a90, ProfileInteractor profileInteractor, String str) {
                            this.$this_unsafeFlow = a90;
                            this.this$0 = profileInteractor;
                            this.$value$inlined = str;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                        @Override // p000.A90
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r7, p000.InterfaceC8489yF r8) {
                            /*
                                r6 = this;
                                boolean r0 = r8 instanceof com.adapty.internal.domain.C2149xef6b4dca.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r8
                                com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.C2149xef6b4dca.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.ProfileInteractor$sendIpWhenReceived$1$1$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r8)
                            L18:
                                java.lang.Object r8 = r0.result
                                TG r1 = p000.EnumC1281TG.f14601a
                                int r2 = r0.label
                                Ti2 r3 = p000.Ti2.f14964a
                                r4 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r4) goto L29
                                p000.AbstractC13426uh0.m34954S(r8)
                                goto L5c
                            L29:
                                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                                r7.<init>(r8)
                                throw r7
                            L31:
                                p000.AbstractC13426uh0.m34954S(r8)
                                A90 r8 = r6.$this_unsafeFlow
                                com.adapty.internal.data.cloud.Response r7 = (com.adapty.internal.data.cloud.Response) r7
                                com.adapty.internal.data.cloud.Request r7 = r7.getRequest()
                                com.adapty.internal.domain.ProfileInteractor r2 = r6.this$0
                                com.adapty.internal.data.cache.CacheRepository r2 = com.adapty.internal.domain.ProfileInteractor.access$getCacheRepository$p(r2)
                                java.lang.String r5 = r6.$value$inlined
                                com.adapty.internal.data.cloud.Request$CurrentDataWhenSent r7 = r7.getCurrentDataWhenSent()
                                if (r7 == 0) goto L4f
                                java.lang.String r7 = r7.getProfileId()
                                goto L50
                            L4f:
                                r7 = 0
                            L50:
                                r2.saveLastSentIp(r5, r7)
                                r0.label = r4
                                java.lang.Object r7 = r8.emit(r3, r0)
                                if (r7 != r1) goto L5c
                                return r1
                            L5c:
                                return r3
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2149xef6b4dca.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                        }
                    }

                    @Override // p000.InterfaceC13999y90
                    public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                        Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90, profileInteractor, str2), interfaceC8489yF);
                        return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                    }
                }, new AnonymousClass3(null));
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
            return ti2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileInteractor$sendIpWhenReceived$1(ProfileInteractor profileInteractor) {
        super(1);
        this.this$0 = profileInteractor;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Ti2.f14964a;
    }

    public final void invoke(String str) {
        AbstractC10379bz0.m10865q(str, "value");
        UtilsKt.execute(new C21561(str, this.this$0, null));
    }
}
