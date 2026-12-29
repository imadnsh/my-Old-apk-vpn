package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.adapty.internal.utils.HashingHelper;
import com.google.android.gms.ads.MobileAds;
import com.ironsource.C5126m4;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.events.RedirectEvent;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class BrandSafetyUtils {

    /* renamed from: A */
    private static final int f38754A = 26;

    /* renamed from: B */
    private static final float f38755B = 0.2f;

    /* renamed from: C */
    private static final float f38756C = 0.2f;

    /* renamed from: D */
    private static final float f38757D = 0.2f;

    /* renamed from: E */
    private static final float f38758E = 0.2f;

    /* renamed from: L */
    private static int f38765L = 0;

    /* renamed from: M */
    private static int f38766M = 0;

    /* renamed from: a */
    public static final String f38767a = ".jpg";

    /* renamed from: b */
    static final String f38768b = ".txt";

    /* renamed from: c */
    static final String f38769c = "unknown";

    /* renamed from: d */
    static final String f38770d = "com.appsaholic";

    /* renamed from: e */
    static final int f38771e = 1000;

    /* renamed from: f */
    static final int f38772f = 500;

    /* renamed from: g */
    public static final int f38773g = 86400000;

    /* renamed from: h */
    public static final int f38774h = 20000;

    /* renamed from: i */
    public static final int f38775i = 5000;

    /* renamed from: j */
    public static final String f38776j = "INTER";

    /* renamed from: k */
    public static final String f38777k = "REWARDED";

    /* renamed from: l */
    public static final String f38778l = "APPOPEN";

    /* renamed from: m */
    public static final String f38779m = "BANNER";

    /* renamed from: n */
    public static final String f38780n = "LEADER";

    /* renamed from: o */
    public static final String f38781o = "MREC";

    /* renamed from: p */
    public static final String f38782p = "NATIVE";

    /* renamed from: q */
    private static final String f38783q = "BrandSafetyUtils";

    /* renamed from: s */
    private static final Set<String> f38785s;

    /* renamed from: t */
    private static final Set<String> f38786t;

    /* renamed from: v */
    private static final int f38788v = 100;

    /* renamed from: w */
    private static final int f38789w = 0;

    /* renamed from: x */
    private static final int f38790x = 8947848;

    /* renamed from: y */
    private static final int f38791y = 4473924;

    /* renamed from: z */
    private static final int f38792z = 10;

    /* renamed from: u */
    private static final List<Integer> f38787u = new LinkedList();

    /* renamed from: F */
    private static C5627n f38759F = null;

    /* renamed from: G */
    private static RedirectDetails f38760G = null;

    /* renamed from: H */
    private static final ExecutorService f38761H = Executors.newSingleThreadExecutor();

    /* renamed from: I */
    private static Map<String, C5639z> f38762I = new ConcurrentHashMap();

    /* renamed from: J */
    private static final LimitedConcurrentHashMap<String, WeakReference<WebView>> f38763J = new LimitedConcurrentHashMap<>();

    /* renamed from: K */
    private static final LimitedConcurrentHashMap<String, WeakReference<WebView>> f38764K = new LimitedConcurrentHashMap<>();
    private static final String INTERSTITIAL_ACTIVITIES = "Y29tLnVuaXR5M2QuYWRzLmFuZHJvaWQudmlldy5Vbml0eUFkc0Z1bGxzY3JlZW5BY3Rpdml0eXxjb20udW5pdHkzZC5hZHMuYWR1bml0LkFkVW5pdEFjdGl2aXR5fGNvbS51bml0eTNkLmFkcy5hZHVuaXQuQWRVbml0U29mdHdhcmVBY3Rpdml0eXxjb20udW5pdHkzZC5zZXJ2aWNlcy5hZHMuYWR1bml0LkFkVW5pdEFjdGl2aXR5fGNvbS51bml0eTNkLnNlcnZpY2VzLmFkcy5hZHVuaXQuQWRVbml0U29mdHdhcmVBY3Rpdml0eXxjb20udW5pdHkzZC5hZHMuYWRwbGF5ZXIuRnVsbFNjcmVlbldlYlZpZXdEaXNwbGF5fGNvbS5nb29nbGUuYW5kcm9pZC5nbXMuYWRzLkFkQWN0aXZpdHl8Y29tLmdvb2dsZS5hZHMuQWRBY3Rpdml0eXxjb20udnVuZ2xlLnB1Ymxpc2hlci5GdWxsU2NyZWVuQWRBY3Rpdml0eXxjb20udnVuZ2xlLnB1Ymxpc2hlci5NcmFpZEZ1bGxTY3JlZW5BZEFjdGl2aXR5fGNvbS52dW5nbGUucHVibGlzaGVyLlZpZGVvRnVsbFNjcmVlbkFkQWN0aXZpdHl8Y29tLnZ1bmdsZS5wdWJsaXNoZXIuRmxleFZpZXdBZEFjdGl2aXR5fGNvbS52dW5nbGUud2FycmVuLnVpLlZ1bmdsZUFjdGl2aXR5fGNvbS52dW5nbGUud2FycmVuLnVpLlZ1bmdsZUZsZXhWaWV3QWN0aXZpdHl8Y29tLnZ1bmdsZS5hZHMuaW50ZXJuYWwudWkuVnVuZ2xlQWN0aXZpdHl8Y29tLmFwcGxvdmluLmFkdmlldy5BcHBMb3ZpbkludGVyc3RpdGlhbEFjdGl2aXR5fGNvbS5hcHBsb3Zpbi5hZHZpZXcuQXBwTG92aW5GdWxsc2NyZWVuQWN0aXZpdHl8Y29tLmFwcGxvdmluLmFkdmlldy5BcHBMb3ZpbkZ1bGxzY3JlZW5UaGVtZWRBY3Rpdml0eXxjb20uYXBwbG92aW4uaW1wbC5hZHZpZXcuQXBwTG92aW5PcmllbnRhdGlvbkF3YXJlSW50ZXJzdGl0aWFsQWN0aXZpdHl8Y29tLnN1cGVyc29uaWNhZHMuc2RrLmNvbnRyb2xsZXIuQ29udHJvbGxlckFjdGl2aXR5fGNvbS5zdXBlcnNvbmljYWRzLnNkay5jb250cm9sbGVyLkludGVyc3RpdGlhbEFjdGl2aXR5fGNvbS5pcm9uc291cmNlLnNkay5jb250cm9sbGVyLkNvbnRyb2xsZXJBY3Rpdml0eXxjb20uaXJvbnNvdXJjZS5zZGsuY29udHJvbGxlci5JbnRlcnN0aXRpYWxBY3Rpdml0eXxjb20ubWludGVncmFsLm1zZGsuaW50ZXJzdGl0aWFsLnZpZXcuTVRHSW50ZXJzdGl0aWFsQWN0aXZpdHl8Y29tLm1pbnRlZ3JhbC5tc2RrLnJld2FyZC5wbGF5ZXIuTVRHUmV3YXJkVmlkZW9BY3Rpdml0eXxjb20ubWludGVncmFsLm1zZGsubmV3cmV3YXJkLnBsYXllci5NVEdSZXdhcmRWaWRlb0FjdGl2aXR5fGNvbS5taW50ZWdyYWwubXNkay5pbnRlcmFjdGl2ZWFkcy5hY3Rpdml0eS5JbnRlcmFjdGl2ZVNob3dBY3Rpdml0eXxjb20ubWJyaWRnZS5tc2RrLmludGVyc3RpdGlhbC52aWV3Lk1CSW50ZXJzdGl0aWFsQWN0aXZpdHl8Y29tLm1icmlkZ2UubXNkay5yZXdhcmQucGxheWVyLk1CUmV3YXJkVmlkZW9BY3Rpdml0eXxjb20ubWJyaWRnZS5tc2RrLm5ld3Jld2FyZC5wbGF5ZXIuTUJSZXdhcmRWaWRlb0FjdGl2aXR5fGNvbS5tYnJpZGdlLm1zZGsuaW50ZXJhY3RpdmVhZHMuYWN0aXZpdHkuSW50ZXJhY3RpdmVTaG93QWN0aXZpdHl8Y29tLm1icmlkZ2UubXNkay5hY3Rpdml0eS5NQkNvbW1vbkFjdGl2aXR5fGNvbS5tYnJpZGdlLm1zZGsuY29uZmlnLmFjdGl2aXR5Lk1CUmV3YXJkVmlkZW9BY3Rpdml0eXxjb20ubWJyaWRnZS5tc2RrLm91dC5Mb2FkaW5nQWN0aXZpdHl8Y29tLmZ5YmVyLmlubmVyYWN0aXZlLnNkay5hY3Rpdml0aWVzLklubmVyYWN0aXZlRnVsbHNjcmVlbkFkQWN0aXZpdHl8Y29tLmZpdmVfY29ycC5hZC5BZEFjdGl2aXR5fGNvbS5pbm1vYmkuYWRzLnJlbmRlcmluZy5Jbk1vYmlBZEFjdGl2aXR5fGNvbS5ieXRlZGFuY2Uuc2RrLm9wZW5hZHNkay5hY3Rpdml0eS5UVEZ1bGxTY3JlZW5WaWRlb0FjdGl2aXR5fGNvbS5ieXRlZGFuY2Uuc2RrLm9wZW5hZHNkay5hY3Rpdml0eS5UVEZ1bGxTY3JlZW5FeHByZXNzVmlkZW9BY3Rpdml0eXxjb20uYnl0ZWRhbmNlLnNkay5vcGVuYWRzZGsuYWN0aXZpdHkuVFRSZXdhcmRWaWRlb0FjdGl2aXR5fGNvbS5ieXRlZGFuY2Uuc2RrLm9wZW5hZHNkay5hY3Rpdml0eS5UVFJld2FyZEV4cHJlc3NWaWRlb0FjdGl2aXR5fGNvbS5ieXRlZGFuY2Uuc2RrLm9wZW5hZHNkay5hY3Rpdml0eS5UVEFwcE9wZW5BZEFjdGl2aXR5fGNvbS5ieXRlZGFuY2Uuc2RrLm9wZW5hZHNkay5hY3Rpdml0eS5BZEFjdGl2aXR5fGNvbS5ieXRlZGFuY2Uuc2RrLm9wZW5hZHNkay5hY3Rpdml0eS5UVEFkQWN0aXZpdHl8Y29tLmJ5dGVkYW5jZS5zZGsub3BlbmFkc2RrLmFjdGl2aXR5LlRUSW50ZXJzdGl0aWFsQWN0aXZpdHl8Y29tLmJ5dGVkYW5jZS5zZGsub3BlbmFkc2RrLmFjdGl2aXR5LlRUSW50ZXJzdGl0aWFsRXhwcmVzc0FjdGl2aXR5fGNvbS5ieXRlZGFuY2Uuc2RrLm9wZW5hZHNkay5hY3Rpdml0eS5zaW5nbGUuVFRGdWxsU2NyZWVuVmlkZW9BY3Rpdml0eXxjb20uYnl0ZWRhbmNlLnNkay5vcGVuYWRzZGsuYWN0aXZpdHkuc2luZ2xlLlRURnVsbFNjcmVlbkV4cHJlc3NWaWRlb0FjdGl2aXR5fGNvbS5ieXRlZGFuY2Uuc2RrLm9wZW5hZHNkay5hY3Rpdml0eS5zaW5nbGUuVFRSZXdhcmRWaWRlb0FjdGl2aXR5fGNvbS5ieXRlZGFuY2Uuc2RrLm9wZW5hZHNkay5hY3Rpdml0eS5zaW5nbGUuVFRSZXdhcmRFeHByZXNzVmlkZW9BY3Rpdml0eXxjb20uYnl0ZWRhbmNlLnNkay5vcGVuYWRzZGsuYWN0aXZpdHkuc2luZ2xlLlRUQXBwT3BlbkFkQWN0aXZpdHl8Y29tLmJ5dGVkYW5jZS5zZGsub3BlbmFkc2RrLmFjdGl2aXR5LnNpbmdsZS5UVEFwcE9wZW5BZFRyYW5zQWN0aXZpdHl8Y29tLmJ5dGVkYW5jZS5zZGsub3BlbmFkc2RrLmFjdGl2aXR5LnNpbmdsZS5UVEFkQWN0aXZpdHl8Y29tLnNtYWF0by5zZGsuaW50ZXJzdGl0aWFsLkludGVyc3RpdGlhbEFkQWN0aXZpdHl8Y29tLnNtYWF0by5zZGsuaW50ZXJzdGl0aWFsLnZpZXcuSW50ZXJzdGl0aWFsQWRBY3Rpdml0eXxjb20uc21hYXRvLnNkay5yZXdhcmRlZC53aWRnZXQuUmV3YXJkZWRJbnRlcnN0aXRpYWxBZEFjdGl2aXR5fGNvbS5zbWFhdG8uc2RrLnJld2FyZGVkLnZpZXcuUmV3YXJkZWRJbnRlcnN0aXRpYWxBZEFjdGl2aXR5fGNvbS52ZXJ2ZS5uZy5zZGsuaW50ZXJzdGl0aWFsLmFjdGl2aXR5Lk1yYWlkSW50ZXJzdGl0aWFsQWN0aXZpdHl8Y29tLnZlcnZlLm5nLnNkay5pbnRlcnN0aXRpYWwuYWN0aXZpdHkuVmFzdEludGVyc3RpdGlhbEFjdGl2aXR5fGNvbS52ZXJ2ZS5uZy5zZGsucmV3YXJkZWQuYWN0aXZpdHkuTXJhaWRSZXdhcmRlZEFjdGl2aXR5fGNvbS52ZXJ2ZS5uZy5zZGsucmV3YXJkZWQuYWN0aXZpdHkuVmFzdFJld2FyZGVkQWN0aXZpdHl8Y29tLm1vbG9jby5zZGsueGVub3NzLnNka2RldmtpdC5hbmRyb2lkLmFkcmVuZGVyZXIuaW50ZXJuYWwubXJhaWQuTXJhaWRBY3Rpdml0eXxjb20ubW9sb2NvLnNkay54ZW5vc3Muc2RrZGV2a2l0LmFuZHJvaWQuYWRyZW5kZXJlci5pbnRlcm5hbC5zdGF0aWNyZW5kZXJlci5TdGF0aWNBZEFjdGl2aXR5fGNvbS5tb2xvY28uc2RrLnhlbm9zcy5zZGtkZXZraXQuYW5kcm9pZC5hZHJlbmRlcmVyLmludGVybmFsLnZhc3QuVmFzdEFjdGl2aXR5fGNvbS5tb2xvY28uc2RrLnhlbm9zcy5zZGtkZXZraXQuYW5kcm9pZC5hZHJlbmRlcmVyLmludGVybmFsLnRlbXBsYXRlcy5yZW5kZXJlci5mdWxsc2NyZWVuLkZ1bGxzY3JlZW5XZWJ2aWV3QWN0aXZpdHl8Y29tLmV4cGxvcmVzdGFjay5pYWIubXJhaWQuTXJhaWRBY3Rpdml0eXxjb20uZXhwbG9yZXN0YWNrLmlhYi52YXN0LmFjdGl2aXR5LlZhc3RBY3Rpdml0eXxpby5iaWRtYWNoaW5lLnJlbmRlcmluZy5hZC5mdWxsc2NyZWVuLkZ1bGxTY3JlZW5BY3Rpdml0eXxpby5iaWRtYWNoaW5lLmlhYi52YXN0LmFjdGl2aXR5LlZhc3RBY3Rpdml0eXxuZXQucHVibmF0aXZlLmxpdGUuc2RrLmludGVyc3RpdGlhbC5hY3Rpdml0eS5NcmFpZEludGVyc3RpdGlhbEFjdGl2aXR5fG5ldC5wdWJuYXRpdmUubGl0ZS5zZGsuaW50ZXJzdGl0aWFsLmFjdGl2aXR5LlZhc3RJbnRlcnN0aXRpYWxBY3Rpdml0eXxuZXQucHVibmF0aXZlLmxpdGUuc2RrLnJld2FyZGVkLmFjdGl2aXR5Lk1yYWlkUmV3YXJkZWRBY3Rpdml0eXxuZXQucHVibmF0aXZlLmxpdGUuc2RrLnJld2FyZGVkLmFjdGl2aXR5LlZhc3RSZXdhcmRlZEFjdGl2aXR5fGNvbS5tb2JpbGVmdXNlLnNkay5Nb2JpbGVGdXNlRnVsbHNjcmVlbkFjdGl2aXR5fGNvbS5jaGFydGJvb3N0LnNkay52aWV3LkNCSW1wcmVzc2lvbkFjdGl2aXR5fGNvbS5jaGFydGJvb3N0LnNkay52aWV3LkZ1bGxzY3JlZW5BZEFjdGl2aXR5fGNvbS5wdWJtYXRpYy5zZGsud2VicmVuZGVyaW5nLm1yYWlkLlBPQlZpZGVvUGxheWVyQWN0aXZpdHl8Y29tLnB1Ym1hdGljLnNkay53ZWJyZW5kZXJpbmcudWkuUE9CRnVsbFNjcmVlbkFjdGl2aXR5fGNvbS5hbWF6b24uYXBzLmFkcy5hY3Rpdml0eS5BcHNJbnRlcnN0aXRpYWxBY3Rpdml0eXxjb20ueWFuZGV4Lm1vYmlsZS5hZHMuY29tbW9uLkFkQWN0aXZpdHk=";

    /* renamed from: r */
    private static final Set<String> f38784r = new HashSet(Arrays.asList(new String(Base64.decode(INTERSTITIAL_ACTIVITIES, 0)).split("\\|")));

    public enum AdType {
        INTERSTITIAL,
        MREC,
        BANNER,
        NATIVE
    }

    public enum ScreenShotOrientation {
        NOT_INITIALIZED,
        PORTRAIT,
        LANDSCAPE
    }

    public enum ScreenshotValidity {
        VALID,
        UNIFORMITY_BLACK,
        UNIFORMITY_VERY_HIGH,
        UNIFORMITY_HIGH,
        UNIFORMITY_GRAY,
        NOT_SUITABLE_FOR_DASHBOARD
    }

    static {
        Logger.m26788d(f38783q, "BrandSafetyUtils initialized with ", f38784r, ",  INTERSTITIAL_ACTIVITIES=", INTERSTITIAL_ACTIVITIES);
        f38785s = new HashSet(Arrays.asList(new String(Base64.decode("Y29tLmlyb25zb3VyY2Uuc2RrLmNvbnRyb2xsZXIuT3BlblVybEFjdGl2aXR5", 0)).split("\\|")));
        Logger.m26788d(f38783q, "BrandSafetyUtils initialized with ", f38785s, ",  INTERNAL_BROWSER_ACTIVITIES=", INTERSTITIAL_ACTIVITIES);
        f38786t = new HashSet();
        f38765L = 0;
        f38766M = 0;
    }

    /* renamed from: a */
    public static void m25374a(String str) {
        f38785s.add(str);
    }

    /* renamed from: a */
    public static BrandSafetyEvent.AdFormatType m25359a(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("ad_format");
            if ("BANNER".equals(string) || f38780n.equals(string)) {
                return BrandSafetyEvent.AdFormatType.BANNER;
            }
            if (f38781o.equals(string)) {
                return BrandSafetyEvent.AdFormatType.MREC;
            }
            if (f38777k.equals(string)) {
                return BrandSafetyEvent.AdFormatType.REWARD;
            }
            if (f38776j.equals(string)) {
                return BrandSafetyEvent.AdFormatType.INTER;
            }
            if (f38778l.equals(string)) {
                return BrandSafetyEvent.AdFormatType.APPOPEN;
            }
            if ("NATIVE".equals(string)) {
                return BrandSafetyEvent.AdFormatType.NATIVE;
            }
            return null;
        }
        return null;
    }

    /* renamed from: a */
    public static BrandSafetyEvent.AdFormatType m25360a(AdType adType) {
        if (adType != null) {
            switch (adType) {
                case INTERSTITIAL:
                    return BrandSafetyEvent.AdFormatType.INTER;
                case BANNER:
                    return BrandSafetyEvent.AdFormatType.BANNER;
                case MREC:
                    return BrandSafetyEvent.AdFormatType.MREC;
                case NATIVE:
                    return BrandSafetyEvent.AdFormatType.NATIVE;
                default:
                    return null;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static AdType m25392b(String str) {
        if (str != null) {
            return m25352a(BrandSafetyEvent.AdFormatType.valueOf(str));
        }
        return null;
    }

    /* renamed from: a */
    public static AdType m25352a(BrandSafetyEvent.AdFormatType adFormatType) {
        if (adFormatType != null) {
            switch (adFormatType) {
                case INTER:
                case REWARD:
                case APPOPEN:
                    return AdType.INTERSTITIAL;
                case BANNER:
                case LEADER:
                    return AdType.BANNER;
                case MREC:
                    return AdType.MREC;
                case NATIVE:
                    return AdType.NATIVE;
                default:
                    return null;
            }
        }
        return null;
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.BrandSafetyUtils$c */
    static class C5544c implements FilenameFilter {
        C5544c() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File dir, String name) {
            return name.endsWith(BrandSafetyUtils.f38767a);
        }
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.BrandSafetyUtils$b */
    static class C5543b implements FilenameFilter {

        /* renamed from: a */
        private String f38850a;

        public C5543b(String str) {
            this.f38850a = null;
            this.f38850a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File dir, String name) {
            return name.contains(this.f38850a);
        }
    }

    public static void detectAdClick(Intent intent, String sdkPackageName) {
        m25370a(intent, sdkPackageName, false);
    }

    /* renamed from: a */
    public static void m25370a(final Intent intent, final String str, final boolean z) {
        if (SafeDK.getInstance() == null || !SafeDK.getInstance().m25143p()) {
            return;
        }
        Logger.m26788d(f38783q, "detect ad click invoked, sdk=", str);
        if (C5672n.m26997c()) {
            f38761H.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.1
                @Override // java.lang.Runnable
                public void run() {
                    BrandSafetyUtils.m25409c(intent, str, z);
                }
            });
        } else {
            m25409c(intent, str, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0399 A[Catch: Throwable -> 0x0599, TryCatch #1 {Throwable -> 0x0599, blocks: (B:3:0x0003, B:7:0x004f, B:9:0x005c, B:11:0x0090, B:13:0x00a3, B:15:0x00a7, B:17:0x00b1, B:19:0x00f1, B:28:0x0128, B:31:0x0134, B:33:0x0143, B:35:0x04d6, B:37:0x04f8, B:40:0x04ff, B:42:0x050d, B:44:0x053e, B:47:0x0543, B:50:0x055b, B:53:0x056d, B:55:0x058b, B:58:0x014b, B:60:0x0160, B:62:0x0166, B:64:0x0174, B:67:0x017b, B:70:0x0198, B:72:0x01b0, B:73:0x01b6, B:75:0x01c0, B:82:0x01de, B:84:0x0249, B:87:0x026c, B:90:0x0288, B:91:0x02d0, B:93:0x02db, B:96:0x02f2, B:98:0x0308, B:100:0x0346, B:103:0x034f, B:106:0x0367, B:109:0x02e4, B:111:0x0294, B:114:0x02b4, B:118:0x037a, B:120:0x0399, B:121:0x03cd, B:123:0x03d3, B:125:0x03db, B:129:0x03f8, B:132:0x0412, B:143:0x043b, B:145:0x0499, B:149:0x04a3, B:151:0x04a8, B:154:0x04b3, B:156:0x04c7, B:164:0x0124, B:165:0x011d, B:166:0x0111, B:167:0x0102, B:168:0x00c3, B:170:0x00e1), top: B:2:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0124 A[Catch: Throwable -> 0x0599, TryCatch #1 {Throwable -> 0x0599, blocks: (B:3:0x0003, B:7:0x004f, B:9:0x005c, B:11:0x0090, B:13:0x00a3, B:15:0x00a7, B:17:0x00b1, B:19:0x00f1, B:28:0x0128, B:31:0x0134, B:33:0x0143, B:35:0x04d6, B:37:0x04f8, B:40:0x04ff, B:42:0x050d, B:44:0x053e, B:47:0x0543, B:50:0x055b, B:53:0x056d, B:55:0x058b, B:58:0x014b, B:60:0x0160, B:62:0x0166, B:64:0x0174, B:67:0x017b, B:70:0x0198, B:72:0x01b0, B:73:0x01b6, B:75:0x01c0, B:82:0x01de, B:84:0x0249, B:87:0x026c, B:90:0x0288, B:91:0x02d0, B:93:0x02db, B:96:0x02f2, B:98:0x0308, B:100:0x0346, B:103:0x034f, B:106:0x0367, B:109:0x02e4, B:111:0x0294, B:114:0x02b4, B:118:0x037a, B:120:0x0399, B:121:0x03cd, B:123:0x03d3, B:125:0x03db, B:129:0x03f8, B:132:0x0412, B:143:0x043b, B:145:0x0499, B:149:0x04a3, B:151:0x04a8, B:154:0x04b3, B:156:0x04c7, B:164:0x0124, B:165:0x011d, B:166:0x0111, B:167:0x0102, B:168:0x00c3, B:170:0x00e1), top: B:2:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x011d A[Catch: Throwable -> 0x0599, TryCatch #1 {Throwable -> 0x0599, blocks: (B:3:0x0003, B:7:0x004f, B:9:0x005c, B:11:0x0090, B:13:0x00a3, B:15:0x00a7, B:17:0x00b1, B:19:0x00f1, B:28:0x0128, B:31:0x0134, B:33:0x0143, B:35:0x04d6, B:37:0x04f8, B:40:0x04ff, B:42:0x050d, B:44:0x053e, B:47:0x0543, B:50:0x055b, B:53:0x056d, B:55:0x058b, B:58:0x014b, B:60:0x0160, B:62:0x0166, B:64:0x0174, B:67:0x017b, B:70:0x0198, B:72:0x01b0, B:73:0x01b6, B:75:0x01c0, B:82:0x01de, B:84:0x0249, B:87:0x026c, B:90:0x0288, B:91:0x02d0, B:93:0x02db, B:96:0x02f2, B:98:0x0308, B:100:0x0346, B:103:0x034f, B:106:0x0367, B:109:0x02e4, B:111:0x0294, B:114:0x02b4, B:118:0x037a, B:120:0x0399, B:121:0x03cd, B:123:0x03d3, B:125:0x03db, B:129:0x03f8, B:132:0x0412, B:143:0x043b, B:145:0x0499, B:149:0x04a3, B:151:0x04a8, B:154:0x04b3, B:156:0x04c7, B:164:0x0124, B:165:0x011d, B:166:0x0111, B:167:0x0102, B:168:0x00c3, B:170:0x00e1), top: B:2:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0111 A[Catch: Throwable -> 0x0599, TryCatch #1 {Throwable -> 0x0599, blocks: (B:3:0x0003, B:7:0x004f, B:9:0x005c, B:11:0x0090, B:13:0x00a3, B:15:0x00a7, B:17:0x00b1, B:19:0x00f1, B:28:0x0128, B:31:0x0134, B:33:0x0143, B:35:0x04d6, B:37:0x04f8, B:40:0x04ff, B:42:0x050d, B:44:0x053e, B:47:0x0543, B:50:0x055b, B:53:0x056d, B:55:0x058b, B:58:0x014b, B:60:0x0160, B:62:0x0166, B:64:0x0174, B:67:0x017b, B:70:0x0198, B:72:0x01b0, B:73:0x01b6, B:75:0x01c0, B:82:0x01de, B:84:0x0249, B:87:0x026c, B:90:0x0288, B:91:0x02d0, B:93:0x02db, B:96:0x02f2, B:98:0x0308, B:100:0x0346, B:103:0x034f, B:106:0x0367, B:109:0x02e4, B:111:0x0294, B:114:0x02b4, B:118:0x037a, B:120:0x0399, B:121:0x03cd, B:123:0x03d3, B:125:0x03db, B:129:0x03f8, B:132:0x0412, B:143:0x043b, B:145:0x0499, B:149:0x04a3, B:151:0x04a8, B:154:0x04b3, B:156:0x04c7, B:164:0x0124, B:165:0x011d, B:166:0x0111, B:167:0x0102, B:168:0x00c3, B:170:0x00e1), top: B:2:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0102 A[Catch: Throwable -> 0x0599, TryCatch #1 {Throwable -> 0x0599, blocks: (B:3:0x0003, B:7:0x004f, B:9:0x005c, B:11:0x0090, B:13:0x00a3, B:15:0x00a7, B:17:0x00b1, B:19:0x00f1, B:28:0x0128, B:31:0x0134, B:33:0x0143, B:35:0x04d6, B:37:0x04f8, B:40:0x04ff, B:42:0x050d, B:44:0x053e, B:47:0x0543, B:50:0x055b, B:53:0x056d, B:55:0x058b, B:58:0x014b, B:60:0x0160, B:62:0x0166, B:64:0x0174, B:67:0x017b, B:70:0x0198, B:72:0x01b0, B:73:0x01b6, B:75:0x01c0, B:82:0x01de, B:84:0x0249, B:87:0x026c, B:90:0x0288, B:91:0x02d0, B:93:0x02db, B:96:0x02f2, B:98:0x0308, B:100:0x0346, B:103:0x034f, B:106:0x0367, B:109:0x02e4, B:111:0x0294, B:114:0x02b4, B:118:0x037a, B:120:0x0399, B:121:0x03cd, B:123:0x03d3, B:125:0x03db, B:129:0x03f8, B:132:0x0412, B:143:0x043b, B:145:0x0499, B:149:0x04a3, B:151:0x04a8, B:154:0x04b3, B:156:0x04c7, B:164:0x0124, B:165:0x011d, B:166:0x0111, B:167:0x0102, B:168:0x00c3, B:170:0x00e1), top: B:2:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017b A[Catch: Throwable -> 0x0599, TryCatch #1 {Throwable -> 0x0599, blocks: (B:3:0x0003, B:7:0x004f, B:9:0x005c, B:11:0x0090, B:13:0x00a3, B:15:0x00a7, B:17:0x00b1, B:19:0x00f1, B:28:0x0128, B:31:0x0134, B:33:0x0143, B:35:0x04d6, B:37:0x04f8, B:40:0x04ff, B:42:0x050d, B:44:0x053e, B:47:0x0543, B:50:0x055b, B:53:0x056d, B:55:0x058b, B:58:0x014b, B:60:0x0160, B:62:0x0166, B:64:0x0174, B:67:0x017b, B:70:0x0198, B:72:0x01b0, B:73:0x01b6, B:75:0x01c0, B:82:0x01de, B:84:0x0249, B:87:0x026c, B:90:0x0288, B:91:0x02d0, B:93:0x02db, B:96:0x02f2, B:98:0x0308, B:100:0x0346, B:103:0x034f, B:106:0x0367, B:109:0x02e4, B:111:0x0294, B:114:0x02b4, B:118:0x037a, B:120:0x0399, B:121:0x03cd, B:123:0x03d3, B:125:0x03db, B:129:0x03f8, B:132:0x0412, B:143:0x043b, B:145:0x0499, B:149:0x04a3, B:151:0x04a8, B:154:0x04b3, B:156:0x04c7, B:164:0x0124, B:165:0x011d, B:166:0x0111, B:167:0x0102, B:168:0x00c3, B:170:0x00e1), top: B:2:0x0003, inners: #0 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m25409c(android.content.Intent r52, java.lang.String r53, boolean r54) {
        /*
            Method dump skipped, instructions count: 1460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.m25409c(android.content.Intent, java.lang.String, boolean):void");
    }

    /* renamed from: a */
    private static String m25367a(String str, Intent intent) {
        AdNetworkDiscovery m25939j;
        Logger.m26788d(f38783q, "Attempting to extract url from intent extra, sdkPackageName is ", str, ", intent : ", C5672n.m26952a(intent));
        String str2 = null;
        if (intent == null) {
            return null;
        }
        try {
            if (intent.getExtras() == null || (m25939j = CreativeInfoManager.m25939j(str)) == null) {
                return null;
            }
            for (String str3 : m25939j.mo25829e()) {
                Logger.m26788d(f38783q, "looking for url in intent extra with name : ", str3);
                String string = intent.getExtras().getString(str3);
                if (string == null) {
                    str2 = string;
                } else {
                    try {
                        Logger.m26788d(f38783q, "found url in intent : ", string);
                        return string;
                    } catch (Throwable th) {
                        str2 = string;
                        Logger.m26790e(f38783q, "Exception when attempting to extract url from intent extra");
                        return str2;
                    }
                }
            }
            return str2;
        } catch (Throwable th2) {
        }
    }

    /* renamed from: b */
    private static String m25398b(String str, Intent intent) {
        AdNetworkDiscovery m25939j;
        Logger.m26788d(f38783q, "Attempting to extract expanded ad webview address from intent extra, sdkPackageName is ", str, ", intent: ", C5672n.m26952a(intent));
        if (intent != null) {
            try {
                if (intent.getExtras() != null && (m25939j = CreativeInfoManager.m25939j(str)) != null) {
                    return m25939j.mo25770a(intent.getExtras());
                }
                return null;
            } catch (Throwable th) {
                Logger.m26790e(f38783q, "Exception when attempting to extract expanded ad webview address from intent extra");
                return null;
            }
        }
        return null;
    }

    public static void detectAdClick(final Uri uri, final String sdkPackageName) {
        if (C5672n.m26997c()) {
            f38761H.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.5
                @Override // java.lang.Runnable
                public void run() {
                    BrandSafetyUtils.m25401b(uri, sdkPackageName);
                }
            });
        } else {
            m25401b(uri, sdkPackageName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m25401b(Uri uri, String str) {
        long longValue;
        boolean z;
        RedirectDetails m25424h;
        try {
            Logger.m26788d(f38783q, "detect ad click Uri invoked, sdk=", str, ", url = ", uri.toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(uri);
            if (C5666h.f41170i.equals(str) && SafeDK.m25056S()) {
                C5636w m25465a = DetectTouchUtils.m25465a(str);
                if (m25465a != null) {
                    longValue = m25465a.f40558a.longValue();
                } else {
                    longValue = 0;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                int m25134f = SafeDK.getInstance().m25134f();
                if (longValue != 0 && elapsedRealtime - longValue <= m25134f) {
                    z = false;
                    if (z && ((m25424h = m25424h()) == null || m25424h.f39071g == null || !m25424h.f39071g.equals(uri.toString()))) {
                        try {
                            throw new Exception("redirect potential source");
                        } catch (Exception e) {
                            Logger.m26788d(f38783q, "detect ad click, redirect potential source", e);
                        }
                    }
                }
                z = true;
                if (z) {
                    throw new Exception("redirect potential source");
                }
            }
            m25370a(intent, str, true);
        } catch (Throwable th) {
            Logger.m26790e(f38783q, "detect ad click exception", th);
        }
    }

    /* renamed from: a */
    private static boolean m25386a(Intent intent) {
        int identityHashCode = System.identityHashCode(intent);
        if (f38787u.contains(Integer.valueOf(identityHashCode))) {
            Logger.m26788d(f38783q, "mark intent as handled found ", Integer.valueOf(identityHashCode));
            return true;
        }
        if (f38787u.size() >= 100) {
            Logger.m26788d(f38783q, "mark intent as handled > MAX events");
            f38787u.remove(0);
        }
        Logger.m26788d(f38783q, "mark intent as handled add ", Integer.valueOf(identityHashCode));
        f38787u.add(Integer.valueOf(identityHashCode));
        return false;
    }

    /* renamed from: a */
    public static void m25380a(String str, String str2, WebView webView) {
        InterstitialFinder m25152z;
        try {
            Logger.m26788d(f38783q, "attach loaded url to detected click started, sdk=", str, ", url=", str2, ", webview=", webView.toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            SafeDK safeDK = SafeDK.getInstance();
            if (SafeDK.m25065ab() && safeDK != null && str2 != null) {
                if (!str2.equals(AndroidWebViewClient.BLANK_PAGE) && !str2.equals("About:blank")) {
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(str);
                    if (m25939j != null && m25939j.mo25844k(str2)) {
                        Logger.m26788d(f38783q, "url should be ignored (by discovery class), skipping");
                        return;
                    }
                    if ((str2.startsWith(AbstractC5606d.f39679v) || str2.startsWith(AbstractC5606d.f39678u)) && (m25152z = SafeDK.getInstance().m25152z()) != null) {
                        m25152z.mo25315a(str2, str, m25366a((Object) webView));
                    }
                    if (SafeDK.m25080b() && StatsCollector.m25206c() != null) {
                        ConcurrentHashMap<String, StatsEvent> m25212a = StatsCollector.m25206c().m25212a(StatsCollector.EventType.redirect);
                        Iterator<String> it = m25212a.keySet().iterator();
                        while (it.hasNext()) {
                            RedirectEvent redirectEvent = (RedirectEvent) m25212a.get(it.next());
                            if (redirectEvent.m26637k().equals(str) && redirectEvent.m26619f() == null) {
                                Logger.m26788d(f38783q, "Attaching url to url-less redirect event. event = ", redirectEvent.toString(), ", url = ", str2);
                                redirectEvent.m26617a(str2);
                            }
                        }
                    } else {
                        Logger.m26788d(f38783q, "Reporter thread not initialized or stats collector instance is null, skipping");
                    }
                    return;
                }
                Logger.m26788d(f38783q, "url is blank, skipping");
                return;
            }
            Logger.m26788d(f38783q, "attach loaded url to detected click loaded url is empty or app not initialized yet, skipping.");
        } catch (Throwable th) {
            Logger.m26790e(f38783q, "failed to attach url to detected click (internal browser)", th);
        }
    }

    /* renamed from: a */
    static String m25361a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(HashingHelper.MD5);
            messageDigest.update(byteArray, 0, byteArray.length);
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (NoSuchAlgorithmException e) {
            Logger.m26790e(f38783q, "Failed to get hash value for bitmap", e);
            return "";
        }
    }

    /* renamed from: a */
    static String m25362a(Bitmap bitmap, AdType adType, String str, String str2, String str3, ScreenShotOrientation screenShotOrientation) {
        return m25396b(bitmap, m25364a(adType, str, str2, str3, screenShotOrientation), 90);
    }

    /* renamed from: a */
    public static String m25363a(Bitmap bitmap, String str, int i) {
        return m25396b(bitmap, str, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.graphics.Bitmap] */
    /* renamed from: b */
    static String m25396b(Bitmap bitmap, String str, int i) {
        String str2;
        Object[] objArr;
        if (new File(str).exists()) {
            new File(str).delete();
            Logger.m26788d(f38783q, "found existing file, deleted : ", str);
        }
        Logger.m26788d(f38783q, "Saving image to file: ", str);
        FileOutputStream fileOutputStream = null;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                Logger.m26788d(f38783q, "Saving screenshot to file ", str);
                FileOutputStream fileOutputStream3 = new FileOutputStream(str);
                if (fileOutputStream3 != null) {
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, i, fileOutputStream3);
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream3;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e) {
                                str2 = f38783q;
                                objArr = new Object[]{"Failed to save screenshot to file (fos close) , error : ", e.getMessage(), e};
                                Logger.m26790e(str2, objArr);
                                return "";
                            }
                        }
                        throw th;
                    }
                }
                if (fileOutputStream3 != null) {
                    try {
                        fileOutputStream3.close();
                    } catch (IOException e2) {
                        str2 = f38783q;
                        ?? message = e2.getMessage();
                        ?? r10 = {"Failed to save screenshot to file (fos close) , error : ", message, e2};
                        fileOutputStream = message;
                        objArr = r10;
                        Logger.m26790e(str2, objArr);
                        return "";
                    }
                }
                return str;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    static void m25379a(String str, AdType adType, String str2, String str3, String str4, ScreenShotOrientation screenShotOrientation) {
        FileOutputStream fileOutputStream;
        if (str == null) {
            return;
        }
        String replace = m25364a(adType, str2, str3, str4, screenShotOrientation).replace(f38767a, f38768b);
        Logger.m26788d(f38783q, "Saving ad text to file: ", replace);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(replace);
                } catch (IOException e) {
                    return;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileOutputStream.write(str.getBytes());
            fileOutputStream.close();
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e2) {
                }
            }
            throw th;
        }
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
    }

    /* renamed from: a */
    public static String m25368a(String str, boolean z) {
        try {
            if (str == null) {
                Logger.m26788d(f38783q, "Parameter name 'activityName' cannot be null");
                return null;
            }
            String[] split = str.split("@");
            return split.length > 1 ? split[z ? 1 : 0] : "";
        } catch (Throwable th) {
            Logger.m26790e(f38783q, "Failed to get activity address for ", str, th);
            return "";
        }
    }

    /* renamed from: c */
    public static long m25404c(String str) {
        try {
            return new File(str).length();
        } catch (Throwable th) {
            Logger.m26790e(f38783q, "Failed to create new file for screenshot", th);
            return 0L;
        }
    }

    /* renamed from: d */
    static synchronized void m25414d(String str) {
        synchronized (BrandSafetyUtils.class) {
            if (str != null) {
                Logger.m26788d(f38783q, "remove ad files started, filepath ", str, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                if (new File(str).exists()) {
                    if (!new File(str).delete()) {
                        Logger.m26788d(f38783q, "remove ad files failed to delete file ", str);
                    } else {
                        Logger.m26788d(f38783q, "remove ad files deleted file ", str);
                    }
                } else {
                    Logger.m26788d(f38783q, "remove ad files filePath does not exist. file=", str);
                }
                File file = new File(str.replace(f38767a, f38768b));
                if (file.exists()) {
                    Logger.m26788d(f38783q, "remove ad files deleting file ", file.getAbsolutePath());
                    if (!file.delete()) {
                        Logger.m26788d(f38783q, "remove ad files failed to delete file ", file.getAbsolutePath());
                    }
                }
            }
        }
    }

    /* renamed from: a */
    static synchronized void m25372a(AdType adType, String str) {
        synchronized (BrandSafetyUtils.class) {
            Logger.m26788d(f38783q, "remove all ad files started, adType = ", adType.name(), " , impression = ", str, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            if (str.contains("_")) {
                String str2 = str.split("_")[1];
                File file = new File(SafeDK.getInstance().m25122ae() + adType);
                Logger.m26788d(f38783q, "remove all ad files impressionId = ", str2);
                File[] listFiles = file.listFiles(new C5543b(str2));
                if (listFiles != null && listFiles.length > 0) {
                    for (File file2 : listFiles) {
                        Logger.m26788d(f38783q, "remove all ad files deleting file for impression ", str2, " : ", file2.getAbsolutePath());
                        m25414d(file2.getAbsolutePath());
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static String m25365a(Class cls) {
        return m25417e(cls.getName());
    }

    /* renamed from: e */
    public static String m25417e(String str) {
        if (str != null) {
            return m25423g(str) ? C5666h.f41169h : SdksMapping.getSdkPackageByClass(str);
        }
        return null;
    }

    /* renamed from: b */
    public static String m25397b(Class cls) {
        String name = cls.getName();
        String m25417e = m25417e(name);
        if (m25417e == null) {
            m25417e = name;
        }
        Logger.m26794v(f38783q, "SDK package for class ", name, " is ", m25417e);
        return m25417e == null ? "unknown" : m25417e;
    }

    /* renamed from: f */
    public static boolean m25421f(String str) {
        return m25423g(str) || SdksMapping.getSdkPackageByClass(str) != null;
    }

    /* renamed from: g */
    public static boolean m25423g(String str) {
        if (str.startsWith("maps.bi.f") || str.startsWith("avu") || str.startsWith(MobileAds.ERROR_DOMAIN)) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static C5542a m25355a(String str, Bitmap bitmap) {
        return m25356a(str, bitmap, 1000, AdType.INTERSTITIAL);
    }

    /* renamed from: b */
    public static C5542a m25395b(String str, Bitmap bitmap) {
        return m25356a(str, bitmap, 500, AdType.BANNER);
    }

    /* renamed from: a */
    private static C5542a m25356a(String str, Bitmap bitmap, int i, AdType adType) {
        C5542a c5542a = new C5542a();
        Random random = new Random();
        HashMap hashMap = new HashMap();
        Logger.m26788d(f38783q, "bitmap scan started, sdkPackage = ", str, ", adType = ", adType.name(), " bitmap scan : margins are : top ", Float.valueOf(CreativeInfoManager.m25860a(str, AdNetworkConfiguration.BITMAP_SCAN_TOP_MARGIN_PERCENT, 0.2f)), " , right ", Float.valueOf(CreativeInfoManager.m25860a(str, AdNetworkConfiguration.BITMAP_SCAN_RIGHT_MARGIN_PERCENT, 0.2f)), ", left ", Float.valueOf(CreativeInfoManager.m25860a(str, AdNetworkConfiguration.BITMAP_SCAN_LEFT_MARGIN_PERCENT, 0.2f)), ", right ", Float.valueOf(CreativeInfoManager.m25860a(str, AdNetworkConfiguration.BITMAP_SCAN_BOTTOM_MARGIN_PERCENT, 0.2f)), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        float width = bitmap.getWidth();
        int i2 = (int) (r8 * width);
        int i3 = (int) (width - (r7 * width));
        float height = bitmap.getHeight();
        int i4 = (int) (r5 * height);
        int i5 = (int) (height - (r6 * height));
        for (int i6 = 0; i6 < i; i6++) {
            int pixel = bitmap.getPixel(random.nextInt(i3 - i2) + i2, random.nextInt(i5 - i4) + i4) & 16777215;
            Integer num = (Integer) hashMap.get(Integer.valueOf(pixel));
            if (num == null) {
                hashMap.put(Integer.valueOf(pixel), 1);
            } else {
                hashMap.put(Integer.valueOf(pixel), Integer.valueOf(num.intValue() + 1));
            }
        }
        Iterator it = hashMap.values().iterator();
        int i7 = 0;
        while (it.hasNext()) {
            int intValue = ((Integer) it.next()).intValue();
            if (intValue > i7) {
                c5542a.m25443a(intValue);
                i7 = intValue;
            }
        }
        int m25349a = m25349a(hashMap, 0, 26);
        int i8 = (m25349a * 100) / i;
        c5542a.m25446b(i8);
        int m25349a2 = m25349a(hashMap, f38790x, 10);
        int i9 = (m25349a2 * 100) / i;
        c5542a.m25448c(i9);
        int m25349a3 = m25349a(hashMap, f38791y, 10);
        int i10 = (m25349a3 * 100) / i;
        c5542a.m25450d(i10);
        Logger.m26788d(f38783q, "bitmap scan, pixel percentages: black=", Integer.valueOf(i8), "% (", Integer.valueOf(m25349a), "/", Integer.valueOf(i), ")", ", gray-1=", Integer.valueOf(i9), "% (", Integer.valueOf(m25349a2), "/", Integer.valueOf(i), ")", ", gray-2=", Integer.valueOf(i10), "% (", Integer.valueOf(m25349a3), "/", Integer.valueOf(i), ")");
        if (CreativeInfoManager.m25904a(str, AdNetworkConfiguration.BITMAP_SCAN_SHOULD_CHECK_FOR_GREYSCALE, false)) {
            c5542a.m25444a(m25388a((Map<Integer, Integer>) hashMap));
        }
        return c5542a;
    }

    /* renamed from: a */
    private static boolean m25388a(Map<Integer, Integer> map) {
        Iterator<Integer> it = map.keySet().iterator();
        while (it.hasNext()) {
            int intValue = it.next().intValue();
            if (Color.red(intValue) != Color.blue(intValue) || Color.blue(intValue) != Color.green(intValue)) {
                Logger.m26788d(f38783q, "Image is not Greyscale");
                return false;
            }
        }
        Logger.m26788d(f38783q, "Image is Greyscale");
        return true;
    }

    /* renamed from: d */
    private static int m25412d(int i) {
        return (i >> 16) & 255;
    }

    /* renamed from: e */
    private static int m25416e(int i) {
        return (i >> 8) & 255;
    }

    /* renamed from: f */
    private static int m25419f(int i) {
        return i & 255;
    }

    /* renamed from: a */
    private static boolean m25385a(int i, int i2, int i3) {
        return Math.abs(m25412d(i) - m25412d(i2)) <= i3 && m25412d(i) == m25416e(i) && m25412d(i) == m25419f(i);
    }

    /* renamed from: a */
    private static int m25349a(Map<Integer, Integer> map, int i, int i2) {
        int i3 = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (m25385a(entry.getKey().intValue(), i, i2)) {
                i3 += entry.getValue().intValue();
            }
        }
        return i3;
    }

    /* renamed from: a */
    public static boolean m25383a(int i) {
        return m25384a(i, 1000, SafeDK.getInstance().m25095G());
    }

    /* renamed from: b */
    public static boolean m25403b(int i) {
        return m25384a(i, 500, SafeDK.getInstance().m25110W());
    }

    /* renamed from: c */
    public static boolean m25410c(int i) {
        return m25403b(i);
    }

    /* renamed from: a */
    private static boolean m25384a(int i, int i2, float f) {
        Logger.m26788d(f38783q, "isScreenshotEnough Max Uniform Pixel Percentage to Stop Sampling is ", Float.valueOf(f));
        return ((float) i) < (f / 100.0f) * ((float) i2);
    }

    /* renamed from: a */
    public static ScreenshotValidity m25353a(String str, C5542a c5542a) {
        return m25354a(str, c5542a, 1000, CreativeInfoManager.m25860a(str, AdNetworkConfiguration.SDK_SPECIFIC_MIN_UNIFORM_PIXELS_PERCENTAGE_FOR_UNIFORM_IMAGE, SafeDK.getInstance().m25096H()));
    }

    /* renamed from: b */
    public static ScreenshotValidity m25394b(String str, C5542a c5542a) {
        return m25354a(str, c5542a, 500, SafeDK.getInstance().m25111X());
    }

    /* renamed from: c */
    public static ScreenshotValidity m25406c(String str, C5542a c5542a) {
        return m25394b(str, c5542a);
    }

    /* renamed from: a */
    public static ScreenshotValidity m25354a(String str, C5542a c5542a, int i, float f) {
        Logger.m26788d(f38783q, "screenshot validity check started, number of samples: ", Integer.valueOf(i), ", BitmapScanResult: ", c5542a);
        if (c5542a.m25445b() > 98) {
            Logger.m26788d(f38783q, "screenshot validity check, black pixel percentage is above threshold, image is black (not valid)");
            return ScreenshotValidity.UNIFORMITY_BLACK;
        }
        int m25442a = (c5542a.m25442a() * 100) / i;
        if (m25442a > 98) {
            Logger.m26788d(f38783q, "screenshot validity check, uniform pixel count is ", Integer.valueOf(m25442a), "% => above threshold, image is uniform (not valid)");
            return ScreenshotValidity.UNIFORMITY_VERY_HIGH;
        }
        if (m25442a > f) {
            Logger.m26788d(f38783q, "screenshot validity check, uniformity check : Screenshot max color pixel count is above uniformity threshold, image is not valid (result = ", Integer.valueOf(m25442a), "%)");
            return ScreenshotValidity.UNIFORMITY_HIGH;
        }
        if (c5542a.m25445b() > 10 && (c5542a.m25447c() > 10 || c5542a.m25449d() > 10)) {
            Logger.m26788d(f38783q, "screenshot validity check, black=", Integer.valueOf(c5542a.m25445b()), "% , grey-1=", Integer.valueOf(c5542a.m25447c()), "% , grey-2=", Integer.valueOf(c5542a.m25449d()), "%, => above threshold, image is not valid");
            return ScreenshotValidity.UNIFORMITY_GRAY;
        }
        if (c5542a.m25447c() > 50 || c5542a.m25449d() > 50) {
            Logger.m26788d(f38783q, "screenshot validity check, grey-1=", Integer.valueOf(c5542a.m25447c()), "%, grey-2=", Integer.valueOf(c5542a.m25449d()), "%  => above threshold, image is not valid");
            return ScreenshotValidity.UNIFORMITY_GRAY;
        }
        if (CreativeInfoManager.m25904a(str, AdNetworkConfiguration.BITMAP_SCAN_SHOULD_CHECK_FOR_GREYSCALE, false)) {
            if (c5542a.m25451e()) {
                Logger.m26788d(f38783q, "screenshot validity check, Screenshot is NSFD");
                return ScreenshotValidity.NOT_SUITABLE_FOR_DASHBOARD;
            }
            Logger.m26788d(f38783q, "screenshot validity check, Screenshot is NOT NSFD");
        }
        return ScreenshotValidity.VALID;
    }

    /* renamed from: a */
    public static String m25364a(AdType adType, String str, String str2, String str3, ScreenShotOrientation screenShotOrientation) {
        String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(str2);
        Logger.m26788d(f38783q, "getFileName Sdk UUID is ", sdkUUIDByPackage, " for sdk ", str2);
        return SafeDK.getInstance().m25122ae() + adType + File.separator + str + "_" + sdkUUIDByPackage + "_" + str3 + "_" + screenShotOrientation.name().toLowerCase() + f38767a;
    }

    /* renamed from: c */
    public static boolean m25411c(Class cls) {
        return m25425h(cls.getName());
    }

    /* renamed from: h */
    public static boolean m25425h(String str) {
        Logger.m26788d(f38783q, "Internal browser activity check started, Activity name : ", str, ", result : ", Boolean.valueOf(f38785s.contains(str)), ", redirectDetectionInterstitialActivities= ", f38785s);
        return f38785s.contains(str);
    }

    /* renamed from: d */
    public static boolean m25415d(Class cls) {
        return m25427i(cls.getName());
    }

    /* renamed from: i */
    public static boolean m25427i(String str) {
        Logger.m26788d(f38783q, "Interstitial activity check started, Activity name : ", str, ", result : ", Boolean.valueOf(f38784r.contains(str)), ", interstitialActivities= ", f38784r);
        return f38784r.contains(str);
    }

    /* renamed from: j */
    public static String m25428j(String str) {
        for (String str2 : f38784r) {
            if (str.startsWith(str2)) {
                return str2;
            }
        }
        return "";
    }

    /* renamed from: k */
    public static C5573c m25430k(String str) {
        if (str != null) {
            Iterator<AbstractC5572b> it = SafeDK.getInstance().m25151y().iterator();
            while (it.hasNext()) {
                C5573c mo25338l = it.next().mo25338l(str);
                if (mo25338l != null) {
                    return mo25338l;
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: l */
    public static C5573c m25432l(String str) {
        if (SafeDK.getInstance() != null && SafeDK.getInstance().m25143p() && str != null) {
            Iterator<AbstractC5572b> it = SafeDK.getInstance().m25151y().iterator();
            while (it.hasNext()) {
                C5573c mo25328c = it.next().mo25328c(str);
                if (mo25328c != null) {
                    return mo25328c;
                }
            }
        }
        return null;
    }

    /* renamed from: m */
    public static void m25434m(String str) {
        Logger.m26788d(f38783q, "addInterstitialActivity started name=", str);
        f38784r.add(str);
    }

    /* renamed from: n */
    public static void m25435n(String str) {
        Logger.m26788d(f38783q, "removeInterstitialActivity started name=", str);
        f38784r.remove(str);
    }

    /* renamed from: b */
    public static int m25391b(AdType adType) {
        try {
            Logger.m26788d(f38783q, "get image count by ad type started, adType = ", adType.name(), " : ", adType);
            File file = new File(SafeDK.getInstance().m25122ae() + adType);
            File[] listFiles = file.listFiles();
            String str = "";
            for (File file2 : listFiles) {
                str = str + ", " + file2.getName();
            }
            Logger.m26788d(f38783q, "get image count by ad type all files in ", file.getName(), " : ", str);
            Logger.m26788d(f38783q, "get image count by ad type returned ", Integer.valueOf(listFiles.length), " for adType ", adType.name());
            return listFiles.length;
        } catch (Throwable th) {
            Logger.m26788d(f38783q, "get image count by ad type  error :  ", th.getMessage(), th);
            return -1;
        }
    }

    /* renamed from: c */
    public static List<C5545d> m25407c(AdType adType) {
        ScreenShotOrientation screenShotOrientation;
        ArrayList arrayList = new ArrayList();
        try {
            Logger.m26788d(f38783q, "Restoring ", adType, " images for upload", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            File[] listFiles = new File(SafeDK.getInstance().m25122ae() + adType).listFiles(new C5544c());
            if (listFiles != null) {
                Logger.m26788d(f38783q, "Found ", Integer.valueOf(listFiles.length), " candidate images for upload");
                for (File file : listFiles) {
                    String name = file.getName();
                    Logger.m26788d(f38783q, "Checking file ", name);
                    String absolutePath = file.getAbsolutePath();
                    File file2 = new File(absolutePath.replace(f38767a, f38768b));
                    Logger.m26788d(f38783q, "Deleting file ", file.getAbsolutePath());
                    file.delete();
                    if (file2.exists()) {
                        file2.delete();
                    }
                    String[] split = name.replace(f38767a, "").split("_");
                    if (split.length == 4) {
                        String str = split[0];
                        String str2 = split[1];
                        Logger.m26788d(f38783q, "sdk = ", split[1]);
                        if (SdksMapping.getSdkPackageByPackageUUID(split[1]) != null) {
                            str2 = SdksMapping.getSdkPackageByPackageUUID(split[1]);
                            Logger.m26788d(f38783q, "sdk value replaced : ", str2);
                        }
                        String str3 = str2;
                        String str4 = split[2];
                        try {
                            screenShotOrientation = ScreenShotOrientation.valueOf(split[3].toUpperCase());
                        } catch (IllegalArgumentException e) {
                            screenShotOrientation = ScreenShotOrientation.NOT_INITIALIZED;
                        }
                        Logger.m26788d(f38783q, "Restore image for upload: ", absolutePath);
                        arrayList.add(new C5545d(str, str3, str4, screenShotOrientation, absolutePath, null));
                    }
                }
            }
        } catch (Throwable th) {
            Logger.m26788d(f38783q, "Error while restoring ads for upload", th);
            new CrashReporter().caughtException(th);
        }
        return arrayList;
    }

    /* renamed from: j */
    private static void m25429j() {
        DisplayMetrics displayMetrics = SafeDK.getInstance().m25140m().getResources().getDisplayMetrics();
        f38766M = displayMetrics.heightPixels;
        f38765L = displayMetrics.widthPixels;
    }

    /* renamed from: a */
    static int m25348a() {
        if (f38765L == 0) {
            m25429j();
        }
        return f38765L;
    }

    /* renamed from: b */
    static int m25390b() {
        if (f38766M == 0) {
            m25429j();
        }
        return f38766M;
    }

    /* renamed from: c */
    static ScreenShotOrientation m25405c() {
        DisplayMetrics displayMetrics = SafeDK.getInstance().m25140m().getResources().getDisplayMetrics();
        return displayMetrics.heightPixels > displayMetrics.widthPixels ? ScreenShotOrientation.PORTRAIT : ScreenShotOrientation.LANDSCAPE;
    }

    /* renamed from: b */
    static ScreenShotOrientation m25393b(Bitmap bitmap) {
        if (bitmap == null) {
            return ScreenShotOrientation.NOT_INITIALIZED;
        }
        return bitmap.getHeight() > bitmap.getWidth() ? ScreenShotOrientation.PORTRAIT : ScreenShotOrientation.LANDSCAPE;
    }

    /* renamed from: o */
    public static String m25436o(String str) {
        if (str != null) {
            String[] split = str.split("@");
            if (split.length > 1) {
                return split[1];
            }
            return "";
        }
        return "";
    }

    /* renamed from: a */
    public static String m25366a(Object obj) {
        if (obj == null) {
            return null;
        }
        return Integer.toHexString(obj.hashCode());
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.BrandSafetyUtils$d */
    public static class C5545d {

        /* renamed from: a */
        String f38851a;

        /* renamed from: b */
        String f38852b;

        /* renamed from: c */
        String f38853c;

        /* renamed from: d */
        ScreenShotOrientation f38854d;

        /* renamed from: e */
        String f38855e;

        /* renamed from: f */
        String f38856f;

        public C5545d(String str, String str2, String str3, ScreenShotOrientation screenShotOrientation, String str4, String str5) {
            this.f38851a = str;
            this.f38852b = str2;
            this.f38853c = str3;
            this.f38854d = screenShotOrientation;
            this.f38855e = str4;
            this.f38856f = str5;
        }

        /* renamed from: a */
        public String m25452a() {
            return this.f38851a;
        }

        /* renamed from: b */
        public String m25453b() {
            return this.f38852b;
        }

        /* renamed from: c */
        public String m25454c() {
            return this.f38853c;
        }

        /* renamed from: d */
        public ScreenShotOrientation m25455d() {
            return this.f38854d;
        }

        /* renamed from: e */
        public String m25456e() {
            return this.f38855e;
        }

        /* renamed from: f */
        public String m25457f() {
            return this.f38856f;
        }
    }

    /* renamed from: a */
    private static void m25375a(String str, long j, long j2, String str2, String str3, String str4) {
        if (SafeDK.m25065ab()) {
            try {
                Logger.m26788d(f38783q, "Report click url with no impression to server starting, sdkPackageName=", str, ", url=", str3, ", currentForegroundActivityName=", str4, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                if (!C5546e.m25460a(str)) {
                    Logger.m26788d(f38783q, "Redirect reporting not supported for Sdk ", str, ", report will not be sent");
                    return;
                }
                if (str3 == null) {
                    return;
                }
                Uri parse = Uri.parse(str3);
                if (parse.getScheme() != null && parse.getHost() != null) {
                    if (C5546e.m25461a(str, str3)) {
                        Logger.m26788d(f38783q, "Ignoring this intent as it was already reported , sdkPackageName=", str, " ,intentUrl=", str);
                        return;
                    }
                    RedirectEvent redirectEvent = new RedirectEvent(str, str3, str2, str4, j, j2);
                    redirectEvent.m26616a(C5630q.m26545a().m26549b());
                    if (SafeDK.m25080b()) {
                        StatsCollector.m25206c().m25214a(redirectEvent);
                    } else {
                        Logger.m26788d(f38783q, "Reporter thread not initialized or stats collector instance is null, skipping");
                    }
                }
            } catch (Throwable th) {
                Logger.m26790e(f38783q, "Exception during attempt to create redirect event", th);
            }
        }
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.BrandSafetyUtils$e */
    private static class C5546e {

        /* renamed from: a */
        private static final String f38857a = "SdkUrlRedirectManager";

        /* renamed from: b */
        private static Map<String, Long> f38858b = new HashMap();

        /* renamed from: c */
        private static int f38859c = 1000;

        private C5546e() {
        }

        /* renamed from: b */
        private static String m25462b(String str, String str2) {
            return str + "_" + str2;
        }

        /* renamed from: c */
        private static boolean m25463c(String str, String str2) {
            Logger.m26788d(f38857a, "Check : does timestamp exist for Sdk and url ?  sdkPackageName=", str, ", url=", str2, " , result = ", Boolean.valueOf(f38858b.containsKey(m25462b(str, str2))));
            return f38858b.containsKey(m25462b(str, str2));
        }

        /* renamed from: d */
        private static long m25464d(String str, String str2) {
            Logger.m26788d(f38857a, "getting latest timestamp for Sdk and url started. sdkPackageName=", str, ", url=", str2);
            if (m25463c(str, str2)) {
                return f38858b.get(m25462b(str, str2)).longValue();
            }
            return 0L;
        }

        /* renamed from: a */
        public static boolean m25461a(String str, String str2) {
            long currentTimeMillis = System.currentTimeMillis();
            m25458a();
            long m25464d = m25464d(str, str2);
            Logger.m26788d(f38857a, "Checking if we should ignore the redirect instance sdkPackageName=", str, ", url=", str2, ", timestamp=", Long.valueOf(currentTimeMillis), ",System.currentTimeMillis()=", Long.valueOf(System.currentTimeMillis()), ", latestTimestamp=", Long.valueOf(m25464d), ", diff=", Long.valueOf(System.currentTimeMillis() - m25464d));
            if (m25464d != 0 && System.currentTimeMillis() - m25464d < f38859c) {
                Logger.m26788d(f38857a, "should ignore this redirect.");
                return true;
            }
            m25459a(str, str2, currentTimeMillis);
            return false;
        }

        /* renamed from: a */
        private static void m25459a(String str, String str2, long j) {
            Logger.m26788d(f38857a, "Update latest timestamp for Sdk and url started. sdkPackageName=", str, ", url=", str2);
            f38858b.put(m25462b(str, str2), Long.valueOf(j));
            Logger.m26788d(f38857a, "timestamps : ", f38858b.toString());
        }

        /* renamed from: a */
        private static void m25458a() {
            Logger.m26788d(f38857a, "Clear data started, (", Integer.valueOf(f38858b.size()), ") : ", f38858b.toString());
            ArrayList<String> arrayList = new ArrayList();
            for (String str : f38858b.keySet()) {
                Logger.m26788d(f38857a, "Clear System.currentTimeMillis()-sdkAndUrlToTimestamp.get(key)=", Long.valueOf(System.currentTimeMillis() - f38858b.get(str).longValue()));
                if (System.currentTimeMillis() - f38858b.get(str).longValue() > f38859c) {
                    Logger.m26788d(f38857a, "Added key for removal : ", str);
                    arrayList.add(str);
                }
            }
            if (arrayList.size() > 0) {
                for (String str2 : arrayList) {
                    Logger.m26788d(f38857a, "Removing key ", str2);
                    f38858b.remove(str2);
                }
            }
            Logger.m26788d(f38857a, "Clear data finished, Items (", Integer.valueOf(f38858b.size()), ") : ", f38858b.toString());
        }

        /* renamed from: a */
        public static boolean m25460a(String str) {
            String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(str);
            if (sdkUUIDByPackage != null && sdkUUIDByPackage.length() > 0 && SdksMapping.getRedirectSupportedSdks() != null) {
                Logger.m26788d(f38857a, "sdk=", str, ", sdkUid=", sdkUUIDByPackage, ", supported ? ", Boolean.valueOf(SdksMapping.getRedirectSupportedSdks().contains(sdkUUIDByPackage)));
                return SdksMapping.getRedirectSupportedSdks().contains(sdkUUIDByPackage);
            }
            Logger.m26788d(f38857a, "Cannot determine if sdk is redirect detection supported, sdk=", str);
            return false;
        }
    }

    /* renamed from: p */
    public static void m25437p(String str) {
        Logger.m26788d(f38783q, "adding to redirect current open fullscreen ad collection. sdk = ", str, ", redirectDetectionCurrentInterstitialBySdk = ", f38786t.toString());
        f38786t.add(str);
    }

    /* renamed from: q */
    public static void m25438q(String str) {
        Logger.m26788d(f38783q, "removing from redirect current open fullscreen ad collection. sdk = ", str, ", redirectDetectionCurrentInterstitialBySdk = ", f38786t.toString());
        f38786t.remove(str);
    }

    /* renamed from: r */
    public static boolean m25439r(String str) {
        Logger.m26788d(f38783q, "checking if there is a redirect current open fullscreen ad in collection. sdk = ", str, ", result is ", Boolean.valueOf(f38786t.contains(str)), ", redirectDetectionCurrentInterstitialBySdk = ", f38786t.toString());
        return f38786t.contains(str);
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.BrandSafetyUtils$a */
    public static class C5542a {

        /* renamed from: a */
        private static final String f38844a = "BitmapScanResult";

        /* renamed from: b */
        private int f38845b;

        /* renamed from: c */
        private int f38846c;

        /* renamed from: d */
        private int f38847d;

        /* renamed from: e */
        private int f38848e;

        /* renamed from: f */
        private boolean f38849f = false;

        /* renamed from: a */
        public int m25442a() {
            return this.f38845b;
        }

        /* renamed from: a */
        public void m25443a(int i) {
            this.f38845b = i;
        }

        /* renamed from: b */
        public int m25445b() {
            return this.f38846c;
        }

        /* renamed from: b */
        public void m25446b(int i) {
            this.f38846c = i;
        }

        /* renamed from: c */
        public int m25447c() {
            return this.f38847d;
        }

        /* renamed from: c */
        public void m25448c(int i) {
            this.f38847d = i;
        }

        /* renamed from: d */
        public int m25449d() {
            return this.f38848e;
        }

        /* renamed from: d */
        public void m25450d(int i) {
            this.f38848e = i;
        }

        /* renamed from: e */
        public boolean m25451e() {
            return this.f38846c > 50 && this.f38849f;
        }

        /* renamed from: a */
        public void m25444a(boolean z) {
            this.f38849f = z;
        }

        public String toString() {
            return "{max count: " + this.f38845b + ", black: " + this.f38846c + "%, gray-1: " + this.f38847d + "%, gray-2: " + this.f38848e + "%}";
        }
    }

    /* renamed from: s */
    public static String m25440s(String str) {
        byte[] bArr = new byte[0];
        if (new File(str).exists()) {
            byte[] bArr2 = new byte[0];
            try {
                return new BigInteger(1, MessageDigest.getInstance(HashingHelper.MD5).digest(m25389a(new File(str)))).toString(16);
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
        return "";
    }

    /* renamed from: a */
    public static String m25369a(byte[] bArr) {
        byte[] bArr2 = new byte[0];
        try {
            return new BigInteger(1, MessageDigest.getInstance(HashingHelper.MD5).digest(bArr)).toString(16);
        } catch (NoSuchAlgorithmException e) {
            return "";
        }
    }

    /* renamed from: a */
    private static byte[] m25389a(File file) {
        byte[] bArr = new byte[100];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    bufferedInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (Exception e) {
            Logger.m26788d(f38783q, "Exception reading file : ", e.getMessage(), e);
            return null;
        }
    }

    public static void onMraidOpen(String sdkPackageName, String urlJsonString, Object obj, String originatedMethod) {
        if (SafeDK.m25065ab()) {
            Logger.m26788d(f38783q, "on mraid open, sdk: ", sdkPackageName, ", urlJsonString: ", urlJsonString, ", object: ", obj, ", originated method: ", originatedMethod);
            if (obj != null && urlJsonString != null) {
                try {
                    onMraidOpen(sdkPackageName, new JSONObject(urlJsonString), obj, originatedMethod);
                } catch (JSONException e) {
                    Logger.m26788d(f38783q, "on mraid open, failed build a JSON object: ", urlJsonString);
                }
            }
        }
    }

    public static void onMraidOpen(String sdkPackageName, JSONObject urlJsonObject, Object obj, String originatedMethod) {
        Object obj2;
        if (SafeDK.m25065ab()) {
            try {
                Logger.m26788d(f38783q, "on mraid open, sdk: ", sdkPackageName, ", urlJsonObject: ", urlJsonObject, ", object: ", obj, ", originated method: ", originatedMethod);
                if (obj != null && urlJsonObject != null) {
                    String optString = urlJsonObject.optString("url");
                    Logger.m26788d(f38783q, "on mraid open, url: ", optString);
                    ArrayList<Field> arrayList = new ArrayList();
                    for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
                        arrayList.addAll(Arrays.asList(cls.getDeclaredFields()));
                    }
                    for (Field field : arrayList) {
                        try {
                            field.setAccessible(true);
                            obj2 = field.get(obj);
                        } catch (IllegalAccessException e) {
                            Logger.m26788d(f38783q, "on mraid open, failed to get webview from: ", obj);
                        }
                        if (obj2 instanceof WebView) {
                            onMraidOpen(sdkPackageName, null, optString, (WebView) obj2, originatedMethod);
                            return;
                        }
                        continue;
                    }
                }
            } catch (Throwable th) {
                Logger.m26788d(f38783q, "on mraid open exception: ", th);
            }
        }
    }

    public static void onMraidExpand(String sdkPackageName, String urlJsonString, Object obj, String originatedMethod) {
        String str;
        if (SafeDK.m25065ab()) {
            try {
                Logger.m26788d(f38783q, "on mraid expand, sdk: ", sdkPackageName, ", urlJsonString: ", urlJsonString, ", object: ", obj, ", originated method: ", originatedMethod);
                if (obj != null && urlJsonString != null) {
                    try {
                        str = new JSONObject(urlJsonString).optString("url");
                    } catch (JSONException e) {
                        Logger.m26788d(f38783q, "on mraid expand, failed to get url from: ", urlJsonString);
                        str = null;
                    }
                    for (Field field : obj.getClass().getFields()) {
                        try {
                            if (field.get(obj) instanceof WebView) {
                                onMraidExpand(sdkPackageName, null, str, (WebView) field.get(obj), originatedMethod);
                            }
                        } catch (IllegalAccessException e2) {
                            Logger.m26788d(f38783q, "on mraid expand, failed to get webview from: ", obj);
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.m26788d(f38783q, "on mraid expand exception: ", th);
            }
        }
    }

    public static void onMraidOpen(final String sdkPackageName, String str, final String url, final WebView view, final String originatedMethod) {
        if (SafeDK.m25065ab()) {
            try {
                Logger.m26787d(f38783q, Logger.FeatureTag.REDIRECTS, "on mraid open, sdk: ", sdkPackageName, ", str: ", str, ", url: ", url, ", webview: ", view, ", originated method: ", originatedMethod);
                if (sdkPackageName != null && url != null) {
                    f38761H.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.6
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                BrandSafetyUtils.m25377a(sdkPackageName, view, url, RedirectDetails.RedirectType.REDIRECT, originatedMethod);
                            } catch (Throwable th) {
                                Logger.m26790e(BrandSafetyUtils.f38783q, "exception while handling mraid open", th);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                Logger.m26788d(f38783q, "on mraid open exception: ", th);
            }
        }
    }

    public static void onMraidExpand(final String sdkPackageName, String str, final String url, final WebView view, final String originatedMethod) {
        if (SafeDK.m25065ab()) {
            try {
                Logger.m26787d(f38783q, Logger.FeatureTag.REDIRECTS, "on mraid expand, sdk: ", sdkPackageName, ", str: ", str, ", url: ", url, ", webview: ", view, ", originated method: ", originatedMethod);
                if (sdkPackageName != null) {
                    f38761H.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.7
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                BrandSafetyUtils.m25377a(sdkPackageName, view, url, RedirectDetails.RedirectType.EXPAND, originatedMethod);
                            } catch (Throwable th) {
                                Logger.m26790e(BrandSafetyUtils.f38783q, "exception while handling mraid expand", th);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                Logger.m26788d(f38783q, "on mraid expand exception: ", th);
            }
        }
    }

    public static void onMraidProcessExpand(String sdkPackageName, String url) {
        if (SafeDK.m25065ab()) {
            try {
                Logger.m26788d(f38783q, "on mraid process expand, sdk: ", sdkPackageName, ", url: ", url);
                m25382a(sdkPackageName, url, (String) null, RedirectEvent.f40731i);
            } catch (Throwable th) {
                Logger.m26788d(f38783q, "on mraid process expand exception: ", th);
            }
        }
    }

    public static void onMraidWasExpanded(String sdkPackageName) {
        if (SafeDK.m25065ab()) {
            try {
                Logger.m26788d(f38783q, "on mraid was expanded, sdk: ", sdkPackageName);
                m25441t(sdkPackageName);
            } catch (Throwable th) {
                Logger.m26788d(f38783q, "on mraid was expand exception: ", th);
            }
        }
    }

    /* renamed from: a */
    public static boolean m25387a(String str, WebView webView) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String m25366a = m25366a((Object) webView);
        C5636w m25466a = DetectTouchUtils.m25466a(str, m25366a);
        long longValue = m25466a == null ? 0L : m25466a.f40558a.longValue();
        boolean z = elapsedRealtime - longValue < 20000;
        Logger.m26788d(f38783q, "is ad clicked recently - for package: ", str, " and view address: ", m25366a, " returned: ", Boolean.valueOf(z), " last touch event: ", Long.valueOf(longValue), " vs current: ", Long.valueOf(elapsedRealtime));
        return z;
    }

    public static void onWebViewPageCommitVisible(String sdkPackage, WebView webView, String url) {
        if (SafeDK.m25065ab()) {
            Logger.m26788d(f38783q, "WebView page commit visible, sdk: ", sdkPackage, ", webView : ", webView, ", url ", url);
        }
    }

    public static void onWebViewPageStarted(final String sdkPackage, WebView webView, final String url) {
        C5573c mo25328c;
        CreativeInfo m25748j;
        if (SafeDK.m25065ab()) {
            try {
                SafeDKWebAppInterface.m26665a(sdkPackage, webView, url, false);
                final String m25366a = m25366a((Object) webView);
                InterstitialFinder m25152z = SafeDK.getInstance().m25152z();
                if (m25152z != null && (mo25328c = m25152z.mo25328c(m25366a)) != null && (m25748j = mo25328c.m25748j()) != null && m25748j.m26362aq()) {
                    Logger.m26788d(f38783q, "WebView page started, ignore url from website end card");
                } else {
                    Logger.m26788d(f38783q, "WebView page started, sdk: ", sdkPackage, ", webView : ", webView, ", url ", url);
                    f38761H.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.8
                        @Override // java.lang.Runnable
                        public void run() {
                            InterfaceC5571a interfaceC5571a;
                            try {
                                C5639z c5639z = (C5639z) BrandSafetyUtils.f38762I.get(m25366a);
                                if (c5639z != null && c5639z.m26586a().equals(url) && c5639z.m26592d().equals(sdkPackage)) {
                                    c5639z.m26589a(url);
                                    Iterator it = Arrays.asList(SafeDK.getInstance().m25089A(), SafeDK.getInstance().m25152z()).iterator();
                                    while (it.hasNext() && ((interfaceC5571a = (InterfaceC5571a) it.next()) == null || !interfaceC5571a.mo25319a(sdkPackage, c5639z))) {
                                    }
                                    Logger.m26788d(BrandSafetyUtils.f38783q, "handle website opened, started loading: ", BrandSafetyUtils.f38762I);
                                    BrandSafetyUtils.m25402b(c5639z, m25366a, "commit");
                                }
                            } catch (Throwable th) {
                                Logger.m26790e(BrandSafetyUtils.f38783q, "exception while WebView page started", th);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                Logger.m26788d(f38783q, "WebView page started exception: ", th);
            }
        }
    }

    public static void onWebViewReceivedError(final String sdkPackage, WebView webView, int errorCode, String description, final String failingUrl) {
        C5573c mo25328c;
        CreativeInfo m25748j;
        if (SafeDK.m25065ab()) {
            try {
                final String m25366a = m25366a((Object) webView);
                InterstitialFinder m25152z = SafeDK.getInstance().m25152z();
                if (m25152z != null && (mo25328c = m25152z.mo25328c(m25366a)) != null && (m25748j = mo25328c.m25748j()) != null && m25748j.m26362aq()) {
                    Logger.m26788d(f38783q, "WebView received error, ignore url from website end card");
                } else {
                    Logger.m26788d(f38783q, "WebView received error, sdk: ", sdkPackage, ", webView: ", webView.toString(), ", errorCode: ", Integer.valueOf(errorCode), ", description: ", description, ", failingUrl: ", failingUrl);
                    f38761H.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.9
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                C5639z c5639z = (C5639z) BrandSafetyUtils.f38762I.get(m25366a);
                                if (c5639z != null && c5639z.m26586a().equals(failingUrl) && c5639z.m26592d().equals(sdkPackage)) {
                                    BrandSafetyUtils.f38762I.remove(m25366a);
                                    Logger.m26788d(BrandSafetyUtils.f38783q, "handle suspicion of website loaded into banner, load failed: ", BrandSafetyUtils.f38762I);
                                    BrandSafetyUtils.m25402b(c5639z, m25366a, C5126m4.g.f35853e);
                                }
                            } catch (Throwable th) {
                                Logger.m26790e(BrandSafetyUtils.f38783q, "exception while WebView received error", th);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                Logger.m26788d(f38783q, "WebView received error exception: ", th);
            }
        }
    }

    public static void onWebViewReceivedError(String sdkPackage, WebView webView, WebResourceRequest request, WebResourceError error) {
        if (SafeDK.m25065ab()) {
            try {
                Logger.m26788d(f38783q, "WebView received error, sdk: ", sdkPackage, ", webView: ", webView.toString(), ", request: ", request, ", error: ", error);
                if (Build.VERSION.SDK_INT >= 23) {
                    onWebViewReceivedError(sdkPackage, webView, error.getErrorCode(), error.getDescription().toString(), request.getUrl() != null ? request.getUrl().toString() : "");
                } else {
                    onWebViewReceivedError(sdkPackage, webView, -1, "", "");
                }
            } catch (Throwable th) {
                Logger.m26788d(f38783q, "WebView received error exception: ", th);
            }
        }
    }

    public static void onShouldOverrideUrlLoading(String sdkPackageName, WebView view, String url, boolean ret) {
        C5573c mo25328c;
        CreativeInfo m25748j;
        if (SafeDK.m25065ab()) {
            try {
                Logger.m26788d(f38783q, "on should override url loading, sdk: ", sdkPackageName, ", webview: ", view, ", url: ", url, ", ret: ", Boolean.valueOf(ret));
                CreativeInfoManager.m25882a(sdkPackageName, view, url);
                String m25366a = m25366a((Object) view);
                if (sdkPackageName != null && view != null && url != null) {
                    C5573c m25432l = m25432l(m25366a);
                    if (m25432l != null) {
                        C5626m.a[] aVarArr = new C5626m.a[3];
                        aVarArr[0] = new C5626m.a("api", "so");
                        aVarArr[1] = new C5626m.a("url", url);
                        aVarArr[2] = new C5626m.a(C5626m.f40447Q, ret ? "cancel" : "allow");
                        m25432l.m25726a(C5626m.f40486v, aVarArr);
                    } else {
                        C5626m.a[] aVarArr2 = new C5626m.a[3];
                        aVarArr2[0] = new C5626m.a("api", "so");
                        aVarArr2[1] = new C5626m.a("url", url);
                        aVarArr2[2] = new C5626m.a(C5626m.f40447Q, ret ? "cancel" : "allow");
                        AbstractC5572b.m25678a(m25366a, C5626m.f40486v, aVarArr2);
                    }
                    if (ret) {
                        m25378a(sdkPackageName, view, url, m25366a);
                        return;
                    }
                    InterstitialFinder m25152z = SafeDK.getInstance().m25152z();
                    if (m25152z != null && (mo25328c = m25152z.mo25328c(m25366a)) != null && (m25748j = mo25328c.m25748j()) != null && m25748j.m26362aq()) {
                        Logger.m26788d(f38783q, "on should override url loading, ignore url from website end card");
                    } else {
                        m25381a(sdkPackageName, url, m25366a);
                    }
                }
            } catch (Throwable th) {
                Logger.m26788d(f38783q, "on should override url loading exception: ", th);
            }
        }
    }

    public static void onShouldOverrideUrlLoading(String sdkPackageName, WebView view, WebResourceRequest webResourceRequest, boolean ret) {
        if (SafeDK.m25065ab() && Build.VERSION.SDK_INT >= 21 && webResourceRequest != null && webResourceRequest.getUrl() != null) {
            onShouldOverrideUrlLoading(sdkPackageName, view, webResourceRequest.getUrl().toString(), ret);
        }
    }

    public static void onWebChromeClientCreateWindow(String sdkPackageName, WebView view, Message msg, boolean ret) {
        if (SafeDK.m25065ab() && sdkPackageName != null && view != null && msg != null && ret) {
            try {
                WebView webView = ((WebView.WebViewTransport) msg.obj).getWebView();
                Logger.m26788d(f38783q, "on web chrome client create window, sdk: ", sdkPackageName, ", view: ", view, ", transport view: ", webView);
                if (webView != null) {
                    f38763J.put(m25366a((Object) webView), new WeakReference<>(view));
                }
            } catch (Throwable th) {
                Logger.m26788d(f38783q, "on web chrome client create window exception: ", th);
            }
        }
    }

    /* renamed from: a */
    private static void m25378a(final String str, final WebView webView, final String str2, final String str3) {
        f38761H.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(str);
                    if (m25939j != null) {
                        RedirectDetails.RedirectType mo25845l = m25939j.mo25845l(str2);
                        String mo25846m = m25939j.mo25846m(str2);
                        Logger.m26787d(BrandSafetyUtils.f38783q, Logger.FeatureTag.REDIRECTS, "on should override url loading: target url is: ", mo25846m, " redirect type is: ", mo25845l);
                        if (mo25845l != null) {
                            BrandSafetyUtils.m25377a(str, webView, mo25846m, mo25845l, "shouldOverrideUrlLoading");
                            if (BrandSafetyUtils.m25387a(str, webView)) {
                                Logger.m26788d(BrandSafetyUtils.f38783q, "on should override url loading, updating click URL. address : ", str3);
                                for (InterfaceC5571a interfaceC5571a : Arrays.asList(SafeDK.getInstance().m25089A(), SafeDK.getInstance().m25091C())) {
                                    if (interfaceC5571a != null && interfaceC5571a.mo25320a(mo25846m, str, str3, false, (String) null)) {
                                        AbstractC5572b.m25678a(str3, C5626m.f40478n, new C5626m.a("url", mo25846m), new C5626m.a(C5626m.f40440J, "shouldOverrideUrlLoading"));
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        Logger.m26788d(BrandSafetyUtils.f38783q, "on should override url loading, ignore redirect, sdk: ", str, ", webview: ", webView, ", url: ", str2);
                    }
                } catch (Throwable th) {
                    Logger.m26790e(BrandSafetyUtils.f38783q, "exception while handling potential redirect", th);
                }
            }
        });
    }

    /* renamed from: a */
    private static void m25381a(final String str, final String str2, final String str3) {
        f38761H.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.11
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (str2 == null || !str2.startsWith(C5614g.f40092e)) {
                        return;
                    }
                    for (InterfaceC5571a interfaceC5571a : Arrays.asList(SafeDK.getInstance().m25089A(), SafeDK.getInstance().m25152z())) {
                        if (interfaceC5571a != null) {
                            C5636w c5636w = null;
                            C5573c mo25328c = interfaceC5571a.mo25328c(str3);
                            if (mo25328c != null && mo25328c.m25735c().equals(str)) {
                                C5625l m25747i = mo25328c.m25747i();
                                if (m25747i != null) {
                                    m25747i.m26526m();
                                }
                                for (int size = mo25328c.m25762x().size() - 1; size >= 0; size--) {
                                    c5636w = DetectTouchUtils.m25466a(str, mo25328c.m25762x().get(size));
                                    if (c5636w != null) {
                                        break;
                                    }
                                }
                                C5639z c5639z = new C5639z(str, str2, str3, c5636w, mo25328c);
                                BrandSafetyUtils.f38762I.put(str3, c5639z);
                                Logger.m26788d(BrandSafetyUtils.f38783q, "handle suspicion of website loaded into banner: ", c5639z);
                                BrandSafetyUtils.m25402b(c5639z, str3, "suspect");
                                return;
                            }
                        }
                    }
                } catch (Throwable th) {
                    Logger.m26790e(BrandSafetyUtils.f38783q, "exception while handling suspicion of website loaded into banner", th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m25402b(C5639z c5639z, String str, String str2) {
        int m25136h = SafeDK.getInstance().m25136h();
        C5636w m26594f = c5639z.m26594f();
        boolean z = m26594f != null && SystemClock.elapsedRealtime() - m26594f.f40558a.longValue() < ((long) m25136h);
        if (m26594f != null) {
            float elapsedRealtime = ((SystemClock.elapsedRealtime() - m26594f.f40558a.longValue()) / 100) / 10.0f;
            C5626m.a[] aVarArr = new C5626m.a[4];
            aVarArr[0] = new C5626m.a("typ", str2);
            aVarArr[1] = new C5626m.a("url", c5639z.m26586a());
            aVarArr[2] = new C5626m.a(C5626m.f40451U, z ? "true" : "false");
            aVarArr[3] = new C5626m.a(C5626m.f40452V, String.valueOf(elapsedRealtime));
            BannerFinder.m25678a(str, C5626m.f40436F, aVarArr);
            return;
        }
        BannerFinder.m25678a(str, C5626m.f40436F, new C5626m.a("typ", str2), new C5626m.a("url", c5639z.m26586a()), new C5626m.a(C5626m.f40451U, "false"));
    }

    /* renamed from: a */
    public static void m25376a(String str, WebView webView, WebChromeClient webChromeClient) {
        Logger.m26788d(f38783q, "handle set web chrome client, sdk: ", str, ", webview: ", webView, ", chrome client: ", webChromeClient);
        f38764K.put(m25366a(webChromeClient), new WeakReference<>(webView));
    }

    public static void handleOnConsoleMessage(String sdkPackageName, WebChromeClient chromeClient, ConsoleMessage consoleMessage) {
        String str;
        try {
            if (Build.VERSION.SDK_INT >= 8) {
                str = consoleMessage.message();
            } else {
                str = null;
            }
            Logger.m26788d(f38783q, "handle console message, chromeClient: ", chromeClient, ", message: ", str);
            if (str != null && str.contains("mraid.open")) {
                String[] split = str.split("\\s+");
                if (split.length > 1) {
                    String str2 = split[1];
                    WeakReference<WebView> weakReference = f38764K.get(m25366a(chromeClient));
                    if (weakReference != null && weakReference.get() != null) {
                        Logger.m26788d(f38783q, "handle console message, mraid.open detected, sdk: ", sdkPackageName, ", webview: ", weakReference.get(), ", url: ", str2);
                        m25377a(sdkPackageName, weakReference.get(), str2, RedirectDetails.RedirectType.REDIRECT, "OnConsoleMessage");
                    }
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f38783q, "handle console message exception", th);
        }
    }

    public static void onJsPrompt(String sdkPackageName, WebView webview, String requestingUrl, final String message, boolean ret) {
        Logger.m26788d(f38783q, "on JS prompt, sdk: ", sdkPackageName, ", webview: ", webview, ", requestingUrl: ", requestingUrl, ", message: ", message, ", ret: ", Boolean.valueOf(ret));
        if (ret && webview != null) {
            try {
                final AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(sdkPackageName);
                if (m25939j != null) {
                    final WeakReference weakReference = new WeakReference(webview);
                    f38761H.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.12
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                AdNetworkDiscovery.this.mo25795a(weakReference, message);
                            } catch (Throwable th) {
                                Logger.m26790e(BrandSafetyUtils.f38783q, "on JS prompt exception", th);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                Logger.m26790e(f38783q, "on JS prompt exception", th);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m25377a(String str, WebView webView, String str2, RedirectDetails.RedirectType redirectType, String str3) {
        synchronized (BrandSafetyUtils.class) {
            SafeDK safeDK = SafeDK.getInstance();
            if (SafeDK.m25065ab() && safeDK != null) {
                WebView m25350a = m25350a(webView);
                AdType m25668a = AbstractC5572b.m25668a(str, m25350a);
                m25433l();
                RedirectDetails redirectDetails = f38760G != null ? f38760G : null;
                String m25366a = m25350a != null ? m25366a((Object) m25350a) : null;
                f38760G = new RedirectDetails(str, m25668a, redirectType, m25366a, str2, str3, redirectDetails);
                Logger.m26787d(f38783q, Logger.FeatureTag.REDIRECTS, "handle redirect: last redirect - ", f38760G);
                m25418e();
                if (C5666h.f41176o.equals(str)) {
                    BannerFinder.m25254a(f38760G);
                }
                if (!str3.equals("shouldOverrideUrlLoading")) {
                    C5573c m25432l = m25432l(m25366a);
                    if (m25432l != null) {
                        m25432l.m25726a(C5626m.f40485u, new C5626m.a("api", str3), new C5626m.a("typ", redirectType.name().toLowerCase()), new C5626m.a("url", str2));
                    } else {
                        AbstractC5572b.m25678a(m25366a, C5626m.f40485u, new C5626m.a("api", str3), new C5626m.a("typ", redirectType.name().toLowerCase()), new C5626m.a("url", str2));
                    }
                }
            } else {
                Logger.m26788d(f38783q, "handle redirect, Max/SafeDK not initialized, skipping. ");
            }
        }
    }

    /* renamed from: a */
    private static WebView m25350a(WebView webView) {
        WeakReference<WebView> weakReference = f38763J.get(m25366a((Object) webView));
        WebView webView2 = weakReference != null ? weakReference.get() : null;
        if (webView2 != null) {
            Logger.m26788d(f38783q, "get redirect view, view: ", webView, ", redirect view: ", webView2);
            return webView2;
        }
        return webView;
    }

    /* renamed from: a */
    public static synchronized void m25382a(String str, String str2, String str3, String str4) {
        synchronized (BrandSafetyUtils.class) {
            String mainSdkPackage = SdksMapping.getMainSdkPackage(str);
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(mainSdkPackage);
            if (m25939j != null && m25939j.mo25845l(str2) != null) {
                m25431k();
                C5627n c5627n = null;
                if (f38759F != null) {
                    c5627n = f38759F;
                }
                f38759F = new C5627n(mainSdkPackage, str2, str3, str4, c5627n);
                Logger.m26787d(f38783q, Logger.FeatureTag.REDIRECTS, "handle redirect, last intent details: ", f38759F);
                m25418e();
                if (C5666h.f41176o.equals(mainSdkPackage)) {
                    BannerFinder.m25264a(f38759F);
                }
                return;
            }
            Logger.m26788d(f38783q, "handle redirect, ignore intent for sdk: ", mainSdkPackage, ", url: ", str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071 A[Catch: all -> 0x00b1, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000d, B:8:0x0011, B:10:0x0017, B:12:0x0025, B:15:0x003a, B:18:0x0052, B:20:0x0063, B:25:0x0071, B:31:0x004c), top: B:3:0x0003 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.String m25413d() {
        /*
            java.lang.Class<com.safedk.android.analytics.brandsafety.BrandSafetyUtils> r0 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.class
            monitor-enter(r0)
            m25433l()     // Catch: java.lang.Throwable -> Lb1
            m25431k()     // Catch: java.lang.Throwable -> Lb1
            com.safedk.android.analytics.brandsafety.RedirectDetails r1 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38760G     // Catch: java.lang.Throwable -> Lb1
            if (r1 == 0) goto Lae
            com.safedk.android.analytics.brandsafety.n r1 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38759F     // Catch: java.lang.Throwable -> Lb1
            if (r1 == 0) goto Lae
            com.safedk.android.analytics.brandsafety.n r1 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38759F     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r1 = r1.f40498c     // Catch: java.lang.Throwable -> Lb1
            if (r1 == 0) goto Lae
            com.safedk.android.analytics.brandsafety.n r1 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38759F     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r1 = r1.f40498c     // Catch: java.lang.Throwable -> Lb1
            com.safedk.android.analytics.brandsafety.RedirectDetails r2 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38760G     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r2 = r2.f39067c     // Catch: java.lang.Throwable -> Lb1
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> Lb1
            if (r1 == 0) goto Lae
            com.safedk.android.analytics.brandsafety.RedirectDetails r1 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38760G     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r1 = r1.f39067c     // Catch: java.lang.Throwable -> Lb1
            com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration r2 = com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration.SUPPORTS_AUTO_REDIRECTS_IDENTIFICATION     // Catch: java.lang.Throwable -> Lb1
            r3 = 0
            boolean r1 = com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager.m25904a(r1, r2, r3)     // Catch: java.lang.Throwable -> Lb1
            com.safedk.android.analytics.brandsafety.RedirectDetails r2 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38760G     // Catch: java.lang.Throwable -> Lb1
            com.safedk.android.analytics.brandsafety.RedirectDetails$RedirectType r2 = r2.f39069e     // Catch: java.lang.Throwable -> Lb1
            com.safedk.android.analytics.brandsafety.RedirectDetails$RedirectType r4 = com.safedk.android.analytics.brandsafety.RedirectDetails.RedirectType.REDIRECT     // Catch: java.lang.Throwable -> Lb1
            if (r2 != r4) goto Lae
            if (r1 == 0) goto Lae
            com.safedk.android.analytics.brandsafety.n r1 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38759F     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r1 = r1.f40498c     // Catch: java.lang.Throwable -> Lb1
            com.safedk.android.analytics.brandsafety.RedirectDetails r2 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38760G     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r2 = r2.f39070f     // Catch: java.lang.Throwable -> Lb1
            com.safedk.android.analytics.brandsafety.w r1 = com.safedk.android.analytics.brandsafety.DetectTouchUtils.m25466a(r1, r2)     // Catch: java.lang.Throwable -> Lb1
            r4 = 0
            if (r1 != 0) goto L4c
            r1 = r4
            goto L52
        L4c:
            java.lang.Long r1 = r1.f40558a     // Catch: java.lang.Throwable -> Lb1
            long r1 = r1.longValue()     // Catch: java.lang.Throwable -> Lb1
        L52:
            long r6 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Lb1
            com.safedk.android.SafeDK r8 = com.safedk.android.SafeDK.getInstance()     // Catch: java.lang.Throwable -> Lb1
            int r8 = r8.m25134f()     // Catch: java.lang.Throwable -> Lb1
            int r9 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            r4 = 1
            if (r9 == 0) goto L6d
            long r9 = r6 - r1
            long r1 = (long) r8     // Catch: java.lang.Throwable -> Lb1
            int r5 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r5 <= 0) goto L6b
            goto L6d
        L6b:
            r1 = 0
            goto L6f
        L6d:
            r1 = 1
        L6f:
            if (r1 == 0) goto Lae
            java.lang.String r1 = "BrandSafetyUtils"
            r2 = 8
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r5 = "check for potential auto redirect, identified for "
            r2[r3] = r5     // Catch: java.lang.Throwable -> Lb1
            com.safedk.android.analytics.brandsafety.n r3 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38759F     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r3 = r3.f40498c     // Catch: java.lang.Throwable -> Lb1
            r2[r4] = r3     // Catch: java.lang.Throwable -> Lb1
            r3 = 2
            java.lang.String r4 = ", view address: "
            r2[r3] = r4     // Catch: java.lang.Throwable -> Lb1
            r3 = 3
            com.safedk.android.analytics.brandsafety.RedirectDetails r4 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38760G     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r4 = r4.f39070f     // Catch: java.lang.Throwable -> Lb1
            r2[r3] = r4     // Catch: java.lang.Throwable -> Lb1
            r3 = 4
            java.lang.String r4 = ", webviewReqURL: "
            r2[r3] = r4     // Catch: java.lang.Throwable -> Lb1
            r3 = 5
            com.safedk.android.analytics.brandsafety.RedirectDetails r4 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38760G     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r4 = r4.f39071g     // Catch: java.lang.Throwable -> Lb1
            r2[r3] = r4     // Catch: java.lang.Throwable -> Lb1
            r3 = 6
            java.lang.String r4 = ", landingPageURL: "
            r2[r3] = r4     // Catch: java.lang.Throwable -> Lb1
            r3 = 7
            com.safedk.android.analytics.brandsafety.n r4 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38759F     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r4 = r4.f40499d     // Catch: java.lang.Throwable -> Lb1
            r2[r3] = r4     // Catch: java.lang.Throwable -> Lb1
            com.safedk.android.utils.Logger.m26788d(r1, r2)     // Catch: java.lang.Throwable -> Lb1
            com.safedk.android.analytics.brandsafety.n r1 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38759F     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r1 = r1.f40499d     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r0)
            return r1
        Lae:
            r1 = 0
            monitor-exit(r0)
            return r1
        Lb1:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.m25413d():java.lang.String");
    }

    /* renamed from: e */
    public static synchronized void m25418e() {
        synchronized (BrandSafetyUtils.class) {
            m25433l();
            m25431k();
            if (f38760G != null && f38759F != null && f38759F.f40498c != null && f38759F.f40498c.equals(f38760G.f39067c)) {
                m25358a(f38759F.f40498c, true, false);
            }
        }
    }

    /* renamed from: f */
    public static synchronized void m25420f() {
        synchronized (BrandSafetyUtils.class) {
            m25433l();
            m25431k();
            if (f38760G != null && f38759F != null && f38760G.f39069e == RedirectDetails.RedirectType.EXPAND && f38759F.f40498c != null && f38759F.f40498c.equals(f38760G.f39067c) && CreativeInfoManager.m25904a(f38760G.f39067c, AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION_BY_MAX_EVENT, false)) {
                m25358a(f38759F.f40498c, false, true);
            }
        }
    }

    /* renamed from: g */
    public static synchronized void m25422g() {
        synchronized (BrandSafetyUtils.class) {
            m25433l();
            m25431k();
            if (f38760G != null && f38759F != null && f38759F.f40498c != null && f38759F.f40498c.equals(f38760G.f39067c)) {
                m25358a(f38759F.f40498c, true, true);
            }
        }
    }

    /* renamed from: t */
    public static synchronized C5573c m25441t(String str) {
        synchronized (BrandSafetyUtils.class) {
            m25433l();
            m25431k();
            if (f38760G != null && f38759F != null) {
                Logger.m26788d(f38783q, "handle redirect if needed with sdk: ", str);
                if (str != null && str.equals(f38759F.f40498c) && str.equals(f38760G.f39067c)) {
                    return m25358a(str, false, true);
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized C5573c m25357a(Activity activity) {
        synchronized (BrandSafetyUtils.class) {
            m25433l();
            m25431k();
            if (f38760G != null && f38759F != null) {
                String sdkPackageByClass = SdksMapping.getSdkPackageByClass(activity.toString());
                Logger.m26788d(f38783q, "handle redirect if needed with activity sdk: ", sdkPackageByClass);
                if (sdkPackageByClass != null && sdkPackageByClass.equals(f38759F.f40498c) && sdkPackageByClass.equals(f38760G.f39067c)) {
                    return m25358a(sdkPackageByClass, false, true);
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    private static synchronized C5573c m25358a(String str, boolean z, boolean z2) {
        int i;
        C5573c c5573c;
        BannerFinder m25089A;
        synchronized (BrandSafetyUtils.class) {
            Logger.m26787d(f38783q, Logger.FeatureTag.REDIRECTS, "handle redirect report: last redirect name: ", f38760G.f39069e.name().toLowerCase(), ", intent: ", f38759F, ", redirect: ", f38760G);
            boolean m25904a = CreativeInfoManager.m25904a(f38760G.f39067c, AdNetworkConfiguration.SUPPORTS_EXPANDED_ADS_IDENTIFICATION, false);
            boolean m25904a2 = CreativeInfoManager.m25904a(f38760G.f39067c, AdNetworkConfiguration.SUPPORTS_AUTO_REDIRECTS_IDENTIFICATION, false);
            if ((f38760G.f39069e == RedirectDetails.RedirectType.REDIRECT && !m25904a2) || (f38760G.f39069e == RedirectDetails.RedirectType.EXPAND && !m25904a)) {
                Logger.m26787d(f38783q, Logger.FeatureTag.REDIRECTS, "handle ", f38760G.f39069e.name().toLowerCase(), " is not supported for: ", f38760G.f39067c);
                return null;
            }
            if (f38760G.f39068d != null) {
                Logger.m26788d(f38783q, "handle ", f38760G.f39069e.name().toLowerCase(), ", for ", str, " ", f38760G.f39068d, ", view address: ", f38760G.f39070f, ", webviewReqURL: ", f38760G.f39071g, ", landingPageURL: ", f38759F.f40499d);
                InterfaceC5571a m25114a = SafeDK.getInstance().m25114a(f38760G.f39068d);
                if (m25114a != null) {
                    c5573c = m25114a.mo25654a(str, f38760G, f38759F, z, z2);
                } else {
                    c5573c = null;
                }
            } else {
                InterstitialFinder m25152z = SafeDK.getInstance().m25152z();
                if (m25152z != null) {
                    Logger.m26788d(f38783q, "handle ", f38760G.f39069e.name().toLowerCase(), ", for ", str, " ", m25152z.mo25666a(), ", view address: ", f38760G.f39070f, ", webviewReqURL: ", f38760G.f39071g, ", landingPageURL: ", f38759F.f40499d);
                    i = 12;
                    c5573c = m25152z.mo25654a(str, f38760G, f38759F, z, z2);
                } else {
                    i = 12;
                    c5573c = null;
                }
                if (c5573c == null && (m25089A = SafeDK.getInstance().m25089A()) != null) {
                    Object[] objArr = new Object[i];
                    objArr[0] = "handle ";
                    objArr[1] = f38760G.f39069e.name().toLowerCase();
                    objArr[2] = ", for ";
                    objArr[3] = str;
                    objArr[4] = " ";
                    objArr[5] = m25089A.mo25666a();
                    objArr[6] = ", view address: ";
                    objArr[7] = f38760G.f39070f;
                    objArr[8] = ", webviewReqURL: ";
                    objArr[9] = f38760G.f39071g;
                    objArr[10] = ", landingPageURL: ";
                    objArr[11] = f38759F.f40499d;
                    Logger.m26788d(f38783q, objArr);
                    c5573c = m25089A.mo25654a(str, f38760G, f38759F, z, z2);
                }
            }
            if (z2) {
                f38760G = null;
                f38759F = null;
            }
            return c5573c;
        }
    }

    /* renamed from: k */
    private static void m25431k() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int m25135g = SafeDK.getInstance().m25135g();
        if (f38759F != null && elapsedRealtime - f38759F.f40497b.longValue() > m25135g) {
            Logger.m26788d(f38783q, "remove old intent: ", f38759F);
            f38759F = null;
        }
    }

    /* renamed from: l */
    private static void m25433l() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int m25135g = SafeDK.getInstance().m25135g();
        if (f38760G != null && elapsedRealtime - f38760G.f39066b.longValue() > m25135g) {
            Logger.m26788d(f38783q, "remove old redirect: ", f38760G);
            f38760G = null;
        }
    }

    /* renamed from: h */
    public static RedirectDetails m25424h() {
        m25433l();
        return f38760G;
    }

    /* renamed from: a */
    public static AdType m25351a(long j, long j2) {
        float f = j;
        float f2 = j2;
        if (C5672n.m26970a(f, f2)) {
            Logger.m26788d(f38783q, "get ad type, banner identified");
            return AdType.BANNER;
        }
        if (C5672n.m26987b(f, f2)) {
            Logger.m26788d(f38783q, "get ad type, mrec identified");
            return AdType.MREC;
        }
        Logger.m26788d(f38783q, "get ad type, inter identified");
        return AdType.INTERSTITIAL;
    }

    /* renamed from: b */
    public static void m25399b(Activity activity) {
        Logger.m26788d(f38783q, "report landing page loaded. activity: ", activity);
        C5628o m25608r = SafeDK.getInstance().m25152z().m25608r(SdksMapping.getSdkPackageByClass(activity.getClass().getName()));
        if (m25608r != null && m25608r.f40521ao) {
            m25608r.m25747i().m26509a(C5626m.f40482r, new C5626m.a("ads", Integer.toString(SafeDK.getInstance().m25089A().m25337j() + 1 + SafeDK.getInstance().m25091C().m25657f())), new C5626m.a(C5626m.f40450T, activity.getClass().getCanonicalName()));
        }
    }

    /* renamed from: c */
    public static void m25408c(Activity activity) {
        Logger.m26788d(f38783q, "report landing page removed. activity: ", activity);
        C5628o m25608r = SafeDK.getInstance().m25152z().m25608r(SdksMapping.getSdkPackageByClass(activity.getClass().getName()));
        if (m25608r != null && m25608r.f40521ao) {
            m25608r.m25747i().m26509a(C5626m.f40483s, new C5626m.a[0]);
        }
    }

    public static void onMobileFuseSetState(String state) {
        Logger.m26788d(f38783q, "on mobilefuse set state - state= ", state);
        if (!TextUtils.isEmpty(state) && state.equals("EXPANDED")) {
            try {
                Logger.m26788d(f38783q, "on mobilefuse set state - calling handle redirect (intent)");
                m25382a(C5666h.f41160E, (String) null, (String) null, RedirectEvent.f40731i);
            } catch (Throwable th) {
                Logger.m26790e(f38783q, "on mobilefuse set state exception", th);
            }
        }
    }

    public static void onMobileFuseFullscreenChanged(boolean isChanged) {
        Logger.m26788d(f38783q, "on mobilefuse fullscreen changed - is changed= ", Boolean.valueOf(isChanged));
        if (SafeDK.m25065ab() && isChanged) {
            try {
                Logger.m26788d(f38783q, "on mobilefuse fullscreen changed - calling handle redirect");
                m25441t(C5666h.f41160E);
            } catch (Throwable th) {
                Logger.m26790e(f38783q, "on mobilefuse fullscreen changed exception", th);
            }
        }
    }

    public static void onBidMachineOnExpandIntention(WebView expandedWebview) {
        try {
            Logger.m26788d(f38783q, "on bidMachine on expand intention - calling handle redirect (intent), expanded webview: ", expandedWebview);
            m25382a(C5666h.f41157B, (String) null, m25366a((Object) expandedWebview), RedirectEvent.f40731i);
        } catch (Throwable th) {
            Logger.m26790e(f38783q, "on bidMachine on expand intention exception", th);
        }
    }

    public static void onBidMachineOnExpanded() {
        try {
            Logger.m26788d(f38783q, "on bidMachine on expanded - calling handle redirect (intent)");
            m25382a(C5666h.f41157B, (String) null, (String) null, RedirectEvent.f40731i);
        } catch (Throwable th) {
            Logger.m26790e(f38783q, "on bidMachine on expanded exception", th);
        }
    }

    public static void onBidMachineOnClose() {
        try {
            Logger.m26788d(f38783q, "on bidMachine on close - calling handle redirect");
            if (SafeDK.m25065ab()) {
                m25441t(C5666h.f41157B);
            }
        } catch (Throwable th) {
            Logger.m26790e(f38783q, "on bidMachine on close exception", th);
        }
    }

    public static void onMintegralNativeController(final Object instance, final JSONObject object) {
        Logger.m26788d(f38783q, "on mintegral native controller - instance= ", instance);
        if (instance != null && object != null) {
            f38761H.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.safedk.android.analytics.brandsafety.creatives.discoveries.k.a(instance, object);
                    } catch (Throwable th) {
                        Logger.m26790e(BrandSafetyUtils.f38783q, "on mintegral native controller exception", th);
                    }
                }
            });
        }
    }

    public static void onPubmaticNativeCall(final WebView webview, final String message) {
        Logger.m26788d(f38783q, "on pubmatic native call - webview: ", webview, ", message:", message);
        f38761H.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BrandSafetyUtils.3
            @Override // java.lang.Runnable
            public void run() {
                RedirectDetails.RedirectType redirectType;
                try {
                    JSONObject jSONObject = new JSONObject(message);
                    String string = jSONObject.getString("name");
                    if (string.equals("open")) {
                        redirectType = RedirectDetails.RedirectType.REDIRECT;
                    } else if (string.equals("expand")) {
                        redirectType = RedirectDetails.RedirectType.EXPAND;
                    } else {
                        return;
                    }
                    BrandSafetyUtils.m25377a(C5666h.f41161F, webview, jSONObject.getJSONObject("params").getString("url"), redirectType, "NativeCall");
                } catch (Exception e) {
                    Logger.m26788d(BrandSafetyUtils.f38783q, "on pubmatic native call - webview: ", webview, ", failed to parse message", e);
                }
            }
        });
    }

    public static void onWindVaneSignalCommunicationHandleMessage(String sdkPackageName, Object obj, Message msg) {
        Throwable th;
        boolean z = true;
        try {
            Logger.m26788d(f38783q, "onWindVaneSignalCommunicationHandleMessage, sdk: ", sdkPackageName, ", calling obj: ", obj, ", msg: ", msg);
            Object obj2 = msg.obj;
            Class<?> cls = obj2.getClass();
            ArrayList arrayList = new ArrayList();
            Field[] declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            String str = null;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                try {
                    field.setAccessible(z);
                    Object obj3 = field.get(obj2);
                    String obj4 = obj3 != null ? obj3.toString() : "null";
                    try {
                        if (obj4.length() > 128) {
                            try {
                                obj4 = obj4.substring(0, 125) + "...";
                            } catch (Throwable th2) {
                                th = th2;
                                Logger.m26788d(f38783q, "onWindVaneSignalCommunicationHandleMessage exception: ", th);
                                i++;
                                z = true;
                            }
                        }
                        arrayList.add(obj4);
                        Object[] objArr = new Object[4];
                        objArr[0] = "onWindVaneSignalCommunicationHandleMessage, fieldObj class: ";
                        objArr[1] = obj3 != null ? obj3.getClass() : "null";
                        objArr[2] = ", value: ";
                        objArr[3] = obj3;
                        Logger.m26788d(f38783q, objArr);
                        if (obj3 instanceof WebView) {
                            String m25366a = m25366a(obj3);
                            try {
                                Logger.m26788d(f38783q, "onWindVaneSignalCommunicationHandleMessage, found webview address: ", m25366a);
                                str = m25366a;
                            } catch (Throwable th3) {
                                th = th3;
                                str = m25366a;
                                th = th;
                                Logger.m26788d(f38783q, "onWindVaneSignalCommunicationHandleMessage exception: ", th);
                                i++;
                                z = true;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
                i++;
                z = true;
            }
            BannerFinder.m25272a(str, arrayList);
        } catch (Throwable th6) {
            Logger.m26788d(f38783q, "onWindVaneSignalCommunicationHandleMessage exception: ", th6);
        }
    }
}
