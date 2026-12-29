package p000;

import android.view.MotionEvent;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import java.util.List;

/* renamed from: Kp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9225Kp1 extends AbstractC10552d20 {

    /* renamed from: g */
    public static final C13454uq1 f8212g = new C13454uq1(6);

    /* renamed from: a */
    public MotionEvent f8213a;

    /* renamed from: b */
    public String f8214b;

    /* renamed from: d */
    public List f8216d;

    /* renamed from: e */
    public C9171Jp1 f8217e;

    /* renamed from: c */
    public short f8215c = -1;

    /* renamed from: f */
    public final Object f8218f = AbstractC13019s81.m34079V(OM0.f10863c, new C6552fG(this, 22));

    /* renamed from: c */
    public static final C9225Kp1 m4196c(String str, int i, C9171Jp1 c9171Jp1, MotionEvent motionEvent) {
        C9225Kp1 c9225Kp1 = (C9225Kp1) f8212g.mo3940b();
        if (c9225Kp1 == null) {
            c9225Kp1 = new C9225Kp1();
        }
        R81.m6236m(motionEvent);
        c9225Kp1.init(c9171Jp1.f7441d, i, motionEvent.getEventTime());
        c9225Kp1.f8214b = str;
        c9225Kp1.f8213a = MotionEvent.obtain(motionEvent);
        c9225Kp1.f8215c = (short) 0;
        c9225Kp1.f8217e = c9171Jp1;
        return c9225Kp1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0093, code lost:
    
        return p000.Uv2.m7483R(m4198b(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r2.equals("topPointerCancel") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        r0 = new java.util.ArrayList();
        r2 = r5.f8213a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        if (r2 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0058, code lost:
    
        r1 = r2.getPointerCount();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
    
        if (r2 >= r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
    
        r0.add(m4198b(r2));
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        throw new java.lang.IllegalStateException("Required value was null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        if (r2.equals("topClick") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003a, code lost:
    
        if (r2.equals("topPointerUp") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0043, code lost:
    
        if (r2.equals("topPointerOver") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004c, code lost:
    
        if (r2.equals("topPointerMove") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        if (r2.equals("topPointerDown") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007f, code lost:
    
        if (r2.equals("topPointerLeave") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0088, code lost:
    
        if (r2.equals("topPointerEnter") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r2.equals("topPointerOut") == false) goto L43;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List m4197a() {
        /*
            r5 = this;
            android.view.MotionEvent r0 = r5.f8213a
            java.lang.String r1 = "Required value was null."
            if (r0 == 0) goto L9a
            int r0 = r0.getActionIndex()
            java.lang.String r2 = r5.f8214b
            r3 = 0
            if (r2 == 0) goto L94
            int r4 = r2.hashCode()
            switch(r4) {
                case -1786514288: goto L82;
                case -1780335505: goto L79;
                case -1304584214: goto L70;
                case -1304316135: goto L46;
                case -1304250340: goto L3d;
                case -1065042973: goto L34;
                case -992108237: goto L2b;
                case 383186882: goto L22;
                case 1343400710: goto L18;
                default: goto L16;
            }
        L16:
            goto L8a
        L18:
            java.lang.String r1 = "topPointerOut"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L8b
            goto L8a
        L22:
            java.lang.String r0 = "topPointerCancel"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L4f
            goto L8a
        L2b:
            java.lang.String r1 = "topClick"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L8b
            goto L8a
        L34:
            java.lang.String r1 = "topPointerUp"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L8b
            goto L8a
        L3d:
            java.lang.String r1 = "topPointerOver"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L8b
            goto L8a
        L46:
            java.lang.String r0 = "topPointerMove"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L4f
            goto L8a
        L4f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.view.MotionEvent r2 = r5.f8213a
            if (r2 == 0) goto L6a
            int r1 = r2.getPointerCount()
            r2 = 0
        L5d:
            if (r2 >= r1) goto L69
            com.facebook.react.bridge.WritableMap r3 = r5.m4198b(r2)
            r0.add(r3)
            int r2 = r2 + 1
            goto L5d
        L69:
            return r0
        L6a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
        L70:
            java.lang.String r1 = "topPointerDown"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L8b
            goto L8a
        L79:
            java.lang.String r1 = "topPointerLeave"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L8b
            goto L8a
        L82:
            java.lang.String r1 = "topPointerEnter"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L8b
        L8a:
            return r3
        L8b:
            com.facebook.react.bridge.WritableMap r0 = r5.m4198b(r0)
            java.util.List r0 = p000.Uv2.m7483R(r0)
            return r0
        L94:
            java.lang.String r0 = "_eventName"
            p000.AbstractC10379bz0.m10851d0(r0)
            throw r3
        L9a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9225Kp1.m4197a():java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01a4, code lost:
    
        if (r4 != 16) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        if (r5 == r12.f7438a) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0231  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.react.bridge.WritableMap m4198b(int r25) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9225Kp1.m4198b(int):com.facebook.react.bridge.WritableMap");
    }

    @Override // p000.AbstractC10552d20
    public final void dispatch(RCTEventEmitter rCTEventEmitter) {
        AbstractC10379bz0.m10865q(rCTEventEmitter, "rctEventEmitter");
        if (this.f8213a == null) {
            ReactSoftExceptionLogger.logSoftException("Kp1", new IllegalStateException("Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"));
            return;
        }
        if (this.f8216d == null) {
            this.f8216d = m4197a();
        }
        List<WritableMap> list = this.f8216d;
        if (list == null) {
            return;
        }
        boolean z = list.size() > 1;
        for (WritableMap writableMap : list) {
            if (z) {
                writableMap = writableMap.copy();
            }
            int viewTag = getViewTag();
            String str = this.f8214b;
            if (str == null) {
                AbstractC10379bz0.m10851d0("_eventName");
                throw null;
            }
            rCTEventEmitter.receiveEvent(viewTag, str, writableMap);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        if (r8.equals("topPointerOut") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b8, code lost:
    
        r4 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007a, code lost:
    
        if (r8.equals("topPointerCancel") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a1, code lost:
    
        r4 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
    
        if (r8.equals("topPointerUp") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
    
        if (r8.equals("topPointerOver") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0095, code lost:
    
        if (r8.equals("topPointerMove") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009e, code lost:
    
        if (r8.equals("topPointerDown") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ab, code lost:
    
        if (r8.equals("topPointerLeave") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b4, code lost:
    
        if (r8.equals("topPointerEnter") == false) goto L58;
     */
    @Override // p000.AbstractC10552d20
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispatchModern(com.facebook.react.uimanager.events.RCTModernEventEmitter r14) {
        /*
            r13 = this;
            java.lang.String r0 = "rctEventEmitter"
            p000.AbstractC10379bz0.m10865q(r14, r0)
            android.view.MotionEvent r0 = r13.f8213a
            if (r0 != 0) goto L16
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"
            r14.<init>(r0)
            java.lang.String r0 = "Kp1"
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException(r0, r14)
            return
        L16:
            java.util.List r0 = r13.f8216d
            if (r0 != 0) goto L20
            java.util.List r0 = r13.m4197a()
            r13.f8216d = r0
        L20:
            java.util.List r0 = r13.f8216d
            if (r0 != 0) goto L26
            goto Lc8
        L26:
            if (r0 == 0) goto Lc9
            int r1 = r0.size()
            r2 = 0
            r3 = 1
            if (r1 <= r3) goto L32
            r1 = r3
            goto L33
        L32:
            r1 = r2
        L33:
            java.util.Iterator r0 = r0.iterator()
        L37:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto Lc8
            java.lang.Object r4 = r0.next()
            com.facebook.react.bridge.WritableMap r4 = (com.facebook.react.bridge.WritableMap) r4
            if (r1 == 0) goto L49
            com.facebook.react.bridge.WritableMap r4 = r4.copy()
        L49:
            r11 = r4
            int r6 = r13.getSurfaceId()
            int r7 = r13.getViewTag()
            java.lang.String r8 = r13.f8214b
            r4 = 0
            java.lang.String r5 = "_eventName"
            if (r8 == 0) goto Lc4
            short r10 = r13.f8215c
            r9 = -1
            if (r10 == r9) goto L60
            r9 = r3
            goto L61
        L60:
            r9 = r2
        L61:
            if (r8 == 0) goto Lc0
            int r4 = r8.hashCode()
            switch(r4) {
                case -1786514288: goto Lae;
                case -1780335505: goto La5;
                case -1304584214: goto L98;
                case -1304316135: goto L8f;
                case -1304250340: goto L86;
                case -1065042973: goto L7d;
                case 383186882: goto L74;
                case 1343400710: goto L6b;
                default: goto L6a;
            }
        L6a:
            goto Lb6
        L6b:
            java.lang.String r4 = "topPointerOut"
            boolean r4 = r8.equals(r4)
            if (r4 != 0) goto Lb8
            goto Lb6
        L74:
            java.lang.String r4 = "topPointerCancel"
            boolean r4 = r8.equals(r4)
            if (r4 != 0) goto La1
            goto Lb6
        L7d:
            java.lang.String r4 = "topPointerUp"
            boolean r4 = r8.equals(r4)
            if (r4 != 0) goto La1
            goto Lb6
        L86:
            java.lang.String r4 = "topPointerOver"
            boolean r4 = r8.equals(r4)
            if (r4 != 0) goto Lb8
            goto Lb6
        L8f:
            java.lang.String r4 = "topPointerMove"
            boolean r4 = r8.equals(r4)
            if (r4 != 0) goto Lb8
            goto Lb6
        L98:
            java.lang.String r4 = "topPointerDown"
            boolean r4 = r8.equals(r4)
            if (r4 != 0) goto La1
            goto Lb6
        La1:
            r4 = 3
        La2:
            r5 = r14
            r12 = r4
            goto Lba
        La5:
            java.lang.String r4 = "topPointerLeave"
            boolean r4 = r8.equals(r4)
            if (r4 != 0) goto Lb8
            goto Lb6
        Lae:
            java.lang.String r4 = "topPointerEnter"
            boolean r4 = r8.equals(r4)
            if (r4 != 0) goto Lb8
        Lb6:
            r4 = 2
            goto La2
        Lb8:
            r4 = 4
            goto La2
        Lba:
            r5.receiveEvent(r6, r7, r8, r9, r10, r11, r12)
            r14 = r5
            goto L37
        Lc0:
            p000.AbstractC10379bz0.m10851d0(r5)
            throw r4
        Lc4:
            p000.AbstractC10379bz0.m10851d0(r5)
            throw r4
        Lc8:
            return
        Lc9:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "Required value was null."
            r14.<init>(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9225Kp1.dispatchModern(com.facebook.react.uimanager.events.RCTModernEventEmitter):void");
    }

    @Override // p000.AbstractC10552d20
    public final short getCoalescingKey() {
        return this.f8215c;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.AbstractC10552d20
    public final InterfaceC10225b20 getEventAnimationDriverMatchSpec() {
        return (InterfaceC10225b20) this.f8218f.getValue();
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        String str = this.f8214b;
        if (str != null) {
            return str;
        }
        AbstractC10379bz0.m10851d0("_eventName");
        throw null;
    }

    @Override // p000.AbstractC10552d20
    public final void onDispose() {
        this.f8216d = null;
        MotionEvent motionEvent = this.f8213a;
        this.f8213a = null;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        try {
            f8212g.mo3939a(this);
        } catch (IllegalStateException e) {
            ReactSoftExceptionLogger.logSoftException("Kp1", e);
        }
    }
}
