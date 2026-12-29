package com.adjust.nativemodule;

import android.net.Uri;
import android.util.Log;
import com.adjust.sdk.AdjustAdRevenue;
import com.adjust.sdk.AdjustAttribution;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.AdjustDeeplink;
import com.adjust.sdk.AdjustEvent;
import com.adjust.sdk.AdjustEventFailure;
import com.adjust.sdk.AdjustEventSuccess;
import com.adjust.sdk.AdjustLinkResolution;
import com.adjust.sdk.AdjustPlayStorePurchase;
import com.adjust.sdk.AdjustPlayStoreSubscription;
import com.adjust.sdk.AdjustRemoteTrigger;
import com.adjust.sdk.AdjustSessionFailure;
import com.adjust.sdk.AdjustSessionSuccess;
import com.adjust.sdk.AdjustStoreInfo;
import com.adjust.sdk.AdjustTestOptions;
import com.adjust.sdk.AdjustThirdPartySharing;
import com.adjust.sdk.AdjustThirdPartySharingResult;
import com.adjust.sdk.Constants;
import com.adjust.sdk.LogLevel;
import com.adjust.sdk.OnAttributionChangedListener;
import com.adjust.sdk.OnDeferredDeeplinkResponseListener;
import com.adjust.sdk.OnEventTrackingFailedListener;
import com.adjust.sdk.OnEventTrackingSucceededListener;
import com.adjust.sdk.OnRemoteTriggerListener;
import com.adjust.sdk.OnSessionTrackingFailedListener;
import com.adjust.sdk.OnSessionTrackingSucceededListener;
import com.adjust.sdk.OnThirdPartySharingSettingsChangedListener;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinEventParameters;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p000.C0941O5;
import p000.C11197gz2;
import p000.C13132sr2;
import p000.C13316ty2;
import p000.C13893xZ1;
import p000.C7717n6;
import p000.C7783o6;
import p000.C7868p6;
import p000.C90;
import p000.K71;
import p000.Ow2;
import p000.Q71;
import p000.T41;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class Adjust extends ReactContextBaseJavaModule implements OnAttributionChangedListener, OnEventTrackingSucceededListener, OnEventTrackingFailedListener, OnSessionTrackingSucceededListener, OnSessionTrackingFailedListener, OnDeferredDeeplinkResponseListener, OnRemoteTriggerListener, OnThirdPartySharingSettingsChangedListener {
    private static String TAG = "AdjustBridge";
    private boolean isAttributionCallbackImplemented;
    private boolean isDeferredDeeplinkCallbackImplemented;
    private boolean isDeferredDeeplinkOpeningEnabled;
    private boolean isEventTrackingFailedCallbackImplemented;
    private boolean isEventTrackingSucceededCallbackImplemented;
    private boolean isRemoteTriggerCallbackImplemented;
    private boolean isSessionTrackingFailedCallbackImplemented;
    private boolean isSessionTrackingSucceededCallbackImplemented;
    private boolean isThirdPartySharingSettingsChangedCallbackImplemented;

    public Adjust(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.isDeferredDeeplinkOpeningEnabled = true;
    }

    private boolean checkKey(ReadableMap readableMap, String str) {
        return readableMap.hasKey(str) && !readableMap.isNull(str);
    }

    private void sendEvent(ReactContext reactContext, String str, WritableMap writableMap) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
    }

    @ReactMethod
    public void addGlobalCallbackParameter(String str, String str2) {
        com.adjust.sdk.Adjust.addGlobalCallbackParameter(str, str2);
    }

    @ReactMethod
    public void addGlobalPartnerParameter(String str, String str2) {
        com.adjust.sdk.Adjust.addGlobalPartnerParameter(str, str2);
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void disable() {
        com.adjust.sdk.Adjust.disable();
    }

    @ReactMethod
    public void disableCoppaComplianceInDelay() {
        com.adjust.sdk.Adjust.disableCoppaComplianceInDelay();
    }

    @ReactMethod
    public void disablePlayStoreKidsComplianceInDelay() {
        com.adjust.sdk.Adjust.disablePlayStoreKidsComplianceInDelay();
    }

    @ReactMethod
    public void enable() {
        com.adjust.sdk.Adjust.enable();
    }

    @ReactMethod
    public void enableCoppaComplianceInDelay() {
        com.adjust.sdk.Adjust.enableCoppaComplianceInDelay();
    }

    @ReactMethod
    public void enablePlayStoreKidsComplianceInDelay() {
        com.adjust.sdk.Adjust.enablePlayStoreKidsComplianceInDelay();
    }

    @ReactMethod
    public void endFirstSessionDelay() {
        com.adjust.sdk.Adjust.endFirstSessionDelay();
    }

    @ReactMethod
    public void gdprForgetMe() {
        com.adjust.sdk.Adjust.gdprForgetMe(getReactApplicationContext());
    }

    @ReactMethod
    public void getAdid(Callback callback) {
        com.adjust.sdk.Adjust.getAdid(new C7868p6(0, callback));
    }

    @ReactMethod
    public void getAdidWithTimeout(ReadableMap readableMap, Callback callback) {
        if (readableMap == null || !checkKey(readableMap, "timeoutInMilliseconds")) {
            if (callback != null) {
                callback.invoke(null);
            }
        } else {
            try {
                com.adjust.sdk.Adjust.getAdidWithTimeout(getReactApplicationContext(), (long) readableMap.getDouble("timeoutInMilliseconds"), new C7868p6(1, callback));
            } catch (Exception unused) {
                if (callback != null) {
                    callback.invoke(null);
                }
            }
        }
    }

    @ReactMethod
    public void getAmazonAdId(Callback callback) {
        com.adjust.sdk.Adjust.getAmazonAdId(getReactApplicationContext(), new C0941O5(callback, 3));
    }

    @ReactMethod
    public void getAttribution(Callback callback) {
        com.adjust.sdk.Adjust.getAttribution(new C7783o6(0, callback));
    }

    @ReactMethod
    public void getAttributionWithTimeout(ReadableMap readableMap, Callback callback) {
        if (readableMap == null || !checkKey(readableMap, "timeoutInMilliseconds")) {
            if (callback != null) {
                callback.invoke(null);
            }
        } else {
            try {
                com.adjust.sdk.Adjust.getAttributionWithTimeout(getReactApplicationContext(), (long) readableMap.getDouble("timeoutInMilliseconds"), new C7783o6(1, callback));
            } catch (Exception unused) {
                if (callback != null) {
                    callback.invoke(null);
                }
            }
        }
    }

    @ReactMethod
    public void getGoogleAdId(Callback callback) {
        com.adjust.sdk.Adjust.getGoogleAdId(getReactApplicationContext(), new C13316ty2(callback));
    }

    @ReactMethod
    public void getLastDeeplink(Callback callback) {
        com.adjust.sdk.Adjust.getLastDeeplink(getReactApplicationContext(), new C13893xZ1(callback, 3));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return Constants.LOGTAG;
    }

    @ReactMethod
    public void getSdkVersion(String str, Callback callback) {
        com.adjust.sdk.Adjust.getSdkVersion(new C11197gz2(2, callback, str));
    }

    @ReactMethod
    public void getThirdPartySharingSettingsWithTimeout(ReadableMap readableMap, Callback callback) {
        if (readableMap == null || !checkKey(readableMap, "timeoutInMilliseconds")) {
            if (callback != null) {
                callback.invoke(null);
            }
        } else {
            try {
                com.adjust.sdk.Adjust.getThirdPartySharingSettingsWithTimeout(getReactApplicationContext(), (long) readableMap.getDouble("timeoutInMilliseconds"), new Q71(callback));
            } catch (Exception unused) {
                if (callback != null) {
                    callback.invoke(null);
                }
            }
        }
    }

    @ReactMethod
    public void initSdk(ReadableMap readableMap) {
        List m1088g0;
        if (readableMap == null) {
            return;
        }
        boolean z = true;
        AdjustConfig adjustConfig = new AdjustConfig(getReactApplicationContext(), checkKey(readableMap, "appToken") ? readableMap.getString("appToken") : null, checkKey(readableMap, "environment") ? readableMap.getString("environment") : null, checkKey(readableMap, "logLevel") && readableMap.getString("logLevel").equals("SUPPRESS"));
        if (checkKey(readableMap, "logLevel")) {
            String string = readableMap.getString("logLevel");
            if (string.equals("VERBOSE")) {
                adjustConfig.setLogLevel(LogLevel.VERBOSE);
            } else if (string.equals("DEBUG")) {
                adjustConfig.setLogLevel(LogLevel.DEBUG);
            } else if (string.equals("INFO")) {
                adjustConfig.setLogLevel(LogLevel.INFO);
            } else if (string.equals("WARN")) {
                adjustConfig.setLogLevel(LogLevel.WARN);
            } else if (string.equals("ERROR")) {
                adjustConfig.setLogLevel(LogLevel.ERROR);
            } else if (string.equals("ASSERT")) {
                adjustConfig.setLogLevel(LogLevel.ASSERT);
            } else if (string.equals("SUPPRESS")) {
                adjustConfig.setLogLevel(LogLevel.SUPPRESS);
            } else {
                adjustConfig.setLogLevel(LogLevel.INFO);
            }
        }
        if (checkKey(readableMap, "sdkPrefix")) {
            adjustConfig.setSdkPrefix(readableMap.getString("sdkPrefix"));
        }
        if (checkKey(readableMap, "processName")) {
            adjustConfig.setProcessName(readableMap.getString("processName"));
        }
        if (checkKey(readableMap, "defaultTracker")) {
            adjustConfig.setDefaultTracker(readableMap.getString("defaultTracker"));
        }
        if (checkKey(readableMap, "externalDeviceId")) {
            adjustConfig.setExternalDeviceId(readableMap.getString("externalDeviceId"));
        }
        if (checkKey(readableMap, "urlStrategyDomains") && checkKey(readableMap, "useSubdomains") && checkKey(readableMap, "isDataResidency") && (m1088g0 = C90.m1088g0(readableMap.getArray("urlStrategyDomains"))) != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < m1088g0.size(); i++) {
                arrayList.add(m1088g0.get(i).toString());
            }
            adjustConfig.setUrlStrategy(arrayList, readableMap.getBoolean("useSubdomains"), readableMap.getBoolean("isDataResidency"));
        }
        if (checkKey(readableMap, "preinstallFilePath")) {
            adjustConfig.setPreinstallFilePath(readableMap.getString("preinstallFilePath"));
        }
        if (checkKey(readableMap, "fbAppId")) {
            adjustConfig.setFbAppId(readableMap.getString("fbAppId"));
        }
        if (checkKey(readableMap, "isSendingInBackgroundEnabled") && readableMap.getBoolean("isSendingInBackgroundEnabled")) {
            adjustConfig.enableSendingInBackground();
        }
        if (checkKey(readableMap, "isPreinstallTrackingEnabled") && readableMap.getBoolean("isPreinstallTrackingEnabled")) {
            adjustConfig.enablePreinstallTracking();
        }
        if (checkKey(readableMap, "isCostDataInAttributionEnabled") && readableMap.getBoolean("isCostDataInAttributionEnabled")) {
            adjustConfig.enableCostDataInAttribution();
        }
        if (checkKey(readableMap, "isPlayStoreKidsComplianceEnabled") && readableMap.getBoolean("isPlayStoreKidsComplianceEnabled")) {
            adjustConfig.enablePlayStoreKidsCompliance();
        }
        if (checkKey(readableMap, "isDeferredDeeplinkOpeningEnabled")) {
            this.isDeferredDeeplinkOpeningEnabled = readableMap.getBoolean("isDeferredDeeplinkOpeningEnabled");
        }
        if (checkKey(readableMap, "isCoppaComplianceEnabled") && readableMap.getBoolean("isCoppaComplianceEnabled")) {
            adjustConfig.enableCoppaCompliance();
        }
        if (checkKey(readableMap, "isDeviceIdsReadingOnceEnabled") && readableMap.getBoolean("isDeviceIdsReadingOnceEnabled")) {
            adjustConfig.enableDeviceIdsReadingOnce();
        }
        if (checkKey(readableMap, "isDeviceIdsReadingEnabled") && !readableMap.getBoolean("isDeviceIdsReadingEnabled")) {
            adjustConfig.disableDeviceIdsReading();
        }
        if (checkKey(readableMap, "isFbIdReadingEnabled") && !readableMap.getBoolean("isFbIdReadingEnabled")) {
            adjustConfig.disableFbIdReading();
        }
        if (checkKey(readableMap, "isFirstSessionDelayEnabled") && readableMap.getBoolean("isFirstSessionDelayEnabled")) {
            adjustConfig.enableFirstSessionDelay();
        }
        if (checkKey(readableMap, "isAppSetIdReadingEnabled") && !readableMap.getBoolean("isAppSetIdReadingEnabled")) {
            adjustConfig.disableAppSetIdReading();
        }
        if (checkKey(readableMap, "isGoogleAdIdReadingEnabled") && !readableMap.getBoolean("isGoogleAdIdReadingEnabled")) {
            adjustConfig.disableGoogleAdIdReading();
        }
        if (checkKey(readableMap, "isAndroidIdReadingEnabled") && !readableMap.getBoolean("isAndroidIdReadingEnabled")) {
            adjustConfig.disableAndroidIdReading();
        }
        if (checkKey(readableMap, "isFireAdIdReadingEnabled") && !readableMap.getBoolean("isFireAdIdReadingEnabled")) {
            adjustConfig.disableFireAdIdReading();
        }
        if (checkKey(readableMap, "isDeviceIdsFromPluginsReadingEnabled") && !readableMap.getBoolean("isDeviceIdsFromPluginsReadingEnabled")) {
            adjustConfig.disableDeviceIdsFromPluginsReading();
        }
        if (checkKey(readableMap, "storeInfo")) {
            try {
                JSONObject jSONObject = new JSONObject(readableMap.getMap("storeInfo").toString());
                String optString = jSONObject.optString("storeName", null);
                if ((optString == null || optString.equals("") || optString.equals("null")) ? false : true) {
                    AdjustStoreInfo adjustStoreInfo = new AdjustStoreInfo(optString);
                    String optString2 = jSONObject.optString("storeAppId", null);
                    if (optString2 == null || optString2.equals("") || optString2.equals("null")) {
                        z = false;
                    }
                    if (z) {
                        adjustStoreInfo.setStoreAppId(optString2);
                    }
                    adjustConfig.setStoreInfo(adjustStoreInfo);
                }
            } catch (JSONException unused) {
            }
        }
        if (checkKey(readableMap, "eventDeduplicationIdsMaxSize")) {
            adjustConfig.setEventDeduplicationIdsMaxSize(Integer.valueOf(readableMap.getInt("eventDeduplicationIdsMaxSize")));
        }
        if (this.isAttributionCallbackImplemented) {
            adjustConfig.setOnAttributionChangedListener(this);
        }
        if (this.isThirdPartySharingSettingsChangedCallbackImplemented) {
            adjustConfig.setOnThirdPartySharingSettingsChangedListener(this);
        }
        if (this.isEventTrackingSucceededCallbackImplemented) {
            adjustConfig.setOnEventTrackingSucceededListener(this);
        }
        if (this.isEventTrackingFailedCallbackImplemented) {
            adjustConfig.setOnEventTrackingFailedListener(this);
        }
        if (this.isSessionTrackingSucceededCallbackImplemented) {
            adjustConfig.setOnSessionTrackingSucceededListener(this);
        }
        if (this.isSessionTrackingFailedCallbackImplemented) {
            adjustConfig.setOnSessionTrackingFailedListener(this);
        }
        if (this.isDeferredDeeplinkCallbackImplemented) {
            adjustConfig.setOnDeferredDeeplinkResponseListener(this);
        }
        if (this.isRemoteTriggerCallbackImplemented) {
            adjustConfig.setOnRemoteTriggerListener(this);
        }
        com.adjust.sdk.Adjust.initSdk(adjustConfig);
    }

    @ReactMethod
    public void isEnabled(Callback callback) {
        com.adjust.sdk.Adjust.isEnabled(getReactApplicationContext(), new K71(callback, 3));
    }

    @Override // com.adjust.sdk.OnDeferredDeeplinkResponseListener
    public boolean launchReceivedDeeplink(Uri uri) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        WritableMap createMap = Arguments.createMap();
        if (uri != null) {
            createMap.putString(Constants.DEEPLINK, uri.toString());
        }
        sendEvent(reactApplicationContext, "adjust_deferredDeeplinkReceived", createMap);
        return this.isDeferredDeeplinkOpeningEnabled;
    }

    @Override // com.adjust.sdk.OnAttributionChangedListener
    public void onAttributionChanged(AdjustAttribution adjustAttribution) {
        sendEvent(getReactApplicationContext(), "adjust_attributionChanged", C90.m1095k(adjustAttribution));
    }

    @Override // com.adjust.sdk.OnEventTrackingFailedListener
    public void onEventTrackingFailed(AdjustEventFailure adjustEventFailure) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        WritableMap createMap = Arguments.createMap();
        if (adjustEventFailure != null) {
            String str = adjustEventFailure.message;
            if (str == null) {
                str = "";
            }
            createMap.putString("message", str);
            String str2 = adjustEventFailure.timestamp;
            if (str2 == null) {
                str2 = "";
            }
            createMap.putString("timestamp", str2);
            String str3 = adjustEventFailure.adid;
            if (str3 == null) {
                str3 = "";
            }
            createMap.putString("adid", str3);
            String str4 = adjustEventFailure.eventToken;
            if (str4 == null) {
                str4 = "";
            }
            createMap.putString("eventToken", str4);
            String str5 = adjustEventFailure.callbackId;
            if (str5 == null) {
                str5 = "";
            }
            createMap.putString("callbackId", str5);
            createMap.putString("willRetry", adjustEventFailure.willRetry ? "true" : "false");
            JSONObject jSONObject = adjustEventFailure.jsonResponse;
            createMap.putString("jsonResponse", jSONObject != null ? jSONObject.toString() : "");
        }
        sendEvent(reactApplicationContext, "adjust_eventTrackingFailed", createMap);
    }

    @Override // com.adjust.sdk.OnEventTrackingSucceededListener
    public void onEventTrackingSucceeded(AdjustEventSuccess adjustEventSuccess) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        WritableMap createMap = Arguments.createMap();
        if (adjustEventSuccess != null) {
            String str = adjustEventSuccess.message;
            if (str == null) {
                str = "";
            }
            createMap.putString("message", str);
            String str2 = adjustEventSuccess.timestamp;
            if (str2 == null) {
                str2 = "";
            }
            createMap.putString("timestamp", str2);
            String str3 = adjustEventSuccess.adid;
            if (str3 == null) {
                str3 = "";
            }
            createMap.putString("adid", str3);
            String str4 = adjustEventSuccess.eventToken;
            if (str4 == null) {
                str4 = "";
            }
            createMap.putString("eventToken", str4);
            String str5 = adjustEventSuccess.callbackId;
            if (str5 == null) {
                str5 = "";
            }
            createMap.putString("callbackId", str5);
            JSONObject jSONObject = adjustEventSuccess.jsonResponse;
            createMap.putString("jsonResponse", jSONObject != null ? jSONObject.toString() : "");
        }
        sendEvent(reactApplicationContext, "adjust_eventTrackingSucceeded", createMap);
    }

    @ReactMethod
    public void onPause() {
        com.adjust.sdk.Adjust.onPause();
    }

    @Override // com.adjust.sdk.OnRemoteTriggerListener
    public void onRemoteTrigger(AdjustRemoteTrigger adjustRemoteTrigger) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        WritableMap createMap = Arguments.createMap();
        String str = JsonUtils.EMPTY_JSON;
        if (adjustRemoteTrigger == null) {
            createMap.putString("label", "");
            createMap.putString("payloadJson", JsonUtils.EMPTY_JSON);
        } else {
            createMap.putString("label", adjustRemoteTrigger.getLabel() != null ? adjustRemoteTrigger.getLabel() : "");
            if (adjustRemoteTrigger.getPayload() != null) {
                str = adjustRemoteTrigger.getPayload().toString();
            }
            createMap.putString("payloadJson", str);
        }
        sendEvent(reactApplicationContext, "adjust_remoteTriggerReceived", createMap);
    }

    @ReactMethod
    public void onResume() {
        com.adjust.sdk.Adjust.onResume();
    }

    @Override // com.adjust.sdk.OnSessionTrackingFailedListener
    public void onSessionTrackingFailed(AdjustSessionFailure adjustSessionFailure) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        WritableMap createMap = Arguments.createMap();
        if (adjustSessionFailure != null) {
            String str = adjustSessionFailure.message;
            if (str == null) {
                str = "";
            }
            createMap.putString("message", str);
            String str2 = adjustSessionFailure.timestamp;
            if (str2 == null) {
                str2 = "";
            }
            createMap.putString("timestamp", str2);
            String str3 = adjustSessionFailure.adid;
            if (str3 == null) {
                str3 = "";
            }
            createMap.putString("adid", str3);
            createMap.putString("willRetry", adjustSessionFailure.willRetry ? "true" : "false");
            JSONObject jSONObject = adjustSessionFailure.jsonResponse;
            createMap.putString("jsonResponse", jSONObject != null ? jSONObject.toString() : "");
        }
        sendEvent(reactApplicationContext, "adjust_sessionTrackingFailed", createMap);
    }

    @Override // com.adjust.sdk.OnSessionTrackingSucceededListener
    public void onSessionTrackingSucceeded(AdjustSessionSuccess adjustSessionSuccess) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        WritableMap createMap = Arguments.createMap();
        if (adjustSessionSuccess != null) {
            String str = adjustSessionSuccess.message;
            if (str == null) {
                str = "";
            }
            createMap.putString("message", str);
            String str2 = adjustSessionSuccess.timestamp;
            if (str2 == null) {
                str2 = "";
            }
            createMap.putString("timestamp", str2);
            String str3 = adjustSessionSuccess.adid;
            if (str3 == null) {
                str3 = "";
            }
            createMap.putString("adid", str3);
            JSONObject jSONObject = adjustSessionSuccess.jsonResponse;
            createMap.putString("jsonResponse", jSONObject != null ? jSONObject.toString() : "");
        }
        sendEvent(reactApplicationContext, "adjust_sessionTrackingSucceeded", createMap);
    }

    @Override // com.adjust.sdk.OnThirdPartySharingSettingsChangedListener
    public void onThirdPartySharingSettingsChanged(AdjustThirdPartySharingResult adjustThirdPartySharingResult) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        WritableMap createMap = Arguments.createMap();
        if (adjustThirdPartySharingResult == null) {
            createMap.putString("thirdPartySharingSettingsJson", "");
        } else {
            createMap.putString("thirdPartySharingSettingsJson", adjustThirdPartySharingResult.getThirdPartySharingSettingsJson() != null ? adjustThirdPartySharingResult.getThirdPartySharingSettingsJson() : "");
        }
        sendEvent(reactApplicationContext, "adjust_thirdPartySharingSettingsChanged", createMap);
    }

    @ReactMethod
    public void processAndResolveDeeplink(ReadableMap readableMap, Callback callback) {
        if (readableMap == null) {
            if (callback != null) {
                callback.invoke(null);
            }
        } else if (!checkKey(readableMap, Constants.DEEPLINK)) {
            if (callback != null) {
                callback.invoke(null);
            }
        } else {
            AdjustDeeplink adjustDeeplink = new AdjustDeeplink(Uri.parse(readableMap.getString(Constants.DEEPLINK)));
            if (checkKey(readableMap, Constants.REFERRER)) {
                adjustDeeplink.setReferrer(Uri.parse(readableMap.getString(Constants.REFERRER)));
            }
            com.adjust.sdk.Adjust.processAndResolveDeeplink(adjustDeeplink, getReactApplicationContext(), new T41(callback, 3));
        }
    }

    @ReactMethod
    public void processDeeplink(ReadableMap readableMap) {
        if (readableMap != null && checkKey(readableMap, Constants.DEEPLINK)) {
            AdjustDeeplink adjustDeeplink = new AdjustDeeplink(Uri.parse(readableMap.getString(Constants.DEEPLINK)));
            if (checkKey(readableMap, Constants.REFERRER)) {
                adjustDeeplink.setReferrer(Uri.parse(readableMap.getString(Constants.REFERRER)));
            }
            com.adjust.sdk.Adjust.processDeeplink(adjustDeeplink, getReactApplicationContext());
        }
    }

    @ReactMethod
    public void removeGlobalCallbackParameter(String str) {
        com.adjust.sdk.Adjust.removeGlobalCallbackParameter(str);
    }

    @ReactMethod
    public void removeGlobalCallbackParameters() {
        com.adjust.sdk.Adjust.removeGlobalCallbackParameters();
    }

    @ReactMethod
    public void removeGlobalPartnerParameter(String str) {
        com.adjust.sdk.Adjust.removeGlobalPartnerParameter(str);
    }

    @ReactMethod
    public void removeGlobalPartnerParameters() {
        com.adjust.sdk.Adjust.removeGlobalPartnerParameters();
    }

    @ReactMethod
    public void removeListeners(double d) {
    }

    @ReactMethod
    public void resolveLinkWithUrl(String str, ReadableArray readableArray, Callback callback) {
        String[] strArr = null;
        if (str == null) {
            if (callback != null) {
                callback.invoke(null);
                return;
            }
            return;
        }
        if (readableArray != null && readableArray.size() > 0) {
            int size = readableArray.size();
            String[] strArr2 = new String[size];
            for (int i = 0; i < size; i++) {
                strArr2[i] = readableArray.getString(i);
            }
            strArr = strArr2;
        }
        AdjustLinkResolution.resolveLink(str, strArr, new C7717n6(callback));
    }

    @ReactMethod
    public void setAttributionCallbackImplemented() {
        this.isAttributionCallbackImplemented = true;
    }

    @ReactMethod
    public void setDeferredDeeplinkCallbackImplemented() {
        this.isDeferredDeeplinkCallbackImplemented = true;
    }

    @ReactMethod
    public void setEventTrackingFailedCallbackImplemented() {
        this.isEventTrackingFailedCallbackImplemented = true;
    }

    @ReactMethod
    public void setEventTrackingSucceededCallbackImplemented() {
        this.isEventTrackingSucceededCallbackImplemented = true;
    }

    @ReactMethod
    public void setExternalDeviceIdInDelay(String str) {
        com.adjust.sdk.Adjust.setExternalDeviceIdInDelay(str);
    }

    @ReactMethod
    public void setPushToken(String str) {
        com.adjust.sdk.Adjust.setPushToken(str, getReactApplicationContext());
    }

    @ReactMethod
    public void setRemoteTriggerCallbackImplemented() {
        this.isRemoteTriggerCallbackImplemented = true;
    }

    @ReactMethod
    public void setSessionTrackingFailedCallbackImplemented() {
        this.isSessionTrackingFailedCallbackImplemented = true;
    }

    @ReactMethod
    public void setSessionTrackingSucceededCallbackImplemented() {
        this.isSessionTrackingSucceededCallbackImplemented = true;
    }

    @ReactMethod
    public void setTestOptions(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        AdjustTestOptions adjustTestOptions = new AdjustTestOptions();
        if (checkKey(readableMap, "baseUrl")) {
            adjustTestOptions.baseUrl = readableMap.getString("baseUrl");
        }
        if (checkKey(readableMap, "gdprUrl")) {
            adjustTestOptions.gdprUrl = readableMap.getString("gdprUrl");
        }
        if (checkKey(readableMap, "subscriptionUrl")) {
            adjustTestOptions.subscriptionUrl = readableMap.getString("subscriptionUrl");
        }
        if (checkKey(readableMap, "purchaseVerificationUrl")) {
            adjustTestOptions.purchaseVerificationUrl = readableMap.getString("purchaseVerificationUrl");
        }
        if (checkKey(readableMap, "basePath")) {
            adjustTestOptions.basePath = readableMap.getString("basePath");
        }
        if (checkKey(readableMap, "gdprPath")) {
            adjustTestOptions.gdprPath = readableMap.getString("gdprPath");
        }
        if (checkKey(readableMap, "subscriptionPath")) {
            adjustTestOptions.subscriptionPath = readableMap.getString("subscriptionPath");
        }
        if (checkKey(readableMap, "purchaseVerificationPath")) {
            adjustTestOptions.purchaseVerificationPath = readableMap.getString("purchaseVerificationPath");
        }
        if (checkKey(readableMap, "timerIntervalInMilliseconds")) {
            try {
                adjustTestOptions.timerIntervalInMilliseconds = Long.valueOf(Long.parseLong(readableMap.getString("timerIntervalInMilliseconds")));
            } catch (NumberFormatException e) {
                e.printStackTrace();
                Log.d(TAG, "Can't format number");
            }
        }
        if (checkKey(readableMap, "timerStartInMilliseconds")) {
            try {
                adjustTestOptions.timerStartInMilliseconds = Long.valueOf(Long.parseLong(readableMap.getString("timerStartInMilliseconds")));
            } catch (NumberFormatException e2) {
                e2.printStackTrace();
                Log.d(TAG, "Can't format number");
            }
        }
        if (checkKey(readableMap, "sessionIntervalInMilliseconds")) {
            try {
                adjustTestOptions.sessionIntervalInMilliseconds = Long.valueOf(Long.parseLong(readableMap.getString("sessionIntervalInMilliseconds")));
            } catch (NumberFormatException e3) {
                e3.printStackTrace();
                Log.d(TAG, "Can't format number");
            }
        }
        if (checkKey(readableMap, "subsessionIntervalInMilliseconds")) {
            try {
                adjustTestOptions.subsessionIntervalInMilliseconds = Long.valueOf(Long.parseLong(readableMap.getString("subsessionIntervalInMilliseconds")));
            } catch (NumberFormatException e4) {
                e4.printStackTrace();
                Log.d(TAG, "Can't format number");
            }
        }
        if (checkKey(readableMap, "noBackoffWait")) {
            adjustTestOptions.noBackoffWait = Boolean.valueOf(readableMap.getBoolean("noBackoffWait"));
        }
        if (checkKey(readableMap, "teardown")) {
            adjustTestOptions.teardown = Boolean.valueOf(readableMap.getBoolean("teardown"));
        }
        if (checkKey(readableMap, "deleteState") && readableMap.getBoolean("deleteState")) {
            adjustTestOptions.context = getReactApplicationContext();
        }
        if (checkKey(readableMap, "ignoreSystemLifecycleBootstrap")) {
            adjustTestOptions.ignoreSystemLifecycleBootstrap = Boolean.valueOf(readableMap.getBoolean("ignoreSystemLifecycleBootstrap"));
        }
        com.adjust.sdk.Adjust.setTestOptions(adjustTestOptions);
    }

    @ReactMethod
    public void setThirdPartySharingSettingsChangedCallbackImplemented() {
        this.isThirdPartySharingSettingsChangedCallbackImplemented = true;
    }

    @ReactMethod
    public void switchBackToOnlineMode() {
        com.adjust.sdk.Adjust.switchBackToOnlineMode();
    }

    @ReactMethod
    public void switchToOfflineMode() {
        com.adjust.sdk.Adjust.switchToOfflineMode();
    }

    @ReactMethod
    public void teardown() {
        this.isAttributionCallbackImplemented = false;
        this.isEventTrackingSucceededCallbackImplemented = false;
        this.isEventTrackingFailedCallbackImplemented = false;
        this.isSessionTrackingSucceededCallbackImplemented = false;
        this.isSessionTrackingFailedCallbackImplemented = false;
        this.isDeferredDeeplinkCallbackImplemented = false;
        this.isRemoteTriggerCallbackImplemented = false;
        this.isThirdPartySharingSettingsChangedCallbackImplemented = false;
    }

    @ReactMethod
    public void trackAdRevenue(ReadableMap readableMap) {
        List m1088g0;
        List m1088g02;
        String string;
        String string2;
        String string3;
        if (readableMap == null) {
            return;
        }
        AdjustAdRevenue adjustAdRevenue = new AdjustAdRevenue(checkKey(readableMap, "source") ? readableMap.getString("source") : null);
        if (checkKey(readableMap, "revenue") || checkKey(readableMap, "currency")) {
            adjustAdRevenue.setRevenue(Double.valueOf(readableMap.getDouble("revenue")), readableMap.getString("currency"));
        }
        if (checkKey(readableMap, "adImpressionsCount")) {
            adjustAdRevenue.setAdImpressionsCount(Integer.valueOf(readableMap.getInt("adImpressionsCount")));
        }
        if (checkKey(readableMap, "adRevenueNetwork") && (string3 = readableMap.getString("adRevenueNetwork")) != null) {
            adjustAdRevenue.setAdRevenueNetwork(string3);
        }
        if (checkKey(readableMap, "adRevenueUnit") && (string2 = readableMap.getString("adRevenueUnit")) != null) {
            adjustAdRevenue.setAdRevenueUnit(string2);
        }
        if (checkKey(readableMap, "adRevenuePlacement") && (string = readableMap.getString("adRevenuePlacement")) != null) {
            adjustAdRevenue.setAdRevenuePlacement(string);
        }
        if (checkKey(readableMap, "callbackParameters") && (m1088g02 = C90.m1088g0(readableMap.getArray("callbackParameters"))) != null) {
            for (int i = 0; i < m1088g02.size(); i += 2) {
                adjustAdRevenue.addCallbackParameter(m1088g02.get(i).toString(), m1088g02.get(i + 1).toString());
            }
        }
        if (checkKey(readableMap, "partnerParameters") && (m1088g0 = C90.m1088g0(readableMap.getArray("partnerParameters"))) != null) {
            for (int i2 = 0; i2 < m1088g0.size(); i2 += 2) {
                adjustAdRevenue.addPartnerParameter(m1088g0.get(i2).toString(), m1088g0.get(i2 + 1).toString());
            }
        }
        com.adjust.sdk.Adjust.trackAdRevenue(adjustAdRevenue);
    }

    @ReactMethod
    public void trackEvent(ReadableMap readableMap) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        List m1088g0;
        List m1088g02;
        if (readableMap == null) {
            return;
        }
        AdjustEvent adjustEvent = new AdjustEvent(checkKey(readableMap, "eventToken") ? readableMap.getString("eventToken") : null);
        if (checkKey(readableMap, "revenue") || checkKey(readableMap, "currency")) {
            adjustEvent.setRevenue(readableMap.getDouble("revenue"), readableMap.getString("currency"));
        }
        if (checkKey(readableMap, "callbackParameters") && (m1088g02 = C90.m1088g0(readableMap.getArray("callbackParameters"))) != null) {
            for (int i = 0; i < m1088g02.size(); i += 2) {
                adjustEvent.addCallbackParameter(m1088g02.get(i).toString(), m1088g02.get(i + 1).toString());
            }
        }
        if (checkKey(readableMap, "partnerParameters") && (m1088g0 = C90.m1088g0(readableMap.getArray("partnerParameters"))) != null) {
            for (int i2 = 0; i2 < m1088g0.size(); i2 += 2) {
                adjustEvent.addPartnerParameter(m1088g0.get(i2).toString(), m1088g0.get(i2 + 1).toString());
            }
        }
        if (checkKey(readableMap, "transactionId") && (string5 = readableMap.getString("transactionId")) != null) {
            adjustEvent.setOrderId(string5);
        }
        if (checkKey(readableMap, "callbackId") && (string4 = readableMap.getString("callbackId")) != null) {
            adjustEvent.setCallbackId(string4);
        }
        if (checkKey(readableMap, InAppPurchaseMetaData.KEY_PRODUCT_ID) && (string3 = readableMap.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID)) != null) {
            adjustEvent.setProductId(string3);
        }
        if (checkKey(readableMap, "purchaseToken") && (string2 = readableMap.getString("purchaseToken")) != null) {
            adjustEvent.setPurchaseToken(string2);
        }
        if (checkKey(readableMap, "deduplicationId") && (string = readableMap.getString("deduplicationId")) != null) {
            adjustEvent.setDeduplicationId(string);
        }
        com.adjust.sdk.Adjust.trackEvent(adjustEvent);
    }

    @ReactMethod
    public void trackMeasurementConsent(boolean z) {
        com.adjust.sdk.Adjust.trackMeasurementConsent(z);
    }

    @ReactMethod
    public void trackPlayStoreSubscription(ReadableMap readableMap) {
        List m1088g0;
        List m1088g02;
        if (readableMap == null) {
            return;
        }
        AdjustPlayStoreSubscription adjustPlayStoreSubscription = new AdjustPlayStoreSubscription(checkKey(readableMap, "price") ? readableMap.getInt("price") : -1, checkKey(readableMap, "currency") ? readableMap.getString("currency") : null, checkKey(readableMap, AppLovinEventParameters.PRODUCT_IDENTIFIER) ? readableMap.getString(AppLovinEventParameters.PRODUCT_IDENTIFIER) : null, checkKey(readableMap, "orderId") ? readableMap.getString("orderId") : null, checkKey(readableMap, InAppPurchaseMetaData.KEY_SIGNATURE) ? readableMap.getString(InAppPurchaseMetaData.KEY_SIGNATURE) : null, checkKey(readableMap, "purchaseToken") ? readableMap.getString("purchaseToken") : null);
        if (checkKey(readableMap, "purchaseTime")) {
            adjustPlayStoreSubscription.setPurchaseTime(readableMap.getInt("purchaseTime"));
        }
        if (checkKey(readableMap, "callbackParameters") && (m1088g02 = C90.m1088g0(readableMap.getArray("callbackParameters"))) != null) {
            for (int i = 0; i < m1088g02.size(); i += 2) {
                adjustPlayStoreSubscription.addCallbackParameter(m1088g02.get(i).toString(), m1088g02.get(i + 1).toString());
            }
        }
        if (checkKey(readableMap, "partnerParameters") && (m1088g0 = C90.m1088g0(readableMap.getArray("partnerParameters"))) != null) {
            for (int i2 = 0; i2 < m1088g0.size(); i2 += 2) {
                adjustPlayStoreSubscription.addPartnerParameter(m1088g0.get(i2).toString(), m1088g0.get(i2 + 1).toString());
            }
        }
        com.adjust.sdk.Adjust.trackPlayStoreSubscription(adjustPlayStoreSubscription);
    }

    @ReactMethod
    public void trackThirdPartySharing(ReadableMap readableMap) {
        List m1088g0;
        List m1088g02;
        if (readableMap == null) {
            return;
        }
        AdjustThirdPartySharing adjustThirdPartySharing = new AdjustThirdPartySharing(checkKey(readableMap, "isEnabled") ? Boolean.valueOf(readableMap.getBoolean("isEnabled")) : null);
        if (checkKey(readableMap, "granularOptions") && (m1088g02 = C90.m1088g0(readableMap.getArray("granularOptions"))) != null) {
            for (int i = 0; i < m1088g02.size(); i += 3) {
                adjustThirdPartySharing.addGranularOption(m1088g02.get(i).toString(), m1088g02.get(i + 1).toString(), m1088g02.get(i + 2).toString());
            }
        }
        if (checkKey(readableMap, "partnerSharingSettings") && (m1088g0 = C90.m1088g0(readableMap.getArray("partnerSharingSettings"))) != null) {
            for (int i2 = 0; i2 < m1088g0.size(); i2 += 3) {
                adjustThirdPartySharing.addPartnerSharingSetting(m1088g0.get(i2).toString(), m1088g0.get(i2 + 1).toString(), Boolean.parseBoolean(m1088g0.get(i2 + 2).toString()));
            }
        }
        com.adjust.sdk.Adjust.trackThirdPartySharing(adjustThirdPartySharing);
    }

    @ReactMethod
    public void verifyAndTrackPlayStorePurchase(ReadableMap readableMap, Callback callback) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        List m1088g0;
        List m1088g02;
        if (readableMap == null) {
            if (callback != null) {
                callback.invoke(Arguments.createMap());
                return;
            }
            return;
        }
        AdjustEvent adjustEvent = new AdjustEvent(checkKey(readableMap, "eventToken") ? readableMap.getString("eventToken") : null);
        if (checkKey(readableMap, "revenue") || checkKey(readableMap, "currency")) {
            adjustEvent.setRevenue(readableMap.getDouble("revenue"), readableMap.getString("currency"));
        }
        if (checkKey(readableMap, "callbackParameters") && (m1088g02 = C90.m1088g0(readableMap.getArray("callbackParameters"))) != null) {
            for (int i = 0; i < m1088g02.size(); i += 2) {
                adjustEvent.addCallbackParameter(m1088g02.get(i).toString(), m1088g02.get(i + 1).toString());
            }
        }
        if (checkKey(readableMap, "partnerParameters") && (m1088g0 = C90.m1088g0(readableMap.getArray("partnerParameters"))) != null) {
            for (int i2 = 0; i2 < m1088g0.size(); i2 += 2) {
                adjustEvent.addPartnerParameter(m1088g0.get(i2).toString(), m1088g0.get(i2 + 1).toString());
            }
        }
        if (checkKey(readableMap, "transactionId") && (string5 = readableMap.getString("transactionId")) != null) {
            adjustEvent.setOrderId(string5);
        }
        if (checkKey(readableMap, "callbackId") && (string4 = readableMap.getString("callbackId")) != null) {
            adjustEvent.setCallbackId(string4);
        }
        if (checkKey(readableMap, InAppPurchaseMetaData.KEY_PRODUCT_ID) && (string3 = readableMap.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID)) != null) {
            adjustEvent.setProductId(string3);
        }
        if (checkKey(readableMap, "purchaseToken") && (string2 = readableMap.getString("purchaseToken")) != null) {
            adjustEvent.setPurchaseToken(string2);
        }
        if (checkKey(readableMap, "deduplicationId") && (string = readableMap.getString("deduplicationId")) != null) {
            adjustEvent.setDeduplicationId(string);
        }
        com.adjust.sdk.Adjust.verifyAndTrackPlayStorePurchase(adjustEvent, new Ow2(callback));
    }

    @ReactMethod
    public void verifyPlayStorePurchase(ReadableMap readableMap, Callback callback) {
        if (readableMap != null) {
            com.adjust.sdk.Adjust.verifyPlayStorePurchase(new AdjustPlayStorePurchase(checkKey(readableMap, InAppPurchaseMetaData.KEY_PRODUCT_ID) ? readableMap.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID) : null, checkKey(readableMap, "purchaseToken") ? readableMap.getString("purchaseToken") : null), new C13132sr2(callback, 3));
        } else if (callback != null) {
            callback.invoke(Arguments.createMap());
        }
    }
}
