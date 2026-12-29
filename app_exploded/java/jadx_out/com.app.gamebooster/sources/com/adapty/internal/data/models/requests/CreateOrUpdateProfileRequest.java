package com.adapty.internal.data.models.requests;

import com.adapty.internal.data.models.InstallationMeta;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.adapty.internal.data.serialization.CreateOrUpdateProfileRequestTypeAdapterFactory;
import com.adapty.internal.domain.models.IdentityParams;
import com.adapty.models.AdaptyProfileParameters;
import com.adapty.utils.ImmutableMap;
import com.google.android.gms.common.Scopes;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00052\u00020\u0001:\u0002\u0005\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest;", "", "data", "Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest$Data;", "(Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest$Data;)V", "Companion", AnalyticsEventTypeAdapter.DATA, "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CreateOrUpdateProfileRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JQ1("data")
    private final Data data;

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ8\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0002J,\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest;", "profileId", "", "installationMeta", "Lcom/adapty/internal/data/models/InstallationMeta;", "identityParams", "Lcom/adapty/internal/domain/models/IdentityParams;", "updateProfileParams", "Lcom/adapty/models/AdaptyProfileParameters;", "ipv4Address", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CreateOrUpdateProfileRequest create(String profileId, InstallationMeta installationMeta, AdaptyProfileParameters updateProfileParams, String ipv4Address) {
            AbstractC10379bz0.m10865q(profileId, "profileId");
            return create(profileId, installationMeta, null, updateProfileParams, ipv4Address);
        }

        private Companion() {
        }

        public final CreateOrUpdateProfileRequest create(String profileId, InstallationMeta installationMeta, IdentityParams identityParams, AdaptyProfileParameters updateProfileParams) {
            AbstractC10379bz0.m10865q(profileId, "profileId");
            return create(profileId, installationMeta, identityParams, updateProfileParams, null);
        }

        private final CreateOrUpdateProfileRequest create(String profileId, InstallationMeta installationMeta, IdentityParams identityParams, AdaptyProfileParameters updateProfileParams, String ipv4Address) {
            return new CreateOrUpdateProfileRequest(new Data(profileId, null, Data.Attributes.INSTANCE.create(installationMeta, identityParams, updateProfileParams, ipv4Address), 2, null));
        }
    }

    public CreateOrUpdateProfileRequest(Data data) {
        AbstractC10379bz0.m10865q(data, "data");
        this.data = data;
    }

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest$Data;", "", "id", "", "type", "attributes", "Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest$Data$Attributes;", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest$Data$Attributes;)V", "getAttributes", "()Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest$Data$Attributes;", "getId", "()Ljava/lang/String;", "getType", "Attributes", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Data {

        @JQ1("attributes")
        private final Attributes attributes;

        @JQ1("id")
        private final String id;

        @JQ1("type")
        private final String type;

        @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0089\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012R\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00118\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest$Data$Attributes;", "", "installationMeta", "Lcom/adapty/internal/data/models/InstallationMeta;", "customerUserId", "", "appAccountToken", Scopes.EMAIL, "phoneNumber", "firstName", "lastName", "gender", "birthday", "analyticsDisabled", "", "ipv4Address", "customAttributes", "", "(Lcom/adapty/internal/data/models/InstallationMeta;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Map;)V", "Ljava/lang/Boolean;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Attributes {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @JQ1("analytics_disabled")
            private final Boolean analyticsDisabled;

            @JQ1("app_account_token")
            private final String appAccountToken;

            @JQ1("birthday")
            private final String birthday;

            @JQ1("custom_attributes")
            private final Map<String, Object> customAttributes;

            @JQ1("customer_user_id")
            private final String customerUserId;

            @JQ1(Scopes.EMAIL)
            private final String email;

            @JQ1("first_name")
            private final String firstName;

            @JQ1("gender")
            private final String gender;

            @JQ1(CreateOrUpdateProfileRequestTypeAdapterFactory.META)
            private final InstallationMeta installationMeta;

            @JQ1("ip_v4_address")
            private final String ipv4Address;

            @JQ1("last_name")
            private final String lastName;

            @JQ1("phone_number")
            private final String phoneNumber;

            @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest$Data$Attributes$Companion;", "", "()V", "create", "Lcom/adapty/internal/data/models/requests/CreateOrUpdateProfileRequest$Data$Attributes;", "installationMeta", "Lcom/adapty/internal/data/models/InstallationMeta;", "identityParams", "Lcom/adapty/internal/domain/models/IdentityParams;", "updateProfileParams", "Lcom/adapty/models/AdaptyProfileParameters;", "ipv4Address", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final Attributes create(InstallationMeta installationMeta, IdentityParams identityParams, AdaptyProfileParameters updateProfileParams, String ipv4Address) {
                    ImmutableMap<String, Object> customAttributes;
                    Map map;
                    LinkedHashMap linkedHashMap = null;
                    String customerUserId = identityParams != null ? identityParams.getCustomerUserId() : null;
                    String obfuscatedAccountId = identityParams != null ? identityParams.getObfuscatedAccountId() : null;
                    String email = updateProfileParams != null ? updateProfileParams.getEmail() : null;
                    String phoneNumber = updateProfileParams != null ? updateProfileParams.getPhoneNumber() : null;
                    String firstName = updateProfileParams != null ? updateProfileParams.getFirstName() : null;
                    String lastName = updateProfileParams != null ? updateProfileParams.getLastName() : null;
                    String gender = updateProfileParams != null ? updateProfileParams.getGender() : null;
                    String birthday = updateProfileParams != null ? updateProfileParams.getBirthday() : null;
                    Boolean analyticsDisabled = updateProfileParams != null ? updateProfileParams.getAnalyticsDisabled() : null;
                    if (updateProfileParams != null && (customAttributes = updateProfileParams.getCustomAttributes()) != null && (map = customAttributes.getMap()) != null) {
                        linkedHashMap = new LinkedHashMap(AbstractC11112gW0.m29786e0(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == null) {
                                value = "";
                            }
                            linkedHashMap.put(key, value);
                        }
                    }
                    return new Attributes(installationMeta, customerUserId, obfuscatedAccountId, email, phoneNumber, firstName, lastName, gender, birthday, analyticsDisabled, ipv4Address, linkedHashMap);
                }

                private Companion() {
                }
            }

            public Attributes(InstallationMeta installationMeta, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, Map<String, ? extends Object> map) {
                this.installationMeta = installationMeta;
                this.customerUserId = str;
                this.appAccountToken = str2;
                this.email = str3;
                this.phoneNumber = str4;
                this.firstName = str5;
                this.lastName = str6;
                this.gender = str7;
                this.birthday = str8;
                this.analyticsDisabled = bool;
                this.ipv4Address = str9;
                this.customAttributes = map;
            }
        }

        public Data(String str, String str2, Attributes attributes) {
            AbstractC10379bz0.m10865q(str, "id");
            AbstractC10379bz0.m10865q(str2, "type");
            this.id = str;
            this.type = str2;
            this.attributes = attributes;
        }

        public final Attributes getAttributes() {
            return this.attributes;
        }

        public final String getId() {
            return this.id;
        }

        public final String getType() {
            return this.type;
        }

        public /* synthetic */ Data(String str, String str2, Attributes attributes, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "adapty_analytics_profile" : str2, attributes);
        }
    }
}
