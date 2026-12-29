package com.ironsource;

/* renamed from: com.ironsource.F8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3385F8 {

    /* renamed from: com.ironsource.F8$a */
    public enum a {
        None,
        Device,
        Controller
    }

    /* renamed from: com.ironsource.F8$b */
    public enum b {
        None,
        Loading,
        Loaded,
        Ready,
        Failed
    }

    /* renamed from: com.ironsource.F8$c */
    public enum c {
        Web,
        Native,
        None
    }

    /* renamed from: com.ironsource.F8$d */
    public enum d {
        MODE_0(0),
        MODE_1(1),
        MODE_2(2),
        MODE_3(3);


        /* renamed from: a */
        private int f28431a;

        d(int i) {
            this.f28431a = i;
        }

        /* renamed from: b */
        public int m18350b() {
            return this.f28431a;
        }
    }

    /* renamed from: com.ironsource.F8$e */
    public enum e {
        Banner,
        Interstitial,
        RewardedVideo,
        NativeAd,
        None
    }
}
