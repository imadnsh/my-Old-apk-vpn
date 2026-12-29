.class public final Lcom/ironsource/D5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/P7;
.implements Lcom/ironsource/P7$a;


# instance fields
.field private a:Lorg/json/JSONObject;

.field private final b:Lkotlin/Lazy;

.field private final c:Lkotlin/Lazy;

.field private final d:Lkotlin/Lazy;

.field private final e:Lkotlin/Lazy;

.field private final f:Lkotlin/Lazy;

.field private final g:Lkotlin/Lazy;

.field private final h:Lkotlin/Lazy;

.field private final i:Lkotlin/Lazy;

.field private final j:Lkotlin/Lazy;

.field private final k:Lkotlin/Lazy;

.field private final l:Lkotlin/Lazy;

.field private final m:Lkotlin/Lazy;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->a:Lorg/json/JSONObject;

    new-instance v0, LaJ;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LaJ;-><init>(Lcom/ironsource/D5;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->b:Lkotlin/Lazy;

    new-instance v0, LaJ;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, LaJ;-><init>(Lcom/ironsource/D5;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->c:Lkotlin/Lazy;

    new-instance v0, LaJ;

    const/4 v1, 0x6

    invoke-direct {v0, p0, v1}, LaJ;-><init>(Lcom/ironsource/D5;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->d:Lkotlin/Lazy;

    new-instance v0, LaJ;

    const/4 v1, 0x7

    invoke-direct {v0, p0, v1}, LaJ;-><init>(Lcom/ironsource/D5;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->e:Lkotlin/Lazy;

    new-instance v0, LaJ;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v1}, LaJ;-><init>(Lcom/ironsource/D5;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->f:Lkotlin/Lazy;

    new-instance v0, LaJ;

    const/16 v1, 0x9

    invoke-direct {v0, p0, v1}, LaJ;-><init>(Lcom/ironsource/D5;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->g:Lkotlin/Lazy;

    new-instance v0, LaJ;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v1}, LaJ;-><init>(Lcom/ironsource/D5;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->h:Lkotlin/Lazy;

    new-instance v0, LaJ;

    const/16 v1, 0xb

    invoke-direct {v0, p0, v1}, LaJ;-><init>(Lcom/ironsource/D5;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->i:Lkotlin/Lazy;

    new-instance v0, LaJ;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LaJ;-><init>(Lcom/ironsource/D5;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->j:Lkotlin/Lazy;

    new-instance v0, LaJ;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LaJ;-><init>(Lcom/ironsource/D5;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->k:Lkotlin/Lazy;

    new-instance v0, LaJ;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, LaJ;-><init>(Lcom/ironsource/D5;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->l:Lkotlin/Lazy;

    new-instance v0, LaJ;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, LaJ;-><init>(Lcom/ironsource/D5;I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/D5;->m:Lkotlin/Lazy;

    return-void
.end method

.method private final T()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->m:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method private final U()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->l:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method private final V()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->k:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method private final W()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->j:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method private final X()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->f:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method private final Y()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->e:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method private final Z()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->d:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method private static final a(Lcom/ironsource/D5;)Z
    .locals 2

    .line 4
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object p0

    const-string v0, "enableIlrSubscription"

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method private final a0()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->h:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method private static final b(Lcom/ironsource/D5;)Z
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object p0

    const-string v0, "enableIlrValidation"

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method private final b0()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->b:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method private static final c(Lcom/ironsource/D5;)Z
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object p0

    const-string v0, "removeBannerFromParentBeforeAdd"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method private final c0()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->i:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method private static final d(Lcom/ironsource/D5;)Z
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object p0

    const-string v0, "adViewAPIBg"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method private final d0()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->g:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method private static final e(Lcom/ironsource/D5;)Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object p0

    const-string v0, "getCachedFilesMapBg"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method private final e0()Z
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->c:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method private static final f(Lcom/ironsource/D5;)Z
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object p0

    const-string v0, "deleteFileBg"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method private final f0()Lorg/json/JSONObject;
    .locals 2

    iget-object v0, p0, Lcom/ironsource/D5;->a:Lorg/json/JSONObject;

    const-string v1, "traits"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method private static final g(Lcom/ironsource/D5;)Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object p0

    const-string v0, "deleteFolderBg"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method private static final h(Lcom/ironsource/D5;)Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object p0

    const-string v0, "deviceDataAPIBg"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method private static final i(Lcom/ironsource/D5;)Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object p0

    const-string v0, "deviceStatusBg"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method private static final j(Lcom/ironsource/D5;)Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object p0

    const-string v0, "iabTokenAPIBg"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method private static final k(Lcom/ironsource/D5;)Z
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object p0

    const-string v0, "permissionsAPIBg"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method private static final l(Lcom/ironsource/D5;)Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object p0

    const-string v0, "dsSharedSignalsAPIBg"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    return p0
.end method

.method public static synthetic m(Lcom/ironsource/D5;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D5;->h(Lcom/ironsource/D5;)Z

    move-result p0

    return p0
.end method

.method public static synthetic n(Lcom/ironsource/D5;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D5;->g(Lcom/ironsource/D5;)Z

    move-result p0

    return p0
.end method

.method public static synthetic o(Lcom/ironsource/D5;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D5;->d(Lcom/ironsource/D5;)Z

    move-result p0

    return p0
.end method

.method public static synthetic p(Lcom/ironsource/D5;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D5;->j(Lcom/ironsource/D5;)Z

    move-result p0

    return p0
.end method

.method public static synthetic q(Lcom/ironsource/D5;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D5;->i(Lcom/ironsource/D5;)Z

    move-result p0

    return p0
.end method

.method public static synthetic r(Lcom/ironsource/D5;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D5;->c(Lcom/ironsource/D5;)Z

    move-result p0

    return p0
.end method

.method public static synthetic s(Lcom/ironsource/D5;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D5;->a(Lcom/ironsource/D5;)Z

    move-result p0

    return p0
.end method

.method public static synthetic t(Lcom/ironsource/D5;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D5;->k(Lcom/ironsource/D5;)Z

    move-result p0

    return p0
.end method

.method public static synthetic u(Lcom/ironsource/D5;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D5;->l(Lcom/ironsource/D5;)Z

    move-result p0

    return p0
.end method

.method public static synthetic v(Lcom/ironsource/D5;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D5;->b(Lcom/ironsource/D5;)Z

    move-result p0

    return p0
.end method

.method public static synthetic w(Lcom/ironsource/D5;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D5;->e(Lcom/ironsource/D5;)Z

    move-result p0

    return p0
.end method

.method public static synthetic x(Lcom/ironsource/D5;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D5;->f(Lcom/ironsource/D5;)Z

    move-result p0

    return p0
.end method


# virtual methods
.method public A()Z
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "shouldCopyEventGeneralProperties"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public B()Z
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "applySafeAreaInsets"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public C()Z
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "enablePreload"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public D()Z
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "enableTransientStatusBar"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public E()J
    .locals 2

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "loadGraceDurationInterstitial"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->x0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0

    :cond_0
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public F()I
    .locals 2

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "maxLoadedStaticInstancesRewarded"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x2

    return v0
.end method

.method public G()Z
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "enableAdSignals"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public H()Z
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "shouldCheckVisibilityAfterLoadFailed"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public I()I
    .locals 2

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "preloadParallelLoadRewarded"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x2

    return v0
.end method

.method public J()Z
    .locals 1

    invoke-direct {p0}, Lcom/ironsource/D5;->U()Z

    move-result v0

    return v0
.end method

.method public K()I
    .locals 2

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "ctrlInitDelay"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public L()Z
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "shouldUseAdapterThread"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public M()Z
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "shouldRemoveWVFromParentViewOnDestroy"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public N()Z
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "enableAnrReporter"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public O()Z
    .locals 1

    invoke-direct {p0}, Lcom/ironsource/D5;->a0()Z

    move-result v0

    return v0
.end method

.method public P()Z
    .locals 1

    invoke-direct {p0}, Lcom/ironsource/D5;->d0()Z

    move-result v0

    return v0
.end method

.method public Q()J
    .locals 2

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "ctrlLoadTime"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->x0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0

    :cond_0
    const-wide/16 v0, 0x32

    return-wide v0
.end method

.method public R()Z
    .locals 1

    invoke-direct {p0}, Lcom/ironsource/D5;->W()Z

    move-result v0

    return v0
.end method

.method public S()I
    .locals 2

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "preloadParallelLoadInterstitial"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x2

    return v0
.end method

.method public a()Ljava/lang/String;
    .locals 3

    .line 3
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "controllerUrl"

    const-string v2, ""

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public a(Lorg/json/JSONObject;)V
    .locals 3

    if-nez p1, :cond_0

    .line 1
    iget-object p1, p0, Lcom/ironsource/D5;->a:Lorg/json/JSONObject;

    :cond_0
    iput-object p1, p0, Lcom/ironsource/D5;->a:Lorg/json/JSONObject;

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "setEpConfig: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void
.end method

.method public b()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/ironsource/D5;->X()Z

    move-result v0

    return v0
.end method

.method public c()I
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "ctrlLoadAttempts"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x3

    return v0
.end method

.method public config()Lorg/json/JSONObject;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/D5;->a:Lorg/json/JSONObject;

    return-object v0
.end method

.method public d()Z
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "enableMemoryInfoPolling"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public e()Z
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->T()Z

    move-result v0

    return v0
.end method

.method public f()J
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "bnRefreshAnimationDuration"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->x0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0

    :cond_0
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public g()I
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "anrMaxRecordAgeHours"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0

    :cond_0
    const/16 v0, 0x30

    return v0
.end method

.method public h()Z
    .locals 3

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "loadControllerTimerFix"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public i()Z
    .locals 3

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "enableWebControllerTimerCancellation"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public j()I
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "maxLoadedStaticInstancesInterstitial"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x2

    return v0
.end method

.method public k()Z
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "useActivityInIronsourceBannerLoad"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public l()Z
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->Z()Z

    move-result v0

    return v0
.end method

.method public m()Z
    .locals 3

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "shouldUseAdapterLooperThread"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public n()Z
    .locals 3

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "loadExtraAdForRecovery"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public o()Z
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->V()Z

    move-result v0

    return v0
.end method

.method public p()J
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "delayTimeAfterInitProcess"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->x0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0

    :cond_0
    const-wide/16 v0, 0x7d0

    return-wide v0
.end method

.method public q()I
    .locals 2

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "anrMaxReportsPerSession"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x5

    return v0
.end method

.method public r()Z
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->b0()Z

    move-result v0

    return v0
.end method

.method public s()Z
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->Y()Z

    move-result v0

    return v0
.end method

.method public t()Z
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->e0()Z

    move-result v0

    return v0
.end method

.method public u()Z
    .locals 3

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "keepAdOnActivityRecreation"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public v()Z
    .locals 1

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->c0()Z

    move-result v0

    return v0
.end method

.method public w()Z
    .locals 3

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "iAdsInitThreadOptimization"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public x()Z
    .locals 3

    .line 2
    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "shouldUseWeakContextProvider"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method public y()J
    .locals 2

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "loadGraceDurationRewarded"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "optString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LE12;->x0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0

    :cond_0
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public z()Z
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/D5;->f0()Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "enableShowRecovery"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method
