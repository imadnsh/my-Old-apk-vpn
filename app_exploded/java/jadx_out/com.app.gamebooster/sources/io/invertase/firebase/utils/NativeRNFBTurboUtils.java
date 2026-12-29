package io.invertase.firebase.utils;

import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
import android.os.Environment;
import android.provider.Settings;
import android.util.Log;
import com.facebook.fbreact.specs.NativeRNFBTurboUtilsSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC10075a61;
import p000.C1930b6;
import p000.RunnableC10383c01;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class NativeRNFBTurboUtils extends NativeRNFBTurboUtilsSpec {
    private static final String FIREBASE_TEST_LAB = "firebase.test.lab";
    private static final String KEY_CACHE_DIRECTORY = "CACHES_DIRECTORY";
    private static final String KEY_DOCUMENT_DIRECTORY = "DOCUMENT_DIRECTORY";
    private static final String KEY_EXTERNAL_DIRECTORY = "EXTERNAL_DIRECTORY";
    private static final String KEY_EXT_STORAGE_DIRECTORY = "EXTERNAL_STORAGE_DIRECTORY";
    private static final String KEY_LIBRARY_DIRECTORY = "LIBRARY_DIRECTORY";
    private static final String KEY_MAIN_BUNDLE = "MAIN_BUNDLE";
    private static final String KEY_MOVIES_DIRECTORY = "MOVIES_DIRECTORY";
    private static final String KEY_PICS_DIRECTORY = "PICTURES_DIRECTORY";
    private static final String KEY_TEMP_DIRECTORY = "TEMP_DIRECTORY";
    private static final String TAG = "Utils";

    public NativeRNFBTurboUtils(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    private static String getAppVersionName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e) {
            Log.d(TAG, "getAppVersionName", e);
            return null;
        }
    }

    private WritableMap getPlayServicesStatusMap() {
        WritableMap createMap = Arguments.createMap();
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        int isGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(getReactApplicationContext());
        createMap.putInt("status", isGooglePlayServicesAvailable);
        if (isGooglePlayServicesAvailable == 0) {
            createMap.putBoolean("isAvailable", true);
            return createMap;
        }
        createMap.putBoolean("isAvailable", false);
        createMap.putString("error", googleApiAvailability.getErrorString(isGooglePlayServicesAvailable));
        createMap.putBoolean("isUserResolvableError", googleApiAvailability.isUserResolvableError(isGooglePlayServicesAvailable));
        createMap.putBoolean("hasResolution", new ConnectionResult(isGooglePlayServicesAvailable).hasResolution());
        return createMap;
    }

    private int isGooglePlayServicesAvailable() {
        return GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(getReactApplicationContext());
    }

    private static Boolean isRunningInTestLab() {
        return Boolean.valueOf("true".equals(Settings.System.getString(AbstractC10075a61.f19816h.getContentResolver(), FIREBASE_TEST_LAB)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$androidMakePlayServicesAvailable$0(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(null);
        } else if (task.isCanceled()) {
            promise.reject("play-services-update-canceled", "Play Services update was canceled by the user");
        } else {
            Exception exception = task.getException();
            promise.reject("play-services-update-failed", exception != null ? exception.getMessage() : "Unknown error", exception);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$androidMakePlayServicesAvailable$1(Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            GoogleApiAvailability.getInstance().makeGooglePlayServicesAvailable(currentActivity).addOnCompleteListener(new C1930b6(23, promise));
        } else {
            promise.resolve(null);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboUtilsSpec
    public void androidGetPlayServicesStatus(Promise promise) {
        promise.resolve(getPlayServicesStatusMap());
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboUtilsSpec
    public void androidMakePlayServicesAvailable(Promise promise) {
        if (isGooglePlayServicesAvailable() != 0) {
            UiThreadUtil.runOnUiThread(new RunnableC10383c01(9, this, promise));
        } else {
            promise.resolve(null);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboUtilsSpec
    public void androidPromptForPlayServices(Promise promise) {
        Activity currentActivity;
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable();
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        if (isGooglePlayServicesAvailable != 0 && googleApiAvailability.isUserResolvableError(isGooglePlayServicesAvailable) && (currentActivity = getCurrentActivity()) != null) {
            googleApiAvailability.getErrorDialog(currentActivity, isGooglePlayServicesAvailable, isGooglePlayServicesAvailable).show();
        }
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboUtilsSpec
    public void androidResolutionForPlayServices(Promise promise) {
        Activity currentActivity;
        int isGooglePlayServicesAvailable = isGooglePlayServicesAvailable();
        ConnectionResult connectionResult = new ConnectionResult(isGooglePlayServicesAvailable);
        if (!connectionResult.isSuccess() && connectionResult.hasResolution() && (currentActivity = getCurrentActivity()) != null) {
            try {
                connectionResult.startResolutionForResult(currentActivity, isGooglePlayServicesAvailable);
            } catch (IntentSender.SendIntentException e) {
                Log.d(TAG, "resolutionForPlayServices", e);
            }
        }
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboUtilsSpec
    public Map<String, Object> getTypedExportedConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put("isRunningInTestLab", isRunningInTestLab());
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        String appVersionName = getAppVersionName(reactApplicationContext);
        if (appVersionName != null && !appVersionName.isEmpty()) {
            hashMap.put("appVersion", appVersionName);
        }
        hashMap.put(KEY_MAIN_BUNDLE, "");
        hashMap.put(KEY_LIBRARY_DIRECTORY, reactApplicationContext.getFilesDir().getAbsolutePath());
        hashMap.put(KEY_TEMP_DIRECTORY, reactApplicationContext.getCacheDir().getAbsolutePath());
        hashMap.put(KEY_CACHE_DIRECTORY, reactApplicationContext.getCacheDir().getAbsolutePath());
        File externalFilesDir = reactApplicationContext.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            hashMap.put(KEY_DOCUMENT_DIRECTORY, externalFilesDir.getAbsolutePath());
        } else {
            hashMap.put(KEY_DOCUMENT_DIRECTORY, reactApplicationContext.getFilesDir().getAbsolutePath());
        }
        if (!hashMap.containsKey(KEY_DOCUMENT_DIRECTORY)) {
            hashMap.put(KEY_DOCUMENT_DIRECTORY, reactApplicationContext.getFilesDir().getAbsolutePath());
        }
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        hashMap.put(KEY_PICS_DIRECTORY, externalStoragePublicDirectory != null ? externalStoragePublicDirectory.getAbsolutePath() : "");
        File externalStoragePublicDirectory2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES);
        hashMap.put(KEY_MOVIES_DIRECTORY, externalStoragePublicDirectory2 != null ? externalStoragePublicDirectory2.getAbsolutePath() : "");
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory != null) {
            hashMap.put(KEY_EXT_STORAGE_DIRECTORY, externalStorageDirectory.getAbsolutePath());
        }
        if (externalFilesDir != null) {
            hashMap.put(KEY_EXTERNAL_DIRECTORY, externalFilesDir.getAbsolutePath());
        }
        return hashMap;
    }
}
