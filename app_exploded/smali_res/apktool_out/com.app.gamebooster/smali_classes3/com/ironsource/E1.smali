.class public final Lcom/ironsource/E1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/f2;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/E1$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final c(Lcom/ironsource/Ca;)V
    .locals 2

    sget-object v0, Landroidx/lifecycle/ProcessLifecycleOwner;->i:Landroidx/lifecycle/ProcessLifecycleOwner;

    sget-object v0, Landroidx/lifecycle/ProcessLifecycleOwner;->i:Landroidx/lifecycle/ProcessLifecycleOwner;

    iget-object v0, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->f:LZN0;

    new-instance v1, Lcom/ironsource/E1$a;

    invoke-direct {v1, p0}, Lcom/ironsource/E1$a;-><init>(Lcom/ironsource/Ca;)V

    invoke-virtual {v0, v1}, LZN0;->a(LWN0;)V

    return-void
.end method

.method private static final d(Lcom/ironsource/Ca;)V
    .locals 2

    sget-object v0, Landroidx/lifecycle/ProcessLifecycleOwner;->i:Landroidx/lifecycle/ProcessLifecycleOwner;

    sget-object v0, Landroidx/lifecycle/ProcessLifecycleOwner;->i:Landroidx/lifecycle/ProcessLifecycleOwner;

    iget-object v0, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->f:LZN0;

    new-instance v1, Lcom/ironsource/E1$a;

    invoke-direct {v1, p0}, Lcom/ironsource/E1$a;-><init>(Lcom/ironsource/Ca;)V

    invoke-virtual {v0, v1}, LZN0;->b(LWN0;)V

    return-void
.end method

.method public static synthetic e(Lcom/ironsource/Ca;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/E1;->d(Lcom/ironsource/Ca;)V

    return-void
.end method

.method public static synthetic f(Lcom/ironsource/Ca;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/E1;->c(Lcom/ironsource/Ca;)V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/Ca;)V
    .locals 8

    const-string v0, "observer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Adding lifecycle event observer"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    sget-object v2, Lcom/ironsource/environment/thread/IronSourceThreadManager;->INSTANCE:Lcom/ironsource/environment/thread/IronSourceThreadManager;

    new-instance v3, LKY;

    const/4 v0, 0x1

    invoke-direct {v3, p1, v0}, LKY;-><init>(Lcom/ironsource/Ca;I)V

    const/4 v6, 0x2

    const/4 v7, 0x0

    const-wide/16 v4, 0x0

    invoke-static/range {v2 .. v7}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->postOnUiThreadTask$default(Lcom/ironsource/environment/thread/IronSourceThreadManager;Ljava/lang/Runnable;JILjava/lang/Object;)Lcom/ironsource/Wf$a;

    return-void
.end method

.method public b(Lcom/ironsource/Ca;)V
    .locals 8

    const-string v0, "observer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Removing lifecycle event observer"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    sget-object v2, Lcom/ironsource/environment/thread/IronSourceThreadManager;->INSTANCE:Lcom/ironsource/environment/thread/IronSourceThreadManager;

    new-instance v3, LKY;

    const/4 v0, 0x0

    invoke-direct {v3, p1, v0}, LKY;-><init>(Lcom/ironsource/Ca;I)V

    const/4 v6, 0x2

    const/4 v7, 0x0

    const-wide/16 v4, 0x0

    invoke-static/range {v2 .. v7}, Lcom/ironsource/environment/thread/IronSourceThreadManager;->postOnUiThreadTask$default(Lcom/ironsource/environment/thread/IronSourceThreadManager;Ljava/lang/Runnable;JILjava/lang/Object;)Lcom/ironsource/Wf$a;

    return-void
.end method
