package com.safedk.android.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.webkit.URLUtil;
import android.webkit.WebView;
import androidx.media3.common.C1848C;
import com.adjust.sdk.Constants;
import com.applovin.mediation.ads.MaxAdView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C4933c7;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import java.util.Stack;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.utils.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5672n {

    /* renamed from: A */
    private static final String f41216A = "samsungapps://ProductDetail/";

    /* renamed from: B */
    private static final String f41217B = "http://play.google.com/store/apps/details?id=";

    /* renamed from: C */
    private static final String f41218C = "https://play.google.com/store/apps/details?id=";

    /* renamed from: a */
    public static final String f41220a = "UNKNOWN_PROCESS";

    /* renamed from: b */
    public static final String f41221b = "data:text/html";

    /* renamed from: c */
    public static final String f41222c = "Accept";

    /* renamed from: e */
    public static final String f41224e = "text:";

    /* renamed from: f */
    public static final String f41225f = "java.lang.String";

    /* renamed from: h */
    private static final String f41227h = "Utils";

    /* renamed from: i */
    private static boolean f41228i = false;

    /* renamed from: k */
    private static final String f41230k = "com.applovin.sdk.AppLovinSdk";

    /* renamed from: l */
    private static final String f41231l = "VERSION";

    /* renamed from: m */
    private static final String f41232m = "video/";

    /* renamed from: r */
    private static final String f41237r = "https://www.youtube.com/watch?v=";

    /* renamed from: u */
    private static String f41240u = null;

    /* renamed from: y */
    private static final String f41244y = "market://details?id=";

    /* renamed from: z */
    private static final String f41245z = "amzn://apps/android?p=";

    /* renamed from: j */
    private static boolean f41229j = false;

    /* renamed from: d */
    public static final String f41223d = "mp4";

    /* renamed from: n */
    private static final String[] f41233n = {"jpg", "jpeg", "gif", "png", f41223d, "m4v", "js", "css", CreativeInfo.f40166al, "mkv", "3gp", "3gpp", "webm", "mp3", "htm", "svg", "3g2", "avi", "mpg", "mpeg", "mov", "qt", "zip", "webp", "raw", "image"};

    /* renamed from: o */
    private static final HashSet<String> f41234o = new HashSet<>(Arrays.asList(f41233n));

    /* renamed from: p */
    private static final String[] f41235p = {"image"};

    /* renamed from: q */
    private static final HashSet<String> f41236q = new HashSet<>(Arrays.asList(f41235p));

    /* renamed from: s */
    private static final List<String> f41238s = Arrays.asList("gif", "jpg", "jpeg", "png", "bmp", "webp");

    /* renamed from: t */
    private static final List<String> f41239t = Arrays.asList(f41223d, "m4v", "webm", "avi", "mpg", "mpeg", "mov", "qt", "3gp", "3gpp");

    /* renamed from: g */
    static Map<String, String> f41226g = new HashMap<String, String>() { // from class: com.safedk.android.utils.Utils$1
        {
            put("sms", "SMS MMS");
            put("calllog", "Call Log");
            put("packagemanager", "User Apps");
            put("advertising_identifier", "Identifier for Advertising");
        }
    };

    /* renamed from: v */
    private static final String[] f41241v = {"expire", "ei", "sig", "lsig", C4933c7.f34722p1, "lmt", "cpn"};

    /* renamed from: w */
    private static final String[] f41242w = {f41223d, "m4v", "mkv", "3gp", "3gpp", "webm", "mov"};

    /* renamed from: x */
    private static final String[] f41243x = {"jpg", "jpeg", "gif", "png", f41223d, "m4v", "mkv", "3gp", "3gpp", "webm", "mp3", "htm", "js", "css", CreativeInfo.f40166al, "svg", "3g2", "avi", "mpg", "mpeg", "mov", "qt", "zip", "webp"};

    /* renamed from: D */
    private static final Map<String, String> f41219D = new HashMap();

    static {
        f41219D.put(f41244y, f41218C);
        f41219D.put(f41245z, "https://www.amazon.com/gp/mas/dl/android?p=");
        f41219D.put(f41216A, "https://www.samsungapps.com/appquery/appDetail.as?appId=");
        f41219D.put(f41217B, f41217B);
        f41219D.put(f41218C, f41218C);
    }

    /* renamed from: a */
    public static String m26950a() {
        if (f41240u == null) {
            f41240u = m26956a(f41230k, f41231l);
        }
        return f41240u;
    }

    /* renamed from: a */
    public static Object m26949a(Object obj, String str) {
        Object obj2;
        try {
            Field m26962a = m26962a((Class) obj.getClass(), str);
            m26962a.setAccessible(true);
            obj2 = m26962a.get(obj);
        } catch (NoSuchFieldException e) {
            obj2 = null;
        } catch (Exception e2) {
            e = e2;
            obj2 = null;
        }
        try {
            Logger.m26788d("reflection", str, " = ", obj2);
        } catch (NoSuchFieldException e3) {
            Logger.m26796w(f41227h, "Failed to get reflection field:", str);
            return obj2;
        } catch (Exception e4) {
            e = e4;
            Logger.m26790e(f41227h, "Failed to get reflection field value", e);
            return obj2;
        }
        return obj2;
    }

    /* renamed from: a */
    private static Field m26962a(Class cls, String str) throws NoSuchFieldException {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Class superclass = cls.getSuperclass();
            if (superclass == null) {
                throw e;
            }
            return m26962a(superclass, str);
        }
    }

    /* renamed from: a */
    public static String m26956a(String str, String str2) {
        String str3 = null;
        try {
            Field declaredField = Class.forName(str).getDeclaredField(str2);
            declaredField.setAccessible(true);
            if (declaredField.isAccessible()) {
                str3 = (String) declaredField.get(null);
                return str3;
            }
            return "";
        } catch (ClassNotFoundException e) {
            Logger.m26788d(f41227h, "Error retrieving field value. Class name :", str, ", field name :", str2, e);
            return str3;
        } catch (IllegalAccessException e2) {
            Logger.m26790e(f41227h, "Error retrieving field value. Class name :", str, ", field name :", str2, e2);
            return str3;
        } catch (IllegalArgumentException e3) {
            Logger.m26790e(f41227h, "Error retrieving field value. Class name :", str, ", field name :", str2, e3);
            return str3;
        } catch (NoSuchFieldException e4) {
            Logger.m26790e(f41227h, "Error retrieving field value. Class name :", str, ", field name :", str2, e4);
            return str3;
        } catch (SecurityException e5) {
            Logger.m26790e(f41227h, "Error retrieving field value. Class name :", str, ", field name :", str2, e5);
            return str3;
        }
    }

    /* renamed from: b */
    public static Object m26981b(Object obj, String str) {
        Object obj2;
        try {
            Method method = obj.getClass().getMethod(str, new Class[0]);
            method.setAccessible(true);
            obj2 = method.invoke(obj, new Object[0]);
            try {
                Logger.m26788d("reflection", str, " ", obj2);
            } catch (NoSuchMethodException e) {
                e = e;
                Logger.m26788d("reflection", "exception - no such method: ", e);
                return obj2;
            } catch (Exception e2) {
                e = e2;
                Logger.m26788d("reflection", "exception: ", e);
                return obj2;
            }
        } catch (NoSuchMethodException e3) {
            e = e3;
            obj2 = null;
        } catch (Exception e4) {
            e = e4;
            obj2 = null;
        }
        return obj2;
    }

    /* renamed from: b */
    public static long m26979b() {
        return m26945a(System.currentTimeMillis());
    }

    /* renamed from: a */
    public static long m26945a(long j) {
        return (j / 60000) * 60;
    }

    /* renamed from: b */
    public static long m26980b(long j) {
        return j / 1000;
    }

    /* renamed from: a */
    public static boolean m26977a(ArrayList<StatsEvent> arrayList) {
        int i = 0;
        while (i < arrayList.size() - 1) {
            StatsEvent statsEvent = arrayList.get(i);
            i++;
            StatsEvent statsEvent2 = arrayList.get(i);
            int compareTo = statsEvent.compareTo(statsEvent2);
            if (compareTo > 0) {
                Logger.m26790e(f41227h, "failed sort. first: ", statsEvent, " second: ", statsEvent2);
                Logger.m26790e(f41227h, "compare score: ", Integer.valueOf(compareTo));
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static String m26954a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, Constants.ENCODING);
            char[] cArr = new char[C1848C.DEFAULT_BUFFER_SEGMENT_SIZE];
            while (true) {
                int read = inputStreamReader.read(cArr);
                if (read == -1) {
                    break;
                }
                sb.append(cArr, 0, read);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            Logger.m26790e(f41227h, "Failed to read configuration from input stream", e);
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static long m26992c(long j) {
        return (j / 60) * 60000;
    }

    /* renamed from: a */
    public static String m26951a(Context context) {
        String str = "";
        int myPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == myPid) {
                    str = next.processName;
                    break;
                }
            }
        }
        if (str.equals("")) {
            return f41220a;
        }
        return str;
    }

    /* renamed from: a */
    public static String m26955a(String str) {
        String str2 = f41226g.get(str);
        return TextUtils.isEmpty(str2) ? C5669k.m26920d(str) : str2;
    }

    /* renamed from: a */
    public static DisplayMetrics m26946a(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } catch (Throwable th) {
            Logger.m26790e(f41227h, "error during display metrics extraction");
        }
        return displayMetrics;
    }

    /* renamed from: b */
    public static Map<String, String> m26986b(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, (String) jSONObject.get(next));
                }
            } catch (JSONException e) {
                Logger.m26790e(f41227h, "exception while parsing json string to map", e);
                return null;
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static JSONObject m26967a(Map<String, String> map) {
        try {
            return new JSONObject(map.toString());
        } catch (JSONException e) {
            Logger.m26790e(f41227h, "exception while parsing map to JSON object", e);
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m26999c(String str) {
        String m26922e = C5669k.m26922e(str);
        if (TextUtils.isEmpty(m26922e)) {
            return false;
        }
        return f41234o.contains(m26922e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e8, code lost:
    
        if (m26943E(r10) != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m26975a(java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.utils.C5672n.m26975a(java.lang.String, java.util.Map):boolean");
    }

    /* renamed from: C */
    private static boolean m26941C(String str) {
        String[] strArr = C5614g.m26223a().get(C5614g.f40090c);
        if (strArr != null) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    Logger.m26788d(f41227h, "url will be excluded (GENERAL_EXCLUSION_LIST) : ", str);
                    return true;
                }
            }
        }
        String[] strArr2 = C5614g.m26223a().get(C5614g.f40089b);
        if (strArr2 != null) {
            for (String str3 : strArr2) {
                if (str.contains(str3)) {
                    Logger.m26788d(f41227h, "url will be excluded (ATTRIBUTION_URLS): ", str);
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: D */
    private static boolean m26942D(String str) {
        Logger.m26788d(f41227h, "header contains image mime type, headerValue = ", str, ", list: ", SafeDK.getInstance().m25148v().toString());
        Iterator<String> it = SafeDK.getInstance().m25148v().iterator();
        while (it.hasNext()) {
            if (str.contains("image/" + it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: E */
    private static boolean m26943E(String str) {
        Logger.m26788d(f41227h, "header contains audio mime type, headerValue = ", str, ", list: ", SafeDK.getInstance().m25149w().toString());
        Iterator<String> it = SafeDK.getInstance().m25149w().iterator();
        while (it.hasNext()) {
            if (str.contains("audio/" + it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static String m27001d(String str) {
        return String.format(Locale.ENGLISH, "https://www.youtube.com/watch?v=%s", str);
    }

    /* renamed from: e */
    public static ArrayList<String> m27006e(String str) {
        String replaceAll;
        new ArrayList();
        StringBuffer stringBuffer = new StringBuffer(str);
        try {
            try {
                Logger.printFullVerboseLog(f41227h, "extract Urls from source with unicode unescape started, source length ", Integer.valueOf(str.length()));
                Matcher matcher = C5665g.m26873a("\\\\x3c(?:!DOCTYPE(?:.?))html\\\\x3e(.*?)(\\\\x3c/html\\\\x3e)").matcher(str);
                while (matcher.find()) {
                    stringBuffer.replace(matcher.start(), matcher.end(), C5669k.m26904a(str.substring(matcher.start(), matcher.end())));
                }
            } catch (Throwable th) {
                Logger.m26788d(f41227h, "Exception in extract Urls from source with unicode unescape, : ", th.getMessage(), th);
            }
            return m27007f(replaceAll);
        } finally {
            m27007f(C5669k.m26926g(stringBuffer.toString()).replaceAll("\\/\\*(.*?)\\*\\/", ""));
        }
    }

    /* renamed from: f */
    public static ArrayList<String> m27007f(String str) {
        HashSet hashSet = new HashSet();
        if (TextUtils.isEmpty(str)) {
            return new ArrayList<>();
        }
        try {
            Matcher matcher = C5665g.m26873a("((http|https|gmsg)(:|%3A)\\\\*(/|%2F)\\\\*(/|%2F).*?)(?:;frame-src| alt|(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)|(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)|(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)|(?:%5B|\\\\+x5B|\\[|\\\\n)|(?:%5D|\\\\+x5D|\\])|\\)|[\n\r\t\\x{0001}-\\x{001f}\\x{fffd}])").matcher(str);
            while (matcher.find()) {
                String m26926g = C5669k.m26926g(matcher.group(1).replace("\\/", "/"));
                if (URLUtil.isValidUrl(m26926g)) {
                    hashSet.add(m26926g);
                } else {
                    try {
                        String decode = URLDecoder.decode(m26926g, Constants.ENCODING);
                        if (URLUtil.isValidUrl(decode)) {
                            hashSet.add(decode);
                        }
                    } catch (IllegalArgumentException e) {
                        Logger.m26788d(f41227h, "extract urls from html - illegal argument exception occurred while decoding, so adding the original url instead: ", m26926g);
                        hashSet.add(m26926g);
                    }
                }
            }
            Logger.printFullVerboseLog(f41227h, "extract urls from html found: ", hashSet);
        } catch (Throwable th) {
            Logger.m26788d(f41227h, "extract urls from html - exception when decoding url: ", th.getMessage());
        }
        return new ArrayList<>(hashSet);
    }

    /* renamed from: g */
    public static ArrayList<String> m27008g(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (str != null) {
            Logger.printFullVerboseLog(f41227h, "extract urls from source with special chars: , source: ", str);
            Matcher matcher = C5665g.m26873a("(https?:\\\\*\\/\\\\*\\/.*?)(?:;frame-src|(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)|(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)|(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)|\\s?(?:%5D|\\\\+x5D|\\]){2})").matcher(str);
            while (matcher.find()) {
                arrayList.add(matcher.group(1).replace("\\/", "/"));
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static ArrayList<String> m27009h(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (str != null) {
            try {
                Pattern m26873a = C5665g.m26873a("data:([a-zA-Z]*\\/[a-zA-Z1-9]*);?([\\s\\S]*?;)base64,([^\\\"\\')]*)");
                Logger.m26794v(f41227h, "extract base64 encoded resource from source. regex pattern: ", m26873a);
                Matcher matcher = m26873a.matcher(str);
                while (matcher.find()) {
                    String group = matcher.group(2);
                    int m26944F = m26944F(group);
                    Logger.m26794v(f41227h, "base64 encoded resource from source found. Hash: ", Integer.valueOf(m26944F), " , resource: ", group);
                    arrayList.add(matcher.group(1) + ":" + m26944F);
                }
            } catch (Throwable th) {
                Logger.m26788d(f41227h, "Exception in base64 encoded resource extraction ", th.getMessage());
            }
        }
        return arrayList;
    }

    /* renamed from: F */
    private static int m26944F(String str) {
        if (str.length() == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            i = (((i << 5) - i) + str.charAt(i2)) | 0;
        }
        return i;
    }

    /* renamed from: a */
    public static String m26960a(Pattern pattern, String str, int i) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find() && matcher.groupCount() >= i) {
            return matcher.group(i);
        }
        return null;
    }

    /* renamed from: b */
    public static List<String> m26985b(Pattern pattern, String str, int i) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            arrayList.add(matcher.group(i));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static List<String> m26965a(Pattern pattern, String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            arrayList.add(matcher.group());
        }
        return arrayList;
    }

    /* renamed from: b */
    public static List<Integer> m26984b(Pattern pattern, String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            arrayList.add(Integer.valueOf(matcher.start()));
        }
        return arrayList;
    }

    /* renamed from: c */
    public static List<MatchResult> m26996c(Pattern pattern, String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            arrayList.add(matcher.toMatchResult());
        }
        return arrayList;
    }

    /* renamed from: d */
    public static boolean m27003d(Pattern pattern, String str) {
        return pattern.matcher(str).find();
    }

    /* renamed from: e */
    public static String m27005e(Pattern pattern, String str) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find() && matcher.groupCount() > 0) {
            String group = matcher.group(1);
            Logger.m26788d(f41227h, "match for pattern: ", group);
            return group;
        }
        return null;
    }

    /* renamed from: i */
    public static boolean m27010i(String str) {
        return m27003d(C5665g.m26873a("(https?:\\/\\/.*?).googlevideo.com\\/videoplayback"), str);
    }

    /* renamed from: j */
    public static String m27011j(String str) {
        if (m27010i(str)) {
            for (String str2 : f41241v) {
                str = C5669k.m26925f(str, str2);
            }
        }
        return str;
    }

    /* renamed from: a */
    public static String m26953a(View view) {
        if (view == null) {
            return "";
        }
        return view.getClass().getName() + " " + BrandSafetyUtils.m25366a(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static View m26947a(String str, String str2, View view) {
        try {
        } catch (Throwable th) {
            Logger.m26790e(str, str2, " exception in get absolute parent (input param is ", view, "' , error : ", th.getMessage());
        }
        if (view.getParent() == null) {
            return view;
        }
        ViewParent parent = view.getParent();
        Logger.m26788d(str, str2, " get absolute parent, new view parent : ", parent);
        ViewParent viewParent = parent;
        while (viewParent.getParent() != null) {
            ViewParent parent2 = viewParent.getParent();
            Logger.m26788d(str, str2, " get absolute parent, new parent : ", parent2);
            viewParent = parent2;
        }
        view = (View) viewParent;
        Logger.m26788d(str, str2, " get absolute parent returning ", view);
        return view;
    }

    /* renamed from: b */
    public static boolean m26988b(View view) {
        try {
        } catch (Throwable th) {
            Logger.m26790e(f41227h, "exception in get absolute parent (input param is ", view, "' , error : ", th.getMessage());
        }
        if (view.getParent() == null) {
            return false;
        }
        if (view instanceof MaxAdView) {
            return true;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof MaxAdView) {
            return true;
        }
        while (parent.getParent() != null) {
            parent = parent.getParent();
            if (parent instanceof MaxAdView) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static MaxAdView m26993c(View view) {
        if (view != null) {
            try {
            } catch (Throwable th) {
                Logger.m26790e(f41227h, "exception in get absolute parent (input param is ", view, "' , error : ", th.getMessage());
            }
            if (view.getParent() != null) {
                if (view instanceof MaxAdView) {
                    return (MaxAdView) view;
                }
                ViewParent parent = view.getParent();
                if (parent instanceof MaxAdView) {
                    return (MaxAdView) parent;
                }
                while (parent.getParent() != null) {
                    parent = parent.getParent();
                    if (parent instanceof MaxAdView) {
                        return (MaxAdView) parent;
                    }
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m26969a(SortedMap<Integer, List<String>> sortedMap, int i, String str) {
        if (!sortedMap.containsKey(Integer.valueOf(i))) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            sortedMap.put(Integer.valueOf(i), arrayList);
            return;
        }
        sortedMap.get(Integer.valueOf(i)).add(str);
    }

    /* renamed from: k */
    public static boolean m27012k(String str) {
        if (str == null) {
            return false;
        }
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m26973a(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof URL) {
            return true;
        }
        try {
            new URL((String) obj);
            return true;
        } catch (MalformedURLException e) {
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m26997c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* renamed from: a */
    public static JSONObject m26966a(Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            try {
                Object obj = bundle.get(str);
                if (obj instanceof Bundle) {
                    jSONObject.put(str, m26966a((Bundle) obj));
                } else {
                    jSONObject.put(str, obj);
                }
            } catch (JSONException e) {
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static String m26952a(Intent intent) {
        if (intent == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("action: ");
        sb.append(intent.getAction());
        sb.append(" data: ");
        sb.append(intent.getDataString());
        sb.append(" extras: ");
        if (intent.getExtras() != null) {
            for (String str : intent.getExtras().keySet()) {
                sb.append(str);
                sb.append("=");
                sb.append(intent.getExtras().get(str));
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    /* renamed from: l */
    public static boolean m27013l(String str) {
        try {
            new JSONObject(str);
            return true;
        } catch (JSONException e) {
            return false;
        }
    }

    /* renamed from: m */
    public static boolean m27014m(String str) {
        try {
            new JSONArray(str);
            return true;
        } catch (JSONException e) {
            return false;
        }
    }

    /* renamed from: n */
    public static boolean m27015n(String str) {
        return m27013l(str) || m27014m(str);
    }

    /* renamed from: o */
    public static String m27016o(String str) {
        Logger.m26788d(f41227h, "getStorePackageIdFromUrl started, url =  ", str);
        String str2 = null;
        if (m27017p(str)) {
            if (str.contains(f41244y) || str.contains(f41217B) || str.contains(f41218C)) {
                str2 = C5669k.m26921d(str, "id");
            } else if (str.contains(f41245z)) {
                str2 = C5669k.m26921d(str, "p");
            } else if (str.contains(f41216A)) {
                str2 = C5669k.m26921d(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
            }
            Logger.m26788d(f41227h, "getStorePackageIdFromUrl extracted packageId ", str2, ", for url ", str);
            return str2;
        }
        Logger.m26788d(f41227h, "getStorePackageIdFromUrl url is not a store url. url : ", str);
        return null;
    }

    /* renamed from: p */
    public static boolean m27017p(String str) {
        if (str == null) {
            return false;
        }
        for (String str2 : f41219D.keySet()) {
            if (str.startsWith(str2) || str.startsWith(f41219D.get(str2))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q */
    public static String m27018q(String str) {
        for (String str2 : f41219D.keySet()) {
            if (str.startsWith(str2)) {
                return str.replace(str2, f41219D.get(str2));
            }
        }
        return str;
    }

    /* renamed from: r */
    public static String m27019r(String str) {
        int indexOf;
        for (String str2 : f41219D.keySet()) {
            if (str.startsWith(str2)) {
                String replace = str.replace(str2, "");
                int indexOf2 = replace.indexOf(63);
                if (indexOf2 < 0) {
                    indexOf2 = replace.indexOf(38);
                }
                if (indexOf2 > 0) {
                    return str2 + replace.substring(0, indexOf2);
                }
                return str;
            }
            if (str.startsWith(f41219D.get(str2)) && (indexOf = str.indexOf(38)) > 0) {
                str = str.substring(0, indexOf);
            }
        }
        return str;
    }

    /* renamed from: s */
    public static boolean m27020s(String str) {
        boolean z;
        if (str == null) {
            return false;
        }
        String lowerCase = C5669k.m26918c(str).toLowerCase();
        String[] strArr = f41242w;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i < length) {
                if (!lowerCase.endsWith("." + strArr[i])) {
                    i++;
                } else {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        Logger.m26788d(f41227h, "is video media uri returned ", Boolean.valueOf(z), " for url = ", str);
        return z;
    }

    /* renamed from: t */
    public static String m27021t(String str) {
        if (str == null) {
            return null;
        }
        if (str.contains("%3F") && !str.contains("?")) {
            str = str.replace("%3F", "?");
        }
        String lowerCase = C5669k.m26918c(str).toLowerCase();
        for (String str2 : f41242w) {
            if (lowerCase.endsWith("." + str2)) {
                Logger.m26788d(f41227h, "get video media extension returned ", str2, " for url = ", str);
                return str2;
            }
        }
        return null;
    }

    /* renamed from: u */
    public static boolean m27022u(String str) {
        boolean z = false;
        for (String str2 : f41243x) {
            if (str.endsWith(str2)) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: d */
    public static String m27000d() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date());
    }

    /* renamed from: e */
    public static String m27004e() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date());
    }

    /* renamed from: a */
    public static String m26958a(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.getDefault()).format(date);
    }

    /* renamed from: v */
    public static String m27023v(String str) {
        try {
            Date date = new Date(new File(str).lastModified());
            if (date != null) {
                return m26958a(date);
            }
            return "NA";
        } catch (Throwable th) {
            Logger.m26788d(f41227h, "Error extracting file last modified date from file ", str, " : ", th.getMessage(), th);
            return "NA";
        }
    }

    /* renamed from: a */
    public static String m26961a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                stringBuffer.append('0');
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static boolean m26974a(String str, List<String> list) {
        if (str != null && list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: w */
    public static boolean m27024w(String str) {
        String m26918c = C5669k.m26918c(str);
        Iterator<String> it = f41238s.iterator();
        while (it.hasNext()) {
            if (m26918c.endsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    public static boolean m27025x(String str) {
        if (str.startsWith("text:")) {
            return false;
        }
        if (str.startsWith(CreativeInfo.f40171aq)) {
            return true;
        }
        String m26918c = C5669k.m26918c(str);
        Iterator<String> it = f41239t.iterator();
        while (it.hasNext()) {
            if (m26918c.endsWith("." + it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m26970a(float f, float f2) {
        if (f2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return false;
        }
        double d = f / f2;
        return (d >= 6.0d && d <= 8.4d) || (d >= 12.0d && d <= 15.0d);
    }

    /* renamed from: b */
    public static boolean m26987b(float f, float f2) {
        if (f2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return false;
        }
        double d = f / f2;
        return d >= 1.1d && d <= 1.3d;
    }

    /* renamed from: d */
    public static boolean m27002d(View view) {
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            while (parent != null) {
                Logger.m26788d(f41227h, "is webview inside max ad view, view parent: ", parent);
                if (parent instanceof MaxAdView) {
                    Logger.m26788d(f41227h, "is webview inside max ad view, max ad view found: ", parent);
                    return true;
                }
                if (parent.getParent() != null) {
                    parent = parent.getParent();
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m26990b(String str, Map<String, String> map) {
        String str2;
        Logger.m26788d(f41227h, "is video file?, url: ", str, ", headers: ", map);
        if (map != null && map.containsKey(f41222c) && (str2 = map.get(f41222c)) != null && str2.length() > 0 && str2.contains(f41232m)) {
            Logger.m26788d(f41227h, "identified video header, url: ", str, ", headers: ", map);
            return true;
        }
        if (str == null || !m27025x(str)) {
            return false;
        }
        Logger.m26788d(f41227h, "identified video extension, url: ", str);
        return true;
    }

    /* renamed from: y */
    public static String m27026y(String str) {
        if (m26990b(str, (Map<String, String>) null)) {
            if (!str.startsWith(CreativeInfo.f40171aq)) {
                str = CreativeInfo.f40171aq + str;
            }
            Logger.m26788d(f41227h, "video resource found : ", str);
        }
        return str;
    }

    /* renamed from: a */
    public static String m26957a(String str, Pattern pattern, int i, String str2) {
        Stack stack = new Stack();
        Stack stack2 = new Stack();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            stack.push(Integer.valueOf(matcher.start(i)));
            stack2.push(Integer.valueOf(matcher.end(i)));
        }
        StringBuilder sb = new StringBuilder(str);
        while (!stack.isEmpty()) {
            int intValue = ((Integer) stack.pop()).intValue();
            int intValue2 = ((Integer) stack2.pop()).intValue();
            if (intValue >= 0 && intValue2 >= 0) {
                Logger.m26788d(f41227h, "replacing text of matching group. removing :  ", str.substring(intValue, intValue2));
                sb.replace(intValue, intValue2, str2);
            }
        }
        return sb.toString();
    }

    /* renamed from: z */
    public static String m27027z(String str) {
        if (str != null) {
            String m26939A = m26939A(str);
            if (m26939A.contains("?") && str.contains("%3F") && m26939A.indexOf("?") <= str.indexOf("%3F")) {
                Logger.m26788d(f41227h, "decode URL if needed: ", str);
                return m26939A;
            }
        }
        return str;
    }

    /* renamed from: A */
    public static String m26939A(String str) {
        if (str != null) {
            try {
                return URLDecoder.decode(str, Constants.ENCODING);
            } catch (Throwable th) {
                Logger.m26788d(f41227h, "Exception decoding url ", str, " : ", th.getMessage());
            }
        }
        return str;
    }

    /* renamed from: a */
    public static boolean m26978a(Collection<?> collection) {
        return collection == null || collection.size() == 0;
    }

    /* renamed from: a */
    public static String m26959a(Map<?, WeakReference<WebView>> map, boolean z) {
        StringBuilder sb = new StringBuilder("{");
        Iterator<Map.Entry<?, WeakReference<WebView>>> it = map.entrySet().iterator();
        for (int i = 0; i < map.size(); i++) {
            Map.Entry<?, WeakReference<WebView>> next = it.next();
            sb.append(next.getKey());
            sb.append("=");
            if (next.getValue() != null && next.getValue().get() != null) {
                if (z) {
                    sb.append(BrandSafetyUtils.m25366a((Object) next.getValue().get()));
                } else {
                    sb.append(next.getValue().get().toString());
                }
            } else {
                sb.append("null");
            }
            if (i < map.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: a */
    public static ArrayList<String> m26963a(Collection<String> collection, int i) {
        return m26964a(collection, 0, i);
    }

    /* renamed from: a */
    public static ArrayList<String> m26964a(Collection<String> collection, int i, int i2) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().substring(i, i2));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static boolean m26976a(Reference<?> reference) {
        return (reference == null || reference.get() == null) ? false : true;
    }

    /* renamed from: b */
    public static String m26983b(Object obj) {
        return obj == null ? "null" : obj.toString();
    }

    /* renamed from: a */
    public static boolean m26972a(WebView webView) {
        MaxAdView m26993c = m26993c(webView);
        if (m26993c != null) {
            String m25366a = BrandSafetyUtils.m25366a(m26993c);
            SafeDK.getInstance().m25089A();
            if (BannerFinder.m25296f().containsKey(m25366a)) {
                SafeDK.getInstance().m25089A();
                if (BannerFinder.m25296f().get(m25366a) != null) {
                    SafeDK.getInstance().m25089A();
                    if (BannerFinder.m25296f().get(m25366a).equals(BrandSafetyUtils.AdType.MREC)) {
                        SafeDK.getInstance().m25089A();
                        Logger.m26788d(f41227h, "isMrecWebView returned true for webview = ", webView, ", maxAdViewAddress = ", m25366a, ", getMaxAdViewAddressToAdType= ", BannerFinder.m25296f().toString());
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static byte[] m26991b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* renamed from: a */
    public static void m26968a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                Logger.m26788d(f41227h, "Error closing stream", e);
            }
        }
    }

    /* renamed from: a */
    public static Boolean m26948a(Bundle bundle, String str) {
        Object obj = bundle.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    /* renamed from: b */
    public static String m26982b(Bundle bundle, String str) {
        Object obj = bundle.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* renamed from: c */
    public static HashSet<String> m26995c(Bundle bundle, String str) {
        Object obj = bundle.get(str);
        if (obj instanceof ArrayList) {
            return new HashSet<>((ArrayList) obj);
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m26971a(MediaPlayer mediaPlayer) {
        if (mediaPlayer == null) {
            return false;
        }
        try {
            boolean z = mediaPlayer.isPlaying() && (mediaPlayer.getVideoWidth() > 0 && mediaPlayer.getVideoHeight() > 0);
            if (z) {
                Logger.m26788d(f41227h, "Video is playing");
            }
            return z;
        } catch (Throwable th) {
            Logger.m26788d(f41227h, "Error trying to check if the media player is playing ", th);
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m26998c(Object obj, String str) {
        if (obj == null) {
            return false;
        }
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            if (str.equals(cls.getSimpleName())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: B */
    public static String m26940B(String str) {
        int indexOf = str.indexOf(63);
        if (indexOf != -1) {
            return str.substring(0, indexOf);
        }
        return str;
    }

    /* renamed from: b */
    public static boolean m26989b(String str, String str2) {
        for (String str3 : str2.split(",")) {
            if (str.startsWith(str3)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static String m26994c(String str, String str2) {
        for (String str3 : str2.split(",")) {
            if (str.startsWith(str3)) {
                return str3;
            }
        }
        return null;
    }
}
