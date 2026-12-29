package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.attributes.Animation;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.C0844Mb;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.PropProvidersKt$rememberAnimatedValueWithRunner$1", m28806f = "PropProviders.kt", m28807l = {144, 151, 159, 161, 163, 164, 166}, m28808m = "invokeSuspend")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PropProvidersKt$rememberAnimatedValueWithRunner$1 extends P32 implements Function2 {
    final /* synthetic */ C0844Mb $anim;
    final /* synthetic */ List<Animation<T>> $animations;
    final /* synthetic */ boolean $animationsDisabled;
    final /* synthetic */ boolean $hasFiniteEnd;
    final /* synthetic */ T $initialValue;
    final /* synthetic */ Set<Long> $playedSequences;
    final /* synthetic */ AnimationRunner<T> $runner;
    final /* synthetic */ long $seq;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropProvidersKt$rememberAnimatedValueWithRunner$1(AnimationRunner<T> animationRunner, long j, Set<Long> set, boolean z, List<Animation<T>> list, T t, C0844Mb c0844Mb, boolean z2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$runner = animationRunner;
        this.$seq = j;
        this.$playedSequences = set;
        this.$hasFiniteEnd = z;
        this.$animations = list;
        this.$initialValue = t;
        this.$anim = c0844Mb;
        this.$animationsDisabled = z2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new PropProvidersKt$rememberAnimatedValueWithRunner$1(this.$runner, this.$seq, this.$playedSequences, this.$hasFiniteEnd, this.$animations, this.$initialValue, this.$anim, this.$animationsDisabled, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((PropProvidersKt$rememberAnimatedValueWithRunner$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x018b, code lost:
    
        if (r7.m4755e(r12, r13) != r0) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x01ec, code lost:
    
        if (p000.C0844Mb.m4753c(r7, r8, r11, r12) == r0) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x013f, code lost:
    
        if (r6.m4755e(r12, r13) == r0) goto L99;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x01c6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x018b -> B:10:0x01ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x01ad -> B:7:0x01b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x01ec -> B:10:0x01ef). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.PropProvidersKt$rememberAnimatedValueWithRunner$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
