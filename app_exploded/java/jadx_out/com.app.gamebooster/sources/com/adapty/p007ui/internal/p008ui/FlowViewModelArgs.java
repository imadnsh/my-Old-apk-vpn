package com.adapty.p007ui.internal.p008ui;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.p006di.Dependencies;
import com.adapty.internal.utils.MetaInfoRetriever;
import com.adapty.internal.utils.PriceFormatter;
import com.adapty.p007ui.internal.cache.MediaFetchService;
import com.adapty.p007ui.internal.script.StateHandler;
import com.adapty.p007ui.internal.text.PriceConverter;
import com.adapty.p007ui.internal.text.TagResolver;
import com.adapty.p007ui.internal.text.TextResolver;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.IF1;
import p000.JF1;

@Metadata(m32049d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0000\u0018\u0000 12\u00020\u0001:\u00011B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012:\b\u0002\u0010\u0017\u001a4\u0012\u0004\u0012\u00020\u0011\u0012(\u0012&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0010\u0012\u0004\u0012\u00020\u00160\u00130\u0012\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u0005\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b,\u0010-RI\u0010\u0017\u001a4\u0012\u0004\u0012\u00020\u0011\u0012(\u0012&\u0012\"\u0012 \u0012\u0004\u0012\u00020\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0010\u0012\u0004\u0012\u00020\u00160\u00130\u0012\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0017\u0010.\u001a\u0004\b/\u00100¨\u00062"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/FlowViewModelArgs;", "", "", "flowKey", "", "isObserverMode", "Lcom/adapty/ui/internal/cache/MediaFetchService;", "mediaFetchService", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "metaInfoRetriever", "Lcom/adapty/ui/internal/text/TextResolver;", "textResolver", "Lcom/adapty/ui/internal/script/StateHandler;", "stateHandler", "Lkotlin/Function1;", "LSG;", "", "Lkotlin/Function2;", "Lcom/adapty/ui/internal/store/Effect;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "extraEffectHandlerFactory", "<init>", "(Ljava/lang/String;ZLcom/adapty/ui/internal/cache/MediaFetchService;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/MetaInfoRetriever;Lcom/adapty/ui/internal/text/TextResolver;Lcom/adapty/ui/internal/script/StateHandler;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/String;", "getFlowKey", "()Ljava/lang/String;", "Z", "()Z", "Lcom/adapty/ui/internal/cache/MediaFetchService;", "getMediaFetchService", "()Lcom/adapty/ui/internal/cache/MediaFetchService;", "Lcom/adapty/internal/data/cache/CacheRepository;", "getCacheRepository", "()Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "getMetaInfoRetriever", "()Lcom/adapty/internal/utils/MetaInfoRetriever;", "Lcom/adapty/ui/internal/text/TextResolver;", "getTextResolver", "()Lcom/adapty/ui/internal/text/TextResolver;", "Lcom/adapty/ui/internal/script/StateHandler;", "getStateHandler", "()Lcom/adapty/ui/internal/script/StateHandler;", "Lkotlin/jvm/functions/Function1;", "getExtraEffectHandlerFactory", "()Lkotlin/jvm/functions/Function1;", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowViewModelArgs {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CacheRepository cacheRepository;
    private final Function1 extraEffectHandlerFactory;
    private final String flowKey;
    private final boolean isObserverMode;
    private final MediaFetchService mediaFetchService;
    private final MetaInfoRetriever metaInfoRetriever;
    private final StateHandler stateHandler;
    private final TextResolver textResolver;

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/FlowViewModelArgs$Companion;", "", "()V", "create", "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;", "flowKey", "", "locale", "Ljava/util/Locale;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FlowViewModelArgs create(String flowKey, Locale locale) {
            Object m34972o;
            AbstractC10379bz0.m10865q(flowKey, "flowKey");
            AbstractC10379bz0.m10865q(locale, "locale");
            Object obj = null;
            try {
                Dependencies dependencies = Dependencies.INSTANCE;
                JF1 jf1 = IF1.f6249a;
                MediaFetchService mediaFetchService = (MediaFetchService) dependencies.resolve(null, jf1.mo3768b(MediaFetchService.class), null);
                CacheRepository cacheRepository = (CacheRepository) dependencies.resolve(null, jf1.mo3768b(CacheRepository.class), null);
                MetaInfoRetriever metaInfoRetriever = (MetaInfoRetriever) dependencies.resolve(null, jf1.mo3768b(MetaInfoRetriever.class), null);
                Function2 function2 = null;
                Function1 function1 = null;
                m34972o = new FlowViewModelArgs(flowKey, ((Boolean) dependencies.resolve(Dependencies.OBSERVER_MODE, jf1.mo3768b(Boolean.class), null)).booleanValue(), mediaFetchService, cacheRepository, metaInfoRetriever, new TextResolver(new TagResolver((PriceFormatter) dependencies.resolve(locale.toString(), jf1.mo3768b(PriceFormatter.class), new FlowViewModelArgs$Companion$create$1$priceFormatter$1(locale)), new PriceConverter(), AdaptyUiTagResolver.Default, locale, function2, 16, null)), (StateHandler) dependencies.resolve(null, jf1.mo3768b(StateHandler.class), null), function1, 128, null);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            Throwable m31478a = C11574jI1.m31478a(m34972o);
            if (m31478a == null) {
                obj = m34972o;
            } else {
                UtilsKt.log(AdaptyLogLevel.ERROR, new FlowViewModelArgs$Companion$create$2$1(flowKey, m31478a));
            }
            return (FlowViewModelArgs) obj;
        }

        private Companion() {
        }
    }

    public FlowViewModelArgs(String str, boolean z, MediaFetchService mediaFetchService, CacheRepository cacheRepository, MetaInfoRetriever metaInfoRetriever, TextResolver textResolver, StateHandler stateHandler, Function1 function1) {
        AbstractC10379bz0.m10865q(str, "flowKey");
        AbstractC10379bz0.m10865q(mediaFetchService, "mediaFetchService");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(metaInfoRetriever, "metaInfoRetriever");
        AbstractC10379bz0.m10865q(textResolver, "textResolver");
        AbstractC10379bz0.m10865q(stateHandler, "stateHandler");
        this.flowKey = str;
        this.isObserverMode = z;
        this.mediaFetchService = mediaFetchService;
        this.cacheRepository = cacheRepository;
        this.metaInfoRetriever = metaInfoRetriever;
        this.textResolver = textResolver;
        this.stateHandler = stateHandler;
        this.extraEffectHandlerFactory = function1;
    }

    public final CacheRepository getCacheRepository() {
        return this.cacheRepository;
    }

    public final Function1 getExtraEffectHandlerFactory() {
        return this.extraEffectHandlerFactory;
    }

    public final String getFlowKey() {
        return this.flowKey;
    }

    public final MediaFetchService getMediaFetchService() {
        return this.mediaFetchService;
    }

    public final MetaInfoRetriever getMetaInfoRetriever() {
        return this.metaInfoRetriever;
    }

    public final StateHandler getStateHandler() {
        return this.stateHandler;
    }

    public final TextResolver getTextResolver() {
        return this.textResolver;
    }

    /* renamed from: isObserverMode, reason: from getter */
    public final boolean getIsObserverMode() {
        return this.isObserverMode;
    }

    public /* synthetic */ FlowViewModelArgs(String str, boolean z, MediaFetchService mediaFetchService, CacheRepository cacheRepository, MetaInfoRetriever metaInfoRetriever, TextResolver textResolver, StateHandler stateHandler, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, mediaFetchService, cacheRepository, metaInfoRetriever, textResolver, stateHandler, (i & 128) != 0 ? null : function1);
    }
}
