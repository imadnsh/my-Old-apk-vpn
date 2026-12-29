package com.ironsource;

import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.o3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface InterfaceC5210o3 extends InterfaceC4938cc<Integer, Integer> {

    /* renamed from: com.ironsource.o3$a */
    public static final class a {

        /* renamed from: a */
        public static final a f36810a = new a();

        /* renamed from: b */
        public static final int f36811b = 3009;

        /* renamed from: c */
        public static final int f36812c = 3008;

        private a() {
        }
    }

    /* renamed from: com.ironsource.o3$b */
    public static final class b {

        /* renamed from: a */
        public static final b f36813a = new b();

        /* renamed from: b */
        public static final int f36814b = 3002;

        /* renamed from: c */
        public static final int f36815c = 3005;

        /* renamed from: d */
        public static final int f36816d = 3300;

        /* renamed from: e */
        public static final int f36817e = 3503;

        /* renamed from: f */
        public static final int f36818f = 3504;

        private b() {
        }
    }

    /* renamed from: com.ironsource.o3$c */
    public static final class c implements InterfaceC5210o3 {
        @Override // com.ironsource.InterfaceC4938cc
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Integer mo17801a(Integer num) {
            return m23201a(num.intValue());
        }

        /* renamed from: a */
        public Integer m23201a(int i) throws IllegalArgumentException {
            int i2;
            if (i == 206) {
                i2 = b.f36817e;
            } else if (i == 207) {
                i2 = b.f36818f;
            } else if (i == 405) {
                i2 = 3009;
            } else if (i != 406) {
                switch (i) {
                    case 101:
                        i2 = 83500;
                        break;
                    case 102:
                        i2 = 83510;
                        break;
                    case 103:
                        i2 = d.f36826h;
                        break;
                    case 104:
                        i2 = 83300;
                        break;
                    default:
                        switch (i) {
                            case 109:
                                i2 = 88002;
                                break;
                            case 110:
                                i2 = 83004;
                                break;
                            case 111:
                                break;
                            case 112:
                                i2 = 3305;
                                break;
                            case 113:
                                i2 = 3306;
                                break;
                            default:
                                switch (i) {
                                    case 201:
                                        i2 = 3002;
                                        break;
                                    case 202:
                                        i2 = 3005;
                                        break;
                                    case 203:
                                        i2 = 3300;
                                        break;
                                    default:
                                        throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Unknown event code: "));
                                }
                        }
                    case 105:
                        i2 = 83302;
                        break;
                }
            } else {
                i2 = 3008;
            }
            return Integer.valueOf(i2);
        }
    }

    /* renamed from: com.ironsource.o3$d */
    public static final class d {

        /* renamed from: a */
        public static final d f36819a = new d();

        /* renamed from: b */
        public static final int f36820b = 83500;

        /* renamed from: c */
        public static final int f36821c = 83510;

        /* renamed from: d */
        public static final int f36822d = 83300;

        /* renamed from: e */
        public static final int f36823e = 83302;

        /* renamed from: f */
        public static final int f36824f = 83004;

        /* renamed from: g */
        public static final int f36825g = 88002;

        /* renamed from: h */
        public static final int f36826h = 83301;

        /* renamed from: i */
        public static final int f36827i = 83302;

        /* renamed from: j */
        public static final int f36828j = 3305;

        /* renamed from: k */
        public static final int f36829k = 3306;

        private d() {
        }
    }
}
