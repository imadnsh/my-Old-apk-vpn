.class public final Lcom/ironsource/xg;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Landroid/os/Handler;)Lcom/ironsource/wg;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lio/sentry/util/g;

    const/16 v1, 0x9

    invoke-direct {v0, p0, v1}, Lio/sentry/util/g;-><init>(Ljava/lang/Object;I)V

    return-object v0
.end method

.method public static final a(Lcom/ironsource/environment/thread/b;)Lcom/ironsource/wg;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lio/sentry/util/g;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v1}, Lio/sentry/util/g;-><init>(Ljava/lang/Object;I)V

    return-object v0
.end method

.method private static final a(Landroid/os/Handler;Lte0;)V
    .locals 2

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lj;

    const/16 v1, 0x9

    invoke-direct {v0, p1, v1}, Lj;-><init>(Lte0;I)V

    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private static final a(Lcom/ironsource/environment/thread/b;Lte0;)V
    .locals 2

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Lj;

    const/16 v1, 0xa

    invoke-direct {v0, p1, v1}, Lj;-><init>(Lte0;I)V

    invoke-virtual {p0, v0}, Lcom/ironsource/environment/thread/b;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method private static final a(Lte0;)V
    .locals 0

    .line 3
    invoke-interface {p0}, Lte0;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/environment/thread/b;Lte0;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/xg;->a(Lcom/ironsource/environment/thread/b;Lte0;)V

    return-void
.end method

.method private static final b(Lte0;)V
    .locals 0

    .line 2
    invoke-interface {p0}, Lte0;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public static synthetic c(Lte0;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/xg;->a(Lte0;)V

    return-void
.end method

.method public static synthetic d(Lte0;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/xg;->b(Lte0;)V

    return-void
.end method

.method public static synthetic e(Landroid/os/Handler;Lte0;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/xg;->a(Landroid/os/Handler;Lte0;)V

    return-void
.end method
