.class public final Lcom/ironsource/S9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Pg;


# instance fields
.field private final a:Lcom/ironsource/Vb;


# direct methods
.method public constructor <init>(Lcom/ironsource/Vb;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/S9;->a:Lcom/ironsource/Vb;

    return-void
.end method

.method private static final b()Lcom/ironsource/mediationsdk/logger/IronSourceError;
    .locals 2

    sget-object v0, Lcom/ironsource/K5;->a:Lcom/ironsource/K5;

    const-string v1, "Load task config is null"

    invoke-virtual {v0, v1}, Lcom/ironsource/K5;->b(Ljava/lang/String;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic c()Lcom/ironsource/mediationsdk/logger/IronSourceError;
    .locals 1

    invoke-static {}, Lcom/ironsource/S9;->b()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public a()V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/S9;->a:Lcom/ironsource/Vb;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    new-instance v1, LR71;

    const/16 v2, 0xf

    invoke-direct {v1, v2}, LR71;-><init>(I)V

    invoke-interface {p0, v0, v1}, Lcom/ironsource/Pg;->a(ZLte0;)V

    return-void
.end method
