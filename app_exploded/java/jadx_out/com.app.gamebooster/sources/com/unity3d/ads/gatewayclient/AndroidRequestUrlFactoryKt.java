package com.unity3d.ads.gatewayclient;

import com.unity3d.ads.core.data.model.OperationType;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EnumC11838kw0;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/OperationType;", "Lkw0;", "getRequestUrlOverrideType", "(Lcom/unity3d/ads/core/data/model/OperationType;)Lkw0;", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidRequestUrlFactoryKt {

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OperationType.values().length];
            try {
                iArr[OperationType.SHOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperationType.LOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperationType.LOAD_HEADER_BIDDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OperationType.REFRESH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OperationType.PRIVACY_UPDATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OperationType.INITIALIZATION_COMPLETED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[OperationType.TRANSACTION_EVENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[OperationType.LIFECYCLE_EVENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[OperationType.GET_TOKEN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[OperationType.DIAGNOSTIC_EVENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[OperationType.OPERATIVE_EVENT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[OperationType.AD_VIEWER_REQUEST.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnumC11838kw0 getRequestUrlOverrideType(OperationType operationType) {
        switch (WhenMappings.$EnumSwitchMapping$0[operationType.ordinal()]) {
            case 1:
            case 2:
                return EnumC11838kw0.REQUEST_TYPE_AD;
            case 3:
                return EnumC11838kw0.REQUEST_TYPE_AD_PLAYER_CONFIG;
            case 4:
                return EnumC11838kw0.REQUEST_TYPE_AD_DATA_REFRESH;
            case 5:
                return EnumC11838kw0.REQUEST_TYPE_PRIVACY_UPDATE;
            case 6:
                return EnumC11838kw0.REQUEST_TYPE_INITIALIZATION_COMPLETED;
            case 7:
                return EnumC11838kw0.REQUEST_TYPE_TRANSACTION_EVENT;
            case 8:
                return EnumC11838kw0.REQUEST_TYPE_LIFECYCLE_EVENT;
            case 9:
                return EnumC11838kw0.REQUEST_TYPE_GET_TOKEN_EVENT;
            case 10:
                return EnumC11838kw0.REQUEST_TYPE_DIAGNOSTIC_EVENT;
            case 11:
                return EnumC11838kw0.REQUEST_TYPE_OPERATIVE_EVENT;
            case 12:
                return EnumC11838kw0.REQUEST_TYPE_AD_VIEWER;
            default:
                return null;
        }
    }
}
