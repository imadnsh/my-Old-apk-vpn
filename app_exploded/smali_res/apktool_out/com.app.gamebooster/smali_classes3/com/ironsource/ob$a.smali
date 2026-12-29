.class public final Lcom/ironsource/ob$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/ob;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ironsource/ob$a;-><init>()V

    return-void
.end method

.method private static final a(Lcom/ironsource/x0;Ljava/lang/String;)V
    .locals 2

    .line 8
    invoke-virtual {p0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p0

    invoke-virtual {p0}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object p0

    const-string v0, "SDK is not initialized"

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v0, v1}, Lcom/ironsource/N;->a(Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method private static final a(Lcom/ironsource/x0;Ljava/lang/String;Lcom/ironsource/V3;Z)V
    .locals 0

    .line 9
    invoke-virtual {p0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p0

    invoke-virtual {p0}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object p0

    .line 10
    invoke-virtual {p2}, Lcom/ironsource/V3;->e()Ljava/lang/String;

    move-result-object p2

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Lcom/ironsource/N;->a(Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/x0;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/ob$a;->a(Lcom/ironsource/x0;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/x0;Ljava/lang/String;Lcom/ironsource/V3;Z)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/ironsource/ob$a;->a(Lcom/ironsource/x0;Ljava/lang/String;Lcom/ironsource/V3;Z)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;LmN0;)Z
    .locals 8

    const-string v0, "placementName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adFormat"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p2}, LUw2;->a(LmN0;)Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    sget-object v1, Lcom/ironsource/M0$b;->a:Lcom/ironsource/M0$b;

    invoke-static {v0, v1}, Lcom/ironsource/x0$a;->a(Lcom/ironsource/mediationsdk/IronSource$a;Lcom/ironsource/M0$b;)Lcom/ironsource/x0;

    move-result-object v3

    .line 2
    invoke-virtual {v3}, Lcom/ironsource/Kb;->a()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    new-instance p2, Lio/sentry/android/core/J0;

    const/16 v0, 0x1d

    invoke-direct {p2, v0, v3, p1}, Lio/sentry/android/core/J0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, p2}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    const/4 p1, 0x0

    return p1

    .line 4
    :cond_0
    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->p()Lcom/ironsource/a8;

    move-result-object v0

    .line 5
    invoke-interface {v0, p1, p2}, Lcom/ironsource/a8;->a(Ljava/lang/String;LmN0;)Lcom/ironsource/V3;

    move-result-object v5

    .line 6
    invoke-virtual {v5}, Lcom/ironsource/V3;->d()Z

    move-result v6

    .line 7
    new-instance v2, LG20;

    const/4 v7, 0x2

    move-object v4, p1

    invoke-direct/range {v2 .. v7}, LG20;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZI)V

    invoke-virtual {v3, v2}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return v6
.end method
