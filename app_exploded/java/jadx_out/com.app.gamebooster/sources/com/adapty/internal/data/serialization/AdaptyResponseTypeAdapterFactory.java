package com.adapty.internal.data.serialization;

import com.adapty.internal.data.serialization.extractors.ResponseDataExtractor;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.C12541pC0;
import p000.C9696Ti0;
import p000.EI0;
import p000.HC0;
import p000.InterfaceC12770qf2;
import p000.InterfaceC9040He0;
import p000.PB0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BE\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012.\u0010\b\u001a*\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005¢\u0006\u0004\b\t\u0010\nB\u001f\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ3\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007\"\u0004\b\u0001\u0010\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00028\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010 R<\u0010\b\u001a*\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!¨\u0006\""}, m32050d2 = {"Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;", "TYPE", "Lqf2;", "LRg2;", "typeToken", "Lkotlin/Function3;", "LTi0;", "Lpf2;", "createTypeAdapter", "<init>", "(LRg2;LHe0;)V", "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;", "responseDataExtractor", "(LRg2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "gson", "type", "create", "(LTi0;LRg2;)Lpf2;", "LHC0;", "out", "value", "delegateAdapter", "LTi2;", "write", "(LHC0;Ljava/lang/Object;Lpf2;)V", "LpC0;", "in", "LPB0;", "elementAdapter", "read", "(LpC0;Lpf2;Lpf2;Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;)Ljava/lang/Object;", "LRg2;", "LHe0;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyResponseTypeAdapterFactory<TYPE> implements InterfaceC12770qf2 {
    private final InterfaceC9040He0 createTypeAdapter;
    private final Rg2<TYPE> typeToken;

    @Metadata(m32049d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0007\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m32050d2 = {"TYPE", "LRg2;", "typeToken", "LTi0;", "gson", "Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;", "typeAdapterFactory", "Lpf2;", "invoke", "(LRg2;LTi0;Lcom/adapty/internal/data/serialization/AdaptyResponseTypeAdapterFactory;)Lpf2;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.data.serialization.AdaptyResponseTypeAdapterFactory$1 */
    public static final class C21171 extends EI0 implements InterfaceC9040He0 {
        final /* synthetic */ ResponseDataExtractor $responseDataExtractor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21171(ResponseDataExtractor responseDataExtractor) {
            super(3);
            this.$responseDataExtractor = responseDataExtractor;
        }

        @Override // p000.InterfaceC9040He0
        public final AbstractC12607pf2 invoke(Rg2<TYPE> rg2, C9696Ti0 c9696Ti0, final AdaptyResponseTypeAdapterFactory<TYPE> adaptyResponseTypeAdapterFactory) {
            AbstractC10379bz0.m10865q(rg2, "typeToken");
            AbstractC10379bz0.m10865q(c9696Ti0, "gson");
            AbstractC10379bz0.m10865q(adaptyResponseTypeAdapterFactory, "typeAdapterFactory");
            final AbstractC12607pf2 m7078h = c9696Ti0.m7078h(adaptyResponseTypeAdapterFactory, rg2);
            final AbstractC12607pf2 m7077g = c9696Ti0.m7077g(PB0.class);
            final ResponseDataExtractor responseDataExtractor = this.$responseDataExtractor;
            AbstractC12607pf2 nullSafe = new AbstractC12607pf2() { // from class: com.adapty.internal.data.serialization.AdaptyResponseTypeAdapterFactory$1$result$1
                /* JADX WARN: Type inference failed for: r5v1, types: [TYPE, java.lang.Object] */
                @Override // p000.AbstractC12607pf2
                public TYPE read(C12541pC0 in) {
                    AbstractC10379bz0.m10865q(in, "in");
                    AdaptyResponseTypeAdapterFactory<TYPE> adaptyResponseTypeAdapterFactory2 = adaptyResponseTypeAdapterFactory;
                    AbstractC12607pf2 abstractC12607pf2 = m7078h;
                    AbstractC10379bz0.m10864p(abstractC12607pf2, "delegateAdapter");
                    AbstractC12607pf2 abstractC12607pf22 = m7077g;
                    AbstractC10379bz0.m10864p(abstractC12607pf22, "elementAdapter");
                    return adaptyResponseTypeAdapterFactory2.read(in, abstractC12607pf2, abstractC12607pf22, responseDataExtractor);
                }

                @Override // p000.AbstractC12607pf2
                public void write(HC0 out, TYPE value) {
                    AbstractC10379bz0.m10865q(out, "out");
                    AdaptyResponseTypeAdapterFactory<TYPE> adaptyResponseTypeAdapterFactory2 = adaptyResponseTypeAdapterFactory;
                    AbstractC12607pf2 abstractC12607pf2 = m7078h;
                    AbstractC10379bz0.m10864p(abstractC12607pf2, "delegateAdapter");
                    adaptyResponseTypeAdapterFactory2.write(out, value, abstractC12607pf2);
                }
            }.nullSafe();
            AbstractC10379bz0.m10864p(nullSafe, "result");
            return nullSafe;
        }
    }

    public AdaptyResponseTypeAdapterFactory(Rg2<TYPE> rg2, InterfaceC9040He0 interfaceC9040He0) {
        AbstractC10379bz0.m10865q(rg2, "typeToken");
        AbstractC10379bz0.m10865q(interfaceC9040He0, "createTypeAdapter");
        this.typeToken = rg2;
        this.createTypeAdapter = interfaceC9040He0;
    }

    @Override // p000.InterfaceC12770qf2
    public <T> AbstractC12607pf2 create(C9696Ti0 gson, Rg2<T> type) {
        AbstractC10379bz0.m10865q(gson, "gson");
        AbstractC10379bz0.m10865q(type, "type");
        try {
            if (!this.typeToken.isAssignableFrom(type.getType())) {
                return null;
            }
            Object invoke = this.createTypeAdapter.invoke(this.typeToken, gson, this);
            AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.data.serialization.AdaptyResponseTypeAdapterFactory.create>");
            return (AbstractC12607pf2) invoke;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final TYPE read(C12541pC0 in, AbstractC12607pf2 delegateAdapter, AbstractC12607pf2 elementAdapter, ResponseDataExtractor responseDataExtractor) {
        AbstractC10379bz0.m10865q(in, "in");
        AbstractC10379bz0.m10865q(delegateAdapter, "delegateAdapter");
        AbstractC10379bz0.m10865q(elementAdapter, "elementAdapter");
        AbstractC10379bz0.m10865q(responseDataExtractor, "responseDataExtractor");
        PB0 pb0 = (PB0) elementAdapter.read(in);
        AbstractC10379bz0.m10864p(pb0, "jsonElement");
        PB0 extract = responseDataExtractor.extract(pb0);
        if (extract != null) {
            pb0 = extract;
        }
        return (TYPE) delegateAdapter.fromJsonTree(pb0);
    }

    public final void write(HC0 out, TYPE value, AbstractC12607pf2 delegateAdapter) {
        AbstractC10379bz0.m10865q(out, "out");
        AbstractC10379bz0.m10865q(delegateAdapter, "delegateAdapter");
        delegateAdapter.write(out, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptyResponseTypeAdapterFactory(Rg2<TYPE> rg2, ResponseDataExtractor responseDataExtractor) {
        this(rg2, new C21171(responseDataExtractor));
        AbstractC10379bz0.m10865q(rg2, "typeToken");
        AbstractC10379bz0.m10865q(responseDataExtractor, "responseDataExtractor");
    }
}
