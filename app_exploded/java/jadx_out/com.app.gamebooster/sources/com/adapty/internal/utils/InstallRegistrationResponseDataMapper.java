package com.adapty.internal.utils;

import com.adapty.internal.data.models.InstallData;
import com.adapty.internal.data.models.InstallRegistrationResponseData;
import com.adapty.models.AdaptyInstallationDetails;
import com.adapty.models.AdaptyInstallationStatus;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/internal/utils/InstallRegistrationResponseDataMapper;", "", "installationPayloadMapper", "Lcom/adapty/internal/utils/InstallationPayloadMapper;", "metaInfoRetriever", "Lcom/adapty/internal/utils/MetaInfoRetriever;", "(Lcom/adapty/internal/utils/InstallationPayloadMapper;Lcom/adapty/internal/utils/MetaInfoRetriever;)V", "mapDetails", "Lcom/adapty/models/AdaptyInstallationDetails;", "data", "Lcom/adapty/internal/data/models/InstallRegistrationResponseData;", "installData", "Lcom/adapty/internal/data/models/InstallData;", "sessionCount", "", "mapStatus", "Lcom/adapty/models/AdaptyInstallationStatus$Determined$Success;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class InstallRegistrationResponseDataMapper {
    private final InstallationPayloadMapper installationPayloadMapper;
    private final MetaInfoRetriever metaInfoRetriever;

    public InstallRegistrationResponseDataMapper(InstallationPayloadMapper installationPayloadMapper, MetaInfoRetriever metaInfoRetriever) {
        AbstractC10379bz0.m10865q(installationPayloadMapper, "installationPayloadMapper");
        AbstractC10379bz0.m10865q(metaInfoRetriever, "metaInfoRetriever");
        this.installationPayloadMapper = installationPayloadMapper;
        this.metaInfoRetriever = metaInfoRetriever;
    }

    public final AdaptyInstallationDetails mapDetails(InstallRegistrationResponseData data, InstallData installData, long sessionCount) {
        AbstractC10379bz0.m10865q(data, "data");
        AbstractC10379bz0.m10865q(installData, "installData");
        String installId = data.getInstallId();
        String formatDateTimeGMT = this.metaInfoRetriever.formatDateTimeGMT(installData.getInstallTimestampMillis());
        String payload = data.getPayload();
        AdaptyInstallationDetails.Payload payload2 = null;
        if (payload != null) {
            if (payload.length() <= 0) {
                payload = null;
            }
            if (payload != null) {
                payload2 = this.installationPayloadMapper.map(payload);
            }
        }
        return new AdaptyInstallationDetails(installId, formatDateTimeGMT, sessionCount, payload2);
    }

    public final AdaptyInstallationStatus.Determined.Success mapStatus(InstallRegistrationResponseData data, InstallData installData, long sessionCount) {
        AbstractC10379bz0.m10865q(data, "data");
        AbstractC10379bz0.m10865q(installData, "installData");
        return new AdaptyInstallationStatus.Determined.Success(mapDetails(data, installData, sessionCount));
    }
}
