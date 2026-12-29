package com.unity3d.ads.core.data.repository;

import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.AndroidUnityInfoDataSource;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.GatewayUrl;
import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.TokenCounters;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.domain.AndroidGetAdPlayerContext;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import com.unity3d.services.core.properties.SessionIdReader;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC0685KG;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.AbstractC8264us;
import p000.AbstractC8978Ga2;
import p000.AbstractC9042Hf0;
import p000.C10562d51;
import p000.C11037g02;
import p000.C11051g51;
import p000.C11592jR1;
import p000.C11755kR1;
import p000.C12001lw0;
import p000.C12505p00;
import p000.C12577pT1;
import p000.C12994s00;
import p000.C13034sD1;
import p000.C6742iA;
import p000.C8065rs;
import p000.EnumC1281TG;
import p000.InterfaceC12085mT1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.S31;
import p000.Ti2;
import p000.U51;
import p000.W31;

@Metadata(m32049d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010\u0015J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010\u001eJ\u0017\u0010\"\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010\u001eJ\u000f\u0010#\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010\u0015J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010\u0015J\u000f\u0010%\u001a\u00020\u0013H\u0016¢\u0006\u0004\b%\u0010\u0015J\u000f\u0010&\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010\u0015J\u000f\u0010'\u001a\u00020\u0013H\u0016¢\u0006\u0004\b'\u0010\u0015J\u000f\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010\u0015J\u000f\u0010)\u001a\u00020\u0013H\u0016¢\u0006\u0004\b)\u0010\u0015J#\u0010-\u001a\u00020+2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+0*H\u0016¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020/H\u0096@¢\u0006\u0004\b0\u00101J\u0018\u00103\u001a\u00020\u00132\u0006\u00102\u001a\u00020/H\u0096@¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020/H\u0096@¢\u0006\u0004\b5\u00101J\u0018\u00106\u001a\u00020\u00132\u0006\u00102\u001a\u00020/H\u0096@¢\u0006\u0004\b6\u00104J\u0010\u00107\u001a\u00020/H\u0096@¢\u0006\u0004\b7\u00101J\u0018\u00108\u001a\u00020\u00132\u0006\u00102\u001a\u00020/H\u0096@¢\u0006\u0004\b8\u00104J\u0010\u00109\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b9\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010:R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010:R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\t0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\t0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR \u0010I\u001a\b\u0012\u0004\u0012\u00020E0H8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001e\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010>R\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020/0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010>R\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020?0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010>R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010>R\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020S0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010>R\u001c\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010U0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010>R\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020/0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010>R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020/0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010>R\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020M0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010>R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020+0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010>R \u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\\0[0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010>R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001b0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010>R\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020?0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010>R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020?0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010>R$\u0010b\u001a\u0004\u0018\u00010a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR(\u0010l\u001a\u0004\u0018\u00010M2\b\u00102\u001a\u0004\u0018\u00010M8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0014\u0010o\u001a\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0014\u0010p\u001a\u00020?8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010qR$\u0010v\u001a\u00020Q2\u0006\u00102\u001a\u00020Q8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR$\u0010{\u001a\u00020S2\u0006\u00102\u001a\u00020S8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR)\u0010\u0080\u0001\u001a\u0004\u0018\u00010U2\b\u00102\u001a\u0004\u0018\u00010U8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR(\u0010\u0084\u0001\u001a\u00020/2\u0006\u00102\u001a\u00020/8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0081\u0001\u0010n\"\u0006\b\u0082\u0001\u0010\u0083\u0001R(\u0010\u0087\u0001\u001a\u00020/2\u0006\u00102\u001a\u00020/8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0085\u0001\u0010n\"\u0006\b\u0086\u0001\u0010\u0083\u0001R)\u0010\u008c\u0001\u001a\u00020\t2\u0006\u00102\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R&\u0010\u0010\u001a\u00020M2\u0006\u00102\u001a\u00020M8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u008d\u0001\u0010i\"\u0005\b\u008e\u0001\u0010kR)\u0010\u0093\u0001\u001a\u00020+2\u0006\u00102\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R5\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\\0[2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\\0[8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001d\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020+0A8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0016\u0010\u009c\u0001\u001a\u00020?8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010qR\u0016\u0010\u009d\u0001\u001a\u00020?8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010qR\u0016\u0010\u009e\u0001\u001a\u00020?8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010qR\u0018\u0010¢\u0001\u001a\u00030\u009f\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R\u0017\u0010¥\u0001\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R(\u0010©\u0001\u001a\u00020?2\u0006\u00102\u001a\u00020?8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b¦\u0001\u0010q\"\u0006\b§\u0001\u0010¨\u0001R\u0016\u0010ª\u0001\u001a\u00020?8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bª\u0001\u0010qR\u0016\u0010«\u0001\u001a\u00020?8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010qR\u0018\u0010\u00ad\u0001\u001a\u0004\u0018\u00010M8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¬\u0001\u0010iR\u0018\u0010¯\u0001\u001a\u0004\u0018\u00010M8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b®\u0001\u0010i¨\u0006°\u0001"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/AndroidSessionRepository;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "gatewayCacheDataSource", "privacyDataSource", "fsmDataSource", "nativeConfigDataSource", "Lcom/unity3d/ads/core/data/datasource/AndroidUnityInfoDataSource;", "unityInfoDataSource", "Lg51;", "defaultNativeConfiguration", "LKG;", "dispatcher", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/data/model/GatewayUrl;", "gatewayUrl", "<init>", "(Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;Lcom/unity3d/ads/core/data/datasource/AndroidUnityInfoDataSource;Lg51;LKG;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "LTi2;", "incrementLoadRequestCount", "()V", "incrementLoadRequestAdmCount", "incrementBannerLoadRequestCount", "incrementBannerLoadRequestAdmCount", "incrementBannerImpressionCount", "incrementGlobalAdsFocusChangeCount", "", "timeMs", "addTimeToGlobalAdsFocusTime", "(I)V", "incrementFocusChangeCount", "ms", "setInitializationLatency", "setLastLoadLatency", "incrementAllErrorsCount", "incrementCacheTimeoutErrorsCount", "incrementSuccessCount", "incrementTokenSequenceNumber", "incrementTokenWinsCount", "incrementTokenStartsCount", "resetTokenCounters", "Lkotlin/Function1;", "Lcom/unity3d/ads/core/data/model/InitializationState;", "transform", "getAndUpdateInitializationState", "(Lkotlin/jvm/functions/Function1;)Lcom/unity3d/ads/core/data/model/InitializationState;", "Lus;", "getGatewayCache", "(LyF;)Ljava/lang/Object;", "value", "setGatewayCache", "(Lus;LyF;)Ljava/lang/Object;", "getPrivacy", "setPrivacy", "getPrivacyFsm", "setPrivacyFsm", "persistNativeConfiguration", "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "Lcom/unity3d/ads/core/data/datasource/AndroidUnityInfoDataSource;", "LW31;", "_sdkConfiguration", "LW31;", "", "isInit", "Ly90;", "persistedNativeConfiguration", "Ly90;", "LS31;", "Lcom/unity3d/ads/core/data/model/SessionChange;", "_onChange", "LS31;", "LmT1;", "onChange", "LmT1;", "getOnChange", "()LmT1;", "", "_gameId", "_sessionId", "_isTestModeEnabled", "LkR1;", "_sessionCounters", "Lcom/unity3d/ads/core/data/model/TokenCounters;", "_tokenCounters", "Lcom/unity3d/ads/core/data/model/exception/InitializationException;", "_initializationError", "_sessionToken", "_currentState", "_gatewayUrl", "_initializationState", "", "Llw0;", "_requestUrlOverride", "_headerBiddingTokenCounter", "_shouldInitialize", "_isFirstInitAttempt", "Lcom/unity3d/ads/core/data/model/InitializationConfigurationInternal;", "initializationConfiguration", "Lcom/unity3d/ads/core/data/model/InitializationConfigurationInternal;", "getInitializationConfiguration", "()Lcom/unity3d/ads/core/data/model/InitializationConfigurationInternal;", "setInitializationConfiguration", "(Lcom/unity3d/ads/core/data/model/InitializationConfigurationInternal;)V", "getGameId", "()Ljava/lang/String;", "setGameId", "(Ljava/lang/String;)V", AndroidGetAdPlayerContext.KEY_GAME_ID, "getSessionId", "()Lus;", "sessionId", "isTestModeEnabled", "()Z", "getSessionCounters", "()LkR1;", "setSessionCounters", "(LkR1;)V", "sessionCounters", "getTokenCounters", "()Lcom/unity3d/ads/core/data/model/TokenCounters;", "setTokenCounters", "(Lcom/unity3d/ads/core/data/model/TokenCounters;)V", "tokenCounters", "getInitializationError", "()Lcom/unity3d/ads/core/data/model/exception/InitializationException;", "setInitializationError", "(Lcom/unity3d/ads/core/data/model/exception/InitializationException;)V", "initializationError", "getSessionToken", "setSessionToken", "(Lus;)V", "sessionToken", "getGatewayState", "setGatewayState", "gatewayState", "getNativeConfiguration", "()Lg51;", "setNativeConfiguration", "(Lg51;)V", "nativeConfiguration", "getGatewayUrl", "setGatewayUrl", "getInitializationState", "()Lcom/unity3d/ads/core/data/model/InitializationState;", "setInitializationState", "(Lcom/unity3d/ads/core/data/model/InitializationState;)V", "initializationState", "getRequestUrlOverrides", "()Ljava/util/List;", "setRequestUrlOverrides", "(Ljava/util/List;)V", "requestUrlOverrides", "getObserveInitializationState", "()Ly90;", "observeInitializationState", "isSdkInitialized", "isNativeConfigReady", "isDiagnosticsEnabled", "Ld51;", "getFeatureFlags", "()Ld51;", "featureFlags", "getHeaderBiddingTokenCounter", "()I", "headerBiddingTokenCounter", "getShouldInitialize", "setShouldInitialize", "(Z)V", "shouldInitialize", "isOmEnabled", "isFirstInitAttempt", "getUnityInstallationId", "unityInstallationId", "getUnityMegaSessionId", "unityMegaSessionId", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidSessionRepository implements SessionRepository {
    private final W31 _currentState;
    private W31 _gameId;
    private final W31 _gatewayUrl;
    private final W31 _headerBiddingTokenCounter;
    private final W31 _initializationError;
    private final W31 _initializationState;
    private final W31 _isFirstInitAttempt;
    private final W31 _isTestModeEnabled;
    private S31 _onChange;
    private final W31 _requestUrlOverride;
    private final W31 _sdkConfiguration;
    private final W31 _sessionCounters;
    private final W31 _sessionId;
    private final W31 _sessionToken;
    private final W31 _shouldInitialize;
    private final W31 _tokenCounters;
    private final ByteStringDataSource fsmDataSource;
    private final ByteStringDataSource gatewayCacheDataSource;
    private InitializationConfigurationInternal initializationConfiguration;
    private final W31 isInit;
    private final ByteStringDataSource nativeConfigDataSource;
    private final InterfaceC12085mT1 onChange;
    private final InterfaceC13999y90 persistedNativeConfiguration;
    private final ByteStringDataSource privacyDataSource;
    private final AndroidUnityInfoDataSource unityInfoDataSource;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository$1", m28806f = "AndroidSessionRepository.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.INIT_TO_FAIL_CALLBACK_DURATION_MS_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$1 */
    public static final class C57531 extends P32 implements Function2 {
        final /* synthetic */ SendDiagnosticEvent $sendDiagnosticEvent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57531(SendDiagnosticEvent sendDiagnosticEvent, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$sendDiagnosticEvent = sendDiagnosticEvent;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return AndroidSessionRepository.this.new C57531(this.$sendDiagnosticEvent, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C57531) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            try {
                if (i == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    ByteStringDataSource byteStringDataSource = AndroidSessionRepository.this.nativeConfigDataSource;
                    this.label = 1;
                    obj = byteStringDataSource.get(this);
                    if (obj == enumC1281TG) {
                        return enumC1281TG;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC13426uh0.m34954S(obj);
                }
                AbstractC8264us data = ((ByteStringStoreOuterClass.ByteStringStore) obj).getData();
                if (!data.isEmpty()) {
                    W31 w31 = AndroidSessionRepository.this._sdkConfiguration;
                    C11051g51 m29697O = C11051g51.m29697O(data);
                    AbstractC10379bz0.m10864p(m29697O, "parseFrom(...)");
                    C11037g02 c11037g02 = (C11037g02) w31;
                    c11037g02.getClass();
                    c11037g02.m29682k(null, m29697O);
                }
            } catch (Exception e) {
                SendDiagnosticEvent sendDiagnosticEvent = this.$sendDiagnosticEvent;
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown";
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_initialize_missed_native_parsing", (Double) null, AbstractC0804Lz.m4599p("debugReason", message), (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, 250, (Object) null);
            }
            W31 w312 = AndroidSessionRepository.this.isInit;
            Boolean bool = Boolean.TRUE;
            C11037g02 c11037g022 = (C11037g02) w312;
            c11037g022.getClass();
            c11037g022.m29682k(null, bool);
            return Ti2.f14964a;
        }
    }

    public /* synthetic */ AndroidSessionRepository(ByteStringDataSource byteStringDataSource, ByteStringDataSource byteStringDataSource2, ByteStringDataSource byteStringDataSource3, ByteStringDataSource byteStringDataSource4, AndroidUnityInfoDataSource androidUnityInfoDataSource, C11051g51 c11051g51, AbstractC0685KG abstractC0685KG, SendDiagnosticEvent sendDiagnosticEvent, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteStringDataSource, byteStringDataSource2, byteStringDataSource3, byteStringDataSource4, androidUnityInfoDataSource, c11051g51, abstractC0685KG, sendDiagnosticEvent, str);
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void addTimeToGlobalAdsFocusTime(int timeMs) {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31513t(c11592jR1.m31502i() + timeMs);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public InitializationState getAndUpdateInitializationState(Function1 transform) {
        C11037g02 c11037g02;
        Object value;
        AbstractC10379bz0.m10865q(transform, "transform");
        W31 w31 = this._initializationState;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, transform.invoke(value)));
        return (InitializationState) value;
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public C10562d51 getFeatureFlags() {
        C10562d51 m29732z = getNativeConfiguration().m29732z();
        AbstractC10379bz0.m10864p(m29732z, "getFeatureFlags(...)");
        return m29732z;
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public String getGameId() {
        C11037g02 c11037g02;
        Object value;
        String gameId;
        W31 w31 = this._gameId;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            gameId = ClientProperties.getGameId();
            if (gameId == null) {
                gameId = null;
            }
        } while (!c11037g02.m29680i(value, gameId));
        return gameId;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getGatewayCache(p000.InterfaceC8489yF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.unity3d.ads.core.data.repository.AndroidSessionRepository$getGatewayCache$1
            if (r0 == 0) goto L13
            r0 = r5
            com.unity3d.ads.core.data.repository.AndroidSessionRepository$getGatewayCache$1 r0 = (com.unity3d.ads.core.data.repository.AndroidSessionRepository$getGatewayCache$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.data.repository.AndroidSessionRepository$getGatewayCache$1 r0 = new com.unity3d.ads.core.data.repository.AndroidSessionRepository$getGatewayCache$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            com.unity3d.ads.core.data.datasource.ByteStringDataSource r5 = r4.gatewayCacheDataSource
            r0.label = r3
            java.lang.Object r5 = r5.get(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            com.unity3d.ads.datastore.ByteStringStoreOuterClass$ByteStringStore r5 = (com.unity3d.ads.datastore.ByteStringStoreOuterClass.ByteStringStore) r5
            us r5 = r5.getData()
            java.lang.String r0 = "getData(...)"
            p000.AbstractC10379bz0.m10864p(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidSessionRepository.getGatewayCache(yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public AbstractC8264us getGatewayState() {
        return (AbstractC8264us) ((C11037g02) this._currentState).getValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public String getGatewayUrl() {
        return (String) ((C11037g02) this._gatewayUrl).getValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public int getHeaderBiddingTokenCounter() {
        C11037g02 c11037g02;
        Object value;
        Number number;
        W31 w31 = this._headerBiddingTokenCounter;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            number = (Number) value;
        } while (!c11037g02.m29680i(value, Integer.valueOf(number.intValue() + 1)));
        return number.intValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public InitializationConfigurationInternal getInitializationConfiguration() {
        return this.initializationConfiguration;
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public InitializationException getInitializationError() {
        return (InitializationException) ((C11037g02) this._initializationError).getValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public InitializationState getInitializationState() {
        return (InitializationState) ((C11037g02) this._initializationState).getValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public C11051g51 getNativeConfiguration() {
        if (((Boolean) ((C11037g02) this.isInit).getValue()).booleanValue()) {
            return (C11051g51) ((C11037g02) this._sdkConfiguration).getValue();
        }
        return (C11051g51) AbstractC13263th0.m34699T(C12505p00.f54523a, new AndroidSessionRepository$nativeConfiguration$1(this, null));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public InterfaceC13999y90 getObserveInitializationState() {
        return this._initializationState;
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public InterfaceC12085mT1 getOnChange() {
        return this.onChange;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getPrivacy(p000.InterfaceC8489yF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacy$1
            if (r0 == 0) goto L13
            r0 = r5
            com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacy$1 r0 = (com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacy$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacy$1 r0 = new com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacy$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            com.unity3d.ads.core.data.datasource.ByteStringDataSource r5 = r4.privacyDataSource
            r0.label = r3
            java.lang.Object r5 = r5.get(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            com.unity3d.ads.datastore.ByteStringStoreOuterClass$ByteStringStore r5 = (com.unity3d.ads.datastore.ByteStringStoreOuterClass.ByteStringStore) r5
            us r5 = r5.getData()
            java.lang.String r0 = "getData(...)"
            p000.AbstractC10379bz0.m10864p(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidSessionRepository.getPrivacy(yF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getPrivacyFsm(p000.InterfaceC8489yF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacyFsm$1
            if (r0 == 0) goto L13
            r0 = r5
            com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacyFsm$1 r0 = (com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacyFsm$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacyFsm$1 r0 = new com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacyFsm$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            com.unity3d.ads.core.data.datasource.ByteStringDataSource r5 = r4.fsmDataSource
            r0.label = r3
            java.lang.Object r5 = r5.get(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            com.unity3d.ads.datastore.ByteStringStoreOuterClass$ByteStringStore r5 = (com.unity3d.ads.datastore.ByteStringStoreOuterClass.ByteStringStore) r5
            us r5 = r5.getData()
            java.lang.String r0 = "getData(...)"
            p000.AbstractC10379bz0.m10864p(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidSessionRepository.getPrivacyFsm(yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public List<C12001lw0> getRequestUrlOverrides() {
        return (List) ((C11037g02) this._requestUrlOverride).getValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public C11755kR1 getSessionCounters() {
        return (C11755kR1) ((C11037g02) this._sessionCounters).getValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public AbstractC8264us getSessionId() {
        return (AbstractC8264us) ((C11037g02) this._sessionId).getValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public AbstractC8264us getSessionToken() {
        return (AbstractC8264us) ((C11037g02) this._sessionToken).getValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public boolean getShouldInitialize() {
        return ((Boolean) ((C11037g02) this._shouldInitialize).getValue()).booleanValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public TokenCounters getTokenCounters() {
        return (TokenCounters) ((C11037g02) this._tokenCounters).getValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public String getUnityInstallationId() {
        return this.unityInfoDataSource.getUnityInstallationId();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public String getUnityMegaSessionId() {
        return this.unityInfoDataSource.getUnityMegaSessionId();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementAllErrorsCount() {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31506m(c11592jR1.m31495b() + 1);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementBannerImpressionCount() {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31507n(c11592jR1.m31496c() + 1);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementBannerLoadRequestAdmCount() {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31509p(c11592jR1.m31498e() + 1);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementBannerLoadRequestCount() {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31508o(c11592jR1.m31497d() + 1);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementCacheTimeoutErrorsCount() {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31510q(c11592jR1.m31499f() + 1);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementFocusChangeCount() {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31511r(c11592jR1.m31500g() + 1);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementGlobalAdsFocusChangeCount() {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31512s(c11592jR1.m31501h() + 1);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementLoadRequestAdmCount() {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31517x(c11592jR1.m31504k() + 1);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementLoadRequestCount() {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31516w(c11592jR1.m31503j() + 1);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementSuccessCount() {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31518y(c11592jR1.m31505l() + 1);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementTokenSequenceNumber() {
        C11037g02 c11037g02;
        Object value;
        TokenCounters tokenCounters;
        W31 w31 = this._tokenCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            tokenCounters = (TokenCounters) value;
        } while (!c11037g02.m29680i(value, TokenCounters.copy$default(tokenCounters, tokenCounters.getSeq() + 1, 0, 0, 6, null)));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementTokenStartsCount() {
        C11037g02 c11037g02;
        Object value;
        TokenCounters tokenCounters;
        W31 w31 = this._tokenCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            tokenCounters = (TokenCounters) value;
        } while (!c11037g02.m29680i(value, TokenCounters.copy$default(tokenCounters, 0, 0, tokenCounters.getStarts() + 1, 3, null)));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void incrementTokenWinsCount() {
        C11037g02 c11037g02;
        Object value;
        TokenCounters tokenCounters;
        W31 w31 = this._tokenCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            tokenCounters = (TokenCounters) value;
        } while (!c11037g02.m29680i(value, TokenCounters.copy$default(tokenCounters, 0, tokenCounters.getWins() + 1, 0, 5, null)));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public boolean isDiagnosticsEnabled() {
        return getNativeConfiguration().m29729w().m10551l();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public boolean isFirstInitAttempt() {
        C11037g02 c11037g02;
        Object value;
        Boolean bool;
        W31 w31 = this._isFirstInitAttempt;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!c11037g02.m29680i(value, Boolean.FALSE));
        return bool.booleanValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public boolean isNativeConfigReady() {
        return ((Boolean) ((C11037g02) this.isInit).getValue()).booleanValue();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public boolean isOmEnabled() {
        return getNativeConfiguration().m29731y();
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public boolean isSdkInitialized() {
        return getInitializationState() == InitializationState.INITIALIZED;
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public boolean isTestModeEnabled() {
        C11037g02 c11037g02;
        Object value;
        boolean isTestMode;
        W31 w31 = this._isTestModeEnabled;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            ((Boolean) value).getClass();
            isTestMode = SdkProperties.isTestMode();
        } while (!c11037g02.m29680i(value, Boolean.valueOf(isTestMode)));
        return isTestMode;
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public Object persistNativeConfiguration(InterfaceC8489yF interfaceC8489yF) {
        ByteStringDataSource byteStringDataSource = this.nativeConfigDataSource;
        AbstractC8264us byteString = getNativeConfiguration().toByteString();
        AbstractC10379bz0.m10864p(byteString, "toByteString(...)");
        Object obj = byteStringDataSource.set(byteString, interfaceC8489yF);
        return obj == EnumC1281TG.f14601a ? obj : Ti2.f14964a;
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void resetTokenCounters() {
        C11037g02 c11037g02;
        Object value;
        W31 w31 = this._tokenCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, new TokenCounters(0, 0, 0)));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setGameId(String str) {
        C11037g02 c11037g02;
        Object value;
        W31 w31 = this._gameId;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            ClientProperties.setGameId(str);
        } while (!c11037g02.m29680i(value, str));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public Object setGatewayCache(AbstractC8264us abstractC8264us, InterfaceC8489yF interfaceC8489yF) {
        Object obj = this.gatewayCacheDataSource.set(abstractC8264us, interfaceC8489yF);
        return obj == EnumC1281TG.f14601a ? obj : Ti2.f14964a;
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setGatewayState(AbstractC8264us abstractC8264us) {
        C11037g02 c11037g02;
        Object value;
        AbstractC10379bz0.m10865q(abstractC8264us, "value");
        W31 w31 = this._currentState;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, abstractC8264us));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setGatewayUrl(String str) {
        C11037g02 c11037g02;
        Object value;
        AbstractC10379bz0.m10865q(str, "value");
        W31 w31 = this._gatewayUrl;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, str));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setInitializationConfiguration(InitializationConfigurationInternal initializationConfigurationInternal) {
        this.initializationConfiguration = initializationConfigurationInternal;
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setInitializationError(InitializationException initializationException) {
        C11037g02 c11037g02;
        Object value;
        W31 w31 = this._initializationError;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, initializationException));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setInitializationLatency(int ms) {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31514u(ms);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setInitializationState(InitializationState initializationState) {
        C11037g02 c11037g02;
        Object value;
        AbstractC10379bz0.m10865q(initializationState, "value");
        W31 w31 = this._initializationState;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, initializationState));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setLastLoadLatency(int ms) {
        C11037g02 c11037g02;
        Object value;
        AbstractC3086e build;
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            AbstractC9042Hf0 m36801toBuilder = ((C11755kR1) value).m36801toBuilder();
            AbstractC10379bz0.m10864p(m36801toBuilder, "toBuilder(...)");
            C11592jR1 c11592jR1 = (C11592jR1) m36801toBuilder;
            c11592jR1.m31515v(ms);
            build = c11592jR1.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
        } while (!c11037g02.m29680i(value, (C11755kR1) build));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setNativeConfiguration(C11051g51 c11051g51) {
        C11037g02 c11037g02;
        Object value;
        AbstractC10379bz0.m10865q(c11051g51, "value");
        W31 w31 = this._sdkConfiguration;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, c11051g51));
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005a, code lost:
    
        if (r7.emit(r2, r0) != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r7.set(r6, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object setPrivacy(p000.AbstractC8264us r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacy$1
            if (r0 == 0) goto L13
            r0 = r7
            com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacy$1 r0 = (com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacy$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacy$1 r0 = new com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacy$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r7)
            goto L5d
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            us r6 = (p000.AbstractC8264us) r6
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4a
        L3a:
            p000.AbstractC13426uh0.m34954S(r7)
            com.unity3d.ads.core.data.datasource.ByteStringDataSource r7 = r5.privacyDataSource
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.set(r6, r0)
            if (r7 != r1) goto L4a
            goto L5c
        L4a:
            S31 r7 = r5._onChange
            com.unity3d.ads.core.data.model.SessionChange$UserConsentChange r2 = new com.unity3d.ads.core.data.model.SessionChange$UserConsentChange
            r2.<init>(r6)
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = r7.emit(r2, r0)
            if (r6 != r1) goto L5d
        L5c:
            return r1
        L5d:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidSessionRepository.setPrivacy(us, yF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005a, code lost:
    
        if (r7.emit(r2, r0) != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r7.set(r6, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object setPrivacyFsm(p000.AbstractC8264us r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacyFsm$1
            if (r0 == 0) goto L13
            r0 = r7
            com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacyFsm$1 r0 = (com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacyFsm$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacyFsm$1 r0 = new com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacyFsm$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r7)
            goto L5d
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$0
            us r6 = (p000.AbstractC8264us) r6
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4a
        L3a:
            p000.AbstractC13426uh0.m34954S(r7)
            com.unity3d.ads.core.data.datasource.ByteStringDataSource r7 = r5.fsmDataSource
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.set(r6, r0)
            if (r7 != r1) goto L4a
            goto L5c
        L4a:
            S31 r7 = r5._onChange
            com.unity3d.ads.core.data.model.SessionChange$PrivacyFsmChange r2 = new com.unity3d.ads.core.data.model.SessionChange$PrivacyFsmChange
            r2.<init>(r6)
            r6 = 0
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = r7.emit(r2, r0)
            if (r6 != r1) goto L5d
        L5c:
            return r1
        L5d:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidSessionRepository.setPrivacyFsm(us, yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setRequestUrlOverrides(List<C12001lw0> list) {
        C11037g02 c11037g02;
        Object value;
        AbstractC10379bz0.m10865q(list, "value");
        W31 w31 = this._requestUrlOverride;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, list));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setSessionCounters(C11755kR1 c11755kR1) {
        C11037g02 c11037g02;
        Object value;
        AbstractC10379bz0.m10865q(c11755kR1, "value");
        W31 w31 = this._sessionCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, c11755kR1));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setSessionToken(AbstractC8264us abstractC8264us) {
        C11037g02 c11037g02;
        Object value;
        AbstractC10379bz0.m10865q(abstractC8264us, "value");
        W31 w31 = this._sessionToken;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, abstractC8264us));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setShouldInitialize(boolean z) {
        C11037g02 c11037g02;
        Object value;
        W31 w31 = this._shouldInitialize;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            ((Boolean) value).getClass();
        } while (!c11037g02.m29680i(value, Boolean.valueOf(z)));
    }

    @Override // com.unity3d.ads.core.data.repository.SessionRepository
    public void setTokenCounters(TokenCounters tokenCounters) {
        C11037g02 c11037g02;
        Object value;
        AbstractC10379bz0.m10865q(tokenCounters, "value");
        W31 w31 = this._tokenCounters;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
        } while (!c11037g02.m29680i(value, tokenCounters));
    }

    private AndroidSessionRepository(ByteStringDataSource byteStringDataSource, ByteStringDataSource byteStringDataSource2, ByteStringDataSource byteStringDataSource3, ByteStringDataSource byteStringDataSource4, AndroidUnityInfoDataSource androidUnityInfoDataSource, C11051g51 c11051g51, AbstractC0685KG abstractC0685KG, SendDiagnosticEvent sendDiagnosticEvent, String str) {
        AbstractC10379bz0.m10865q(byteStringDataSource, "gatewayCacheDataSource");
        AbstractC10379bz0.m10865q(byteStringDataSource2, "privacyDataSource");
        AbstractC10379bz0.m10865q(byteStringDataSource3, "fsmDataSource");
        AbstractC10379bz0.m10865q(byteStringDataSource4, "nativeConfigDataSource");
        AbstractC10379bz0.m10865q(androidUnityInfoDataSource, "unityInfoDataSource");
        AbstractC10379bz0.m10865q(c11051g51, "defaultNativeConfiguration");
        AbstractC10379bz0.m10865q(abstractC0685KG, "dispatcher");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(str, "gatewayUrl");
        this.gatewayCacheDataSource = byteStringDataSource;
        this.privacyDataSource = byteStringDataSource2;
        this.fsmDataSource = byteStringDataSource3;
        this.nativeConfigDataSource = byteStringDataSource4;
        this.unityInfoDataSource = androidUnityInfoDataSource;
        C11037g02 m2690d = AbstractC8978Ga2.m2690d(c11051g51);
        this._sdkConfiguration = m2690d;
        C11037g02 m2690d2 = AbstractC8978Ga2.m2690d(Boolean.FALSE);
        this.isInit = m2690d2;
        AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(abstractC0685KG), null, null, new C57531(sendDiagnosticEvent, null), 3);
        final C6742iA c6742iA = new C6742iA((InterfaceC13999y90) m2690d, m2690d2, (InterfaceC9040He0) new AndroidSessionRepository$persistedNativeConfiguration$1(null));
        final InterfaceC13999y90 interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1

            @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1$2 */
            public static final class C57512<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1$2", m28806f = "AndroidSessionRepository.kt", m28807l = {50}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C57512.this.emit(null, this);
                    }
                }

                public C57512(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1.C57512.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1$2$1 r0 = (com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1.C57512.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1$2$1 r0 = new com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L4a
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        r2 = r5
                        kotlin.Pair r2 = (kotlin.Pair) r2
                        java.lang.Object r2 = r2.f51158b
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                        boolean r2 = r2.booleanValue()
                        if (r2 == 0) goto L4a
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L4a
                        return r1
                    L4a:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$filter$1.C57512.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C57512(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        this.persistedNativeConfiguration = new InterfaceC13999y90() { // from class: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1

            @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1$2 */
            public static final class C57522<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1$2", m28806f = "AndroidSessionRepository.kt", m28807l = {50}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C57522.this.emit(null, this);
                    }
                }

                public C57522(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1.C57522.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1$2$1 r0 = (com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1.C57522.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1$2$1 r0 = new com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L41
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        kotlin.Pair r5 = (kotlin.Pair) r5
                        java.lang.Object r5 = r5.f51157a
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L41
                        return r1
                    L41:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidSessionRepository$special$$inlined$map$1.C57522.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C57522(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        C12577pT1 m7245d = U51.m7245d(0, 0, null, 7);
        this._onChange = m7245d;
        this.onChange = new C13034sD1(m7245d);
        String gameId = ClientProperties.getGameId();
        this._gameId = AbstractC8978Ga2.m2690d(gameId == null ? null : gameId);
        UUID fromString = UUID.fromString(SessionIdReader.INSTANCE.getSessionId());
        AbstractC10379bz0.m10864p(fromString, "fromString(...)");
        this._sessionId = AbstractC8978Ga2.m2690d(ProtobufExtensionsKt.toByteString(fromString));
        this._isTestModeEnabled = AbstractC8978Ga2.m2690d(Boolean.valueOf(SdkProperties.isTestMode()));
        this._sessionCounters = AbstractC8978Ga2.m2690d(C11755kR1.m31921D().build());
        this._tokenCounters = AbstractC8978Ga2.m2690d(new TokenCounters(0, 0, 0));
        this._initializationError = AbstractC8978Ga2.m2690d(null);
        C8065rs c8065rs = AbstractC8264us.f58684b;
        this._sessionToken = AbstractC8978Ga2.m2690d(c8065rs);
        this._currentState = AbstractC8978Ga2.m2690d(c8065rs);
        this._gatewayUrl = AbstractC8978Ga2.m2690d(str);
        this._initializationState = AbstractC8978Ga2.m2690d(InitializationState.NOT_INITIALIZED);
        this._requestUrlOverride = AbstractC8978Ga2.m2690d(C12994s00.f56619a);
        this._headerBiddingTokenCounter = AbstractC8978Ga2.m2690d(0);
        Boolean bool = Boolean.TRUE;
        this._shouldInitialize = AbstractC8978Ga2.m2690d(bool);
        this._isFirstInitAttempt = AbstractC8978Ga2.m2690d(bool);
    }

    public /* synthetic */ AndroidSessionRepository(ByteStringDataSource byteStringDataSource, ByteStringDataSource byteStringDataSource2, ByteStringDataSource byteStringDataSource3, ByteStringDataSource byteStringDataSource4, AndroidUnityInfoDataSource androidUnityInfoDataSource, C11051g51 c11051g51, AbstractC0685KG abstractC0685KG, SendDiagnosticEvent sendDiagnosticEvent, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteStringDataSource, byteStringDataSource2, byteStringDataSource3, byteStringDataSource4, androidUnityInfoDataSource, c11051g51, abstractC0685KG, sendDiagnosticEvent, (i & 256) != 0 ? GatewayUrl.m36821constructorimpl(UnityAdsConstants.DefaultUrls.GATEWAY_URL) : str, null);
    }
}
