package com.unity3d.ads.core.data.datasource;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.SystemClock;
import android.os.ext.SdkExtensions;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.webkit.WebSettings;
import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.core.utils.GetExternalStorageDirKt;
import com.unity3d.ads.core.utils.GetMemoryValueFromStringKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.AdvertisingId;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.device.OpenAdvertisingId;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.preferences.AndroidPreferences;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.unity3d.services.core.properties.ApplicationContextProviderKt;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import com.unity3d.services.core.properties.SdkProperties;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.security.auth.x500.X500Principal;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.sync.Mutex;
import p000.A02;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.AbstractC13019s81;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.C10987fk0;
import p000.C11537j41;
import p000.C12994s00;
import p000.C13485v02;
import p000.C13648w02;
import p000.C13811x02;
import p000.C6732i1;
import p000.E12;
import p000.F70;
import p000.InterfaceC13254te0;
import p000.InterfaceC7607lR;
import p000.InterfaceC8489yF;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000  \u00012\u00020\u0001:\u0002 \u0001B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u001e\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0012J\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u0012J\u000f\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\u0012J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010\u0012J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010\u0015J\u0012\u0010)\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0004\b)\u0010'J\u0012\u0010*\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0004\b*\u0010'J\r\u0010+\u001a\u00020\u0010¢\u0006\u0004\b+\u0010\u0012J\r\u0010,\u001a\u00020\u0010¢\u0006\u0004\b,\u0010\u0012J\r\u0010-\u001a\u00020\u0010¢\u0006\u0004\b-\u0010\u0012J\r\u0010.\u001a\u00020\u0010¢\u0006\u0004\b.\u0010\u0012J\r\u0010/\u001a\u00020\u0010¢\u0006\u0004\b/\u0010\u0012J\r\u00100\u001a\u00020\u0010¢\u0006\u0004\b0\u0010\u0012J\r\u00101\u001a\u00020\u0010¢\u0006\u0004\b1\u0010\u0012J\r\u00102\u001a\u00020\u0010¢\u0006\u0004\b2\u0010\u0012J\u0013\u00103\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018¢\u0006\u0004\b3\u00104J\u0013\u00106\u001a\b\u0012\u0004\u0012\u0002050\u0018¢\u0006\u0004\b6\u00104J\u000f\u00107\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b7\u0010\u0012J\u000f\u00108\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b8\u0010\u0012J\r\u00109\u001a\u00020\u0013¢\u0006\u0004\b9\u0010\u0015J\u0017\u0010<\u001a\u00020\u00132\b\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0010H\u0016¢\u0006\u0004\b>\u0010\u0012J\r\u0010?\u001a\u00020#¢\u0006\u0004\b?\u0010%J\r\u0010@\u001a\u00020#¢\u0006\u0004\b@\u0010%J\u000f\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020DH\u0002¢\u0006\u0004\bG\u0010FJ\u000f\u0010H\u001a\u00020\u0010H\u0002¢\u0006\u0004\bH\u0010\u0012J\u000f\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020DH\u0002¢\u0006\u0004\bL\u0010FJ\u000f\u0010M\u001a\u00020DH\u0002¢\u0006\u0004\bM\u0010FJ\u000f\u0010N\u001a\u00020DH\u0002¢\u0006\u0004\bN\u0010FJ\u000f\u0010O\u001a\u00020#H\u0002¢\u0006\u0004\bO\u0010%J\u0017\u0010Q\u001a\u00020#2\u0006\u0010P\u001a\u00020\u0010H\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0010H\u0003¢\u0006\u0004\bS\u0010\u0012J\u000f\u0010T\u001a\u00020\u0010H\u0002¢\u0006\u0004\bT\u0010\u0012J\u000f\u0010U\u001a\u00020\u0010H\u0003¢\u0006\u0004\bU\u0010\u0012J\u000f\u0010V\u001a\u00020\u0010H\u0002¢\u0006\u0004\bV\u0010\u0012J\u000f\u0010W\u001a\u00020\u0013H\u0002¢\u0006\u0004\bW\u0010\u0015J\u000f\u0010X\u001a\u00020\u0013H\u0002¢\u0006\u0004\bX\u0010\u0015J\u0012\u0010Y\u001a\u0004\u0018\u00010\u0010H\u0082@¢\u0006\u0004\bY\u0010'J\u0015\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0002¢\u0006\u0004\bZ\u00104J\u0015\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00100[H\u0003¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u0010H\u0002¢\u0006\u0004\b^\u0010\u0012J\u000f\u0010_\u001a\u00020DH\u0002¢\u0006\u0004\b_\u0010FJ%\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0002¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\u0013H\u0002¢\u0006\u0004\bb\u0010\u0015J\u000f\u0010c\u001a\u00020\u0010H\u0002¢\u0006\u0004\bc\u0010\u0012J\u000f\u0010d\u001a\u00020#H\u0002¢\u0006\u0004\bd\u0010%J\u000f\u0010e\u001a\u00020\u0010H\u0002¢\u0006\u0004\be\u0010\u0012J\u000f\u0010f\u001a\u00020\u0010H\u0002¢\u0006\u0004\bf\u0010\u0012J\u0017\u0010i\u001a\u00020\u00132\u0006\u0010h\u001a\u00020gH\u0002¢\u0006\u0004\bi\u0010jJ\u0019\u0010k\u001a\u00020\u00132\b\u0010;\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\bk\u0010=J\u0015\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0002¢\u0006\u0004\bl\u00104J\u000f\u0010m\u001a\u00020\u0010H\u0002¢\u0006\u0004\bm\u0010\u0012J\u000f\u0010n\u001a\u00020#H\u0002¢\u0006\u0004\bn\u0010%J\u000f\u0010o\u001a\u00020DH\u0002¢\u0006\u0004\bo\u0010FJ\u001f\u0010r\u001a\b\u0012\u0004\u0012\u00020q0\u00182\b\u0010p\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\br\u0010sJ!\u0010u\u001a\u00020#2\u0006\u0010t\u001a\u00020q2\b\u0010p\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010w\u001a\u00020#2\u0006\u0010t\u001a\u00020qH\u0003¢\u0006\u0004\bw\u0010xJ!\u0010y\u001a\u00020#2\u0006\u0010t\u001a\u00020q2\b\u0010p\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\by\u0010vJ\u0017\u0010z\u001a\u00020#2\u0006\u0010t\u001a\u00020qH\u0003¢\u0006\u0004\bz\u0010xJ\u000f\u0010{\u001a\u00020DH\u0002¢\u0006\u0004\b{\u0010FJ\u000f\u0010|\u001a\u00020\u0010H\u0002¢\u0006\u0004\b|\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010}R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010~R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u007fR\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0080\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0081\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0082\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001f\u0010\u0089\u0001\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010\u001eR\u0018\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008c\u0001R\u001b\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001f\u0010\u0094\u0001\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u0087\u0001\u001a\u0005\b\u0093\u0001\u0010\u0012R\u001f\u0010\u0097\u0001\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0095\u0001\u0010\u0087\u0001\u001a\u0005\b\u0096\u0001\u0010\u0015R\u001f\u0010\u009a\u0001\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0098\u0001\u0010\u0087\u0001\u001a\u0005\b\u0099\u0001\u0010\u0015R\u001f\u0010\u009d\u0001\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u009b\u0001\u0010\u0087\u0001\u001a\u0005\b\u009c\u0001\u0010\u0012R\u0018\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010\u0012¨\u0006¡\u0001"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidStaticDeviceInfoDataSource;", "Lcom/unity3d/ads/core/data/datasource/StaticDeviceInfoDataSource;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "glInfoStore", "Lcom/unity3d/ads/core/data/datasource/AnalyticsDataSource;", "analyticsDataSource", "Lcom/unity3d/ads/core/data/datasource/StoreDataSource;", "storeDataSource", "Lcom/unity3d/ads/core/data/datasource/UnityBootConfigDataSource;", "unityBootConfigDataSource", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;Lcom/unity3d/ads/core/data/datasource/AnalyticsDataSource;Lcom/unity3d/ads/core/data/datasource/StoreDataSource;Lcom/unity3d/ads/core/data/datasource/UnityBootConfigDataSource;Lcom/unity3d/ads/core/log/Logger;)V", "", "getBundleVersion", "()Ljava/lang/String;", "", "getTotalDiskSpace", "()J", "getTotalRamMemory", "getInstallSource", "", "additionalStores", "LA02;", RemoteConfigComponent.FETCH_FILE_NAME, "(Ljava/util/List;LyF;)Ljava/lang/Object;", "fetchCached", "()LA02;", "getOsVersion", "getManufacturer", "getModel", "getAdvertisingTrackingId", "", "isLimitOpenAdTrackingEnabled", "()Z", "getIdfi", "(LyF;)Ljava/lang/Object;", "getSystemBootTime", "getAuid", "getUnityBuildGuid", "getBoard", "getBootloader", "getBrand", "getDisplay", "getDevice", "getHardware", "getHost", "getProduct", "getSupportedAbis", "()Ljava/util/List;", "Landroid/hardware/Sensor;", "getSensorList", "getBuildId", "getBuildVersionIncremental", "getTotalMemory", "Ljava/io/File;", "file", "getTotalSpace", "(Ljava/io/File;)J", "getAppName", "hasX264Decoder", "hasX265Decoder", "Lw02;", "fetchAndroidStaticDeviceInfo", "()Lw02;", "", "getApiLevel", "()I", "getScreenLayout", "getOpenAdvertisingTrackingId", "", "getDisplayMetricDensity", "()F", "getScreenDensity", "getScreenWidth", "getScreenHeight", "isRooted", "binary", "searchPathForBinary", "(Ljava/lang/String;)Z", "getCertificateFingerprint", "getFingerprint", "getInstallerPackageName", "getCPUModel", "getCPUCount", "getJvmMaxMemory", "getGPUModel", "getOldAbiList", "Ljava/util/ArrayList;", "getNewAbiList", "()Ljava/util/ArrayList;", "getWebViewUserAgent", "getVersionCode", "getStores", "(Ljava/util/List;)Ljava/util/List;", "getAppStartTime", "getVersionName", "isTestMode", "getPlatform", "getGameId", "Lcom/unity3d/services/core/device/Device$MemoryInfoType;", "infoType", "getMemoryInfo", "(Lcom/unity3d/services/core/device/Device$MemoryInfoType;)J", "getTotalSpaceBytes", "getKeyboardLanguages", "getAppVersion", "isAppDebuggable", "getExtensionVersion", "mimeType", "Landroid/media/MediaCodecInfo;", "selectAllDecodeCodecs", "(Ljava/lang/String;)Ljava/util/List;", "codecInfo", "isHardwareAccelerated", "(Landroid/media/MediaCodecInfo;Ljava/lang/String;)Z", "isHardwareAcceleratedV29", "(Landroid/media/MediaCodecInfo;)Z", "isSoftwareOnly", "isSoftwareOnlyV29", "getPhoneType", "getSimOperator", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "Lcom/unity3d/ads/core/data/datasource/AnalyticsDataSource;", "Lcom/unity3d/ads/core/data/datasource/StoreDataSource;", "Lcom/unity3d/ads/core/data/datasource/UnityBootConfigDataSource;", "Lcom/unity3d/ads/core/log/Logger;", "Ljavax/security/auth/x500/X500Principal;", "DEBUG_CERT", "Ljavax/security/auth/x500/X500Principal;", "baseStaticDeviceInfo$delegate", "Lkotlin/Lazy;", "getBaseStaticDeviceInfo", "baseStaticDeviceInfo", "Lkotlinx/coroutines/sync/Mutex;", "fetchMutex", "Lkotlinx/coroutines/sync/Mutex;", "enrichedStaticDeviceInfo", "LA02;", "idfiMutex", "cachedIdfi", "Ljava/lang/String;", "cachedAppVersion$delegate", "getCachedAppVersion", "cachedAppVersion", "cachedDiskSpace$delegate", "getCachedDiskSpace", "cachedDiskSpace", "cachedRamMemory$delegate", "getCachedRamMemory", "cachedRamMemory", "cachedInstaller$delegate", "getCachedInstaller", "cachedInstaller", "getAnalyticsUserId", "analyticsUserId", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidStaticDeviceInfoDataSource implements StaticDeviceInfoDataSource {
    public static final String ALGORITHM_SHA1 = "SHA-1";
    public static final String APP_VERSION_FAKE = "FakeVersionName";
    public static final String BINARY_SU = "su";
    public static final String CERTIFICATE_TYPE_X509 = "X.509";
    public static final String ENVIRONMENT_VARIABLE_PATH = "PATH";
    public static final String PLATFORM_ANDROID = "android";
    public static final String STORE_GOOGLE = "google";
    private final X500Principal DEBUG_CERT;
    private final AnalyticsDataSource analyticsDataSource;

    /* renamed from: baseStaticDeviceInfo$delegate, reason: from kotlin metadata */
    private final Lazy baseStaticDeviceInfo;

    /* renamed from: cachedAppVersion$delegate, reason: from kotlin metadata */
    private final Lazy cachedAppVersion;

    /* renamed from: cachedDiskSpace$delegate, reason: from kotlin metadata */
    private final Lazy cachedDiskSpace;
    private volatile String cachedIdfi;

    /* renamed from: cachedInstaller$delegate, reason: from kotlin metadata */
    private final Lazy cachedInstaller;

    /* renamed from: cachedRamMemory$delegate, reason: from kotlin metadata */
    private final Lazy cachedRamMemory;
    private final ApplicationContextProvider contextProvider;
    private volatile A02 enrichedStaticDeviceInfo;
    private final Mutex fetchMutex;
    private final ByteStringDataSource glInfoStore;
    private final Mutex idfiMutex;
    private final Logger logger;
    private final StoreDataSource storeDataSource;
    private final UnityBootConfigDataSource unityBootConfigDataSource;

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Device.MemoryInfoType.values().length];
            try {
                iArr[Device.MemoryInfoType.TOTAL_MEMORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Device.MemoryInfoType.FREE_MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AndroidStaticDeviceInfoDataSource(ApplicationContextProvider applicationContextProvider, ByteStringDataSource byteStringDataSource, AnalyticsDataSource analyticsDataSource, StoreDataSource storeDataSource, UnityBootConfigDataSource unityBootConfigDataSource, Logger logger) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(byteStringDataSource, "glInfoStore");
        AbstractC10379bz0.m10865q(analyticsDataSource, "analyticsDataSource");
        AbstractC10379bz0.m10865q(storeDataSource, "storeDataSource");
        AbstractC10379bz0.m10865q(unityBootConfigDataSource, "unityBootConfigDataSource");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.contextProvider = applicationContextProvider;
        this.glInfoStore = byteStringDataSource;
        this.analyticsDataSource = analyticsDataSource;
        this.storeDataSource = storeDataSource;
        this.unityBootConfigDataSource = unityBootConfigDataSource;
        this.logger = logger;
        this.DEBUG_CERT = new X500Principal("CN=Android Debug,O=Android,C=US");
        final int i = 0;
        this.baseStaticDeviceInfo = ApplicationContextProviderKt.lazyOnceContextSet(applicationContextProvider, new InterfaceC13254te0(this) { // from class: Pa

            /* renamed from: b */
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource f11661b;

            {
                this.f11661b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                A02 baseStaticDeviceInfo_delegate$lambda$2;
                String appVersion;
                long cachedDiskSpace_delegate$lambda$5;
                long totalMemory;
                String installerPackageName;
                switch (i) {
                    case 0:
                        baseStaticDeviceInfo_delegate$lambda$2 = AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$2(this.f11661b);
                        return baseStaticDeviceInfo_delegate$lambda$2;
                    case 1:
                        appVersion = this.f11661b.getAppVersion();
                        return appVersion;
                    case 2:
                        cachedDiskSpace_delegate$lambda$5 = AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$5(this.f11661b);
                        return Long.valueOf(cachedDiskSpace_delegate$lambda$5);
                    case 3:
                        totalMemory = this.f11661b.getTotalMemory();
                        return Long.valueOf(totalMemory);
                    default:
                        installerPackageName = this.f11661b.getInstallerPackageName();
                        return installerPackageName;
                }
            }
        });
        this.fetchMutex = new C11537j41();
        this.idfiMutex = new C11537j41();
        final int i2 = 1;
        this.cachedAppVersion = ApplicationContextProviderKt.lazyOnceContextSet(applicationContextProvider, new InterfaceC13254te0(this) { // from class: Pa

            /* renamed from: b */
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource f11661b;

            {
                this.f11661b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                A02 baseStaticDeviceInfo_delegate$lambda$2;
                String appVersion;
                long cachedDiskSpace_delegate$lambda$5;
                long totalMemory;
                String installerPackageName;
                switch (i2) {
                    case 0:
                        baseStaticDeviceInfo_delegate$lambda$2 = AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$2(this.f11661b);
                        return baseStaticDeviceInfo_delegate$lambda$2;
                    case 1:
                        appVersion = this.f11661b.getAppVersion();
                        return appVersion;
                    case 2:
                        cachedDiskSpace_delegate$lambda$5 = AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$5(this.f11661b);
                        return Long.valueOf(cachedDiskSpace_delegate$lambda$5);
                    case 3:
                        totalMemory = this.f11661b.getTotalMemory();
                        return Long.valueOf(totalMemory);
                    default:
                        installerPackageName = this.f11661b.getInstallerPackageName();
                        return installerPackageName;
                }
            }
        });
        final int i3 = 2;
        this.cachedDiskSpace = ApplicationContextProviderKt.lazyOnceContextSet(applicationContextProvider, new InterfaceC13254te0(this) { // from class: Pa

            /* renamed from: b */
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource f11661b;

            {
                this.f11661b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                A02 baseStaticDeviceInfo_delegate$lambda$2;
                String appVersion;
                long cachedDiskSpace_delegate$lambda$5;
                long totalMemory;
                String installerPackageName;
                switch (i3) {
                    case 0:
                        baseStaticDeviceInfo_delegate$lambda$2 = AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$2(this.f11661b);
                        return baseStaticDeviceInfo_delegate$lambda$2;
                    case 1:
                        appVersion = this.f11661b.getAppVersion();
                        return appVersion;
                    case 2:
                        cachedDiskSpace_delegate$lambda$5 = AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$5(this.f11661b);
                        return Long.valueOf(cachedDiskSpace_delegate$lambda$5);
                    case 3:
                        totalMemory = this.f11661b.getTotalMemory();
                        return Long.valueOf(totalMemory);
                    default:
                        installerPackageName = this.f11661b.getInstallerPackageName();
                        return installerPackageName;
                }
            }
        });
        final int i4 = 3;
        this.cachedRamMemory = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: Pa

            /* renamed from: b */
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource f11661b;

            {
                this.f11661b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                A02 baseStaticDeviceInfo_delegate$lambda$2;
                String appVersion;
                long cachedDiskSpace_delegate$lambda$5;
                long totalMemory;
                String installerPackageName;
                switch (i4) {
                    case 0:
                        baseStaticDeviceInfo_delegate$lambda$2 = AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$2(this.f11661b);
                        return baseStaticDeviceInfo_delegate$lambda$2;
                    case 1:
                        appVersion = this.f11661b.getAppVersion();
                        return appVersion;
                    case 2:
                        cachedDiskSpace_delegate$lambda$5 = AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$5(this.f11661b);
                        return Long.valueOf(cachedDiskSpace_delegate$lambda$5);
                    case 3:
                        totalMemory = this.f11661b.getTotalMemory();
                        return Long.valueOf(totalMemory);
                    default:
                        installerPackageName = this.f11661b.getInstallerPackageName();
                        return installerPackageName;
                }
            }
        });
        final int i5 = 4;
        this.cachedInstaller = ApplicationContextProviderKt.lazyOnceContextSet(applicationContextProvider, new InterfaceC13254te0(this) { // from class: Pa

            /* renamed from: b */
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource f11661b;

            {
                this.f11661b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                A02 baseStaticDeviceInfo_delegate$lambda$2;
                String appVersion;
                long cachedDiskSpace_delegate$lambda$5;
                long totalMemory;
                String installerPackageName;
                switch (i5) {
                    case 0:
                        baseStaticDeviceInfo_delegate$lambda$2 = AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$2(this.f11661b);
                        return baseStaticDeviceInfo_delegate$lambda$2;
                    case 1:
                        appVersion = this.f11661b.getAppVersion();
                        return appVersion;
                    case 2:
                        cachedDiskSpace_delegate$lambda$5 = AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$5(this.f11661b);
                        return Long.valueOf(cachedDiskSpace_delegate$lambda$5);
                    case 3:
                        totalMemory = this.f11661b.getTotalMemory();
                        return Long.valueOf(totalMemory);
                    default:
                        installerPackageName = this.f11661b.getInstallerPackageName();
                        return installerPackageName;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A02 baseStaticDeviceInfo_delegate$lambda$2(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource) {
        C13811x02 m32D = A02.m32D();
        AbstractC10379bz0.m10864p(m32D, "newBuilder(...)");
        String appName = androidStaticDeviceInfoDataSource.getAppName();
        AbstractC10379bz0.m10865q(appName, "value");
        m32D.m35565i(appName);
        String bundleVersion = androidStaticDeviceInfoDataSource.getBundleVersion();
        AbstractC10379bz0.m10865q(bundleVersion, "value");
        m32D.m35566j(bundleVersion);
        m32D.m35564h(androidStaticDeviceInfoDataSource.isAppDebuggable());
        m32D.m35574r(androidStaticDeviceInfoDataSource.isRooted());
        String osVersion = androidStaticDeviceInfoDataSource.getOsVersion();
        AbstractC10379bz0.m10865q(osVersion, "value");
        m32D.m35573q(osVersion);
        String manufacturer = androidStaticDeviceInfoDataSource.getManufacturer();
        AbstractC10379bz0.m10865q(manufacturer, "value");
        m32D.m35569m(manufacturer);
        String model = androidStaticDeviceInfoDataSource.getModel();
        AbstractC10379bz0.m10865q(model, "value");
        m32D.m35570n(model);
        String webViewUserAgent = androidStaticDeviceInfoDataSource.getWebViewUserAgent();
        AbstractC10379bz0.m10865q(webViewUserAgent, "value");
        m32D.m35582z(webViewUserAgent);
        m32D.m35575s(androidStaticDeviceInfoDataSource.getScreenDensity());
        m32D.m35578v(androidStaticDeviceInfoDataSource.getScreenWidth());
        m32D.m35576t(androidStaticDeviceInfoDataSource.getScreenHeight());
        m32D.m35577u(androidStaticDeviceInfoDataSource.getScreenLayout());
        AbstractC10379bz0.m10864p(m32D.m35562f(), "getStoresList(...)");
        List stores$default = getStores$default(androidStaticDeviceInfoDataSource, null, 1, null);
        AbstractC10379bz0.m10865q(stores$default, AdaptyCustomAssetTypeAdapterFactory.VALUES);
        m32D.m35559c(stores$default);
        m32D.m35579w(androidStaticDeviceInfoDataSource.getTotalDiskSpace());
        Context applicationContext = androidStaticDeviceInfoDataSource.contextProvider.getApplicationContext();
        m32D.m35580x(androidStaticDeviceInfoDataSource.getTotalSpaceBytes(applicationContext != null ? GetExternalStorageDirKt.getExternalStorageDir(applicationContext) : null));
        AbstractC10379bz0.m10864p(m32D.m35561e(), "getKeyboardLanguagesList(...)");
        List<String> keyboardLanguages = androidStaticDeviceInfoDataSource.getKeyboardLanguages();
        AbstractC10379bz0.m10865q(keyboardLanguages, AdaptyCustomAssetTypeAdapterFactory.VALUES);
        m32D.m35558b(keyboardLanguages);
        m32D.m35581y(androidStaticDeviceInfoDataSource.getTotalRamMemory());
        String cPUModel = androidStaticDeviceInfoDataSource.getCPUModel();
        AbstractC10379bz0.m10865q(cPUModel, "value");
        m32D.m35568l(cPUModel);
        m32D.m35567k(androidStaticDeviceInfoDataSource.getCPUCount());
        C13648w02 fetchAndroidStaticDeviceInfo = androidStaticDeviceInfoDataSource.fetchAndroidStaticDeviceInfo();
        AbstractC10379bz0.m10865q(fetchAndroidStaticDeviceInfo, "value");
        m32D.m35563g(fetchAndroidStaticDeviceInfo);
        m32D.m35572p(MadeWithUnityDetector.isMadeWithUnity());
        AbstractC3086e build = m32D.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (A02) build;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long cachedDiskSpace_delegate$lambda$5(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource) {
        Context applicationContext = androidStaticDeviceInfoDataSource.contextProvider.getApplicationContext();
        return androidStaticDeviceInfoDataSource.getTotalSpace(applicationContext != null ? GetExternalStorageDirKt.getExternalStorageDir(applicationContext) : null);
    }

    private final C13648w02 fetchAndroidStaticDeviceInfo() {
        C13485v02 m35296z = C13648w02.m35296z();
        AbstractC10379bz0.m10864p(m35296z, "newBuilder(...)");
        m35296z.m35025c(getApiLevel());
        m35296z.m35044v(getVersionCode());
        String fingerprint = getFingerprint();
        AbstractC10379bz0.m10865q(fingerprint, "value");
        m35296z.m35024b(fingerprint);
        String installSource = getInstallSource();
        AbstractC10379bz0.m10865q(installSource, "value");
        m35296z.m35027e(installSource);
        String certificateFingerprint = getCertificateFingerprint();
        AbstractC10379bz0.m10865q(certificateFingerprint, "value");
        m35296z.m35026d(certificateFingerprint);
        String board = getBoard();
        AbstractC10379bz0.m10865q(board, "value");
        m35296z.m35028f(board);
        String brand = getBrand();
        AbstractC10379bz0.m10865q(brand, "value");
        m35296z.m35030h(brand);
        String device = getDevice();
        AbstractC10379bz0.m10865q(device, "value");
        m35296z.m35031i(device);
        String display = getDisplay();
        AbstractC10379bz0.m10865q(display, "value");
        m35296z.m35032j(display);
        String fingerprint2 = getFingerprint();
        AbstractC10379bz0.m10865q(fingerprint2, "value");
        m35296z.m35033k(fingerprint2);
        String hardware = getHardware();
        AbstractC10379bz0.m10865q(hardware, "value");
        m35296z.m35034l(hardware);
        String host = getHost();
        AbstractC10379bz0.m10865q(host, "value");
        m35296z.m35035m(host);
        String bootloader = getBootloader();
        AbstractC10379bz0.m10865q(bootloader, "value");
        m35296z.m35029g(bootloader);
        String product = getProduct();
        AbstractC10379bz0.m10865q(product, "value");
        m35296z.m35037o(product);
        m35296z.m35039q(getExtensionVersion());
        String buildId = getBuildId();
        if (buildId != null) {
            m35296z.m35036n(buildId);
        }
        m35296z.m35041s(getPhoneType());
        String simOperator = getSimOperator();
        AbstractC10379bz0.m10865q(simOperator, "value");
        m35296z.m35042t(simOperator);
        m35296z.m35040r(getJvmMaxMemory());
        Context applicationContext = this.contextProvider.getApplicationContext();
        m35296z.m35043u(getTotalSpace(applicationContext != null ? applicationContext.getFilesDir() : null));
        int screenDensity = getScreenDensity();
        Integer valueOf = screenDensity > 0 ? Integer.valueOf(screenDensity) : null;
        if (valueOf != null) {
            m35296z.m35038p(valueOf.intValue());
        }
        AbstractC3086e build = m35296z.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C13648w02) build;
    }

    private final int getApiLevel() {
        return Build.VERSION.SDK_INT;
    }

    private final long getAppStartTime() {
        return SdkProperties.getInitializationTimeEpoch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAppVersion() {
        String packageName;
        Context applicationContext;
        PackageManager packageManager;
        Context applicationContext2 = this.contextProvider.getApplicationContext();
        if (applicationContext2 != null && (packageName = applicationContext2.getPackageName()) != null && (applicationContext = this.contextProvider.getApplicationContext()) != null && (packageManager = applicationContext.getPackageManager()) != null) {
            try {
                String str = packageManager.getPackageInfo(packageName, 0).versionName == null ? APP_VERSION_FAKE : packageManager.getPackageInfo(packageName, 0).versionName;
                AbstractC10379bz0.m10862n(str);
                return str;
            } catch (PackageManager.NameNotFoundException e) {
                this.logger.error("Error getting package info", e);
            }
        }
        return "";
    }

    private final A02 getBaseStaticDeviceInfo() {
        return (A02) this.baseStaticDeviceInfo.getValue();
    }

    private final long getCPUCount() {
        return Runtime.getRuntime().availableProcessors();
    }

    private final String getCPUModel() {
        String str;
        if (Build.VERSION.SDK_INT >= 31) {
            str = Build.SOC_MODEL;
            AbstractC10379bz0.m10862n(str);
            return str;
        }
        try {
            return (String) AbstractC8207tz.m34804Z0(F70.m2105v0(new File("/proc/cpuinfo")));
        } catch (FileNotFoundException e) {
            this.logger.error("Error reading CPU model", e);
            return "";
        }
    }

    private final String getCachedAppVersion() {
        return (String) this.cachedAppVersion.getValue();
    }

    private final long getCachedDiskSpace() {
        return ((Number) this.cachedDiskSpace.getValue()).longValue();
    }

    private final String getCachedInstaller() {
        return (String) this.cachedInstaller.getValue();
    }

    private final long getCachedRamMemory() {
        return ((Number) this.cachedRamMemory.getValue()).longValue();
    }

    @InterfaceC7607lR
    @SuppressLint({"PackageManagerGetSignatures"})
    private final String getCertificateFingerprint() {
        PackageManager packageManager;
        Context applicationContext;
        String packageName;
        Context applicationContext2 = this.contextProvider.getApplicationContext();
        if (applicationContext2 != null && (packageManager = applicationContext2.getPackageManager()) != null && (applicationContext = this.contextProvider.getApplicationContext()) != null && (packageName = applicationContext.getPackageName()) != null) {
            try {
                Signature[] signatureArr = packageManager.getPackageInfo(packageName, 64).signatures;
                if (signatureArr != null) {
                    if (!(signatureArr.length == 0)) {
                        Certificate generateCertificate = CertificateFactory.getInstance(CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()));
                        AbstractC10379bz0.m10863o(generateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                        String hexString = Utilities.toHexString(MessageDigest.getInstance(ALGORITHM_SHA1).digest(((X509Certificate) generateCertificate).getEncoded()));
                        AbstractC10379bz0.m10864p(hexString, "toHexString(...)");
                        return hexString;
                    }
                }
            } catch (Exception e) {
                this.logger.error("Exception when signing certificate fingerprint", e);
            }
        }
        return "";
    }

    private final float getDisplayMetricDensity() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context applicationContext = this.contextProvider.getApplicationContext();
        return (applicationContext == null || (resources = applicationContext.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : displayMetrics.density;
    }

    private final int getExtensionVersion() {
        int extensionVersion;
        if (Build.VERSION.SDK_INT < 30) {
            return -1;
        }
        extensionVersion = SdkExtensions.getExtensionVersion(30);
        return extensionVersion;
    }

    private final String getFingerprint() {
        String str = Build.FINGERPRINT;
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getGPUModel(p000.InterfaceC8489yF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getGPUModel$1
            if (r0 == 0) goto L13
            r0 = r5
            com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getGPUModel$1 r0 = (com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getGPUModel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getGPUModel$1 r0 = new com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getGPUModel$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            com.unity3d.ads.core.data.datasource.ByteStringDataSource r5 = r4.glInfoStore
            r0.label = r3
            java.lang.Object r5 = r5.get(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            com.unity3d.ads.datastore.ByteStringStoreOuterClass$ByteStringStore r5 = (com.unity3d.ads.datastore.ByteStringStoreOuterClass.ByteStringStore) r5
            us r5 = r5.getData()
            java.nio.charset.Charset r0 = p000.AbstractC6595fw.f45310a
            java.lang.String r5 = r5.m35002s(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource.getGPUModel(yF):java.lang.Object");
    }

    private final String getGameId() {
        String gameId = ClientProperties.getGameId();
        return gameId == null ? "" : gameId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @InterfaceC7607lR
    public final String getInstallerPackageName() {
        PackageManager packageManager;
        Context applicationContext;
        String packageName;
        String installerPackageName;
        Context applicationContext2 = this.contextProvider.getApplicationContext();
        return (applicationContext2 == null || (packageManager = applicationContext2.getPackageManager()) == null || (applicationContext = this.contextProvider.getApplicationContext()) == null || (packageName = applicationContext.getPackageName()) == null || (installerPackageName = packageManager.getInstallerPackageName(packageName)) == null) ? "" : installerPackageName;
    }

    private final long getJvmMaxMemory() {
        return Runtime.getRuntime().maxMemory();
    }

    private final List<String> getKeyboardLanguages() {
        C12994s00 c12994s00 = C12994s00.f56619a;
        try {
            Context applicationContext = this.contextProvider.getApplicationContext();
            Object systemService = applicationContext != null ? applicationContext.getSystemService("input_method") : null;
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager == null) {
                return c12994s00;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            List<InputMethodInfo> inputMethodList = inputMethodManager.getInputMethodList();
            AbstractC10379bz0.m10864p(inputMethodList, "getInputMethodList(...)");
            Iterator<T> it = inputMethodList.iterator();
            while (it.hasNext()) {
                List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList((InputMethodInfo) it.next(), true);
                AbstractC10379bz0.m10862n(enabledInputMethodSubtypeList);
                Iterator<T> it2 = enabledInputMethodSubtypeList.iterator();
                while (it2.hasNext()) {
                    String locale = ((InputMethodSubtype) it2.next()).getLocale();
                    AbstractC10379bz0.m10864p(locale, "getLocale(...)");
                    if (locale.length() > 0) {
                        linkedHashSet.add(locale);
                    }
                }
            }
            return AbstractC8207tz.m34825u1(linkedHashSet);
        } catch (Exception e) {
            this.logger.error("Error getting keyboard languages", e);
            return c12994s00;
        }
    }

    private final long getMemoryInfo(Device.MemoryInfoType infoType) {
        int i = WhenMappings.$EnumSwitchMapping$0[infoType.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
        }
        String str = null;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
            for (int i3 = 0; i3 < i2; i3++) {
                try {
                    str = randomAccessFile.readLine();
                } finally {
                }
            }
            randomAccessFile.close();
        } catch (FileNotFoundException e) {
            this.logger.error("Error reading memory info", e);
        }
        return GetMemoryValueFromStringKt.getMemoryValueFromString(str);
    }

    @TargetApi(21)
    private final ArrayList<String> getNewAbiList() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArr = Build.SUPPORTED_ABIS;
        arrayList.addAll(Uv2.m7484S(Arrays.copyOf(strArr, strArr.length)));
        return arrayList;
    }

    private final List<String> getOldAbiList() {
        ArrayList arrayList = new ArrayList();
        String str = Build.CPU_ABI;
        AbstractC10379bz0.m10864p(str, "CPU_ABI");
        arrayList.add(str);
        String str2 = Build.CPU_ABI2;
        AbstractC10379bz0.m10864p(str2, "CPU_ABI2");
        arrayList.add(str2);
        return arrayList;
    }

    private final String getOpenAdvertisingTrackingId() {
        String openAdvertisingTrackingId = OpenAdvertisingId.getOpenAdvertisingTrackingId();
        return openAdvertisingTrackingId == null ? "" : openAdvertisingTrackingId;
    }

    private final int getPhoneType() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("phone") : null;
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager == null) {
            return 0;
        }
        return telephonyManager.getPhoneType();
    }

    private final String getPlatform() {
        return "android";
    }

    private final int getScreenDensity() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null || (resources = applicationContext.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.densityDpi;
    }

    private final int getScreenHeight() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null || (resources = applicationContext.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.heightPixels;
    }

    private final int getScreenLayout() {
        Resources resources;
        Configuration configuration;
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null || (resources = applicationContext.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return -1;
        }
        return configuration.screenLayout;
    }

    private final int getScreenWidth() {
        Resources resources;
        DisplayMetrics displayMetrics;
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null || (resources = applicationContext.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.widthPixels;
    }

    private final String getSimOperator() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("phone") : null;
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager == null) {
            return "";
        }
        String simOperator = telephonyManager.getSimOperator();
        AbstractC10379bz0.m10864p(simOperator, "getSimOperator(...)");
        return simOperator;
    }

    private final List<String> getStores(List<String> additionalStores) {
        return this.storeDataSource.fetchStores(additionalStores);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getStores$default(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = C12994s00.f56619a;
        }
        return androidStaticDeviceInfoDataSource.getStores(list);
    }

    private final long getTotalSpaceBytes(File file) {
        if (file == null || !file.exists()) {
            return -1L;
        }
        return file.getTotalSpace();
    }

    private final int getVersionCode() {
        return 42200;
    }

    private final String getVersionName() {
        return "4.22.0";
    }

    private final String getWebViewUserAgent() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        if (applicationContext == null) {
            return "";
        }
        try {
            String defaultUserAgent = WebSettings.getDefaultUserAgent(applicationContext);
            AbstractC10379bz0.m10862n(defaultUserAgent);
            return defaultUserAgent;
        } catch (Exception e) {
            this.logger.error("Exception getting webview user agent", e);
            return "";
        }
    }

    private final boolean isAppDebuggable() {
        PackageManager packageManager;
        Context applicationContext;
        String packageName;
        Context applicationContext2 = this.contextProvider.getApplicationContext();
        boolean z = false;
        if (applicationContext2 == null || (packageManager = applicationContext2.getPackageManager()) == null || (applicationContext = this.contextProvider.getApplicationContext()) == null || (packageName = applicationContext.getPackageName()) == null) {
            return false;
        }
        boolean z2 = true;
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 0);
            AbstractC10379bz0.m10864p(applicationInfo, "getApplicationInfo(...)");
            int i = applicationInfo.flags & 2;
            applicationInfo.flags = i;
            if (i == 0) {
                z2 = false;
            }
        } catch (PackageManager.NameNotFoundException e) {
            this.logger.error("Could not find name", e);
            z2 = false;
            z = true;
        }
        if (z) {
            try {
                C6732i1 m33297y = AbstractC12586pY0.m33297y(packageManager.getPackageInfo(packageName, 64).signatures);
                while (m33297y.hasNext()) {
                    Certificate generateCertificate = CertificateFactory.getInstance(CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(((Signature) m33297y.next()).toByteArray()));
                    AbstractC10379bz0.m10863o(generateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    z2 = AbstractC10379bz0.m10859k(((X509Certificate) generateCertificate).getSubjectX500Principal(), this.DEBUG_CERT);
                    if (z2) {
                        break;
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                this.logger.error("Could not find name", e2);
            } catch (CertificateException e3) {
                this.logger.error("Certificate exception", e3);
            }
        }
        return z2;
    }

    private final boolean isHardwareAccelerated(MediaCodecInfo codecInfo, String mimeType) {
        return getApiLevel() >= 29 ? isHardwareAcceleratedV29(codecInfo) : !isSoftwareOnly(codecInfo, mimeType);
    }

    @TargetApi(29)
    private final boolean isHardwareAcceleratedV29(MediaCodecInfo codecInfo) {
        boolean isHardwareAccelerated;
        isHardwareAccelerated = codecInfo.isHardwareAccelerated();
        return isHardwareAccelerated;
    }

    private final boolean isRooted() {
        try {
            return searchPathForBinary(BINARY_SU);
        } catch (Exception e) {
            this.logger.error("Rooted check failed", e);
            return false;
        }
    }

    private final boolean isSoftwareOnly(MediaCodecInfo codecInfo, String mimeType) {
        if (getApiLevel() >= 29) {
            return isSoftwareOnlyV29(codecInfo);
        }
        String name = codecInfo.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        String lowerCase = name.toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        if (!E12.m1735v0(lowerCase, "arc.", false)) {
            if (E12.m1735v0(lowerCase, "omx.google.", false) || E12.m1735v0(lowerCase, "omx.ffmpeg.", false)) {
                return true;
            }
            if ((E12.m1735v0(lowerCase, "omx.sec.", false) && AbstractC13814x12.m35631y0(lowerCase, ".sw.", false)) || lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") || E12.m1735v0(lowerCase, "c2.android.", false) || E12.m1735v0(lowerCase, "c2.google.", false)) {
                return true;
            }
            if (!E12.m1735v0(lowerCase, "omx.", false) && !E12.m1735v0(lowerCase, "c2.", false)) {
                return true;
            }
        }
        return false;
    }

    @TargetApi(29)
    private final boolean isSoftwareOnlyV29(MediaCodecInfo codecInfo) {
        boolean isSoftwareOnly;
        isSoftwareOnly = codecInfo.isSoftwareOnly();
        return isSoftwareOnly;
    }

    private final boolean isTestMode() {
        return SdkProperties.isTestMode();
    }

    private final boolean searchPathForBinary(String binary) {
        List list;
        Collection collection;
        File[] listFiles;
        String str = System.getenv(ENVIRONMENT_VARIABLE_PATH);
        if (str != null) {
            Pattern compile = Pattern.compile(":");
            AbstractC10379bz0.m10864p(compile, "compile(...)");
            AbstractC13814x12.m35610V0(0);
            Matcher matcher = compile.matcher(str);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int i = 0;
                do {
                    arrayList.add(str.subSequence(i, matcher.start()).toString());
                    i = matcher.end();
                } while (matcher.find());
                arrayList.add(str.subSequence(i, str.length()).toString());
                list = arrayList;
            } else {
                list = Uv2.m7483R(str.toString());
            }
            if (!list.isEmpty()) {
                ListIterator listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        collection = AbstractC8207tz.m34820p1(list, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            collection = C12994s00.f56619a;
            String[] strArr = (String[]) collection.toArray(new String[0]);
            if (strArr != null) {
                for (String str2 : strArr) {
                    File file = new File(str2);
                    if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                        C6732i1 m33297y = AbstractC12586pY0.m33297y(listFiles);
                        while (m33297y.hasNext()) {
                            if (AbstractC10379bz0.m10859k(((File) m33297y.next()).getName(), binary)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private final List<MediaCodecInfo> selectAllDecodeCodecs(String mimeType) {
        ArrayList arrayList = new ArrayList();
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (!codecInfoAt.isEncoder()) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    if (E12.m1726m0(str, mimeType, true) && isHardwareAccelerated(codecInfoAt, mimeType)) {
                        arrayList.add(codecInfoAt);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0064, code lost:
    
        if (r10.m31419e(r1) == r2) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d A[Catch: all -> 0x007b, TryCatch #1 {all -> 0x007b, blocks: (B:31:0x0067, B:34:0x006d, B:36:0x0075, B:37:0x0080), top: B:30:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource] */
    /* JADX WARN: Type inference failed for: r9v13, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v9, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetch(java.util.List<java.lang.String> r9, p000.InterfaceC8489yF r10) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource.fetch(java.util.List, yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public A02 fetchCached() {
        A02 a02 = this.enrichedStaticDeviceInfo;
        return a02 == null ? getBaseStaticDeviceInfo() : a02;
    }

    public final String getAdvertisingTrackingId() {
        String advertisingTrackingId = AdvertisingId.getAdvertisingTrackingId();
        return advertisingTrackingId == null ? "" : advertisingTrackingId;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getAnalyticsUserId() {
        return this.analyticsDataSource.getUserId();
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getAppName() {
        String packageName;
        Context applicationContext = this.contextProvider.getApplicationContext();
        return (applicationContext == null || (packageName = applicationContext.getPackageName()) == null) ? "" : packageName;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public Object getAuid(InterfaceC8489yF interfaceC8489yF) {
        String string = AndroidPreferences.getString("supersonic_shared_preferen", "auid");
        if (string == null) {
            return null;
        }
        return string;
    }

    public final String getBoard() {
        String str = Build.BOARD;
        return str == null ? "" : str;
    }

    public final String getBootloader() {
        String str = Build.BOOTLOADER;
        return str == null ? "" : str;
    }

    public final String getBrand() {
        String str = Build.BRAND;
        return str == null ? "" : str;
    }

    public final String getBuildId() {
        return Build.ID;
    }

    public final String getBuildVersionIncremental() {
        return Build.VERSION.INCREMENTAL;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getBundleVersion() {
        return getCachedAppVersion();
    }

    public final String getDevice() {
        String str = Build.DEVICE;
        return str == null ? "" : str;
    }

    public final String getDisplay() {
        String str = Build.DISPLAY;
        return str == null ? "" : str;
    }

    public final String getHardware() {
        String str = Build.HARDWARE;
        return str == null ? "" : str;
    }

    public final String getHost() {
        String str = Build.HOST;
        return str == null ? "" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055 A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:12:0x0050, B:18:0x0055, B:20:0x005b, B:21:0x006e), top: B:11:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getIdfi(p000.InterfaceC8489yF r7) {
        /*
            r6 = this;
            java.lang.String r0 = "unityads-idfi"
            java.lang.String r1 = "unityads-installinfo"
            boolean r2 = r7 instanceof com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getIdfi$1
            if (r2 == 0) goto L17
            r2 = r7
            com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getIdfi$1 r2 = (com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getIdfi$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getIdfi$1 r2 = new com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getIdfi$1
            r2.<init>(r6, r7)
        L1c:
            java.lang.Object r7 = r2.result
            TG r3 = p000.EnumC1281TG.f14601a
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L37
            if (r4 != r5) goto L2f
            java.lang.Object r2 = r2.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4f
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L37:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.String r7 = r6.cachedIdfi
            if (r7 == 0) goto L3f
            return r7
        L3f:
            kotlinx.coroutines.sync.Mutex r7 = r6.idfiMutex
            r2.L$0 = r7
            r2.label = r5
            j41 r7 = (p000.C11537j41) r7
            java.lang.Object r2 = r7.m31419e(r2)
            if (r2 != r3) goto L4e
            return r3
        L4e:
            r2 = r7
        L4f:
            r7 = 0
            java.lang.String r3 = r6.cachedIdfi     // Catch: java.lang.Throwable -> L6c
            if (r3 == 0) goto L55
            goto L70
        L55:
            java.lang.String r3 = com.unity3d.services.core.preferences.AndroidPreferences.getString(r1, r0)     // Catch: java.lang.Throwable -> L6c
            if (r3 != 0) goto L6e
            java.util.UUID r3 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L6c
            com.unity3d.services.core.preferences.AndroidPreferences.setString(r1, r0, r3)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = "also(...)"
            p000.AbstractC10379bz0.m10864p(r3, r0)     // Catch: java.lang.Throwable -> L6c
            goto L6e
        L6c:
            r0 = move-exception
            goto L76
        L6e:
            r6.cachedIdfi = r3     // Catch: java.lang.Throwable -> L6c
        L70:
            j41 r2 = (p000.C11537j41) r2
            r2.m31421g(r7)
            return r3
        L76:
            j41 r2 = (p000.C11537j41) r2
            r2.m31421g(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource.getIdfi(yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getInstallSource() {
        return getCachedInstaller();
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getManufacturer() {
        String str = Build.MANUFACTURER;
        return str == null ? "" : str;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getModel() {
        String str = Build.MODEL;
        return str == null ? "" : str;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public String getOsVersion() {
        String str = Build.VERSION.RELEASE;
        return str == null ? "" : str;
    }

    public final String getProduct() {
        String str = Build.PRODUCT;
        return str == null ? "" : str;
    }

    public final List<Sensor> getSensorList() {
        Context applicationContext = this.contextProvider.getApplicationContext();
        Object systemService = applicationContext != null ? applicationContext.getSystemService("sensor") : null;
        SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        if (sensorManager == null) {
            return C12994s00.f56619a;
        }
        List<Sensor> sensorList = sensorManager.getSensorList(-1);
        AbstractC10379bz0.m10864p(sensorList, "getSensorList(...)");
        return sensorList;
    }

    public final List<String> getSupportedAbis() {
        return getApiLevel() < 21 ? getOldAbiList() : getNewAbiList();
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public long getSystemBootTime() {
        return (System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public long getTotalDiskSpace() {
        return getCachedDiskSpace();
    }

    public final long getTotalMemory() {
        return getMemoryInfo(Device.MemoryInfoType.TOTAL_MEMORY);
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public long getTotalRamMemory() {
        return getCachedRamMemory();
    }

    public final long getTotalSpace(File file) {
        if (file == null || !file.exists()) {
            return -1L;
        }
        return C10987fk0.m29576l0(file.getTotalSpace() / 1024);
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public Object getUnityBuildGuid(InterfaceC8489yF interfaceC8489yF) {
        return this.unityBootConfigDataSource.getValue("build-guid");
    }

    public final boolean hasX264Decoder() {
        return !selectAllDecodeCodecs("video/avc").isEmpty();
    }

    public final boolean hasX265Decoder() {
        return !selectAllDecodeCodecs("video/hevc").isEmpty();
    }

    public final boolean isLimitOpenAdTrackingEnabled() {
        return OpenAdvertisingId.getLimitedOpenAdTracking();
    }
}
