package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class AppLovinBroadcastManager {

    /* renamed from: a */
    private static final Map f25504a = new HashMap();

    /* renamed from: b */
    private static final Map f25505b = new HashMap();

    /* renamed from: c */
    private static final ArrayList f25506c = new ArrayList();

    /* renamed from: d */
    private static final Handler f25507d = new HandlerC2759a(Looper.getMainLooper());

    public interface Receiver {
        void onReceive(Intent intent, Map<String, Object> map);
    }

    /* renamed from: com.applovin.impl.sdk.AppLovinBroadcastManager$a */
    public class HandlerC2759a extends Handler {
        public HandlerC2759a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                AppLovinBroadcastManager.m14186b();
            } else {
                super.handleMessage(message);
            }
        }
    }

    /* renamed from: com.applovin.impl.sdk.AppLovinBroadcastManager$b */
    public static class C2760b {

        /* renamed from: a */
        final Intent f25508a;

        /* renamed from: b */
        final Map f25509b;

        /* renamed from: c */
        final List f25510c;

        public C2760b(Intent intent, Map map, List list) {
            this.f25508a = intent;
            this.f25509b = map;
            this.f25510c = list;
        }
    }

    /* renamed from: com.applovin.impl.sdk.AppLovinBroadcastManager$c */
    public static class C2761c {

        /* renamed from: a */
        final IntentFilter f25511a;

        /* renamed from: b */
        final Receiver f25512b;

        /* renamed from: c */
        boolean f25513c;

        /* renamed from: d */
        boolean f25514d;

        public C2761c(IntentFilter intentFilter, Receiver receiver) {
            this.f25511a = intentFilter;
            this.f25512b = receiver;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m14186b() {
        int size;
        C2760b[] c2760bArr;
        while (true) {
            synchronized (f25504a) {
                try {
                    ArrayList arrayList = f25506c;
                    size = arrayList.size();
                    if (size <= 0) {
                        return;
                    }
                    c2760bArr = new C2760b[size];
                    arrayList.toArray(c2760bArr);
                    arrayList.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i = 0; i < size; i++) {
                C2760b c2760b = c2760bArr[i];
                if (c2760b != null) {
                    for (C2761c c2761c : c2760b.f25510c) {
                        if (c2761c != null && !c2761c.f25514d) {
                            c2761c.f25512b.onReceive(c2760b.f25508a, c2760b.f25509b);
                        }
                    }
                }
            }
        }
    }

    public static void registerReceiver(Receiver receiver, IntentFilter intentFilter) {
        Map map = f25504a;
        synchronized (map) {
            try {
                C2761c c2761c = new C2761c(intentFilter, receiver);
                ArrayList arrayList = (ArrayList) map.get(receiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    map.put(receiver, arrayList);
                }
                arrayList.add(c2761c);
                Iterator<String> actionsIterator = intentFilter.actionsIterator();
                while (actionsIterator.hasNext()) {
                    String next = actionsIterator.next();
                    Map map2 = f25505b;
                    ArrayList arrayList2 = (ArrayList) map2.get(next);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        map2.put(next, arrayList2);
                    }
                    arrayList2.add(c2761c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean sendBroadcast(Intent intent, Map<String, Object> map) {
        synchronized (f25504a) {
            try {
                List m14184a = m14184a(intent);
                if (m14184a == null) {
                    return false;
                }
                f25506c.add(new C2760b(intent, map, m14184a));
                Handler handler = f25507d;
                if (!handler.hasMessages(1)) {
                    handler.sendEmptyMessage(1);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void sendBroadcastSync(Intent intent, Map<String, Object> map) {
        List<C2761c> m14184a = m14184a(intent);
        if (m14184a == null) {
            return;
        }
        for (C2761c c2761c : m14184a) {
            if (!c2761c.f25514d) {
                c2761c.f25512b.onReceive(intent, map);
            }
        }
    }

    public static void sendBroadcastSyncWithPendingBroadcasts(Intent intent, Map<String, Object> map) {
        if (sendBroadcast(intent, map)) {
            m14186b();
        }
    }

    public static boolean sendBroadcastWithAdObject(String str, Object obj) {
        HashMap hashMap = new HashMap(1);
        hashMap.put("ad", obj);
        return sendBroadcast(new Intent(str), hashMap);
    }

    public static void unregisterReceiver(Receiver receiver) {
        Map map = f25504a;
        synchronized (map) {
            try {
                List<C2761c> list = (List) map.remove(receiver);
                if (list == null) {
                    return;
                }
                for (C2761c c2761c : list) {
                    c2761c.f25514d = true;
                    Iterator<String> actionsIterator = c2761c.f25511a.actionsIterator();
                    while (actionsIterator.hasNext()) {
                        String next = actionsIterator.next();
                        List list2 = (List) f25505b.get(next);
                        if (list2 != null) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (((C2761c) it.next()).f25512b == receiver) {
                                    c2761c.f25514d = true;
                                    it.remove();
                                }
                            }
                            if (list2.size() <= 0) {
                                f25505b.remove(next);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private static List m14184a(Intent intent) {
        synchronized (f25504a) {
            try {
                String action = intent.getAction();
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                List<C2761c> list = (List) f25505b.get(action);
                if (list == null) {
                    return null;
                }
                ArrayList arrayList = null;
                for (C2761c c2761c : list) {
                    if (!c2761c.f25513c && c2761c.f25511a.match(action, null, scheme, data, categories, "AppLovinBroadcastManager") >= 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(c2761c);
                        c2761c.f25513c = true;
                    }
                }
                if (arrayList == null) {
                    return null;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C2761c) it.next()).f25513c = false;
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
