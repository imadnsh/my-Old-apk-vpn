package com.adapty.internal.data.cache;

import com.adapty.errors.AdaptyError;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.internal.data.models.AnalyticsData;
import com.adapty.internal.data.models.CrossPlacementInfo;
import com.adapty.internal.data.models.FallbackPaywallsInfo;
import com.adapty.internal.data.models.FallbackVariations;
import com.adapty.internal.data.models.FlowDto;
import com.adapty.internal.data.models.FlowViewConfig;
import com.adapty.internal.data.models.InstallData;
import com.adapty.internal.data.models.InstallRegistrationResponseData;
import com.adapty.internal.data.models.InstallationMeta;
import com.adapty.internal.data.models.NetConfig;
import com.adapty.internal.data.models.Onboarding;
import com.adapty.internal.data.models.ProductDto;
import com.adapty.internal.data.models.ProductPALMappings;
import com.adapty.internal.data.models.ProfileDto;
import com.adapty.internal.data.models.SyncedPurchase;
import com.adapty.internal.data.models.Variation;
import com.adapty.internal.data.models.requests.ValidateReceiptRequest;
import com.adapty.internal.domain.VariationType;
import com.adapty.internal.domain.models.IdentityParams;
import com.adapty.internal.utils.FallbackPaywallRetriever;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.models.AdaptyConfig;
import com.adapty.utils.FileLocation;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13019s81;
import p000.AbstractC7626li;
import p000.AbstractC8323vk;
import p000.C13157t00;
import p000.C13972y00;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC8489yF;
import p000.O90;
import p000.S31;
import p000.U51;

@Metadata(m32049d1 = {"\u0000ª\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u0086\u00022\u00020\u0001:\u0002\u0086\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001e¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u0017¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0017¢\u0006\u0004\b(\u0010$J\u000f\u0010)\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b)\u0010$J\u000f\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b+\u0010,J\u001d\u0010.\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010*0-¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010*¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0014¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0017¢\u0006\u0004\b5\u0010$J\u000f\u00106\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b:\u0010$J!\u0010=\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00172\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b=\u0010>J\r\u0010@\u001a\u00020?¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\u00142\u0006\u0010B\u001a\u00020?¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u0004\u0018\u00010?¢\u0006\u0004\bE\u0010FJ\u0015\u0010H\u001a\u00020\u00142\u0006\u0010G\u001a\u00020?¢\u0006\u0004\bH\u0010DJ\r\u0010J\u001a\u00020I¢\u0006\u0004\bJ\u0010KJ\u0015\u0010M\u001a\u00020\u00142\u0006\u0010L\u001a\u00020I¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020I¢\u0006\u0004\bO\u0010KJ\u0015\u0010P\u001a\u00020\u00142\u0006\u0010L\u001a\u00020I¢\u0006\u0004\bP\u0010NJ\r\u0010Q\u001a\u00020I¢\u0006\u0004\bQ\u0010KJ\u0015\u0010R\u001a\u00020\u00142\u0006\u0010L\u001a\u00020I¢\u0006\u0004\bR\u0010NJ\r\u0010S\u001a\u00020I¢\u0006\u0004\bS\u0010KJ\u0015\u0010T\u001a\u00020\u00142\u0006\u0010L\u001a\u00020I¢\u0006\u0004\bT\u0010NJ\r\u0010U\u001a\u00020\u0014¢\u0006\u0004\bU\u00104J\u000f\u0010V\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bV\u0010WJ\u0017\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010X\u001a\u00020\u0017¢\u0006\u0004\bZ\u0010[J#\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0001\u0018\u00010]2\u0006\u0010\\\u001a\u00020\u0017¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u0004\u0018\u00010I¢\u0006\u0004\b`\u0010aJ\u0013\u0010d\u001a\b\u0012\u0004\u0012\u00020c0b¢\u0006\u0004\bd\u0010eJ\u001b\u0010g\u001a\u00020\u00142\f\u0010f\u001a\b\u0012\u0004\u0012\u00020c0b¢\u0006\u0004\bg\u0010hJ\u0015\u0010k\u001a\u00020j2\u0006\u0010i\u001a\u00020?¢\u0006\u0004\bk\u0010lJ\u001d\u0010m\u001a\u00020\u00142\u0006\u0010f\u001a\u00020j2\u0006\u0010i\u001a\u00020?¢\u0006\u0004\bm\u0010nJ9\u0010u\u001a\u0004\u0018\u00010t2\u0006\u0010o\u001a\u00020\u00172\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00170b2\u0006\u0010r\u001a\u00020q2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010I¢\u0006\u0004\bu\u0010vJ\u001d\u0010x\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u00172\u0006\u0010w\u001a\u00020t¢\u0006\u0004\bx\u0010yJ+\u0010{\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0001\u0018\u00010]2\u0006\u0010z\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020\u0017¢\u0006\u0004\b{\u0010|J1\u0010~\u001a\u00020\u00142\u0006\u0010z\u001a\u00020\u00172\u0006\u0010\\\u001a\u00020\u00172\u0012\u0010}\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010]¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0017¢\u0006\u0005\b\u0080\u0001\u0010$J\u0018\u0010\u0082\u0001\u001a\u00020\u00142\u0007\u0010\u0081\u0001\u001a\u00020\u0017¢\u0006\u0005\b\u0082\u0001\u0010'J\u001a\u0010\u0085\u0001\u001a\u00020\u00142\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0013\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001a\u0010\u008b\u0001\u001a\u00020\u00142\b\u0010\u008a\u0001\u001a\u00030\u0087\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001a\u0010\u008d\u0001\u001a\u00020\u00142\b\u0010\u008a\u0001\u001a\u00030\u0087\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008c\u0001J\u0013\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001a\u0010\u0092\u0001\u001a\u00020\u00142\b\u0010\u0091\u0001\u001a\u00030\u008e\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J!\u0010\u0097\u0001\u001a\u00020\u00142\u000f\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010\u0094\u0001¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0013\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u0001¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001a\u0010\u009d\u0001\u001a\u00020\u00142\b\u0010\u009c\u0001\u001a\u00030\u0099\u0001¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0012\u0010\u009f\u0001\u001a\u0004\u0018\u00010 ¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001a\u0010£\u0001\u001a\u00020\u00142\b\u0010¢\u0001\u001a\u00030¡\u0001¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0019\u0010¦\u0001\u001a\u00020\u00142\u0007\u0010¥\u0001\u001a\u00020 ¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001f\u0010©\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030¨\u0001\u0018\u00010]¢\u0006\u0006\b©\u0001\u0010ª\u0001J#\u0010\u00ad\u0001\u001a\u00020\u00142\u0007\u0010«\u0001\u001a\u00020\u00172\b\u0010¬\u0001\u001a\u00030¨\u0001¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u0018\u0010¯\u0001\u001a\u00020\u00142\u0007\u0010«\u0001\u001a\u00020\u0017¢\u0006\u0005\b¯\u0001\u0010'J\u000f\u0010°\u0001\u001a\u00020I¢\u0006\u0005\b°\u0001\u0010KJ\u000f\u0010±\u0001\u001a\u00020\u0014¢\u0006\u0005\b±\u0001\u00104J\u000f\u0010²\u0001\u001a\u00020\u0014¢\u0006\u0005\b²\u0001\u00104J\u000f\u0010³\u0001\u001a\u00020\u0014¢\u0006\u0005\b³\u0001\u00104J\u000f\u0010´\u0001\u001a\u00020\u0014¢\u0006\u0005\b´\u0001\u00104J\u001d\u0010·\u0001\u001a\u0004\u0018\u00010\u00172\u0007\u0010«\u0001\u001a\u00020\u0017H\u0000¢\u0006\u0006\bµ\u0001\u0010¶\u0001J'\u0010»\u0001\u001a\u00020\u00142\u0013\u0010¸\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170]H\u0000¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0011\u0010¼\u0001\u001a\u0004\u0018\u00010\u0017¢\u0006\u0005\b¼\u0001\u0010$J\u000f\u0010½\u0001\u001a\u00020?¢\u0006\u0005\b½\u0001\u0010AJ+\u0010À\u0001\u001a\u00020\u00142\u0007\u0010«\u0001\u001a\u00020\u00172\u0007\u0010¾\u0001\u001a\u00020I2\u0007\u0010¿\u0001\u001a\u00020?¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J$\u0010Â\u0001\u001a\u0004\u0018\u00010I2\u0007\u0010«\u0001\u001a\u00020\u00172\u0007\u0010¿\u0001\u001a\u00020?¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u001e\u0010Ä\u0001\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u0019\u0010Æ\u0001\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u0017H\u0002¢\u0006\u0005\bÆ\u0001\u0010'J\u001a\u0010È\u0001\u001a\u00020\u00142\u0007\u0010Ç\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\bÈ\u0001\u0010'J\u001c\u0010Ê\u0001\u001a\u00020\u00142\t\u0010É\u0001\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0005\bÊ\u0001\u0010'J\u001a\u0010Ì\u0001\u001a\u00020\u00142\u0007\u0010Ë\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0005\bÌ\u0001\u0010'J\u0015\u0010Î\u0001\u001a\u0005\u0018\u00010Í\u0001H\u0002¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u001a\u0010Ð\u0001\u001a\u00020\u00172\u0006\u0010i\u001a\u00020?H\u0002¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J$\u0010Ô\u0001\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u00172\b\u0010Ó\u0001\u001a\u00030Ò\u0001H\u0002¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J$\u0010Ø\u0001\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u00172\b\u0010×\u0001\u001a\u00030Ö\u0001H\u0002¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u001a\u0010Ú\u0001\u001a\u00020\u00172\u0006\u0010o\u001a\u00020\u0017H\u0002¢\u0006\u0006\bÚ\u0001\u0010¶\u0001J\u001a\u0010Û\u0001\u001a\u00020\u00172\u0006\u0010o\u001a\u00020\u0017H\u0002¢\u0006\u0006\bÛ\u0001\u0010¶\u0001J\u001a\u0010Ü\u0001\u001a\u00020\u00172\u0006\u0010z\u001a\u00020\u0017H\u0002¢\u0006\u0006\bÜ\u0001\u0010¶\u0001J#\u0010Þ\u0001\u001a\u00020\u00172\u0006\u0010o\u001a\u00020\u00172\u0007\u0010Ý\u0001\u001a\u00020\u0017H\u0002¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\u0015\u0010à\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0002¢\u0006\u0006\bà\u0001\u0010\u0089\u0001J\u0015\u0010á\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0002¢\u0006\u0006\bá\u0001\u0010\u0090\u0001J!\u0010â\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030¨\u0001\u0018\u00010]H\u0002¢\u0006\u0006\bâ\u0001\u0010ª\u0001J0\u0010å\u0001\u001a\u00020\u00142\r\u0010ã\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170b2\r\u0010ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170bH\u0002¢\u0006\u0006\bå\u0001\u0010æ\u0001J;\u0010ê\u0001\u001a\u0004\u0018\u00018\u0000\"\u0007\b\u0000\u0010ç\u0001\u0018\u00012\u0007\u0010«\u0001\u001a\u00020\u00172\u0012\b\u0002\u0010é\u0001\u001a\u000b\u0012\u0004\u0012\u00028\u0000\u0018\u00010è\u0001H\u0082\b¢\u0006\u0006\bê\u0001\u0010ë\u0001J%\u0010ì\u0001\u001a\u00020\u00142\u0007\u0010«\u0001\u001a\u00020\u00172\b\u0010f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0006\bì\u0001\u0010í\u0001JM\u0010ó\u0001\u001a\u0004\u0018\u00018\u0001\"\u0005\b\u0000\u0010î\u0001\"\u0005\b\u0001\u0010ï\u0001*\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010ð\u00012\u0007\u0010«\u0001\u001a\u00028\u00002\u000e\u0010ò\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010ñ\u0001H\u0082\b¢\u0006\u0006\bó\u0001\u0010ô\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010õ\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010ö\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010÷\u0001R\u0015\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010÷\u0001R\u0015\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010÷\u0001R\u001d\u0010ø\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0001\u0010ù\u0001R#\u0010ú\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010ù\u0001R$\u0010ü\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\u0017\u0010þ\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010÷\u0001R*\u0010\u0080\u0002\u001a\u00030ÿ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0002\u0010\u0081\u0002\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002\"\u0006\b\u0084\u0002\u0010\u0085\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0087\u0002"}, m32050d2 = {"Lcom/adapty/internal/data/cache/CacheRepository;", "", "Lcom/adapty/internal/data/cache/PreferenceManager;", "preferenceManager", "Lcom/adapty/internal/utils/FallbackPaywallRetriever;", "fallbackPaywallRetriever", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "crossPlacementInfoLock", "productPALMappingLock", "validateDataLock", "Lcom/adapty/models/AdaptyConfig$ServerCluster;", "serverCluster", "<init>", "(Lcom/adapty/internal/data/cache/PreferenceManager;Lcom/adapty/internal/utils/FallbackPaywallRetriever;Ljava/util/concurrent/locks/ReentrantReadWriteLock;Ljava/util/concurrent/locks/ReentrantReadWriteLock;Ljava/util/concurrent/locks/ReentrantReadWriteLock;Lcom/adapty/models/AdaptyConfig$ServerCluster;)V", "Lcom/adapty/internal/data/models/ProfileDto;", "profile", "Lcom/adapty/internal/data/models/InstallationMeta;", "installationMeta", "Lcom/adapty/internal/utils/ProfileStateChange;", "profileStateChange", "LTi2;", "updateDataOnCreateProfile", "(Lcom/adapty/internal/data/models/ProfileDto;Lcom/adapty/internal/data/models/InstallationMeta;Lcom/adapty/internal/utils/ProfileStateChange;LyF;)Ljava/lang/Object;", "", "profileIdWhenRequestSent", "updateOnProfileReceived", "(Lcom/adapty/internal/data/models/ProfileDto;Ljava/lang/String;LyF;)Ljava/lang/Object;", "LS31;", "subscribeOnProfileChanges", "()LS31;", "Ly90;", "Lcom/adapty/utils/AdaptyResult;", "Lcom/adapty/internal/data/models/InstallRegistrationResponseData;", "subscribeOnInstallRegistration", "()Ly90;", "getAppKey", "()Ljava/lang/String;", "appKey", "saveAppKey", "(Ljava/lang/String;)V", "getProfileId", "getCustomerUserId", "Lcom/adapty/internal/domain/models/IdentityParams;", "getIdentityParams", "()Lcom/adapty/internal/domain/models/IdentityParams;", "Lkotlin/Pair;", "getUnsyncedAuthData", "()Lkotlin/Pair;", "newIdentityParams", "prepareIdentityParamsToSync", "(Lcom/adapty/internal/domain/models/IdentityParams;)V", "prepareProfileIdToSync", "()V", "getInstallationMetaId", "getInstallationMeta", "()Lcom/adapty/internal/data/models/InstallationMeta;", "saveLastSentInstallationMeta", "(Lcom/adapty/internal/data/models/InstallationMeta;)V", "getLastSentIp", "ip", "profileId", "saveLastSentIp", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getPurchasesHaveBeenSynced", "()Z", "synced", "setPurchasesHaveBeenSynced", "(Z)V", "getExternalAnalyticsEnabled", "()Ljava/lang/Boolean;", "enabled", "saveExternalAnalyticsEnabled", "", "getLastAppOpenedTime", "()J", "timeMillis", "saveLastAppOpenedTime", "(J)V", "getLastWebPaywallOpenedTime", "saveLastWebPaywallOpenedTime", "getLastWebPaywallProfileRefreshStartTime", "saveLastWebPaywallProfileRefreshStartTime", "getLastRequestedCrossPlacementInfoTime", "saveLastRequestedCrossPlacementInfoTime", "clearLastRequestedCrossPlacementInfoTime", "getProfile", "()Lcom/adapty/internal/data/models/ProfileDto;", "placementId", "Lcom/adapty/internal/data/models/FallbackVariations;", "getPaywallVariationsFallback", "(Ljava/lang/String;)Lcom/adapty/internal/data/models/FallbackVariations;", "viewConfigurationId", "", "getFlowViewConfigFallback", "(Ljava/lang/String;)Ljava/util/Map;", "getFallbackPaywallsSnapshotAt", "()Ljava/lang/Long;", "", "Lcom/adapty/internal/data/models/SyncedPurchase;", "getSyncedPurchases", "()Ljava/util/Set;", "data", "saveSyncedPurchases", "(Ljava/util/Set;)V", "isSystemLog", "Lcom/adapty/internal/data/models/AnalyticsData;", "getAnalyticsData", "(Z)Lcom/adapty/internal/data/models/AnalyticsData;", "saveAnalyticsData", "(Lcom/adapty/internal/data/models/AnalyticsData;Z)V", "id", "locales", "Lcom/adapty/internal/domain/VariationType;", "variationType", "maxAgeMillis", "Lcom/adapty/internal/data/models/Variation;", "getVariation", "(Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;", "variation", "saveVariation", "(Ljava/lang/String;Lcom/adapty/internal/data/models/Variation;)V", "flowId", "getFlowViewConfig", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "config", "saveFlowViewConfig", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getOnboardingVariationId", "onboardingVariationId", "saveOnboardingVariationId", "Lcom/adapty/utils/FileLocation;", "source", "saveFallback", "(Lcom/adapty/utils/FileLocation;)V", "Lcom/adapty/internal/data/models/CrossPlacementInfo;", "getCrossPlacementInfo", "()Lcom/adapty/internal/data/models/CrossPlacementInfo;", "crossPlacementInfo", "saveCrossPlacementInfo", "(Lcom/adapty/internal/data/models/CrossPlacementInfo;)V", "saveCrossPlacementInfoFromPaywall", "Lcom/adapty/internal/data/models/ProductPALMappings;", "getProductPALMappings", "()Lcom/adapty/internal/data/models/ProductPALMappings;", "productPALMappings", "saveProductPALMappings", "(Lcom/adapty/internal/data/models/ProductPALMappings;)V", "", "Lcom/adapty/internal/data/models/ProductDto;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "saveProductPALMappingsFromPaywall", "(Ljava/util/Collection;)V", "Lcom/adapty/internal/data/models/InstallData;", "getInstallData", "()Lcom/adapty/internal/data/models/InstallData;", "installData", "saveInstallData", "(Lcom/adapty/internal/data/models/InstallData;)V", "getInstallRegistrationResponseData", "()Lcom/adapty/internal/data/models/InstallRegistrationResponseData;", "Lcom/adapty/errors/AdaptyError;", "error", "saveInstallRegistrationResponseError", "(Lcom/adapty/errors/AdaptyError;)V", "installRegistrationResponseData", "saveInstallRegistrationResponseData", "(Lcom/adapty/internal/data/models/InstallRegistrationResponseData;)V", "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;", "getUnsyncedValidateData", "()Ljava/util/Map;", "key", "validateData", "saveUnsyncedValidateData", "(Ljava/lang/String;Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;)V", "removeUnsyncedValidateData", "getSessionCount", "incrementSessionCount", "clearOnLogout", "clearSyncedPurchases", "clearOnAppKeyChanged", "getString$adapty_release", "(Ljava/lang/String;)Ljava/lang/String;", "getString", AdaptyImmutableMapTypeAdapterFactory.MAP, "saveRequestOrResponseLatestData$adapty_release", "(Ljava/util/Map;)V", "saveRequestOrResponseLatestData", "getSessionId", "hasLocalProfile", "value", "isPersisted", "setLongValue", "(Ljava/lang/String;JZ)V", "getLongValue", "(Ljava/lang/String;Z)Ljava/lang/Long;", "saveProfile", "(Lcom/adapty/internal/data/models/ProfileDto;LyF;)Ljava/lang/Object;", "saveProfileId", "newProfileId", "onNewProfileIdReceived", "customerUserId", "saveCustomerUserId", "installationMetaId", "saveInstallationMetaId", "Lcom/adapty/internal/data/models/FallbackPaywallsInfo;", "getFallbackPaywallsMetaInfo", "()Lcom/adapty/internal/data/models/FallbackPaywallsInfo;", "getAnalyticsKey", "(Z)Ljava/lang/String;", "Lcom/adapty/internal/data/models/Onboarding;", "onboarding", "saveOnboarding", "(Ljava/lang/String;Lcom/adapty/internal/data/models/Onboarding;)V", "Lcom/adapty/internal/data/models/FlowDto;", "flow", "saveFlow", "(Ljava/lang/String;Lcom/adapty/internal/data/models/FlowDto;)V", "getOnboardingCacheKey", "getFlowCacheKey", "getFlowViewConfigCacheKey", "startPart", "getVariationCacheKey", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getCrossPlacementInfoInternal", "getProductPALMappingsInternal", "getUnsyncedValidateDataInternal", "containsKeys", "startsWithKeys", "clearData", "(Ljava/util/Set;Ljava/util/Set;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Class;", "classOfT", "getData", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "saveData", "(Ljava/lang/String;Ljava/lang/Object;)V", "K", "V", "Ljava/util/concurrent/ConcurrentMap;", "Lkotlin/Function0;", "defaultValue", "safeGetOrPut", "(Ljava/util/concurrent/ConcurrentMap;Ljava/lang/Object;Lte0;)Ljava/lang/Object;", "Lcom/adapty/internal/data/cache/PreferenceManager;", "Lcom/adapty/internal/utils/FallbackPaywallRetriever;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "currentProfile", "LS31;", "installRegistration", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "Ljava/util/concurrent/ConcurrentHashMap;", "installationMetaLock", "Lcom/adapty/internal/data/models/NetConfig;", "netConfig", "Lcom/adapty/internal/data/models/NetConfig;", "getNetConfig", "()Lcom/adapty/internal/data/models/NetConfig;", "setNetConfig", "(Lcom/adapty/internal/data/models/NetConfig;)V", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CacheRepository {

    @Deprecated
    private static final int CURRENT_CACHED_FLOW_BUILDER_VERSION = 1;

    @Deprecated
    private static final int CURRENT_CACHED_FLOW_VERSION = 1;

    @Deprecated
    private static final int CURRENT_CACHED_ONBOARDING_VERSION = 1;

    @Deprecated
    private static final int CURRENT_CACHED_PRODUCT_PAL_MAPPING_VERSION = 2;
    private static final Companion Companion = new Companion(null);
    private final ConcurrentHashMap<String, Object> cache;
    private final ReentrantReadWriteLock crossPlacementInfoLock;
    private final S31 currentProfile;
    private final FallbackPaywallRetriever fallbackPaywallRetriever;
    private final S31 installRegistration;
    private final ReentrantReadWriteLock installationMetaLock;
    private volatile NetConfig netConfig;
    private final PreferenceManager preferenceManager;
    private final ReentrantReadWriteLock productPALMappingLock;
    private final ReentrantReadWriteLock validateDataLock;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/data/cache/CacheRepository$Companion;", "", "()V", "CURRENT_CACHED_FLOW_BUILDER_VERSION", "", "CURRENT_CACHED_FLOW_VERSION", "CURRENT_CACHED_ONBOARDING_VERSION", "CURRENT_CACHED_PRODUCT_PAL_MAPPING_VERSION", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VariationType.values().length];
            try {
                iArr[VariationType.Onboarding.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VariationType.Flow.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CacheRepository(PreferenceManager preferenceManager, FallbackPaywallRetriever fallbackPaywallRetriever, ReentrantReadWriteLock reentrantReadWriteLock, ReentrantReadWriteLock reentrantReadWriteLock2, ReentrantReadWriteLock reentrantReadWriteLock3, AdaptyConfig.ServerCluster serverCluster) {
        AbstractC10379bz0.m10865q(preferenceManager, "preferenceManager");
        AbstractC10379bz0.m10865q(fallbackPaywallRetriever, "fallbackPaywallRetriever");
        AbstractC10379bz0.m10865q(reentrantReadWriteLock, "crossPlacementInfoLock");
        AbstractC10379bz0.m10865q(reentrantReadWriteLock2, "productPALMappingLock");
        AbstractC10379bz0.m10865q(reentrantReadWriteLock3, "validateDataLock");
        AbstractC10379bz0.m10865q(serverCluster, "serverCluster");
        this.preferenceManager = preferenceManager;
        this.fallbackPaywallRetriever = fallbackPaywallRetriever;
        this.crossPlacementInfoLock = reentrantReadWriteLock;
        this.productPALMappingLock = reentrantReadWriteLock2;
        this.validateDataLock = reentrantReadWriteLock3;
        this.currentProfile = U51.m7245d(0, 0, null, 7);
        this.installRegistration = U51.m7245d(0, 0, null, 7);
        this.cache = new ConcurrentHashMap<>(32);
        this.installationMetaLock = new ReentrantReadWriteLock();
        this.netConfig = NetConfig.INSTANCE.createDefault(serverCluster);
    }

    private final void clearData(Set<String> containsKeys, Set<String> startsWithKeys) {
        Set<String> keysToRemove = this.preferenceManager.getKeysToRemove(containsKeys, startsWithKeys);
        ConcurrentHashMap<String, Object> concurrentHashMap = this.cache;
        Iterator<T> it = keysToRemove.iterator();
        while (it.hasNext()) {
            concurrentHashMap.remove((String) it.next());
        }
        this.preferenceManager.clearData(keysToRemove);
    }

    private final String getAnalyticsKey(boolean isSystemLog) {
        return isSystemLog ? CacheKeysKt.ANALYTICS_LOW_PRIORITY_DATA : CacheKeysKt.ANALYTICS_DATA;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.adapty.internal.data.models.CrossPlacementInfo getCrossPlacementInfoInternal() {
        /*
            r6 = this;
            java.util.concurrent.ConcurrentHashMap r0 = access$getCache$p(r6)
            java.lang.String r1 = "CROSS_PLACEMENT_INFO"
            java.lang.Object r2 = r0.get(r1)
            r3 = 0
            if (r2 != 0) goto L44
            com.adapty.internal.data.cache.PreferenceManager r2 = access$getPreferenceManager$p(r6)
            android.content.SharedPreferences r4 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r2)
            java.lang.String r4 = r4.getString(r1, r3)
            if (r4 == 0) goto L37
            boolean r5 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r2, r4)
            if (r5 == 0) goto L22
            goto L23
        L22:
            r4 = r3
        L23:
            if (r4 == 0) goto L37
            Ti0 r2 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r2)     // Catch: java.lang.Exception -> L37
            com.adapty.internal.data.cache.CacheRepository$getCrossPlacementInfoInternal$$inlined$getData$default$1 r5 = new com.adapty.internal.data.cache.CacheRepository$getCrossPlacementInfoInternal$$inlined$getData$default$1     // Catch: java.lang.Exception -> L37
            r5.<init>()     // Catch: java.lang.Exception -> L37
            java.lang.reflect.Type r5 = r5.getType()     // Catch: java.lang.Exception -> L37
            java.lang.Object r2 = r2.m7075e(r4, r5)     // Catch: java.lang.Exception -> L37
            goto L38
        L37:
            r2 = r3
        L38:
            if (r2 == 0) goto L43
            java.lang.Object r0 = r0.putIfAbsent(r1, r2)
            if (r0 != 0) goto L41
            goto L44
        L41:
            r2 = r0
            goto L44
        L43:
            r2 = r3
        L44:
            boolean r0 = r2 instanceof com.adapty.internal.data.cache.CacheEntity
            if (r0 != 0) goto L49
            r2 = r3
        L49:
            com.adapty.internal.data.cache.CacheEntity r2 = (com.adapty.internal.data.cache.CacheEntity) r2
            if (r2 == 0) goto L54
            java.lang.Object r0 = r2.getValue()
            r3 = r0
            com.adapty.internal.data.models.CrossPlacementInfo r3 = (com.adapty.internal.data.models.CrossPlacementInfo) r3
        L54:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getCrossPlacementInfoInternal():com.adapty.internal.data.models.CrossPlacementInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final <T> T getData(java.lang.String r6, java.lang.Class<T> r7) {
        /*
            r5 = this;
            java.util.concurrent.ConcurrentHashMap r0 = access$getCache$p(r5)
            java.lang.Object r1 = r0.get(r6)
            r2 = 0
            if (r1 != 0) goto L3d
            com.adapty.internal.data.cache.PreferenceManager r1 = access$getPreferenceManager$p(r5)
            android.content.SharedPreferences r3 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r1)
            java.lang.String r3 = r3.getString(r6, r2)
            if (r3 == 0) goto L37
            boolean r4 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r1, r3)
            if (r4 == 0) goto L20
            goto L21
        L20:
            r3 = r2
        L21:
            if (r3 == 0) goto L37
            if (r7 == 0) goto L30
            Ti0 r4 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r1)     // Catch: java.lang.Exception -> L37
            java.lang.Object r7 = r4.m7074d(r3, r7)     // Catch: java.lang.Exception -> L37
            if (r7 == 0) goto L30
            goto L38
        L30:
            com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r1)     // Catch: java.lang.Exception -> L37
            p000.AbstractC10379bz0.m10849c0()     // Catch: java.lang.Exception -> L37
            throw r2     // Catch: java.lang.Exception -> L37
        L37:
            r7 = r2
        L38:
            if (r7 == 0) goto L3d
            r0.putIfAbsent(r6, r7)
        L3d:
            p000.AbstractC10379bz0.m10849c0()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getData(java.lang.String, java.lang.Class):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object getData$default(com.adapty.internal.data.cache.CacheRepository r2, java.lang.String r3, java.lang.Class r4, int r5, java.lang.Object r6) {
        /*
            r5 = r5 & 2
            r6 = 0
            if (r5 == 0) goto L6
            r4 = r6
        L6:
            java.util.concurrent.ConcurrentHashMap r5 = access$getCache$p(r2)
            java.lang.Object r0 = r5.get(r3)
            if (r0 != 0) goto L42
            com.adapty.internal.data.cache.PreferenceManager r2 = access$getPreferenceManager$p(r2)
            android.content.SharedPreferences r0 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r2)
            java.lang.String r0 = r0.getString(r3, r6)
            if (r0 == 0) goto L3c
            boolean r1 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r2, r0)
            if (r1 == 0) goto L25
            goto L26
        L25:
            r0 = r6
        L26:
            if (r0 == 0) goto L3c
            if (r4 == 0) goto L35
            Ti0 r1 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r2)     // Catch: java.lang.Exception -> L3c
            java.lang.Object r4 = r1.m7074d(r0, r4)     // Catch: java.lang.Exception -> L3c
            if (r4 == 0) goto L35
            goto L3d
        L35:
            com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r2)     // Catch: java.lang.Exception -> L3c
            p000.AbstractC10379bz0.m10849c0()     // Catch: java.lang.Exception -> L3c
            throw r6     // Catch: java.lang.Exception -> L3c
        L3c:
            r4 = r6
        L3d:
            if (r4 == 0) goto L42
            r5.putIfAbsent(r3, r4)
        L42:
            p000.AbstractC10379bz0.m10849c0()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getData$default(com.adapty.internal.data.cache.CacheRepository, java.lang.String, java.lang.Class, int, java.lang.Object):java.lang.Object");
    }

    private final FallbackPaywallsInfo getFallbackPaywallsMetaInfo() {
        Object obj = this.cache.get(CacheKeysKt.FALLBACK_FILE);
        if (obj instanceof FallbackPaywallsInfo) {
            return (FallbackPaywallsInfo) obj;
        }
        return null;
    }

    private final String getFlowCacheKey(String id) {
        return getVariationCacheKey(id, CacheKeysKt.FLOW_RESPONSE_START_PART);
    }

    private final String getFlowViewConfigCacheKey(String flowId) {
        return AbstractC8323vk.m35203n(CacheKeysKt.FLOW_BUILDER_RESPONSE_START_PART, flowId, CacheKeysKt.VARIATION_RESPONSE_END_PART);
    }

    private final String getOnboardingCacheKey(String id) {
        return getVariationCacheKey(id, CacheKeysKt.ONBOARDING_RESPONSE_START_PART);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.adapty.internal.data.models.ProductPALMappings getProductPALMappingsInternal() {
        /*
            r6 = this;
            java.util.concurrent.ConcurrentHashMap r0 = access$getCache$p(r6)
            java.lang.String r1 = "PRODUCT_PAL_MAPPINGS"
            java.lang.Object r2 = r0.get(r1)
            r3 = 0
            if (r2 != 0) goto L44
            com.adapty.internal.data.cache.PreferenceManager r2 = access$getPreferenceManager$p(r6)
            android.content.SharedPreferences r4 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r2)
            java.lang.String r4 = r4.getString(r1, r3)
            if (r4 == 0) goto L37
            boolean r5 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r2, r4)
            if (r5 == 0) goto L22
            goto L23
        L22:
            r4 = r3
        L23:
            if (r4 == 0) goto L37
            Ti0 r2 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r2)     // Catch: java.lang.Exception -> L37
            com.adapty.internal.data.cache.CacheRepository$getProductPALMappingsInternal$$inlined$getData$default$1 r5 = new com.adapty.internal.data.cache.CacheRepository$getProductPALMappingsInternal$$inlined$getData$default$1     // Catch: java.lang.Exception -> L37
            r5.<init>()     // Catch: java.lang.Exception -> L37
            java.lang.reflect.Type r5 = r5.getType()     // Catch: java.lang.Exception -> L37
            java.lang.Object r2 = r2.m7075e(r4, r5)     // Catch: java.lang.Exception -> L37
            goto L38
        L37:
            r2 = r3
        L38:
            if (r2 == 0) goto L43
            java.lang.Object r0 = r0.putIfAbsent(r1, r2)
            if (r0 != 0) goto L41
            goto L44
        L41:
            r2 = r0
            goto L44
        L43:
            r2 = r3
        L44:
            boolean r0 = r2 instanceof com.adapty.internal.data.cache.CacheEntity
            if (r0 != 0) goto L49
            r2 = r3
        L49:
            com.adapty.internal.data.cache.CacheEntity r2 = (com.adapty.internal.data.cache.CacheEntity) r2
            if (r2 == 0) goto L5f
            int r0 = r2.getVersion()
            r1 = 2
            if (r0 != r1) goto L55
            goto L56
        L55:
            r2 = r3
        L56:
            if (r2 == 0) goto L5f
            java.lang.Object r0 = r2.getValue()
            r3 = r0
            com.adapty.internal.data.models.ProductPALMappings r3 = (com.adapty.internal.data.models.ProductPALMappings) r3
        L5f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getProductPALMappingsInternal():com.adapty.internal.data.models.ProductPALMappings");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.Map<java.lang.String, com.adapty.internal.data.models.requests.ValidateReceiptRequest> getUnsyncedValidateDataInternal() {
        /*
            r6 = this;
            java.util.concurrent.ConcurrentHashMap r0 = access$getCache$p(r6)
            java.lang.String r1 = "UNSYNCED_VALIDATE_DATA"
            java.lang.Object r2 = r0.get(r1)
            r3 = 0
            if (r2 != 0) goto L44
            com.adapty.internal.data.cache.PreferenceManager r2 = access$getPreferenceManager$p(r6)
            android.content.SharedPreferences r4 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r2)
            java.lang.String r4 = r4.getString(r1, r3)
            if (r4 == 0) goto L37
            boolean r5 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r2, r4)
            if (r5 == 0) goto L22
            goto L23
        L22:
            r4 = r3
        L23:
            if (r4 == 0) goto L37
            Ti0 r2 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r2)     // Catch: java.lang.Exception -> L37
            com.adapty.internal.data.cache.CacheRepository$getUnsyncedValidateDataInternal$$inlined$getData$default$1 r5 = new com.adapty.internal.data.cache.CacheRepository$getUnsyncedValidateDataInternal$$inlined$getData$default$1     // Catch: java.lang.Exception -> L37
            r5.<init>()     // Catch: java.lang.Exception -> L37
            java.lang.reflect.Type r5 = r5.getType()     // Catch: java.lang.Exception -> L37
            java.lang.Object r2 = r2.m7075e(r4, r5)     // Catch: java.lang.Exception -> L37
            goto L38
        L37:
            r2 = r3
        L38:
            if (r2 == 0) goto L43
            java.lang.Object r0 = r0.putIfAbsent(r1, r2)
            if (r0 != 0) goto L41
            goto L44
        L41:
            r2 = r0
            goto L44
        L43:
            r2 = r3
        L44:
            boolean r0 = r2 instanceof com.adapty.internal.data.cache.CacheEntity
            if (r0 != 0) goto L49
            r2 = r3
        L49:
            com.adapty.internal.data.cache.CacheEntity r2 = (com.adapty.internal.data.cache.CacheEntity) r2
            if (r2 == 0) goto L54
            java.lang.Object r0 = r2.getValue()
            r3 = r0
            java.util.Map r3 = (java.util.Map) r3
        L54:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getUnsyncedValidateDataInternal():java.util.Map");
    }

    public static /* synthetic */ Variation getVariation$default(CacheRepository cacheRepository, String str, Set set, VariationType variationType, Long l, int i, Object obj) {
        if ((i & 8) != 0) {
            l = null;
        }
        return cacheRepository.getVariation(str, set, variationType, l);
    }

    private final String getVariationCacheKey(String id, String startPart) {
        return AbstractC8323vk.m35212w(startPart, id, CacheKeysKt.VARIATION_RESPONSE_END_PART);
    }

    private final void onNewProfileIdReceived(String newProfileId) {
        clearData(AbstractC7626li.m32280R0(new String[]{CacheKeysKt.PROFILE, CacheKeysKt.SYNCED_PURCHASES, CacheKeysKt.PURCHASES_HAVE_BEEN_SYNCED, CacheKeysKt.APP_OPENED_TIME, "get_products_response", "get_products_response_hash", CacheKeysKt.PROFILE_RESPONSE, CacheKeysKt.PROFILE_RESPONSE_HASH}), AbstractC7626li.m32280R0(new String[]{CacheKeysKt.PAYWALL_RESPONSE_START_PART, CacheKeysKt.ONBOARDING_RESPONSE_START_PART, CacheKeysKt.FLOW_RESPONSE_START_PART}));
        saveProfileId(newProfileId);
    }

    private final <K, V> V safeGetOrPut(ConcurrentMap<K, V> concurrentMap, K k, InterfaceC13254te0 interfaceC13254te0) {
        V v = concurrentMap.get(k);
        if (v != null) {
            return v;
        }
        V v2 = (V) interfaceC13254te0.invoke();
        if (v2 == null) {
            return null;
        }
        V putIfAbsent = concurrentMap.putIfAbsent(k, v2);
        return putIfAbsent == null ? v2 : putIfAbsent;
    }

    private final void saveCustomerUserId(String customerUserId) {
        Object obj = this.cache.get(CacheKeysKt.UNSYNCED_IDENTITY_PARAMS);
        if (!(obj instanceof IdentityParams)) {
            obj = null;
        }
        IdentityParams identityParams = (IdentityParams) obj;
        String obfuscatedAccountId = identityParams != null ? identityParams.getObfuscatedAccountId() : null;
        IdentityParams from = IdentityParams.INSTANCE.from(customerUserId, obfuscatedAccountId);
        if (from != null) {
            this.cache.put(CacheKeysKt.IDENTITY_PARAMS, from);
        } else {
            this.cache.remove(CacheKeysKt.IDENTITY_PARAMS);
        }
        if (customerUserId != null) {
            this.preferenceManager.saveString(CacheKeysKt.CUSTOMER_USER_ID, customerUserId);
        } else {
            this.preferenceManager.clearData(AbstractC13019s81.m34095f0(CacheKeysKt.CUSTOMER_USER_ID));
        }
        if (obfuscatedAccountId != null) {
            this.preferenceManager.saveString(CacheKeysKt.GP_OBFUSCATED_ACCOUNT_ID, obfuscatedAccountId);
        } else {
            this.preferenceManager.clearData(AbstractC13019s81.m34095f0(CacheKeysKt.GP_OBFUSCATED_ACCOUNT_ID));
        }
    }

    private final void saveData(String key, Object data) {
        ConcurrentHashMap<String, Object> concurrentHashMap = this.cache;
        if (data != null) {
            concurrentHashMap.put(key, data);
        } else {
            concurrentHashMap.remove(key);
        }
        this.preferenceManager.saveData(key, data);
    }

    private final void saveFlow(String id, FlowDto flow) {
        saveData(getFlowCacheKey(id), new CacheEntity(flow, 1, 0L, 4, null));
    }

    private final void saveInstallationMetaId(String installationMetaId) {
        this.cache.put(CacheKeysKt.INSTALLATION_META_ID, installationMetaId);
        this.preferenceManager.saveString(CacheKeysKt.INSTALLATION_META_ID, installationMetaId);
    }

    public static /* synthetic */ void saveLastSentIp$default(CacheRepository cacheRepository, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        cacheRepository.saveLastSentIp(str, str2);
    }

    private final void saveOnboarding(String id, Onboarding onboarding) {
        saveData(getOnboardingCacheKey(id), new CacheEntity(onboarding, 1, 0L, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveProfile(ProfileDto profileDto, InterfaceC8489yF interfaceC8489yF) {
        UtilsKt.execute(new CacheRepository$saveProfile$2$1(this, profileDto, null));
        saveData(CacheKeysKt.PROFILE, profileDto);
        return profileDto;
    }

    private final void saveProfileId(String profileId) {
        this.cache.put(CacheKeysKt.PROFILE_ID, profileId);
        this.preferenceManager.saveString(CacheKeysKt.PROFILE_ID, profileId);
    }

    public final void clearLastRequestedCrossPlacementInfoTime() {
        clearData(AbstractC13019s81.m34095f0(CacheKeysKt.CROSSPLACEMENT_INFO_REQUESTED_TIME), C13972y00.f60869a);
    }

    public final void clearOnAppKeyChanged() {
        clearData(AbstractC7626li.m32280R0(new String[]{CacheKeysKt.CUSTOMER_USER_ID, CacheKeysKt.GP_OBFUSCATED_ACCOUNT_ID, CacheKeysKt.IDENTITY_PARAMS, CacheKeysKt.PROFILE_ID, CacheKeysKt.PROFILE, CacheKeysKt.SYNCED_PURCHASES, CacheKeysKt.PURCHASES_HAVE_BEEN_SYNCED, CacheKeysKt.APP_OPENED_TIME, CacheKeysKt.CROSSPLACEMENT_INFO_REQUESTED_TIME, "get_products_response", "get_products_response_hash", "get_products_response", "get_products_response_hash", CacheKeysKt.PROFILE_RESPONSE, CacheKeysKt.PROFILE_RESPONSE_HASH, CacheKeysKt.CROSS_PLACEMENT_INFO, CacheKeysKt.ANALYTICS_DATA, CacheKeysKt.YET_UNPROCESSED_VALIDATE_PRODUCT_INFO, CacheKeysKt.EXTERNAL_ANALYTICS_ENABLED}), AbstractC7626li.m32280R0(new String[]{CacheKeysKt.PAYWALL_RESPONSE_START_PART, CacheKeysKt.ONBOARDING_RESPONSE_START_PART, CacheKeysKt.FLOW_RESPONSE_START_PART}));
    }

    public final void clearOnLogout() {
        clearData(AbstractC7626li.m32280R0(new String[]{CacheKeysKt.CUSTOMER_USER_ID, CacheKeysKt.GP_OBFUSCATED_ACCOUNT_ID, CacheKeysKt.IDENTITY_PARAMS, CacheKeysKt.PROFILE_ID, CacheKeysKt.PROFILE, CacheKeysKt.SYNCED_PURCHASES, CacheKeysKt.PURCHASES_HAVE_BEEN_SYNCED, CacheKeysKt.APP_OPENED_TIME, CacheKeysKt.CROSSPLACEMENT_INFO_REQUESTED_TIME, "get_products_response", "get_products_response_hash", CacheKeysKt.PROFILE_RESPONSE, CacheKeysKt.PROFILE_RESPONSE_HASH, CacheKeysKt.CROSS_PLACEMENT_INFO}), AbstractC7626li.m32280R0(new String[]{CacheKeysKt.PAYWALL_RESPONSE_START_PART, CacheKeysKt.ONBOARDING_RESPONSE_START_PART, CacheKeysKt.FLOW_RESPONSE_START_PART}));
    }

    public final void clearSyncedPurchases() {
        clearData(AbstractC7626li.m32280R0(new String[]{CacheKeysKt.SYNCED_PURCHASES, CacheKeysKt.PURCHASES_HAVE_BEEN_SYNCED}), C13972y00.f60869a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adapty.internal.data.models.AnalyticsData getAnalyticsData(boolean r6) {
        /*
            r5 = this;
            java.lang.String r6 = r5.getAnalyticsKey(r6)
            java.util.concurrent.ConcurrentHashMap r0 = access$getCache$p(r5)
            java.lang.Object r1 = r0.get(r6)
            r2 = 0
            if (r1 != 0) goto L46
            com.adapty.internal.data.cache.PreferenceManager r1 = access$getPreferenceManager$p(r5)
            android.content.SharedPreferences r3 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r1)
            java.lang.String r3 = r3.getString(r6, r2)
            if (r3 == 0) goto L39
            boolean r4 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r1, r3)
            if (r4 == 0) goto L24
            goto L25
        L24:
            r3 = r2
        L25:
            if (r3 == 0) goto L39
            Ti0 r1 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r1)     // Catch: java.lang.Exception -> L39
            com.adapty.internal.data.cache.CacheRepository$getAnalyticsData$$inlined$getData$default$1 r4 = new com.adapty.internal.data.cache.CacheRepository$getAnalyticsData$$inlined$getData$default$1     // Catch: java.lang.Exception -> L39
            r4.<init>()     // Catch: java.lang.Exception -> L39
            java.lang.reflect.Type r4 = r4.getType()     // Catch: java.lang.Exception -> L39
            java.lang.Object r1 = r1.m7075e(r3, r4)     // Catch: java.lang.Exception -> L39
            goto L3a
        L39:
            r1 = r2
        L3a:
            if (r1 == 0) goto L45
            java.lang.Object r6 = r0.putIfAbsent(r6, r1)
            if (r6 != 0) goto L43
            goto L46
        L43:
            r1 = r6
            goto L46
        L45:
            r1 = r2
        L46:
            boolean r6 = r1 instanceof com.adapty.internal.data.models.AnalyticsData
            if (r6 != 0) goto L4b
            goto L4c
        L4b:
            r2 = r1
        L4c:
            com.adapty.internal.data.models.AnalyticsData r2 = (com.adapty.internal.data.models.AnalyticsData) r2
            if (r2 != 0) goto L56
            com.adapty.internal.data.models.AnalyticsData$Companion r6 = com.adapty.internal.data.models.AnalyticsData.INSTANCE
            com.adapty.internal.data.models.AnalyticsData r2 = r6.getDEFAULT()
        L56:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getAnalyticsData(boolean):com.adapty.internal.data.models.AnalyticsData");
    }

    public final String getAppKey() {
        return this.preferenceManager.getString(CacheKeysKt.APP_KEY);
    }

    public final CrossPlacementInfo getCrossPlacementInfo() {
        try {
            this.crossPlacementInfoLock.readLock().lock();
            return getCrossPlacementInfoInternal();
        } finally {
            ReentrantReadWriteLock.ReadLock readLock = this.crossPlacementInfoLock.readLock();
            AbstractC10379bz0.m10864p(readLock, "crossPlacementInfoLock.readLock()");
            UtilsKt.unlockQuietly(readLock);
        }
    }

    public final String getCustomerUserId() {
        IdentityParams identityParams = getIdentityParams();
        if (identityParams != null) {
            return identityParams.getCustomerUserId();
        }
        return null;
    }

    public final Boolean getExternalAnalyticsEnabled() {
        ConcurrentHashMap<String, Object> concurrentHashMap = this.cache;
        Object obj = concurrentHashMap.get(CacheKeysKt.EXTERNAL_ANALYTICS_ENABLED);
        if (obj == null) {
            obj = this.preferenceManager.getBoolean(CacheKeysKt.EXTERNAL_ANALYTICS_ENABLED, null);
            if (obj != null) {
                Object putIfAbsent = concurrentHashMap.putIfAbsent(CacheKeysKt.EXTERNAL_ANALYTICS_ENABLED, obj);
                if (putIfAbsent != null) {
                    obj = putIfAbsent;
                }
            } else {
                obj = null;
            }
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    public final Long getFallbackPaywallsSnapshotAt() {
        FallbackPaywallsInfo.Meta meta;
        FallbackPaywallsInfo fallbackPaywallsMetaInfo = getFallbackPaywallsMetaInfo();
        if (fallbackPaywallsMetaInfo == null || (meta = fallbackPaywallsMetaInfo.getMeta()) == null) {
            return null;
        }
        return Long.valueOf(meta.getSnapshotAt());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> getFlowViewConfig(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "flowId"
            p000.AbstractC10379bz0.m10865q(r6, r0)
            java.lang.String r0 = "viewConfigurationId"
            p000.AbstractC10379bz0.m10865q(r7, r0)
            java.lang.String r6 = r5.getFlowViewConfigCacheKey(r6)
            java.util.concurrent.ConcurrentHashMap r0 = access$getCache$p(r5)
            java.lang.Object r1 = r0.get(r6)
            r2 = 0
            if (r1 != 0) goto L50
            com.adapty.internal.data.cache.PreferenceManager r1 = access$getPreferenceManager$p(r5)
            android.content.SharedPreferences r3 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r1)
            java.lang.String r3 = r3.getString(r6, r2)
            if (r3 == 0) goto L43
            boolean r4 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r1, r3)
            if (r4 == 0) goto L2e
            goto L2f
        L2e:
            r3 = r2
        L2f:
            if (r3 == 0) goto L43
            Ti0 r1 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r1)     // Catch: java.lang.Exception -> L43
            com.adapty.internal.data.cache.CacheRepository$getFlowViewConfig$$inlined$getData$default$1 r4 = new com.adapty.internal.data.cache.CacheRepository$getFlowViewConfig$$inlined$getData$default$1     // Catch: java.lang.Exception -> L43
            r4.<init>()     // Catch: java.lang.Exception -> L43
            java.lang.reflect.Type r4 = r4.getType()     // Catch: java.lang.Exception -> L43
            java.lang.Object r1 = r1.m7075e(r3, r4)     // Catch: java.lang.Exception -> L43
            goto L44
        L43:
            r1 = r2
        L44:
            if (r1 == 0) goto L4f
            java.lang.Object r6 = r0.putIfAbsent(r6, r1)
            if (r6 != 0) goto L4d
            goto L50
        L4d:
            r1 = r6
            goto L50
        L4f:
            r1 = r2
        L50:
            boolean r6 = r1 instanceof com.adapty.internal.data.cache.CacheEntity
            if (r6 != 0) goto L55
            r1 = r2
        L55:
            com.adapty.internal.data.cache.CacheEntity r1 = (com.adapty.internal.data.cache.CacheEntity) r1
            if (r1 == 0) goto L79
            java.lang.Object r6 = r1.component1()
            com.adapty.internal.data.models.FlowViewConfig r6 = (com.adapty.internal.data.models.FlowViewConfig) r6
            int r0 = r1.getVersion()
            r1 = 1
            if (r0 >= r1) goto L67
            goto L79
        L67:
            java.lang.String r0 = r6.getViewConfigurationId()
            boolean r7 = p000.AbstractC10379bz0.m10859k(r0, r7)
            if (r7 == 0) goto L72
            goto L73
        L72:
            r6 = r2
        L73:
            if (r6 == 0) goto L79
            java.util.Map r2 = r6.getConfig()
        L79:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getFlowViewConfig(java.lang.String, java.lang.String):java.util.Map");
    }

    public final Map<String, Object> getFlowViewConfigFallback(String viewConfigurationId) {
        AbstractC10379bz0.m10865q(viewConfigurationId, "viewConfigurationId");
        FallbackPaywallsInfo fallbackPaywallsMetaInfo = getFallbackPaywallsMetaInfo();
        if (fallbackPaywallsMetaInfo == null) {
            return null;
        }
        return this.fallbackPaywallRetriever.getUiSchema(fallbackPaywallsMetaInfo.getSource(), viewConfigurationId);
    }

    public final IdentityParams getIdentityParams() {
        ConcurrentHashMap<String, Object> concurrentHashMap = this.cache;
        Object obj = concurrentHashMap.get(CacheKeysKt.IDENTITY_PARAMS);
        if (obj == null) {
            obj = IdentityParams.INSTANCE.from(this.preferenceManager.getString(CacheKeysKt.CUSTOMER_USER_ID), this.preferenceManager.getString(CacheKeysKt.GP_OBFUSCATED_ACCOUNT_ID));
            if (obj != null) {
                Object putIfAbsent = concurrentHashMap.putIfAbsent(CacheKeysKt.IDENTITY_PARAMS, obj);
                if (putIfAbsent != null) {
                    obj = putIfAbsent;
                }
            } else {
                obj = null;
            }
        }
        if (obj instanceof IdentityParams) {
            return (IdentityParams) obj;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adapty.internal.data.models.InstallData getInstallData() {
        /*
            r6 = this;
            java.util.concurrent.ConcurrentHashMap r0 = access$getCache$p(r6)
            java.lang.String r1 = "INSTALL_DATA"
            java.lang.Object r2 = r0.get(r1)
            r3 = 0
            if (r2 != 0) goto L44
            com.adapty.internal.data.cache.PreferenceManager r2 = access$getPreferenceManager$p(r6)
            android.content.SharedPreferences r4 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r2)
            java.lang.String r4 = r4.getString(r1, r3)
            if (r4 == 0) goto L37
            boolean r5 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r2, r4)
            if (r5 == 0) goto L22
            goto L23
        L22:
            r4 = r3
        L23:
            if (r4 == 0) goto L37
            Ti0 r2 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r2)     // Catch: java.lang.Exception -> L37
            com.adapty.internal.data.cache.CacheRepository$getInstallData$$inlined$getData$default$1 r5 = new com.adapty.internal.data.cache.CacheRepository$getInstallData$$inlined$getData$default$1     // Catch: java.lang.Exception -> L37
            r5.<init>()     // Catch: java.lang.Exception -> L37
            java.lang.reflect.Type r5 = r5.getType()     // Catch: java.lang.Exception -> L37
            java.lang.Object r2 = r2.m7075e(r4, r5)     // Catch: java.lang.Exception -> L37
            goto L38
        L37:
            r2 = r3
        L38:
            if (r2 == 0) goto L43
            java.lang.Object r0 = r0.putIfAbsent(r1, r2)
            if (r0 != 0) goto L41
            goto L44
        L41:
            r2 = r0
            goto L44
        L43:
            r2 = r3
        L44:
            boolean r0 = r2 instanceof com.adapty.internal.data.cache.CacheEntity
            if (r0 != 0) goto L49
            r2 = r3
        L49:
            com.adapty.internal.data.cache.CacheEntity r2 = (com.adapty.internal.data.cache.CacheEntity) r2
            if (r2 == 0) goto L54
            java.lang.Object r0 = r2.getValue()
            r3 = r0
            com.adapty.internal.data.models.InstallData r3 = (com.adapty.internal.data.models.InstallData) r3
        L54:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getInstallData():com.adapty.internal.data.models.InstallData");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adapty.internal.data.models.InstallRegistrationResponseData getInstallRegistrationResponseData() {
        /*
            r6 = this;
            java.util.concurrent.ConcurrentHashMap r0 = access$getCache$p(r6)
            java.lang.String r1 = "INSTALL_REGISTRATION_RESPONSE_DATA"
            java.lang.Object r2 = r0.get(r1)
            r3 = 0
            if (r2 != 0) goto L44
            com.adapty.internal.data.cache.PreferenceManager r2 = access$getPreferenceManager$p(r6)
            android.content.SharedPreferences r4 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r2)
            java.lang.String r4 = r4.getString(r1, r3)
            if (r4 == 0) goto L37
            boolean r5 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r2, r4)
            if (r5 == 0) goto L22
            goto L23
        L22:
            r4 = r3
        L23:
            if (r4 == 0) goto L37
            Ti0 r2 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r2)     // Catch: java.lang.Exception -> L37
            com.adapty.internal.data.cache.CacheRepository$getInstallRegistrationResponseData$$inlined$getData$default$1 r5 = new com.adapty.internal.data.cache.CacheRepository$getInstallRegistrationResponseData$$inlined$getData$default$1     // Catch: java.lang.Exception -> L37
            r5.<init>()     // Catch: java.lang.Exception -> L37
            java.lang.reflect.Type r5 = r5.getType()     // Catch: java.lang.Exception -> L37
            java.lang.Object r2 = r2.m7075e(r4, r5)     // Catch: java.lang.Exception -> L37
            goto L38
        L37:
            r2 = r3
        L38:
            if (r2 == 0) goto L43
            java.lang.Object r0 = r0.putIfAbsent(r1, r2)
            if (r0 != 0) goto L41
            goto L44
        L41:
            r2 = r0
            goto L44
        L43:
            r2 = r3
        L44:
            boolean r0 = r2 instanceof com.adapty.internal.data.cache.CacheEntity
            if (r0 != 0) goto L49
            r2 = r3
        L49:
            com.adapty.internal.data.cache.CacheEntity r2 = (com.adapty.internal.data.cache.CacheEntity) r2
            if (r2 == 0) goto L54
            java.lang.Object r0 = r2.getValue()
            r3 = r0
            com.adapty.internal.data.models.InstallRegistrationResponseData r3 = (com.adapty.internal.data.models.InstallRegistrationResponseData) r3
        L54:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getInstallRegistrationResponseData():com.adapty.internal.data.models.InstallRegistrationResponseData");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adapty.internal.data.models.InstallationMeta getInstallationMeta() {
        /*
            r7 = this;
            java.lang.Class<com.adapty.internal.data.models.InstallationMeta> r0 = com.adapty.internal.data.models.InstallationMeta.class
            java.util.concurrent.ConcurrentHashMap r1 = access$getCache$p(r7)
            java.lang.String r2 = "LAST_SENT_INSTALLATION_META"
            java.lang.Object r3 = r1.get(r2)
            r4 = 0
            if (r3 != 0) goto L51
            com.adapty.internal.data.cache.PreferenceManager r3 = access$getPreferenceManager$p(r7)
            android.content.SharedPreferences r5 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r3)
            java.lang.String r5 = r5.getString(r2, r4)
            if (r5 == 0) goto L43
            boolean r6 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r3, r5)
            if (r6 == 0) goto L24
            goto L25
        L24:
            r5 = r4
        L25:
            if (r5 == 0) goto L43
            Ti0 r6 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r3)     // Catch: java.lang.Exception -> L43
            java.lang.Object r0 = r6.m7074d(r5, r0)     // Catch: java.lang.Exception -> L43
            if (r0 != 0) goto L44
            Ti0 r0 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r3)     // Catch: java.lang.Exception -> L43
            com.adapty.internal.data.cache.CacheRepository$getInstallationMeta$$inlined$getData$1 r3 = new com.adapty.internal.data.cache.CacheRepository$getInstallationMeta$$inlined$getData$1     // Catch: java.lang.Exception -> L43
            r3.<init>()     // Catch: java.lang.Exception -> L43
            java.lang.reflect.Type r3 = r3.getType()     // Catch: java.lang.Exception -> L43
            java.lang.Object r0 = r0.m7075e(r5, r3)     // Catch: java.lang.Exception -> L43
            goto L44
        L43:
            r0 = r4
        L44:
            if (r0 == 0) goto L50
            java.lang.Object r1 = r1.putIfAbsent(r2, r0)
            if (r1 != 0) goto L4e
            r3 = r0
            goto L51
        L4e:
            r3 = r1
            goto L51
        L50:
            r3 = r4
        L51:
            boolean r0 = r3 instanceof com.adapty.internal.data.models.InstallationMeta
            if (r0 != 0) goto L56
            goto L57
        L56:
            r4 = r3
        L57:
            com.adapty.internal.data.models.InstallationMeta r4 = (com.adapty.internal.data.models.InstallationMeta) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getInstallationMeta():com.adapty.internal.data.models.InstallationMeta");
    }

    public final String getInstallationMetaId() {
        try {
            this.installationMetaLock.readLock().lock();
            String string$adapty_release = getString$adapty_release(CacheKeysKt.INSTALLATION_META_ID);
            if (string$adapty_release != null) {
                if (string$adapty_release.length() != 0) {
                    return string$adapty_release;
                }
            }
            try {
                this.installationMetaLock.writeLock().lock();
                String string$adapty_release2 = getString$adapty_release(CacheKeysKt.INSTALLATION_META_ID);
                if (string$adapty_release2 == null || string$adapty_release2.length() == 0) {
                    string$adapty_release2 = UtilsKt.generateUuid();
                    saveInstallationMetaId(string$adapty_release2);
                }
                return string$adapty_release2;
            } finally {
                this.installationMetaLock.writeLock().unlock();
            }
        } finally {
            this.installationMetaLock.readLock().unlock();
        }
    }

    public final long getLastAppOpenedTime() {
        ConcurrentHashMap<String, Object> concurrentHashMap = this.cache;
        Object obj = concurrentHashMap.get(CacheKeysKt.APP_OPENED_TIME);
        if (obj == null) {
            obj = this.preferenceManager.getLong(CacheKeysKt.APP_OPENED_TIME, 0L);
            if (obj != null) {
                Object putIfAbsent = concurrentHashMap.putIfAbsent(CacheKeysKt.APP_OPENED_TIME, obj);
                if (putIfAbsent != null) {
                    obj = putIfAbsent;
                }
            } else {
                obj = null;
            }
        }
        Long l = obj instanceof Long ? (Long) obj : null;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final long getLastRequestedCrossPlacementInfoTime() {
        ConcurrentHashMap<String, Object> concurrentHashMap = this.cache;
        Object obj = concurrentHashMap.get(CacheKeysKt.CROSSPLACEMENT_INFO_REQUESTED_TIME);
        if (obj == null) {
            obj = this.preferenceManager.getLong(CacheKeysKt.CROSSPLACEMENT_INFO_REQUESTED_TIME, 0L);
            if (obj != null) {
                Object putIfAbsent = concurrentHashMap.putIfAbsent(CacheKeysKt.CROSSPLACEMENT_INFO_REQUESTED_TIME, obj);
                if (putIfAbsent != null) {
                    obj = putIfAbsent;
                }
            } else {
                obj = null;
            }
        }
        Long l = obj instanceof Long ? (Long) obj : null;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final String getLastSentIp() {
        Object obj = this.cache.get(CacheKeysKt.LAST_SENT_IP);
        Pair pair = obj instanceof Pair ? (Pair) obj : null;
        if (pair != null) {
            Object obj2 = pair.f51157a;
            Object obj3 = pair.f51158b;
            if (!AbstractC10379bz0.m10859k(obj2, getProfileId())) {
                this.cache.remove(CacheKeysKt.LAST_SENT_IP);
                return null;
            }
            if (obj3 instanceof String) {
                return (String) obj3;
            }
        }
        return null;
    }

    public final long getLastWebPaywallOpenedTime() {
        Object obj = this.cache.get(CacheKeysKt.WEB_PAYWALL_OPENED_TIME);
        Long l = obj instanceof Long ? (Long) obj : null;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final long getLastWebPaywallProfileRefreshStartTime() {
        Object obj = this.cache.get(CacheKeysKt.WEB_PAYWALL_PROFILE_REFRESH_START_TIME);
        Long l = obj instanceof Long ? (Long) obj : null;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final Long getLongValue(String key, boolean isPersisted) {
        AbstractC10379bz0.m10865q(key, "key");
        if (!isPersisted) {
            Object obj = this.cache.get(key);
            if (obj instanceof Long) {
                return (Long) obj;
            }
            return null;
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = this.cache;
        Object obj2 = concurrentHashMap.get(key);
        if (obj2 == null) {
            obj2 = this.preferenceManager.getLong(key, null);
            if (obj2 != null) {
                Object putIfAbsent = concurrentHashMap.putIfAbsent(key, obj2);
                if (putIfAbsent != null) {
                    obj2 = putIfAbsent;
                }
            } else {
                obj2 = null;
            }
        }
        if (obj2 instanceof Long) {
            return (Long) obj2;
        }
        return null;
    }

    public final NetConfig getNetConfig() {
        return this.netConfig;
    }

    public final String getOnboardingVariationId() {
        return getString$adapty_release(CacheKeysKt.ONBOARDING_VARIATION_ID);
    }

    public final FallbackVariations getPaywallVariationsFallback(String placementId) {
        AbstractC10379bz0.m10865q(placementId, "placementId");
        FallbackPaywallsInfo fallbackPaywallsMetaInfo = getFallbackPaywallsMetaInfo();
        if (fallbackPaywallsMetaInfo != null && fallbackPaywallsMetaInfo.getMeta().getDeveloperIds().contains(placementId)) {
            return this.fallbackPaywallRetriever.getPaywall(fallbackPaywallsMetaInfo.getSource(), placementId);
        }
        return null;
    }

    public final ProductPALMappings getProductPALMappings() {
        try {
            this.productPALMappingLock.readLock().lock();
            return getProductPALMappingsInternal();
        } finally {
            ReentrantReadWriteLock.ReadLock readLock = this.productPALMappingLock.readLock();
            AbstractC10379bz0.m10864p(readLock, "productPALMappingLock.readLock()");
            UtilsKt.unlockQuietly(readLock);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adapty.internal.data.models.ProfileDto getProfile() {
        /*
            r7 = this;
            java.lang.Class<com.adapty.internal.data.models.ProfileDto> r0 = com.adapty.internal.data.models.ProfileDto.class
            java.util.concurrent.ConcurrentHashMap r1 = access$getCache$p(r7)
            java.lang.String r2 = "PROFILE"
            java.lang.Object r3 = r1.get(r2)
            r4 = 0
            if (r3 != 0) goto L51
            com.adapty.internal.data.cache.PreferenceManager r3 = access$getPreferenceManager$p(r7)
            android.content.SharedPreferences r5 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r3)
            java.lang.String r5 = r5.getString(r2, r4)
            if (r5 == 0) goto L43
            boolean r6 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r3, r5)
            if (r6 == 0) goto L24
            goto L25
        L24:
            r5 = r4
        L25:
            if (r5 == 0) goto L43
            Ti0 r6 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r3)     // Catch: java.lang.Exception -> L43
            java.lang.Object r0 = r6.m7074d(r5, r0)     // Catch: java.lang.Exception -> L43
            if (r0 != 0) goto L44
            Ti0 r0 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r3)     // Catch: java.lang.Exception -> L43
            com.adapty.internal.data.cache.CacheRepository$getProfile$$inlined$getData$1 r3 = new com.adapty.internal.data.cache.CacheRepository$getProfile$$inlined$getData$1     // Catch: java.lang.Exception -> L43
            r3.<init>()     // Catch: java.lang.Exception -> L43
            java.lang.reflect.Type r3 = r3.getType()     // Catch: java.lang.Exception -> L43
            java.lang.Object r0 = r0.m7075e(r5, r3)     // Catch: java.lang.Exception -> L43
            goto L44
        L43:
            r0 = r4
        L44:
            if (r0 == 0) goto L50
            java.lang.Object r1 = r1.putIfAbsent(r2, r0)
            if (r1 != 0) goto L4e
            r3 = r0
            goto L51
        L4e:
            r3 = r1
            goto L51
        L50:
            r3 = r4
        L51:
            boolean r0 = r3 instanceof com.adapty.internal.data.models.ProfileDto
            if (r0 != 0) goto L56
            goto L57
        L56:
            r4 = r3
        L57:
            com.adapty.internal.data.models.ProfileDto r4 = (com.adapty.internal.data.models.ProfileDto) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getProfile():com.adapty.internal.data.models.ProfileDto");
    }

    public final String getProfileId() {
        Object obj = this.cache.get(CacheKeysKt.UNSYNCED_PROFILE_ID);
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = getString$adapty_release(CacheKeysKt.PROFILE_ID);
        }
        if (str != null) {
            String str2 = str.length() > 0 ? str : null;
            if (str2 != null) {
                return str2;
            }
        }
        String generateUuid = UtilsKt.generateUuid();
        this.cache.put(CacheKeysKt.UNSYNCED_PROFILE_ID, generateUuid);
        return generateUuid;
    }

    public final boolean getPurchasesHaveBeenSynced() {
        ConcurrentHashMap<String, Object> concurrentHashMap = this.cache;
        Object obj = concurrentHashMap.get(CacheKeysKt.PURCHASES_HAVE_BEEN_SYNCED);
        if (obj == null) {
            obj = this.preferenceManager.getBoolean(CacheKeysKt.PURCHASES_HAVE_BEEN_SYNCED, Boolean.FALSE);
            if (obj != null) {
                Object putIfAbsent = concurrentHashMap.putIfAbsent(CacheKeysKt.PURCHASES_HAVE_BEEN_SYNCED, obj);
                if (putIfAbsent != null) {
                    obj = putIfAbsent;
                }
            } else {
                obj = null;
            }
        }
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final long getSessionCount() {
        ConcurrentHashMap<String, Object> concurrentHashMap = this.cache;
        Object obj = concurrentHashMap.get(CacheKeysKt.SESSION_COUNT);
        if (obj == null) {
            obj = this.preferenceManager.getLong(CacheKeysKt.SESSION_COUNT, 0L);
            if (obj != null) {
                Object putIfAbsent = concurrentHashMap.putIfAbsent(CacheKeysKt.SESSION_COUNT, obj);
                if (putIfAbsent != null) {
                    obj = putIfAbsent;
                }
            } else {
                obj = null;
            }
        }
        Long l = obj instanceof Long ? (Long) obj : null;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final String getSessionId() {
        ConcurrentHashMap<String, Object> concurrentHashMap = this.cache;
        Object obj = concurrentHashMap.get(CacheKeysKt.SESSION_ID);
        if (obj == null) {
            obj = UtilsKt.generateUuid();
            if (obj != null) {
                Object putIfAbsent = concurrentHashMap.putIfAbsent(CacheKeysKt.SESSION_ID, obj);
                if (putIfAbsent != null) {
                    obj = putIfAbsent;
                }
            } else {
                obj = null;
            }
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getString$adapty_release(String key) {
        AbstractC10379bz0.m10865q(key, "key");
        ConcurrentHashMap<String, Object> concurrentHashMap = this.cache;
        Object obj = concurrentHashMap.get(key);
        if (obj == null) {
            obj = this.preferenceManager.getString(key);
            if (obj != null) {
                Object putIfAbsent = concurrentHashMap.putIfAbsent(key, obj);
                if (putIfAbsent != null) {
                    obj = putIfAbsent;
                }
            } else {
                obj = null;
            }
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Set<com.adapty.internal.data.models.SyncedPurchase> getSyncedPurchases() {
        /*
            r6 = this;
            java.util.concurrent.ConcurrentHashMap r0 = access$getCache$p(r6)
            java.lang.String r1 = "SYNCED_PURCHASES"
            java.lang.Object r2 = r0.get(r1)
            r3 = 0
            if (r2 != 0) goto L44
            com.adapty.internal.data.cache.PreferenceManager r2 = access$getPreferenceManager$p(r6)
            android.content.SharedPreferences r4 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r2)
            java.lang.String r4 = r4.getString(r1, r3)
            if (r4 == 0) goto L37
            boolean r5 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r2, r4)
            if (r5 == 0) goto L22
            goto L23
        L22:
            r4 = r3
        L23:
            if (r4 == 0) goto L37
            Ti0 r2 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r2)     // Catch: java.lang.Exception -> L37
            com.adapty.internal.data.cache.CacheRepository$getSyncedPurchases$$inlined$getData$default$1 r5 = new com.adapty.internal.data.cache.CacheRepository$getSyncedPurchases$$inlined$getData$default$1     // Catch: java.lang.Exception -> L37
            r5.<init>()     // Catch: java.lang.Exception -> L37
            java.lang.reflect.Type r5 = r5.getType()     // Catch: java.lang.Exception -> L37
            java.lang.Object r2 = r2.m7075e(r4, r5)     // Catch: java.lang.Exception -> L37
            goto L38
        L37:
            r2 = r3
        L38:
            if (r2 == 0) goto L43
            java.lang.Object r0 = r0.putIfAbsent(r1, r2)
            if (r0 != 0) goto L41
            goto L44
        L41:
            r2 = r0
            goto L44
        L43:
            r2 = r3
        L44:
            boolean r0 = r2 instanceof java.util.HashSet
            if (r0 != 0) goto L49
            goto L4a
        L49:
            r3 = r2
        L4a:
            java.util.HashSet r3 = (java.util.HashSet) r3
            if (r3 != 0) goto L50
            y00 r3 = p000.C13972y00.f60869a
        L50:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getSyncedPurchases():java.util.Set");
    }

    public final Pair<String, IdentityParams> getUnsyncedAuthData() {
        Object obj = this.cache.get(CacheKeysKt.UNSYNCED_PROFILE_ID);
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        Object obj2 = this.cache.get(CacheKeysKt.UNSYNCED_IDENTITY_PARAMS);
        return new Pair<>(str, (IdentityParams) (obj2 instanceof IdentityParams ? obj2 : null));
    }

    public final Map<String, ValidateReceiptRequest> getUnsyncedValidateData() {
        ReentrantReadWriteLock.ReadLock readLock = this.validateDataLock.readLock();
        AbstractC10379bz0.m10864p(readLock, "validateDataLock.readLock()");
        try {
            readLock.lock();
            return getUnsyncedValidateDataInternal();
        } finally {
            UtilsKt.unlockQuietly(readLock);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adapty.internal.data.models.Variation getVariation(java.lang.String r6, java.util.Set<java.lang.String> r7, com.adapty.internal.domain.VariationType r8, java.lang.Long r9) {
        /*
            r5 = this;
            java.lang.String r0 = "id"
            p000.AbstractC10379bz0.m10865q(r6, r0)
            java.lang.String r0 = "locales"
            p000.AbstractC10379bz0.m10865q(r7, r0)
            java.lang.String r0 = "variationType"
            p000.AbstractC10379bz0.m10865q(r8, r0)
            int[] r0 = com.adapty.internal.data.cache.CacheRepository.WhenMappings.$EnumSwitchMapping$0
            int r8 = r8.ordinal()
            r8 = r0[r8]
            r0 = 1
            if (r8 == r0) goto L28
            r1 = 2
            if (r8 != r1) goto L22
            java.lang.String r6 = r5.getFlowCacheKey(r6)
            goto L2c
        L22:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L28:
            java.lang.String r6 = r5.getOnboardingCacheKey(r6)
        L2c:
            java.util.concurrent.ConcurrentHashMap r8 = access$getCache$p(r5)
            java.lang.Object r1 = r8.get(r6)
            r2 = 0
            if (r1 != 0) goto L6e
            com.adapty.internal.data.cache.PreferenceManager r1 = access$getPreferenceManager$p(r5)
            android.content.SharedPreferences r3 = com.adapty.internal.data.cache.PreferenceManager.access$getPref$p(r1)
            java.lang.String r3 = r3.getString(r6, r2)
            if (r3 == 0) goto L61
            boolean r4 = com.adapty.internal.data.cache.PreferenceManager.access$isNotEmpty(r1, r3)
            if (r4 == 0) goto L4c
            goto L4d
        L4c:
            r3 = r2
        L4d:
            if (r3 == 0) goto L61
            Ti0 r1 = com.adapty.internal.data.cache.PreferenceManager.access$getGson$p(r1)     // Catch: java.lang.Exception -> L61
            com.adapty.internal.data.cache.CacheRepository$getVariation$$inlined$getData$default$1 r4 = new com.adapty.internal.data.cache.CacheRepository$getVariation$$inlined$getData$default$1     // Catch: java.lang.Exception -> L61
            r4.<init>()     // Catch: java.lang.Exception -> L61
            java.lang.reflect.Type r4 = r4.getType()     // Catch: java.lang.Exception -> L61
            java.lang.Object r1 = r1.m7075e(r3, r4)     // Catch: java.lang.Exception -> L61
            goto L62
        L61:
            r1 = r2
        L62:
            if (r1 == 0) goto L6d
            java.lang.Object r6 = r8.putIfAbsent(r6, r1)
            if (r6 != 0) goto L6b
            goto L6e
        L6b:
            r1 = r6
            goto L6e
        L6d:
            r1 = r2
        L6e:
            boolean r6 = r1 instanceof com.adapty.internal.data.cache.CacheEntity
            if (r6 != 0) goto L73
            r1 = r2
        L73:
            com.adapty.internal.data.cache.CacheEntity r1 = (com.adapty.internal.data.cache.CacheEntity) r1
            if (r1 == 0) goto Lc5
            java.lang.Object r6 = r1.component1()
            com.adapty.internal.data.models.Variation r6 = (com.adapty.internal.data.models.Variation) r6
            int r8 = r1.getVersion()
            long r3 = r1.getCachedAt()
            if (r8 >= r0) goto L88
            goto Lc5
        L88:
            if (r9 == 0) goto L98
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r3
            long r8 = r9.longValue()
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 <= 0) goto L98
            goto Lc5
        L98:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        La3:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto Lb9
            java.lang.Object r9 = r7.next()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r9 = com.adapty.internal.utils.UtilsKt.extractLanguageCode(r9)
            if (r9 == 0) goto La3
            r8.add(r9)
            goto La3
        Lb9:
            java.lang.String r7 = com.adapty.internal.utils.UtilsKt.getLanguageCode(r6)
            boolean r7 = r8.contains(r7)
            if (r7 != 0) goto Lc4
            goto Lc5
        Lc4:
            r2 = r6
        Lc5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.getVariation(java.lang.String, java.util.Set, com.adapty.internal.domain.VariationType, java.lang.Long):com.adapty.internal.data.models.Variation");
    }

    public final boolean hasLocalProfile() {
        return this.preferenceManager.contains(CacheKeysKt.PROFILE);
    }

    public final void incrementSessionCount() {
        long sessionCount = getSessionCount() + 1;
        this.cache.put(CacheKeysKt.SESSION_COUNT, Long.valueOf(sessionCount));
        this.preferenceManager.saveLong(CacheKeysKt.SESSION_COUNT, sessionCount);
    }

    public final void prepareIdentityParamsToSync(IdentityParams newIdentityParams) {
        if (newIdentityParams == null) {
            this.cache.remove(CacheKeysKt.UNSYNCED_IDENTITY_PARAMS);
        } else {
            if (AbstractC10379bz0.m10859k(getIdentityParams(), newIdentityParams)) {
                return;
            }
            this.cache.put(CacheKeysKt.UNSYNCED_IDENTITY_PARAMS, newIdentityParams);
        }
    }

    public final void prepareProfileIdToSync() {
        if (this.cache.get(CacheKeysKt.UNSYNCED_PROFILE_ID) == null) {
            String string$adapty_release = getString$adapty_release(CacheKeysKt.PROFILE_ID);
            if (string$adapty_release == null || string$adapty_release.length() == 0) {
                this.cache.put(CacheKeysKt.UNSYNCED_PROFILE_ID, UtilsKt.generateUuid());
            }
        }
    }

    public final void removeUnsyncedValidateData(String key) {
        AbstractC10379bz0.m10865q(key, "key");
        ReentrantReadWriteLock.WriteLock writeLock = this.validateDataLock.writeLock();
        AbstractC10379bz0.m10864p(writeLock, "validateDataLock.writeLock()");
        try {
            writeLock.lock();
            Map<String, ValidateReceiptRequest> unsyncedValidateDataInternal = getUnsyncedValidateDataInternal();
            if (unsyncedValidateDataInternal != null) {
                saveData(CacheKeysKt.UNSYNCED_VALIDATE_DATA, new CacheEntity(AbstractC10949fW0.m29438k0(key, unsyncedValidateDataInternal), 0, 0L, 6, null));
            }
            UtilsKt.unlockQuietly(writeLock);
        } catch (Throwable th) {
            UtilsKt.unlockQuietly(writeLock);
            throw th;
        }
    }

    public final void saveAnalyticsData(AnalyticsData data, boolean isSystemLog) {
        AbstractC10379bz0.m10865q(data, "data");
        saveData(getAnalyticsKey(isSystemLog), data);
    }

    public final void saveAppKey(String appKey) {
        AbstractC10379bz0.m10865q(appKey, "appKey");
        this.preferenceManager.saveString(CacheKeysKt.APP_KEY, appKey);
    }

    public final void saveCrossPlacementInfo(CrossPlacementInfo crossPlacementInfo) {
        AbstractC10379bz0.m10865q(crossPlacementInfo, "crossPlacementInfo");
        try {
            this.crossPlacementInfoLock.writeLock().lock();
            CrossPlacementInfo crossPlacementInfoInternal = getCrossPlacementInfoInternal();
            if (crossPlacementInfo.getVersion() > (crossPlacementInfoInternal != null ? crossPlacementInfoInternal.getVersion() : -1L)) {
                saveData(CacheKeysKt.CROSS_PLACEMENT_INFO, new CacheEntity(crossPlacementInfo, 0, 0L, 6, null));
            }
            ReentrantReadWriteLock.WriteLock writeLock = this.crossPlacementInfoLock.writeLock();
            AbstractC10379bz0.m10864p(writeLock, "crossPlacementInfoLock.writeLock()");
            UtilsKt.unlockQuietly(writeLock);
        } catch (Throwable th) {
            ReentrantReadWriteLock.WriteLock writeLock2 = this.crossPlacementInfoLock.writeLock();
            AbstractC10379bz0.m10864p(writeLock2, "crossPlacementInfoLock.writeLock()");
            UtilsKt.unlockQuietly(writeLock2);
            throw th;
        }
    }

    public final void saveCrossPlacementInfoFromPaywall(CrossPlacementInfo crossPlacementInfo) {
        CrossPlacementInfo crossPlacementInfo2;
        AbstractC10379bz0.m10865q(crossPlacementInfo, "crossPlacementInfo");
        try {
            this.crossPlacementInfoLock.writeLock().lock();
            CrossPlacementInfo crossPlacementInfoInternal = getCrossPlacementInfoInternal();
            if (crossPlacementInfoInternal == null || (crossPlacementInfo2 = CrossPlacementInfo.copy$default(crossPlacementInfoInternal, crossPlacementInfo.getPlacementWithVariationMap(), 0L, 2, null)) == null) {
                crossPlacementInfo2 = crossPlacementInfo;
            }
            saveData(CacheKeysKt.CROSS_PLACEMENT_INFO, new CacheEntity(crossPlacementInfo2, 0, 0L, 6, null));
            ReentrantReadWriteLock.WriteLock writeLock = this.crossPlacementInfoLock.writeLock();
            AbstractC10379bz0.m10864p(writeLock, "crossPlacementInfoLock.writeLock()");
            UtilsKt.unlockQuietly(writeLock);
        } catch (Throwable th) {
            ReentrantReadWriteLock.WriteLock writeLock2 = this.crossPlacementInfoLock.writeLock();
            AbstractC10379bz0.m10864p(writeLock2, "crossPlacementInfoLock.writeLock()");
            UtilsKt.unlockQuietly(writeLock2);
            throw th;
        }
    }

    public final void saveExternalAnalyticsEnabled(boolean enabled) {
        this.cache.put(CacheKeysKt.EXTERNAL_ANALYTICS_ENABLED, Boolean.valueOf(enabled));
        this.preferenceManager.saveBoolean(CacheKeysKt.EXTERNAL_ANALYTICS_ENABLED, enabled);
    }

    public final void saveFallback(FileLocation source) {
        AbstractC10379bz0.m10865q(source, "source");
        this.cache.put(CacheKeysKt.FALLBACK_FILE, this.fallbackPaywallRetriever.getMetaInfo(source));
    }

    public final void saveFlowViewConfig(String flowId, String viewConfigurationId, Map<String, ? extends Object> config) {
        AbstractC10379bz0.m10865q(flowId, "flowId");
        AbstractC10379bz0.m10865q(viewConfigurationId, "viewConfigurationId");
        AbstractC10379bz0.m10865q(config, "config");
        saveData(getFlowViewConfigCacheKey(flowId), new CacheEntity(new FlowViewConfig(viewConfigurationId, config), 1, 0L, 4, null));
    }

    public final void saveInstallData(InstallData installData) {
        AbstractC10379bz0.m10865q(installData, "installData");
        saveData(CacheKeysKt.INSTALL_DATA, new CacheEntity(installData, 0, 0L, 6, null));
    }

    public final void saveInstallRegistrationResponseData(InstallRegistrationResponseData installRegistrationResponseData) {
        AbstractC10379bz0.m10865q(installRegistrationResponseData, "installRegistrationResponseData");
        UtilsKt.execute(new CacheRepository$saveInstallRegistrationResponseData$1(this, installRegistrationResponseData, null));
        saveData(CacheKeysKt.INSTALL_REGISTRATION_RESPONSE_DATA, new CacheEntity(installRegistrationResponseData, 0, 0L, 6, null));
    }

    public final void saveInstallRegistrationResponseError(AdaptyError error) {
        AbstractC10379bz0.m10865q(error, "error");
        UtilsKt.execute(new CacheRepository$saveInstallRegistrationResponseError$1(this, error, null));
    }

    public final void saveLastAppOpenedTime(long timeMillis) {
        this.cache.put(CacheKeysKt.APP_OPENED_TIME, Long.valueOf(timeMillis));
        this.preferenceManager.saveLong(CacheKeysKt.APP_OPENED_TIME, timeMillis);
    }

    public final void saveLastRequestedCrossPlacementInfoTime(long timeMillis) {
        this.cache.put(CacheKeysKt.CROSSPLACEMENT_INFO_REQUESTED_TIME, Long.valueOf(timeMillis));
        this.preferenceManager.saveLong(CacheKeysKt.CROSSPLACEMENT_INFO_REQUESTED_TIME, timeMillis);
    }

    public final void saveLastSentInstallationMeta(InstallationMeta installationMeta) {
        AbstractC10379bz0.m10865q(installationMeta, "installationMeta");
        saveData(CacheKeysKt.LAST_SENT_INSTALLATION_META, installationMeta);
    }

    public final void saveLastSentIp(String ip, String profileId) {
        AbstractC10379bz0.m10865q(ip, "ip");
        ConcurrentHashMap<String, Object> concurrentHashMap = this.cache;
        if (profileId == null) {
            profileId = getProfileId();
        }
        concurrentHashMap.put(CacheKeysKt.LAST_SENT_IP, new Pair(profileId, ip));
    }

    public final void saveLastWebPaywallOpenedTime(long timeMillis) {
        this.cache.put(CacheKeysKt.WEB_PAYWALL_OPENED_TIME, Long.valueOf(timeMillis));
    }

    public final void saveLastWebPaywallProfileRefreshStartTime(long timeMillis) {
        this.cache.put(CacheKeysKt.WEB_PAYWALL_PROFILE_REFRESH_START_TIME, Long.valueOf(timeMillis));
    }

    public final void saveOnboardingVariationId(String onboardingVariationId) {
        AbstractC10379bz0.m10865q(onboardingVariationId, "onboardingVariationId");
        this.cache.put(CacheKeysKt.ONBOARDING_VARIATION_ID, onboardingVariationId);
        this.preferenceManager.saveString(CacheKeysKt.ONBOARDING_VARIATION_ID, onboardingVariationId);
    }

    public final void saveProductPALMappings(ProductPALMappings productPALMappings) {
        AbstractC10379bz0.m10865q(productPALMappings, "productPALMappings");
        try {
            this.productPALMappingLock.writeLock().lock();
            saveData(CacheKeysKt.PRODUCT_PAL_MAPPINGS, new CacheEntity(productPALMappings, 2, 0L, 4, null));
        } finally {
            ReentrantReadWriteLock.WriteLock writeLock = this.productPALMappingLock.writeLock();
            AbstractC10379bz0.m10864p(writeLock, "productPALMappingLock.writeLock()");
            UtilsKt.unlockQuietly(writeLock);
        }
    }

    public final void saveProductPALMappingsFromPaywall(Collection<ProductDto> products) {
        ProductPALMappings copy;
        AbstractC10379bz0.m10865q(products, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
        try {
            this.productPALMappingLock.writeLock().lock();
            ProductPALMappings productPALMappingsInternal = getProductPALMappingsInternal();
            ArrayList arrayList = new ArrayList();
            for (ProductDto productDto : products) {
                Pair pair = productDto.getVendorProductId() == null ? null : new Pair(UtilsKt.combinedProductId(productDto.getVendorProductId(), productDto.getBasePlanId()), new ProductPALMappings.Item(productDto.getAccessLevelId(), productDto.getProductType()));
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            ProductPALMappings productPALMappings = new ProductPALMappings(AbstractC10949fW0.m29447t0(arrayList));
            saveData(CacheKeysKt.PRODUCT_PAL_MAPPINGS, new CacheEntity((productPALMappingsInternal == null || (copy = productPALMappingsInternal.copy(AbstractC10949fW0.m29441n0(productPALMappingsInternal.getItems(), productPALMappings.getItems()))) == null) ? productPALMappings : copy, 2, 0L, 4, null));
            ReentrantReadWriteLock.WriteLock writeLock = this.productPALMappingLock.writeLock();
            AbstractC10379bz0.m10864p(writeLock, "productPALMappingLock.writeLock()");
            UtilsKt.unlockQuietly(writeLock);
        } catch (Throwable th) {
            ReentrantReadWriteLock.WriteLock writeLock2 = this.productPALMappingLock.writeLock();
            AbstractC10379bz0.m10864p(writeLock2, "productPALMappingLock.writeLock()");
            UtilsKt.unlockQuietly(writeLock2);
            throw th;
        }
    }

    public final void saveRequestOrResponseLatestData$adapty_release(Map<String, String> map) {
        AbstractC10379bz0.m10865q(map, AdaptyImmutableMapTypeAdapterFactory.MAP);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.cache.put(entry.getKey(), entry.getValue());
        }
        this.preferenceManager.saveStrings(map);
    }

    public final void saveSyncedPurchases(Set<SyncedPurchase> data) {
        AbstractC10379bz0.m10865q(data, "data");
        saveData(CacheKeysKt.SYNCED_PURCHASES, data);
    }

    public final void saveUnsyncedValidateData(String key, ValidateReceiptRequest validateData) {
        AbstractC10379bz0.m10865q(key, "key");
        AbstractC10379bz0.m10865q(validateData, "validateData");
        ReentrantReadWriteLock.WriteLock writeLock = this.validateDataLock.writeLock();
        AbstractC10379bz0.m10864p(writeLock, "validateDataLock.writeLock()");
        try {
            writeLock.lock();
            Map<String, ValidateReceiptRequest> unsyncedValidateDataInternal = getUnsyncedValidateDataInternal();
            if (unsyncedValidateDataInternal == null) {
                unsyncedValidateDataInternal = C13157t00.f57499a;
            }
            saveData(CacheKeysKt.UNSYNCED_VALIDATE_DATA, new CacheEntity(AbstractC10949fW0.m29442o0(unsyncedValidateDataInternal, new Pair(key, validateData)), 0, 0L, 6, null));
            UtilsKt.unlockQuietly(writeLock);
        } catch (Throwable th) {
            UtilsKt.unlockQuietly(writeLock);
            throw th;
        }
    }

    public final void saveVariation(String id, Variation variation) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(variation, "variation");
        if (variation instanceof Onboarding) {
            saveOnboarding(id, (Onboarding) variation);
        } else if (variation instanceof FlowDto) {
            saveFlow(id, (FlowDto) variation);
        }
    }

    public final void setLongValue(String key, long value, boolean isPersisted) {
        AbstractC10379bz0.m10865q(key, "key");
        this.cache.put(key, Long.valueOf(value));
        if (isPersisted) {
            this.preferenceManager.saveLong(key, value);
        }
    }

    public final void setNetConfig(NetConfig netConfig) {
        AbstractC10379bz0.m10865q(netConfig, "<set-?>");
        this.netConfig = netConfig;
    }

    public final void setPurchasesHaveBeenSynced(boolean synced) {
        this.cache.put(CacheKeysKt.PURCHASES_HAVE_BEEN_SYNCED, Boolean.valueOf(synced));
        this.preferenceManager.saveBoolean(CacheKeysKt.PURCHASES_HAVE_BEEN_SYNCED, synced);
    }

    public final InterfaceC13999y90 subscribeOnInstallRegistration() {
        return new O90(this.installRegistration, 1);
    }

    /* renamed from: subscribeOnProfileChanges, reason: from getter */
    public final S31 getCurrentProfile() {
        return this.currentProfile;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateDataOnCreateProfile(com.adapty.internal.data.models.ProfileDto r6, com.adapty.internal.data.models.InstallationMeta r7, com.adapty.internal.utils.ProfileStateChange r8, p000.InterfaceC8489yF r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.adapty.internal.data.cache.CacheRepository$updateDataOnCreateProfile$1
            if (r0 == 0) goto L13
            r0 = r9
            com.adapty.internal.data.cache.CacheRepository$updateDataOnCreateProfile$1 r0 = (com.adapty.internal.data.cache.CacheRepository$updateDataOnCreateProfile$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.data.cache.CacheRepository$updateDataOnCreateProfile$1 r0 = new com.adapty.internal.data.cache.CacheRepository$updateDataOnCreateProfile$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L36
            java.lang.Object r6 = r0.L$2
            r7 = r6
            com.adapty.internal.data.models.InstallationMeta r7 = (com.adapty.internal.data.models.InstallationMeta) r7
            java.lang.Object r6 = r0.L$1
            com.adapty.internal.data.models.ProfileDto r6 = (com.adapty.internal.data.models.ProfileDto) r6
            java.lang.Object r8 = r0.L$0
            com.adapty.internal.data.cache.CacheRepository r8 = (com.adapty.internal.data.cache.CacheRepository) r8
            p000.AbstractC13426uh0.m34954S(r9)
            goto L89
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            p000.AbstractC13426uh0.m34954S(r9)
            com.adapty.internal.utils.ProfileStateChange r9 = com.adapty.internal.utils.ProfileStateChange.OUTDATED
            if (r8 != r9) goto L46
            return r3
        L46:
            com.adapty.internal.utils.ProfileStateChange r9 = com.adapty.internal.utils.ProfileStateChange.NEW
            com.adapty.internal.utils.ProfileStateChange r2 = com.adapty.internal.utils.ProfileStateChange.IDENTIFIED_TO_ANOTHER
            com.adapty.internal.utils.ProfileStateChange[] r9 = new com.adapty.internal.utils.ProfileStateChange[]{r9, r2}
            java.util.List r9 = p000.Uv2.m7484S(r9)
            boolean r8 = r9.contains(r8)
            if (r8 == 0) goto L5f
            java.lang.String r9 = r6.getProfileId()
            r5.onNewProfileIdReceived(r9)
        L5f:
            if (r8 != 0) goto L6f
            java.lang.String r8 = r5.getCustomerUserId()
            java.lang.String r9 = r6.getCustomerUserId()
            boolean r8 = p000.AbstractC10379bz0.m10859k(r8, r9)
            if (r8 != 0) goto L72
        L6f:
            r5.clearSyncedPurchases()
        L72:
            java.lang.String r8 = r6.getCustomerUserId()
            r5.saveCustomerUserId(r8)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r8 = r5.saveProfile(r6, r0)
            if (r8 != r1) goto L88
            return r1
        L88:
            r8 = r5
        L89:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r9 = r8.cache
            java.lang.String r0 = "UNSYNCED_PROFILE_ID"
            r9.remove(r0)
            java.lang.String r6 = r6.getCustomerUserId()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r9 = r8.cache
            java.lang.String r0 = "UNSYNCED_IDENTITY_PARAMS"
            java.lang.Object r9 = r9.get(r0)
            boolean r1 = r9 instanceof com.adapty.internal.domain.models.IdentityParams
            r2 = 0
            if (r1 != 0) goto La2
            r9 = r2
        La2:
            com.adapty.internal.domain.models.IdentityParams r9 = (com.adapty.internal.domain.models.IdentityParams) r9
            if (r9 == 0) goto Laa
            java.lang.String r2 = r9.getCustomerUserId()
        Laa:
            boolean r6 = p000.AbstractC10379bz0.m10859k(r6, r2)
            if (r6 == 0) goto Lb5
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r6 = r8.cache
            r6.remove(r0)
        Lb5:
            r8.saveLastSentInstallationMeta(r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cache.CacheRepository.updateDataOnCreateProfile(com.adapty.internal.data.models.ProfileDto, com.adapty.internal.data.models.InstallationMeta, com.adapty.internal.utils.ProfileStateChange, yF):java.lang.Object");
    }

    public final Object updateOnProfileReceived(ProfileDto profileDto, String str, InterfaceC8489yF interfaceC8489yF) {
        if (str != null && !AbstractC10379bz0.m10859k(getProfileId(), str)) {
            long orDefault$default = UtilsKt.orDefault$default(profileDto.getTimestamp(), 0L, 1, null);
            ProfileDto profile = getProfile();
            if (orDefault$default < UtilsKt.orDefault$default(profile != null ? profile.getTimestamp() : null, 0L, 1, null)) {
                return profileDto;
            }
        }
        return saveProfile(profileDto, interfaceC8489yF);
    }
}
