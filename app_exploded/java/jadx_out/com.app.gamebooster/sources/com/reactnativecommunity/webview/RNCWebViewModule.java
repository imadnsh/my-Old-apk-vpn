package com.reactnativecommunity.webview;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.webkit.MimeTypeMap;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.facebook.react.ReactActivity;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC6490eM;
import p000.C14285zw1;
import p000.C7473jU;
import p000.EnumC13961xw1;
import p000.EnumC14123yw1;
import p000.InterfaceC10507cn1;
import p000.InterfaceC10671dn1;
import p000.InterfaceC13840xA1;

@InterfaceC13840xA1(name = "RNCWebViewModule")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class RNCWebViewModule extends NativeRNCWebViewModuleSpec implements ActivityEventListener {
    public static final int FILE_DOWNLOAD_PERMISSION_REQUEST = 1;
    public static final String NAME = "RNCWebViewModule";
    public static final int PICKER = 1;
    protected static final C14285zw1 shouldOverrideUrlLoadingLock = new C14285zw1();
    private final ReactApplicationContext mContext;
    private DownloadManager.Request mDownloadRequest;
    private ValueCallback<Uri[]> mFilePathCallback;
    private File mOutputImage;
    private File mOutputVideo;

    public RNCWebViewModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mContext = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    private Boolean acceptsImages(String[] strArr) {
        String[] acceptedMimeType = getAcceptedMimeType(strArr);
        return Boolean.valueOf(arrayContainsString(acceptedMimeType, "*/*").booleanValue() || arrayContainsString(acceptedMimeType, "image").booleanValue());
    }

    private Boolean acceptsVideo(String[] strArr) {
        String[] acceptedMimeType = getAcceptedMimeType(strArr);
        return Boolean.valueOf(arrayContainsString(acceptedMimeType, "*/*").booleanValue() || arrayContainsString(acceptedMimeType, "video").booleanValue());
    }

    private Boolean arrayContainsString(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    private String[] getAcceptedMimeType(String[] strArr) {
        if (noAcceptTypesSet(strArr).booleanValue()) {
            return new String[]{"*/*"};
        }
        String[] strArr2 = new String[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            if (str.matches("\\.\\w+")) {
                String mimeTypeFromExtension = getMimeTypeFromExtension(str.replace(".", ""));
                if (mimeTypeFromExtension != null) {
                    strArr2[i] = mimeTypeFromExtension;
                } else {
                    strArr2[i] = str;
                }
            } else {
                strArr2[i] = str;
            }
        }
        return strArr2;
    }

    private Intent getFileChooserIntent(String[] strArr, boolean z) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", getAcceptedMimeType(strArr));
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z);
        return intent;
    }

    private String getMimeTypeFromExtension(String str) {
        if (str != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
        }
        return null;
    }

    private InterfaceC10507cn1 getPermissionAwareActivity() {
        ComponentCallbacks2 currentActivity = this.mContext.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
        }
        if (currentActivity instanceof InterfaceC10507cn1) {
            return (InterfaceC10507cn1) currentActivity;
        }
        throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
    }

    private InterfaceC10671dn1 getWebviewFileDownloaderPermissionListener(String str, String str2) {
        return new C7473jU(this, str, str2, false, 29);
    }

    private Boolean noAcceptTypesSet(String[] strArr) {
        String str;
        boolean z = true;
        if (strArr.length != 0 && (strArr.length != 1 || (str = strArr[0]) == null || str.length() != 0)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m25041xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook.react");
        p0.startActivityForResult(p1, p2);
    }

    public void downloadFile(String str) {
        try {
            ((DownloadManager) this.mContext.getSystemService("download")).enqueue(this.mDownloadRequest);
            Toast.makeText(this.mContext, str, 1).show();
        } catch (IllegalArgumentException | SecurityException e) {
            AbstractC6925S.m30742A("RNCWebViewModule", "Unsupported URI, aborting download", e);
        }
    }

    public File getCapturedFile(EnumC13961xw1 enumC13961xw1) throws IOException {
        String str;
        String str2;
        int ordinal = enumC13961xw1.ordinal();
        if (ordinal == 1) {
            str = "image-";
            str2 = BrandSafetyUtils.f38767a;
        } else if (ordinal != 2) {
            str = "";
            str2 = "";
        } else {
            str = "video-";
            str2 = ".mp4";
        }
        return File.createTempFile(str, str2, this.mContext.getExternalFilesDir(null));
    }

    @Override // com.reactnativecommunity.webview.NativeRNCWebViewModuleSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCWebViewModule";
    }

    public Uri getOutputUri(File file) {
        String packageName = this.mContext.getPackageName();
        return FileProvider.m9579d(this.mContext, file, packageName + ".fileprovider");
    }

    public Intent getPhotoIntent() {
        Intent intent;
        Throwable e;
        Uri outputUri;
        try {
            File capturedFile = getCapturedFile(EnumC13961xw1.f60817a);
            this.mOutputImage = capturedFile;
            outputUri = getOutputUri(capturedFile);
            intent = new Intent("android.media.action.IMAGE_CAPTURE");
        } catch (IOException | IllegalArgumentException e2) {
            intent = null;
            e = e2;
        }
        try {
            intent.putExtra("output", outputUri);
            return intent;
        } catch (IOException e3) {
            e = e3;
            AbstractC6925S.m30752i("CREATE FILE", "Error occurred while creating the File", e);
            e.printStackTrace();
            return intent;
        } catch (IllegalArgumentException e4) {
            e = e4;
            AbstractC6925S.m30752i("CREATE FILE", "Error occurred while creating the File", e);
            e.printStackTrace();
            return intent;
        }
    }

    public Uri[] getSelectedFiles(Intent intent, int i) {
        if (intent == null) {
            return null;
        }
        if (intent.getClipData() == null) {
            if (intent.getData() == null || i != -1) {
                return null;
            }
            return WebChromeClient.FileChooserParams.parseResult(i, intent);
        }
        int itemCount = intent.getClipData().getItemCount();
        Uri[] uriArr = new Uri[itemCount];
        for (int i2 = 0; i2 < itemCount; i2++) {
            uriArr[i2] = intent.getClipData().getItemAt(i2).getUri();
        }
        return uriArr;
    }

    public Intent getVideoIntent() {
        Intent intent;
        Throwable e;
        Uri outputUri;
        try {
            File capturedFile = getCapturedFile(EnumC13961xw1.f60818b);
            this.mOutputVideo = capturedFile;
            outputUri = getOutputUri(capturedFile);
            intent = new Intent("android.media.action.VIDEO_CAPTURE");
        } catch (IOException | IllegalArgumentException e2) {
            intent = null;
            e = e2;
        }
        try {
            intent.putExtra("output", outputUri);
            return intent;
        } catch (IOException e3) {
            e = e3;
            AbstractC6925S.m30752i("CREATE FILE", "Error occurred while creating the File", e);
            e.printStackTrace();
            return intent;
        } catch (IllegalArgumentException e4) {
            e = e4;
            AbstractC6925S.m30752i("CREATE FILE", "Error occurred while creating the File", e);
            e.printStackTrace();
            return intent;
        }
    }

    public boolean grantFileDownloaderPermissions(String str, String str2) {
        Activity currentActivity = this.mContext.getCurrentActivity();
        if (Build.VERSION.SDK_INT > 28) {
            return true;
        }
        boolean z = AbstractC6490eM.m29076n(currentActivity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        if (!z) {
            InterfaceC10507cn1 permissionAwareActivity = getPermissionAwareActivity();
            ((ReactActivity) permissionAwareActivity).f26747c.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1, getWebviewFileDownloaderPermissionListener(str, str2));
        }
        return z;
    }

    public boolean needsCameraPermission() {
        Activity currentActivity = this.mContext.getCurrentActivity();
        try {
            if (Arrays.asList(currentActivity.getPackageManager().getPackageInfo(currentActivity.getApplicationContext().getPackageName(), 4096).requestedPermissions).contains("android.permission.CAMERA")) {
                return AbstractC6490eM.m29076n(currentActivity, "android.permission.CAMERA") != 0;
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        if (this.mFilePathCallback == null) {
            return;
        }
        File file = this.mOutputImage;
        boolean z = false;
        boolean z2 = file != null && file.length() > 0;
        File file2 = this.mOutputVideo;
        if (file2 != null && file2.length() > 0) {
            z = true;
        }
        if (i == 1) {
            if (i2 != -1) {
                ValueCallback<Uri[]> valueCallback = this.mFilePathCallback;
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(null);
                }
            } else if (z2) {
                this.mFilePathCallback.onReceiveValue(new Uri[]{getOutputUri(this.mOutputImage)});
            } else if (z) {
                this.mFilePathCallback.onReceiveValue(new Uri[]{getOutputUri(this.mOutputVideo)});
            } else {
                this.mFilePathCallback.onReceiveValue(getSelectedFiles(intent, i2));
            }
        }
        File file3 = this.mOutputImage;
        if (file3 != null && !z2) {
            file3.delete();
        }
        File file4 = this.mOutputVideo;
        if (file4 != null && !z) {
            file4.delete();
        }
        this.mFilePathCallback = null;
        this.mOutputImage = null;
        this.mOutputVideo = null;
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }

    public void setDownloadRequest(DownloadManager.Request request) {
        this.mDownloadRequest = request;
    }

    @Override // com.reactnativecommunity.webview.NativeRNCWebViewModuleSpec
    public void shouldStartLoadWithLockIdentifier(boolean z, double d) {
        AtomicReference atomicReference;
        C14285zw1 c14285zw1 = shouldOverrideUrlLoadingLock;
        Double valueOf = Double.valueOf(d);
        synchronized (c14285zw1) {
            atomicReference = (AtomicReference) c14285zw1.f62135b.get(valueOf);
        }
        if (atomicReference != null) {
            synchronized (atomicReference) {
                try {
                    atomicReference.set(z ? EnumC14123yw1.f61510c : EnumC14123yw1.f61509b);
                    atomicReference.notify();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean startPhotoPickerIntent(ValueCallback<Uri[]> valueCallback, String[] strArr, boolean z, boolean z2) {
        Intent videoIntent;
        this.mFilePathCallback = valueCallback;
        Activity currentActivity = this.mContext.getCurrentActivity();
        ArrayList arrayList = new ArrayList();
        Intent intent = null;
        if (!needsCameraPermission()) {
            if (acceptsImages(strArr).booleanValue() && (intent = getPhotoIntent()) != null) {
                arrayList.add(intent);
            }
            if (acceptsVideo(strArr).booleanValue() && (videoIntent = getVideoIntent()) != null) {
                arrayList.add(videoIntent);
            }
        }
        Intent intent2 = new Intent("android.intent.action.CHOOSER");
        if (!z2) {
            intent2.putExtra("android.intent.extra.INTENT", getFileChooserIntent(strArr, z));
            intent2.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
            intent = intent2;
        }
        if (intent == null) {
            AbstractC6925S.m30769z("RNCWebViewModule", "there is no Camera permission");
        } else if (intent.resolveActivity(currentActivity.getPackageManager()) != null) {
            m25041xcc933c3a(currentActivity, intent, 1);
        } else {
            AbstractC6925S.m30769z("RNCWebViewModule", "there is no Activity to handle this Intent");
        }
        return true;
    }
}
