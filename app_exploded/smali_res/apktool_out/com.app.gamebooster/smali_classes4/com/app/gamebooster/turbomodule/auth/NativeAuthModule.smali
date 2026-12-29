.class public final Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;
.super Lcom/app/gamebooster/turbomodule/NativeAuthSpec;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0010\u0006\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 B2\u00020\u0001:\u0001CB\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\'\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\'\u0010\u0017\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017\u00a2\u0006\u0004\u0008\u0017\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ7\u0010\u001e\u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ7\u0010 \u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u001f\u0010!\u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008!\u0010\u001aJ\u001f\u0010\"\u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\"\u0010\u001aJ\u001f\u0010#\u001a\u00020\u000c2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008#\u0010\u001aJ\u000f\u0010$\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008$\u0010\u000eJ\u000f\u0010&\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010(\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008(\u0010\'J\u000f\u0010)\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008)\u0010\'J\u000f\u0010+\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010-\u001a\u00020*H\u0017\u00a2\u0006\u0004\u0008-\u0010,J\u000f\u0010.\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008.\u0010,J\u000f\u0010/\u001a\u00020*H\u0016\u00a2\u0006\u0004\u0008/\u0010,J\u000f\u00100\u001a\u00020*H\u0016\u00a2\u0006\u0004\u00080\u0010,J\u000f\u00101\u001a\u00020*H\u0016\u00a2\u0006\u0004\u00081\u0010,J\u000f\u00102\u001a\u00020*H\u0016\u00a2\u0006\u0004\u00082\u0010,J\u000f\u00103\u001a\u00020*H\u0016\u00a2\u0006\u0004\u00083\u0010,J+\u00108\u001a\u00020\u000c2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020604H\u0002\u00a2\u0006\u0004\u00088\u00109J\u0019\u0010;\u001a\u00020*2\u0008\u0010:\u001a\u0004\u0018\u00010\u000fH\u0002\u00a2\u0006\u0004\u0008;\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010A\u00a8\u0006D"
    }
    d2 = {
        "Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;",
        "Lcom/app/gamebooster/turbomodule/NativeAuthSpec;",
        "Lcom/facebook/react/bridge/ReactApplicationContext;",
        "reactContext",
        "Ldk;",
        "repository",
        "Lo30;",
        "native",
        "LIU;",
        "dispatchers",
        "<init>",
        "(Lcom/facebook/react/bridge/ReactApplicationContext;Ldk;Lo30;LIU;)V",
        "LTi2;",
        "invalidate",
        "()V",
        "",
        "email",
        "password",
        "Lcom/facebook/react/bridge/Promise;",
        "promise",
        "login",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V",
        "encryptedPassword",
        "loginWithEncryptedPassword",
        "credential",
        "loginWithGoogle",
        "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V",
        "loginWithWhmcsJwt",
        "firstName",
        "lastName",
        "loginWithDiscord",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V",
        "loginWithApple",
        "linkGoogleAccount",
        "linkDiscordAccount",
        "linkAppleAccount",
        "logoutFromapp",
        "",
        "getLoginStatus",
        "()D",
        "getSocialAuthResultType",
        "getWhmcsHttpResponseStatusCode",
        "Lcom/facebook/react/bridge/WritableMap;",
        "getLoginHttpResponseBodyMessage",
        "()Lcom/facebook/react/bridge/WritableMap;",
        "getEncryptedPassword",
        "getLastSocialAccountLinkStatus",
        "getWhmcsAuthToken",
        "getWhmcsAuthSessionId",
        "getWhmcsHttpResponseBody",
        "getWhmcsHttpResponseBodyErrorCode",
        "getWhmcsHttpResponseBodyErrorMessage",
        "Lkotlin/Function1;",
        "LdT0;",
        "",
        "call",
        "runLogin",
        "(Lcom/facebook/react/bridge/Promise;Lkotlin/jvm/functions/Function1;)V",
        "value",
        "nullableStringResult",
        "(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;",
        "Ldk;",
        "Lo30;",
        "LSG;",
        "scope",
        "LSG;",
        "Companion",
        "R41",
        "app_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:LR41;

.field public static final NAME:Ljava/lang/String; = "NativeAuth"


# instance fields
.field private final native:Lo30;

.field private final repository:Ldk;

.field private final scope:LSG;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LR41;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->Companion:LR41;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;Ldk;Lo30;LIU;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "repository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "native"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatchers"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/app/gamebooster/turbomodule/NativeAuthSpec;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    iput-object p2, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->repository:Ldk;

    iput-object p3, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p1

    sget-object p2, LJU;->a:LAP;

    invoke-static {p1, p2}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    new-instance p2, LOG;

    const-string p3, "NativeAuth"

    invoke-direct {p2, p3}, LOG;-><init>(Ljava/lang/String;)V

    invoke-interface {p1, p2}, LHG;->plus(LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->scope:LSG;

    return-void
.end method

.method public static synthetic a(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;LdT0;)I
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->loginWithGoogle$lambda$3(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;LdT0;)I

    move-result p0

    return p0
.end method

.method public static final synthetic access$getReactApplicationContext(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;)Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 0

    invoke-virtual {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getRepository$p(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;)Ldk;
    .locals 0

    iget-object p0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->repository:Ldk;

    return-object p0
.end method

.method public static synthetic b(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LdT0;)I
    .locals 0

    invoke-static/range {p0 .. p5}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->loginWithApple$lambda$6(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LdT0;)I

    move-result p0

    return p0
.end method

.method public static synthetic c(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LdT0;)I
    .locals 0

    invoke-static/range {p0 .. p5}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->loginWithDiscord$lambda$5(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LdT0;)I

    move-result p0

    return p0
.end method

.method public static synthetic d(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;LdT0;)I
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->loginWithEncryptedPassword$lambda$2(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;LdT0;)I

    move-result p0

    return p0
.end method

.method public static synthetic e(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;LdT0;)I
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->login$lambda$1(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;LdT0;)I

    move-result p0

    return p0
.end method

.method public static synthetic f(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;LdT0;)I
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->loginWithWhmcsJwt$lambda$4(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;LdT0;)I

    move-result p0

    return p0
.end method

.method private static final login$lambda$1(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;LdT0;)I
    .locals 8

    const-string v0, "it"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    iget-object v2, p3, LdT0;->a:Ljava/lang/String;

    iget-object v3, p3, LdT0;->b:Ljava/lang/String;

    iget-object v4, p3, LdT0;->c:Ljava/lang/String;

    iget-object v0, p3, LdT0;->d:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    move-object v5, v0

    iget-object v6, p3, LdT0;->e:Ljava/lang/String;

    iget-boolean v7, p3, LdT0;->f:Z

    check-cast p0, Lp30;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p0, "email"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "password"

    invoke-static {p2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "hardwareId"

    invoke-static {v2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "cpuId"

    invoke-static {v3, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "language"

    invoke-static {v4, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "osVersion"

    invoke-static {v6, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p1

    move-object v1, p2

    invoke-static/range {v0 .. v7}, Lcom/app/gamebooster/Utils;->appLogin(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I

    move-result p0

    return p0
.end method

.method private static final loginWithApple$lambda$6(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LdT0;)I
    .locals 10

    const-string v0, "it"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    iget-object v4, p5, LdT0;->a:Ljava/lang/String;

    iget-object v5, p5, LdT0;->b:Ljava/lang/String;

    iget-object v6, p5, LdT0;->c:Ljava/lang/String;

    iget-object v0, p5, LdT0;->d:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    move-object v7, v0

    iget-object v8, p5, LdT0;->e:Ljava/lang/String;

    iget-boolean v9, p5, LdT0;->f:Z

    check-cast p0, Lp30;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p0, "credentials"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "firstName"

    invoke-static {p2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "lastName"

    invoke-static {p3, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "email"

    invoke-static {p4, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "hardwareId"

    invoke-static {v4, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "cpuId"

    invoke-static {v5, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "language"

    invoke-static {v6, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "osVersion"

    invoke-static {v8, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p1

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    invoke-static/range {v0 .. v9}, Lcom/app/gamebooster/Utils;->appLoginAppleAuth(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I

    move-result p0

    return p0
.end method

.method private static final loginWithDiscord$lambda$5(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LdT0;)I
    .locals 10

    const-string v0, "it"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    iget-object v4, p5, LdT0;->a:Ljava/lang/String;

    iget-object v5, p5, LdT0;->b:Ljava/lang/String;

    iget-object v6, p5, LdT0;->c:Ljava/lang/String;

    iget-object v0, p5, LdT0;->d:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    move-object v7, v0

    iget-object v8, p5, LdT0;->e:Ljava/lang/String;

    iget-boolean v9, p5, LdT0;->f:Z

    check-cast p0, Lp30;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p0, "credentials"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "firstName"

    invoke-static {p2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "lastName"

    invoke-static {p3, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "email"

    invoke-static {p4, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "hardwareId"

    invoke-static {v4, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "cpuId"

    invoke-static {v5, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "language"

    invoke-static {v6, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "osVersion"

    invoke-static {v8, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p1

    move-object v1, p2

    move-object v2, p3

    move-object v3, p4

    invoke-static/range {v0 .. v9}, Lcom/app/gamebooster/Utils;->appLoginDiscordAuth(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I

    move-result p0

    return p0
.end method

.method private static final loginWithEncryptedPassword$lambda$2(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;LdT0;)I
    .locals 8

    const-string v0, "it"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    iget-object v2, p3, LdT0;->a:Ljava/lang/String;

    iget-object v3, p3, LdT0;->b:Ljava/lang/String;

    iget-object v4, p3, LdT0;->c:Ljava/lang/String;

    iget-object v0, p3, LdT0;->d:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    move-object v5, v0

    iget-object v6, p3, LdT0;->e:Ljava/lang/String;

    iget-boolean v7, p3, LdT0;->f:Z

    check-cast p0, Lp30;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p0, "email"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "encryptedPassword"

    invoke-static {p2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "hardwareId"

    invoke-static {v2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "cpuId"

    invoke-static {v3, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "language"

    invoke-static {v4, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "osVersion"

    invoke-static {v6, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p1

    move-object v1, p2

    invoke-static/range {v0 .. v7}, Lcom/app/gamebooster/Utils;->appLoginEncrptedPassword(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I

    move-result p0

    return p0
.end method

.method private static final loginWithGoogle$lambda$3(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;LdT0;)I
    .locals 7

    const-string v0, "it"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    iget-object v1, p2, LdT0;->a:Ljava/lang/String;

    iget-object v2, p2, LdT0;->b:Ljava/lang/String;

    iget-object v3, p2, LdT0;->c:Ljava/lang/String;

    iget-object v0, p2, LdT0;->d:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    move-object v4, v0

    iget-object v5, p2, LdT0;->e:Ljava/lang/String;

    iget-boolean v6, p2, LdT0;->f:Z

    check-cast p0, Lp30;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p0, "credentials"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "hardwareId"

    invoke-static {v1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "cpuId"

    invoke-static {v2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "language"

    invoke-static {v3, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "osVersion"

    invoke-static {v5, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p1

    invoke-static/range {v0 .. v6}, Lcom/app/gamebooster/Utils;->appLoginGoogleAuth(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I

    move-result p0

    return p0
.end method

.method private static final loginWithWhmcsJwt$lambda$4(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;LdT0;)I
    .locals 7

    const-string v0, "it"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    iget-object v1, p2, LdT0;->a:Ljava/lang/String;

    iget-object v2, p2, LdT0;->b:Ljava/lang/String;

    iget-object v3, p2, LdT0;->c:Ljava/lang/String;

    iget-object v0, p2, LdT0;->d:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    move-object v4, v0

    iget-object v5, p2, LdT0;->e:Ljava/lang/String;

    iget-boolean v6, p2, LdT0;->f:Z

    check-cast p0, Lp30;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p0, "credential"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "hardwareId"

    invoke-static {v1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "cpuId"

    invoke-static {v2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "language"

    invoke-static {v3, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "osVersion"

    invoke-static {v5, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p1

    invoke-static/range {v0 .. v6}, Lcom/app/gamebooster/Utils;->appLoginWhmcsJwt(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)I

    move-result p0

    return p0
.end method

.method private final nullableStringResult(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;
    .locals 2

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->nullableStringResult$lambda$0(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)LTi2;

    return-object v0
.end method

.method private static final nullableStringResult$lambda$0(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)LTi2;
    .locals 1

    const-string v0, "$this$ok"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    if-nez p0, :cond_0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/WritableMap;->putNull(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-interface {p1, v0, p0}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private final runLogin(Lcom/facebook/react/bridge/Promise;Lkotlin/jvm/functions/Function1;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/Promise;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->scope:LSG;

    new-instance v1, LS41;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p0, p2, v2}, LS41;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Lkotlin/jvm/functions/Function1;LyF;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method


# virtual methods
.method public getEncryptedPassword()Lcom/facebook/react/bridge/WritableMap;
    .locals 1
    .annotation runtime LlR;
    .end annotation

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getBase64EncodedEncryptedPassword()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->nullableStringResult(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    return-object v0
.end method

.method public getLastSocialAccountLinkStatus()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getLinkGoogleAccountStatus()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->nullableStringResult(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    return-object v0
.end method

.method public getLoginHttpResponseBodyMessage()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getLoginHttpResponseBodyMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->nullableStringResult(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    return-object v0
.end method

.method public getLoginStatus()D
    .locals 2

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getLoginStatus()I

    move-result v0

    int-to-double v0, v0

    return-wide v0
.end method

.method public getSocialAuthResultType()D
    .locals 2

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getSocialAuthResultType()I

    move-result v0

    int-to-double v0, v0

    return-wide v0
.end method

.method public getWhmcsAuthSessionId()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getWhmcsAuthSessionId()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->nullableStringResult(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    return-object v0
.end method

.method public getWhmcsAuthToken()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getWhmcsAuthToken()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->nullableStringResult(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    return-object v0
.end method

.method public getWhmcsHttpResponseBody()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getWhmcsHttpResponseBody()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->nullableStringResult(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    return-object v0
.end method

.method public getWhmcsHttpResponseBodyErrorCode()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getWhmcsHttpResponseBodyErrorCode()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->nullableStringResult(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    return-object v0
.end method

.method public getWhmcsHttpResponseBodyErrorMessage()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getWhmcsHttpResponseBodyErrorMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->nullableStringResult(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    return-object v0
.end method

.method public getWhmcsHttpResponseStatusCode()D
    .locals 2

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getWhmcsHttpResponseStatusCode()I

    move-result v0

    int-to-double v0, v0

    return-wide v0
.end method

.method public invalidate()V
    .locals 2

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->scope:LSG;

    const/4 v1, 0x0

    invoke-static {v0, v1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    invoke-super {p0}, Lcom/facebook/react/bridge/BaseJavaModule;->invalidate()V

    return-void
.end method

.method public linkAppleAccount(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    const-string v0, "credential"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->linkAppleAccount(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public linkDiscordAccount(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    const-string v0, "credential"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->linkDiscordAccount(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public linkGoogleAccount(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    const-string v0, "credential"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lcom/app/gamebooster/Utils;->linkGoogleAccount(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public login(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    const-string v0, "email"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "password"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LQ41;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p2, v1}, LQ41;-><init>(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-direct {p0, p3, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->runLogin(Lcom/facebook/react/bridge/Promise;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public loginWithApple(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 8

    const-string v0, "credential"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "firstName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lastName"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "email"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LP41;

    const/4 v7, 0x0

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v7}, LP41;-><init>(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-direct {p0, p5, v1}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->runLogin(Lcom/facebook/react/bridge/Promise;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public loginWithDiscord(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 8

    const-string v0, "credential"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "firstName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lastName"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "email"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LP41;

    const/4 v7, 0x1

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v7}, LP41;-><init>(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-direct {p0, p5, v1}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->runLogin(Lcom/facebook/react/bridge/Promise;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public loginWithEncryptedPassword(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 2
    .annotation runtime LlR;
    .end annotation

    const-string v0, "email"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "encryptedPassword"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LQ41;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, LQ41;-><init>(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-direct {p0, p3, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->runLogin(Lcom/facebook/react/bridge/Promise;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public loginWithGoogle(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    const-string v0, "credential"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LO41;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, LO41;-><init>(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;I)V

    invoke-direct {p0, p2, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->runLogin(Lcom/facebook/react/bridge/Promise;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public loginWithWhmcsJwt(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    const-string v0, "credential"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LO41;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LO41;-><init>(Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;Ljava/lang/String;I)V

    invoke-direct {p0, p2, v0}, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->runLogin(Lcom/facebook/react/bridge/Promise;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public logoutFromapp()V
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;->native:Lo30;

    check-cast v0, Lp30;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/Utils;->freeFinalServersList()V

    return-void
.end method
