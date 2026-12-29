package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: ad1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10151ad1 {

    /* renamed from: ad1$a */
    public static final class C1764a extends AbstractC10151ad1 {

        /* renamed from: a */
        public static final C1764a f20183a = new C1764a();

        private C1764a() {
            super(null);
        }
    }

    /* renamed from: ad1$b */
    public static final class C1765b extends AbstractC10151ad1 {

        /* renamed from: a */
        public final EnumC10941fS0 f20184a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1765b(EnumC10941fS0 enumC10941fS0) {
            super(null);
            AbstractC10379bz0.m10865q(enumC10941fS0, "logLevel");
            this.f20184a = enumC10941fS0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1765b) && this.f20184a == ((C1765b) obj).f20184a;
        }

        public final int hashCode() {
            return this.f20184a.hashCode();
        }

        public final String toString() {
            return "Enable(logLevel=" + this.f20184a + ')';
        }
    }

    /* renamed from: ad1$c */
    public static final class C1766c extends AbstractC10151ad1 {

        /* renamed from: a */
        public static final C1766c f20185a = new C1766c();

        private C1766c() {
            super(null);
        }
    }

    /* renamed from: ad1$d */
    public static final class C1767d extends AbstractC10151ad1 {

        /* renamed from: a */
        public final EnumC10941fS0 f20186a;

        /* renamed from: b */
        public final EnumC10941fS0 f20187b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1767d(EnumC10941fS0 enumC10941fS0, EnumC10941fS0 enumC10941fS02) {
            super(null);
            AbstractC10379bz0.m10865q(enumC10941fS0, "oldLevel");
            AbstractC10379bz0.m10865q(enumC10941fS02, "newLevel");
            this.f20186a = enumC10941fS0;
            this.f20187b = enumC10941fS02;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1767d)) {
                return false;
            }
            C1767d c1767d = (C1767d) obj;
            return this.f20186a == c1767d.f20186a && this.f20187b == c1767d.f20187b;
        }

        public final int hashCode() {
            return this.f20187b.hashCode() + (this.f20186a.hashCode() * 31);
        }

        public final String toString() {
            return "UpdateLogLevel(oldLevel=" + this.f20186a + ", newLevel=" + this.f20187b + ')';
        }
    }

    public /* synthetic */ AbstractC10151ad1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC10151ad1() {
    }
}
