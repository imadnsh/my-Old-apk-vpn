package com.adapty.p007ui.onboardings.internal.serialization;

import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingDatePickerParams;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingInputParams;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingSelectParams;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingStateUpdatedParams;
import com.google.android.gms.common.Scopes;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/onboardings/internal/serialization/OnboardingStateUpdatedParamsParser;", "Lcom/adapty/ui/onboardings/internal/serialization/JsonObjectParser;", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingStateUpdatedParams;", "<init>", "()V", "Lorg/json/JSONObject;", "input", "LjI1;", "parse-IoAF18A", "(Lorg/json/JSONObject;)Ljava/lang/Object;", "parse", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OnboardingStateUpdatedParamsParser implements JsonObjectParser<AdaptyOnboardingStateUpdatedParams> {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.adapty.p007ui.onboardings.internal.serialization.JsonObjectParser
    /* renamed from: parse-IoAF18A */
    public Object mo36627parseIoAF18A(JSONObject input) {
        AdaptyOnboardingInputParams number;
        AbstractC10379bz0.m10865q(input, "input");
        try {
            String string = input.getString("element_type");
            if (string != null) {
                switch (string.hashCode()) {
                    case -1745765694:
                        if (string.equals("multi_select")) {
                            JSONArray jSONArray = input.getJSONArray("value");
                            ArrayList arrayList = new ArrayList();
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i);
                                String string2 = jSONObject.getString("id");
                                AbstractC10379bz0.m10864p(string2, "param.getString(\"id\")");
                                String string3 = jSONObject.getString("value");
                                AbstractC10379bz0.m10864p(string3, "param.getString(\"value\")");
                                String string4 = jSONObject.getString("label");
                                AbstractC10379bz0.m10864p(string4, "param.getString(\"label\")");
                                arrayList.add(new AdaptyOnboardingSelectParams(string2, string3, string4));
                            }
                            return new AdaptyOnboardingStateUpdatedParams.MultiSelect(arrayList);
                        }
                        break;
                    case -906021636:
                        if (string.equals("select")) {
                            JSONObject jSONObject2 = input.getJSONObject("value");
                            String string5 = jSONObject2.getString("id");
                            AbstractC10379bz0.m10864p(string5, "value.getString(\"id\")");
                            String string6 = jSONObject2.getString("value");
                            AbstractC10379bz0.m10864p(string6, "value.getString(\"value\")");
                            String string7 = jSONObject2.getString("label");
                            AbstractC10379bz0.m10864p(string7, "value.getString(\"label\")");
                            return new AdaptyOnboardingStateUpdatedParams.Select(new AdaptyOnboardingSelectParams(string5, string6, string7));
                        }
                        break;
                    case 100358090:
                        if (string.equals("input")) {
                            JSONObject jSONObject3 = input.getJSONObject("value");
                            String string8 = jSONObject3.getString("type");
                            if (string8 != null) {
                                int hashCode = string8.hashCode();
                                if (hashCode != -1034364087) {
                                    if (hashCode != 3556653) {
                                        if (hashCode == 96619420 && string8.equals(Scopes.EMAIL)) {
                                            String string9 = jSONObject3.getString("value");
                                            AbstractC10379bz0.m10864p(string9, "value.getString(\"value\")");
                                            number = new AdaptyOnboardingInputParams.Email(string9);
                                            return new AdaptyOnboardingStateUpdatedParams.Input(number);
                                        }
                                    } else if (string8.equals("text")) {
                                        String string10 = jSONObject3.getString("value");
                                        AbstractC10379bz0.m10864p(string10, "value.getString(\"value\")");
                                        number = new AdaptyOnboardingInputParams.Text(string10);
                                        return new AdaptyOnboardingStateUpdatedParams.Input(number);
                                    }
                                } else if (string8.equals("number")) {
                                    number = new AdaptyOnboardingInputParams.Number(jSONObject3.getDouble("value"));
                                    return new AdaptyOnboardingStateUpdatedParams.Input(number);
                                }
                            }
                            throw new RuntimeException("Failed to parse the type '" + string8 + "' in 'input'");
                        }
                        break;
                    case 1250407999:
                        if (string.equals("date_picker")) {
                            JSONObject jSONObject4 = input.getJSONObject("value");
                            return new AdaptyOnboardingStateUpdatedParams.DatePicker(new AdaptyOnboardingDatePickerParams(jSONObject4.has("day") ? Integer.valueOf(jSONObject4.getInt("day")) : null, jSONObject4.has("month") ? Integer.valueOf(jSONObject4.getInt("month")) : null, jSONObject4.has("year") ? Integer.valueOf(jSONObject4.getInt("year")) : null));
                        }
                        break;
                }
            }
            throw new RuntimeException("Failed to parse the elementType '" + string + "' in OnboardingsStateUpdatedParams");
        } catch (Throwable th) {
            return AbstractC13426uh0.m34972o(th);
        }
    }
}
