package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.TextFieldElement;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.text.StringIdKt;
import com.applovin.sdk.AppLovinEventParameters;
import com.google.android.gms.common.Scopes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5216o9;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5145b;
import com.unity3d.ads.BuildConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.C10428cG1;

@Metadata(m32049d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0002\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0002H\u0002\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007H\u0002\u001a\u0014\u0010\b\u001a\u00020\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007H\u0002\u001a\u000e\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\u0002H\u0002\u001a\u0014\u0010\f\u001a\u00020\r*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007H\u0002\u001a\u000e\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u0002H\u0002\u001a,\u0010\u0010\u001a\u00020\u0011*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u0007j\u0002`\u0014H\u0000¨\u0006\u0015"}, m32050d2 = {"toAutoCapitalization", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$AutoCapitalization;", "", "toContentType", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$ContentType;", "toInputConstraints", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$InputConstraints;", "", "toKeyboardOptions", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$TextFieldKeyboardOptions;", "toKeyboardType", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$KeyboardType;", "toPlaceholder", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$Placeholder;", "toSubmitButton", "Lcom/adapty/ui/internal/ui/element/TextFieldElement$SubmitButton;", "toTextFieldElement", "Lcom/adapty/ui/internal/ui/element/UIElement;", ViewConfigurationMapper.ASSETS, "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class TextFieldElementMappingKt {
    private static final TextFieldElement.AutoCapitalization toAutoCapitalization(String str) {
        switch (str.hashCode()) {
            case 104712844:
                if (str.equals("never")) {
                    return TextFieldElement.AutoCapitalization.NEVER;
                }
                return null;
            case 113318569:
                if (str.equals("words")) {
                    return TextFieldElement.AutoCapitalization.WORDS;
                }
                return null;
            case 490141296:
                if (str.equals("sentences")) {
                    return TextFieldElement.AutoCapitalization.SENTENCES;
                }
                return null;
            case 1245424234:
                if (str.equals("characters")) {
                    return TextFieldElement.AutoCapitalization.CHARACTERS;
                }
                return null;
            default:
                return null;
        }
    }

    private static final TextFieldElement.ContentType toContentType(String str) {
        switch (str.hashCode()) {
            case -2053263135:
                if (str.equals("postal_code")) {
                    return TextFieldElement.ContentType.POSTAL_CODE;
                }
                return null;
            case -1921392712:
                if (str.equals("street_address")) {
                    return TextFieldElement.ContentType.STREET_ADDRESS;
                }
                return null;
            case -1688116723:
                if (str.equals("given_name")) {
                    return TextFieldElement.ContentType.GIVEN_NAME;
                }
                return null;
            case -1209078547:
                if (str.equals("birthdate")) {
                    return TextFieldElement.ContentType.BIRTHDATE;
                }
                return null;
            case -1122949358:
                if (str.equals("credit_card_number")) {
                    return TextFieldElement.ContentType.CREDIT_CARD_NUMBER;
                }
                return null;
            case -998549882:
                if (str.equals("family_name")) {
                    return TextFieldElement.ContentType.FAMILY_NAME;
                }
                return null;
            case -658470408:
                if (str.equals("credit_card_expiration")) {
                    return TextFieldElement.ContentType.CREDIT_CARD_EXPIRATION;
                }
                return null;
            case -392030630:
                if (str.equals("new_password")) {
                    return TextFieldElement.ContentType.NEW_PASSWORD;
                }
                return null;
            case -265713450:
                if (str.equals(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER)) {
                    return TextFieldElement.ContentType.USERNAME;
                }
                return null;
            case 3053931:
                if (str.equals("city")) {
                    return TextFieldElement.ContentType.CITY;
                }
                return null;
            case 3373707:
                if (str.equals("name")) {
                    return TextFieldElement.ContentType.NAME;
                }
                return null;
            case 96619420:
                if (str.equals(Scopes.EMAIL)) {
                    return TextFieldElement.ContentType.EMAIL;
                }
                return null;
            case 106642798:
                if (str.equals("phone")) {
                    return TextFieldElement.ContentType.PHONE;
                }
                return null;
            case 109757585:
                if (str.equals("state")) {
                    return TextFieldElement.ContentType.STATE;
                }
                return null;
            case 236409542:
                if (str.equals("name_prefix")) {
                    return TextFieldElement.ContentType.NAME_PREFIX;
                }
                return null;
            case 325097349:
                if (str.equals("name_suffix")) {
                    return TextFieldElement.ContentType.NAME_SUFFIX;
                }
                return null;
            case 332542500:
                if (str.equals("credit_card_expiration_year")) {
                    return TextFieldElement.ContentType.CREDIT_CARD_EXPIRATION_YEAR;
                }
                return null;
            case 421072629:
                if (str.equals("middle_name")) {
                    return TextFieldElement.ContentType.MIDDLE_NAME;
                }
                return null;
            case 466706762:
                if (str.equals("birthdate_day")) {
                    return TextFieldElement.ContentType.BIRTHDATE_DAY;
                }
                return null;
            case 549989766:
                if (str.equals("one_time_code")) {
                    return TextFieldElement.ContentType.ONE_TIME_CODE;
                }
                return null;
            case 957831062:
                if (str.equals(C5216o9.f36910i)) {
                    return TextFieldElement.ContentType.COUNTRY;
                }
                return null;
            case 1216985755:
                if (str.equals("password")) {
                    return TextFieldElement.ContentType.PASSWORD;
                }
                return null;
            case 1583636559:
                if (str.equals("birthdate_year")) {
                    return TextFieldElement.ContentType.BIRTHDATE_YEAR;
                }
                return null;
            case 1681459107:
                if (str.equals("credit_card_security_code")) {
                    return TextFieldElement.ContentType.CREDIT_CARD_SECURITY_CODE;
                }
                return null;
            case 1708111225:
                if (str.equals("credit_card_expiration_month")) {
                    return TextFieldElement.ContentType.CREDIT_CARD_EXPIRATION_MONTH;
                }
                return null;
            case 1837321390:
                if (str.equals("birthdate_month")) {
                    return TextFieldElement.ContentType.BIRTHDATE_MONTH;
                }
                return null;
            default:
                return null;
        }
    }

    private static final TextFieldElement.InputConstraints toInputConstraints(Map<?, ?> map) {
        Object obj = map.get("regex");
        Integer num = null;
        String str = obj instanceof String ? (String) obj : null;
        C10428cG1 c10428cG1 = str != null ? new C10428cG1(str) : null;
        Object obj2 = map.get("max_length");
        Number number = obj2 instanceof Number ? (Number) obj2 : null;
        if (number != null) {
            int intValue = number.intValue();
            Integer valueOf = Integer.valueOf(intValue);
            if (intValue > 0) {
                num = valueOf;
            }
        }
        return new TextFieldElement.InputConstraints(c10428cG1, num);
    }

    private static final TextFieldElement.TextFieldKeyboardOptions toKeyboardOptions(Map<?, ?> map) {
        Object obj = map.get("keyboard");
        String str = obj instanceof String ? (String) obj : null;
        TextFieldElement.KeyboardType keyboardType = str != null ? toKeyboardType(str) : null;
        Object obj2 = map.get(FirebaseAnalytics.Param.CONTENT_TYPE);
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        TextFieldElement.ContentType contentType = str2 != null ? toContentType(str2) : null;
        Object obj3 = map.get("auto_capitalization");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        TextFieldElement.AutoCapitalization autoCapitalization = str3 != null ? toAutoCapitalization(str3) : null;
        Object obj4 = map.get("submit_button");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        return new TextFieldElement.TextFieldKeyboardOptions(keyboardType, contentType, autoCapitalization, str4 != null ? toSubmitButton(str4) : null);
    }

    private static final TextFieldElement.KeyboardType toKeyboardType(String str) {
        switch (str.hashCode()) {
            case -1034364087:
                if (str.equals("number")) {
                    return TextFieldElement.KeyboardType.NUMBER;
                }
                return null;
            case 116079:
                if (str.equals("url")) {
                    return TextFieldElement.KeyboardType.URL;
                }
                return null;
            case 93106001:
                if (str.equals("ascii")) {
                    return TextFieldElement.KeyboardType.ASCII;
                }
                return null;
            case 96619420:
                if (str.equals(Scopes.EMAIL)) {
                    return TextFieldElement.KeyboardType.EMAIL;
                }
                return null;
            case 106642798:
                if (str.equals("phone")) {
                    return TextFieldElement.KeyboardType.PHONE;
                }
                return null;
            case 1542263633:
                if (str.equals("decimal")) {
                    return TextFieldElement.KeyboardType.DECIMAL;
                }
                return null;
            case 1544803905:
                if (str.equals(BuildConfig.FLAVOR)) {
                    return TextFieldElement.KeyboardType.DEFAULT;
                }
                return null;
            default:
                return null;
        }
    }

    private static final TextFieldElement.Placeholder toPlaceholder(Map<?, ?> map) {
        StringId stringId;
        Object obj = map.get("string_id");
        if (obj == null || (stringId = StringIdKt.toStringId(obj)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "string_id in placeholder must not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        return new TextFieldElement.Placeholder(stringId, BaseUIElementMappingKt.toTextAttributes(map), BaseUIElementMappingKt.toOnOverflowMode(map));
    }

    private static final TextFieldElement.SubmitButton toSubmitButton(String str) {
        switch (str.hashCode()) {
            case -934396624:
                if (str.equals("return")) {
                    return TextFieldElement.SubmitButton.RETURN;
                }
                return null;
            case -906336856:
                if (str.equals("search")) {
                    return TextFieldElement.SubmitButton.SEARCH;
                }
                return null;
            case InterfaceC5145b.b.f36250g /* 3304 */:
                if (str.equals("go")) {
                    return TextFieldElement.SubmitButton.GO;
                }
                return null;
            case 3089282:
                if (str.equals("done")) {
                    return TextFieldElement.SubmitButton.DONE;
                }
                return null;
            case 3377907:
                if (str.equals(C5142d.f36182D)) {
                    return TextFieldElement.SubmitButton.NEXT;
                }
                return null;
            case 3526536:
                if (str.equals("send")) {
                    return TextFieldElement.SubmitButton.SEND;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0060  */
    /* JADX WARN: Type inference failed for: r1v45, types: [s00] */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.adapty.p007ui.internal.p008ui.element.UIElement toTextFieldElement(java.util.Map<?, ?> r18, java.util.Map<java.lang.String, ? extends com.adapty.ui.AdaptyUI.FlowConfiguration.Asset> r19) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.mapping.element.TextFieldElementMappingKt.toTextFieldElement(java.util.Map, java.util.Map):com.adapty.ui.internal.ui.element.UIElement");
    }
}
