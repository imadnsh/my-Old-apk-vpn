.class public final Lcom/ironsource/s3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Pg;


# instance fields
.field private final a:Lcom/ironsource/Vb;

.field private final b:LJ5;


# direct methods
.method public constructor <init>(Lcom/ironsource/Vb;LJ5;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/s3;->a:Lcom/ironsource/Vb;

    iput-object p2, p0, Lcom/ironsource/s3;->b:LJ5;

    return-void
.end method

.method private static final b()Lcom/ironsource/mediationsdk/logger/IronSourceError;
    .locals 2

    sget-object v0, Lcom/ironsource/K5;->a:Lcom/ironsource/K5;

    const-string v1, "Load task config is null"

    invoke-virtual {v0, v1}, Lcom/ironsource/K5;->a(Ljava/lang/String;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0
.end method

.method private static final c()Lcom/ironsource/mediationsdk/logger/IronSourceError;
    .locals 1

    sget-object v0, Lcom/ironsource/K5;->a:Lcom/ironsource/K5;

    invoke-virtual {v0}, Lcom/ironsource/K5;->l()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic d()Lcom/ironsource/mediationsdk/logger/IronSourceError;
    .locals 1

    invoke-static {}, Lcom/ironsource/s3;->b()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic e()Lcom/ironsource/mediationsdk/logger/IronSourceError;
    .locals 1

    invoke-static {}, Lcom/ironsource/s3;->c()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public a()V
    .locals 5

    iget-object v0, p0, Lcom/ironsource/s3;->a:Lcom/ironsource/Vb;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    new-instance v3, LFy2;

    const/16 v4, 0x8

    invoke-direct {v3, v4}, LFy2;-><init>(I)V

    invoke-interface {p0, v0, v3}, Lcom/ironsource/Pg;->a(ZLte0;)V

    iget-object v0, p0, Lcom/ironsource/s3;->b:LJ5;

    if-eqz v0, :cond_1

    move v1, v2

    :cond_1
    new-instance v0, LFy2;

    const/16 v2, 0x9

    invoke-direct {v0, v2}, LFy2;-><init>(I)V

    invoke-interface {p0, v1, v0}, Lcom/ironsource/Pg;->a(ZLte0;)V

    return-void
.end method
