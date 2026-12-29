package com.adapty.internal.utils;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.internal.data.models.ProductPALMappings;
import com.adapty.internal.data.models.ProfileDto;
import com.adapty.models.AdaptyAttributionSource;
import com.adapty.models.AdaptyProfile;
import com.adapty.utils.ImmutableList;
import com.adapty.utils.ImmutableMap;
import com.vungle.ads.internal.protos.Sdk;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC13019s81;
import p000.AbstractC8272uz;
import p000.C12994s00;
import p000.C13157t00;

@Metadata(m32049d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\"\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u0016H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002J\u0018\u0010!\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0014\u0010&\u001a\n '*\u0004\u0018\u00010\u00160\u0016*\u00020(H\u0002J\u0013\u0010)\u001a\u0004\u0018\u00010(*\u00020(H\u0002¢\u0006\u0002\u0010*R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, m32050d2 = {"Lcom/adapty/internal/utils/ProfileMapper;", "", "metaInfoRetriever", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "(Lcom/adapty/internal/utils/MetaInfoRetriever;)V", "dateFormatter", "Ljava/text/DateFormat;", "getDateFormatter", "()Ljava/text/DateFormat;", "dateFormatter$delegate", "Lkotlin/Lazy;", AdaptyImmutableMapTypeAdapterFactory.MAP, "Lcom/adapty/models/AdaptyProfile;", "dto", "Lcom/adapty/internal/data/models/ProfileDto;", "localPALItem", "Lcom/adapty/internal/data/models/ProductPALMappings$ItemExtended;", "mapAttributionSources", "Lcom/adapty/utils/ImmutableList;", "Lcom/adapty/models/AdaptyAttributionSource;", "sources", "", "", "mapNonSub", "Lcom/adapty/models/AdaptyProfile$NonSubscription;", "nonSub", "Lcom/adapty/internal/data/models/ProfileDto$NonSubscriptionDto;", "mapPAL", "Lcom/adapty/models/AdaptyProfile$AccessLevel;", "id", "expiresAt", "value", "Lcom/adapty/internal/data/models/ProfileDto$AccessLevelDto;", "mapSub", "Lcom/adapty/models/AdaptyProfile$Subscription;", "sub", "Lcom/adapty/internal/data/models/ProfileDto$SubscriptionDto;", "localPAL", "formatDate", "kotlin.jvm.PlatformType", "", "takeIfNotInf", "(J)Ljava/lang/Long;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ProfileMapper {

    /* renamed from: dateFormatter$delegate, reason: from kotlin metadata */
    private final Lazy dateFormatter;
    private final MetaInfoRetriever metaInfoRetriever;

    public ProfileMapper(MetaInfoRetriever metaInfoRetriever) {
        AbstractC10379bz0.m10865q(metaInfoRetriever, "metaInfoRetriever");
        this.metaInfoRetriever = metaInfoRetriever;
        this.dateFormatter = AbstractC13019s81.m34078U(ProfileMapper$dateFormatter$2.INSTANCE);
    }

    private final String formatDate(long j) {
        return getDateFormatter().format(new Date(j));
    }

    private final DateFormat getDateFormatter() {
        return (DateFormat) this.dateFormatter.getValue();
    }

    private final ImmutableList<AdaptyAttributionSource> mapAttributionSources(List<String> sources) {
        List list = null;
        if (sources != null) {
            List arrayList = new ArrayList();
            for (String str : sources) {
                AdaptyAttributionSource adaptyAttributionSource = str != null ? new AdaptyAttributionSource(str) : null;
                if (adaptyAttributionSource != null) {
                    arrayList.add(adaptyAttributionSource);
                }
            }
            list = arrayList;
        }
        if (list == null) {
            list = C12994s00.f56619a;
        }
        return UtilsKt.immutableWithInterop(list);
    }

    private final AdaptyProfile.NonSubscription mapNonSub(ProfileDto.NonSubscriptionDto nonSub) {
        String purchaseId = nonSub.getPurchaseId();
        if (purchaseId == null) {
            throw new AdaptyError(null, "purchaseId in NonSubscription should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        String vendorProductId = nonSub.getVendorProductId();
        if (vendorProductId == null) {
            throw new AdaptyError(null, "vendorProductId in NonSubscription should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        String vendorTransactionId = nonSub.getVendorTransactionId();
        String store = nonSub.getStore();
        if (store == null) {
            store = "";
        }
        String purchasedAt = nonSub.getPurchasedAt();
        if (purchasedAt == null) {
            throw new AdaptyError(null, "purchasedAt in NonSubscription should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        Boolean isConsumable = nonSub.getIsConsumable();
        boolean booleanValue = isConsumable != null ? isConsumable.booleanValue() : false;
        Boolean isSandbox = nonSub.getIsSandbox();
        boolean booleanValue2 = isSandbox != null ? isSandbox.booleanValue() : false;
        Boolean isRefund = nonSub.getIsRefund();
        return new AdaptyProfile.NonSubscription(purchaseId, vendorProductId, vendorTransactionId, store, purchasedAt, booleanValue, booleanValue2, isRefund != null ? isRefund.booleanValue() : false);
    }

    private final AdaptyProfile.AccessLevel mapPAL(String id, ProfileDto.AccessLevelDto value) {
        Boolean isActive = value.getIsActive();
        if (isActive == null) {
            throw new AdaptyError(null, "isActive in AccessLevel should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        boolean booleanValue = isActive.booleanValue();
        String vendorProductId = value.getVendorProductId();
        if (vendorProductId == null) {
            vendorProductId = "";
        }
        String offerId = value.getOfferId();
        String store = value.getStore();
        if (store == null) {
            store = "";
        }
        String activatedAt = value.getActivatedAt();
        if (activatedAt == null) {
            throw new AdaptyError(null, "activatedAt in AccessLevel should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        String startsAt = value.getStartsAt();
        String renewedAt = value.getRenewedAt();
        String expiresAt = value.getExpiresAt();
        Boolean isLifetime = value.getIsLifetime();
        boolean booleanValue2 = isLifetime != null ? isLifetime.booleanValue() : false;
        String cancellationReason = value.getCancellationReason();
        Boolean isRefund = value.getIsRefund();
        boolean booleanValue3 = isRefund != null ? isRefund.booleanValue() : false;
        String activeIntroductoryOfferType = value.getActiveIntroductoryOfferType();
        String activePromotionalOfferType = value.getActivePromotionalOfferType();
        String activePromotionalOfferId = value.getActivePromotionalOfferId();
        Boolean willRenew = value.getWillRenew();
        boolean booleanValue4 = willRenew != null ? willRenew.booleanValue() : false;
        Boolean isInGracePeriod = value.getIsInGracePeriod();
        return new AdaptyProfile.AccessLevel(id, booleanValue, vendorProductId, offerId, store, activatedAt, startsAt, renewedAt, expiresAt, booleanValue2, cancellationReason, booleanValue3, activeIntroductoryOfferType, activePromotionalOfferType, activePromotionalOfferId, booleanValue4, isInGracePeriod != null ? isInGracePeriod.booleanValue() : false, value.getUnsubscribedAt(), value.getBillingIssueDetectedAt());
    }

    private final AdaptyProfile.Subscription mapSub(ProfileDto.SubscriptionDto sub) {
        boolean z;
        boolean z2;
        Boolean isActive = sub.getIsActive();
        if (isActive == null) {
            throw new AdaptyError(null, "isActive in Subscription should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        boolean booleanValue = isActive.booleanValue();
        String vendorProductId = sub.getVendorProductId();
        if (vendorProductId == null) {
            throw new AdaptyError(null, "vendorProductId in Subscription should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        String vendorTransactionId = sub.getVendorTransactionId();
        String vendorOriginalTransactionId = sub.getVendorOriginalTransactionId();
        String offerId = sub.getOfferId();
        String store = sub.getStore();
        if (store == null) {
            store = "";
        }
        String activatedAt = sub.getActivatedAt();
        if (activatedAt == null) {
            throw new AdaptyError(null, "activatedAt in Subscription should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        String renewedAt = sub.getRenewedAt();
        String expiresAt = sub.getExpiresAt();
        String startsAt = sub.getStartsAt();
        Boolean isLifetime = sub.getIsLifetime();
        if (isLifetime != null) {
            z = isLifetime.booleanValue();
            z2 = false;
        } else {
            z = false;
            z2 = false;
        }
        String activeIntroductoryOfferType = sub.getActiveIntroductoryOfferType();
        boolean z3 = z2;
        String activePromotionalOfferType = sub.getActivePromotionalOfferType();
        String activePromotionalOfferId = sub.getActivePromotionalOfferId();
        Boolean willRenew = sub.getWillRenew();
        boolean booleanValue2 = willRenew != null ? willRenew.booleanValue() : z3;
        Boolean isInGracePeriod = sub.getIsInGracePeriod();
        boolean booleanValue3 = isInGracePeriod != null ? isInGracePeriod.booleanValue() : z3;
        String unsubscribedAt = sub.getUnsubscribedAt();
        boolean z4 = z3;
        boolean z5 = booleanValue2;
        boolean z6 = booleanValue3;
        String billingIssueDetectedAt = sub.getBillingIssueDetectedAt();
        Boolean isSandbox = sub.getIsSandbox();
        boolean booleanValue4 = isSandbox != null ? isSandbox.booleanValue() : z4;
        Boolean isRefund = sub.getIsRefund();
        if (isRefund != null) {
            z4 = isRefund.booleanValue();
        }
        return new AdaptyProfile.Subscription(booleanValue, vendorProductId, vendorTransactionId, vendorOriginalTransactionId, offerId, store, activatedAt, renewedAt, expiresAt, startsAt, z, activeIntroductoryOfferType, activePromotionalOfferType, activePromotionalOfferId, z5, z6, unsubscribedAt, billingIssueDetectedAt, booleanValue4, z4, sub.getCancellationReason());
    }

    private final Long takeIfNotInf(long j) {
        Long valueOf = Long.valueOf(j);
        if (j != Long.MAX_VALUE) {
            return valueOf;
        }
        return null;
    }

    public final AdaptyProfile map(ProfileDto dto) {
        Map map;
        Map map2;
        AbstractC10379bz0.m10865q(dto, "dto");
        String profileId = dto.getProfileId();
        String customerUserId = dto.getCustomerUserId();
        HashMap<String, ArrayList<ProfileDto.NonSubscriptionDto>> nonSubscriptions = dto.getNonSubscriptions();
        Map map3 = null;
        if (nonSubscriptions != null) {
            map = new LinkedHashMap(AbstractC11112gW0.m29786e0(nonSubscriptions.size()));
            Iterator<T> it = nonSubscriptions.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(iterable, 10));
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    arrayList.add(mapNonSub((ProfileDto.NonSubscriptionDto) it2.next()));
                }
                map.put(key, UtilsKt.immutableWithInterop(arrayList));
            }
        } else {
            map = null;
        }
        Map map4 = C13157t00.f57499a;
        if (map == null) {
            map = map4;
        }
        ImmutableMap immutableWithInterop = UtilsKt.immutableWithInterop(map);
        HashMap<String, ProfileDto.AccessLevelDto> accessLevels = dto.getAccessLevels();
        if (accessLevels != null) {
            map2 = new LinkedHashMap(AbstractC11112gW0.m29786e0(accessLevels.size()));
            Iterator<T> it3 = accessLevels.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                map2.put(entry2.getKey(), mapPAL((String) entry2.getKey(), (ProfileDto.AccessLevelDto) entry2.getValue()));
            }
        } else {
            map2 = null;
        }
        if (map2 == null) {
            map2 = map4;
        }
        ImmutableMap immutableWithInterop2 = UtilsKt.immutableWithInterop(map2);
        HashMap<String, ProfileDto.SubscriptionDto> subscriptions = dto.getSubscriptions();
        if (subscriptions != null) {
            map3 = new LinkedHashMap(AbstractC11112gW0.m29786e0(subscriptions.size()));
            Iterator<T> it4 = subscriptions.entrySet().iterator();
            while (it4.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it4.next();
                map3.put(entry3.getKey(), mapSub((ProfileDto.SubscriptionDto) entry3.getValue()));
            }
        }
        if (map3 == null) {
            map3 = map4;
        }
        ImmutableMap immutableWithInterop3 = UtilsKt.immutableWithInterop(map3);
        Map customAttributes = dto.getCustomAttributes();
        if (customAttributes != null) {
            map4 = customAttributes;
        }
        ImmutableMap immutableWithInterop4 = UtilsKt.immutableWithInterop(map4);
        ImmutableList<AdaptyAttributionSource> mapAttributionSources = mapAttributionSources(dto.getAppliedAttributionSources());
        Boolean isTestUser = dto.getIsTestUser();
        return new AdaptyProfile(profileId, customerUserId, immutableWithInterop2, immutableWithInterop3, immutableWithInterop, immutableWithInterop4, mapAttributionSources, isTestUser != null ? isTestUser.booleanValue() : false);
    }

    private final AdaptyProfile.AccessLevel mapPAL(String id, ProductPALMappings.ItemExtended localPALItem, String expiresAt) {
        String combinedProductId = UtilsKt.combinedProductId(localPALItem.getVendorProductId(), localPALItem.getBasePlanId());
        String offerId = localPALItem.getOfferId();
        String store = this.metaInfoRetriever.getStore();
        String formatDate = formatDate(localPALItem.getPurchase().getPurchaseTime());
        AbstractC10379bz0.m10864p(formatDate, "localPALItem.purchase.purchaseTime.formatDate()");
        return new AdaptyProfile.AccessLevel(id, true, combinedProductId, offerId, store, formatDate, null, null, expiresAt, localPALItem.isLifetime(), null, false, null, null, null, localPALItem.getWillRenew(), false, null, null);
    }

    private final AdaptyProfile.Subscription mapSub(AdaptyProfile.AccessLevel localPAL, ProductPALMappings.ItemExtended localPALItem) {
        boolean isActive = localPAL.getIsActive();
        String vendorProductId = localPAL.getVendorProductId();
        String transactionId = localPALItem.getTransactionId();
        String transactionId2 = localPALItem.getTransactionId();
        String offerId = localPAL.getOfferId();
        String store = localPAL.getStore();
        String activatedAt = localPAL.getActivatedAt();
        String startsAt = localPAL.getStartsAt();
        String renewedAt = localPAL.getRenewedAt();
        String expiresAt = localPAL.getExpiresAt();
        boolean isLifetime = localPAL.getIsLifetime();
        String cancellationReason = localPAL.getCancellationReason();
        return new AdaptyProfile.Subscription(isActive, vendorProductId, transactionId, transactionId2, offerId, store, activatedAt, renewedAt, expiresAt, startsAt, isLifetime, localPAL.getActiveIntroductoryOfferType(), localPAL.getActivePromotionalOfferType(), localPAL.getActivePromotionalOfferId(), localPAL.getWillRenew(), localPAL.getIsInGracePeriod(), localPAL.getUnsubscribedAt(), localPAL.getBillingIssueDetectedAt(), false, localPAL.getIsRefund(), cancellationReason);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.adapty.models.AdaptyProfile map(com.adapty.internal.data.models.ProfileDto r18, com.adapty.internal.data.models.ProductPALMappings.ItemExtended r19) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.ProfileMapper.map(com.adapty.internal.data.models.ProfileDto, com.adapty.internal.data.models.ProductPALMappings$ItemExtended):com.adapty.models.AdaptyProfile");
    }
}
