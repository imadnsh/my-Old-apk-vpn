.class public final Lcom/ironsource/L5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Ub;


# instance fields
.field private final a:LOy0;

.field private final b:Lcom/ironsource/T9;

.field private final c:Lcom/ironsource/z1;

.field private final d:Lcom/ironsource/mediationsdk/logger/IronSourceError;


# direct methods
.method public constructor <init>(LOy0;Lcom/ironsource/T9;Lcom/ironsource/z1;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    const-string v0, "adRequest"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adLoadTaskListener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analytics"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "error"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/L5;->a:LOy0;

    iput-object p2, p0, Lcom/ironsource/L5;->b:Lcom/ironsource/T9;

    iput-object p3, p0, Lcom/ironsource/L5;->c:Lcom/ironsource/z1;

    iput-object p4, p0, Lcom/ironsource/L5;->d:Lcom/ironsource/mediationsdk/logger/IronSourceError;

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/mediationsdk/logger/IronSourceError;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/L5;->d:Lcom/ironsource/mediationsdk/logger/IronSourceError;

    return-object v0
.end method

.method public start()V
    .locals 4

    new-instance v0, Lcom/ironsource/H5;

    iget-object v1, p0, Lcom/ironsource/L5;->c:Lcom/ironsource/z1;

    iget-object v2, p0, Lcom/ironsource/L5;->a:LOy0;

    iget-object v3, v2, LOy0;->d:Ljava/lang/String;

    iget-object v2, v2, LOy0;->c:Lcom/ironsource/Sc;

    invoke-direct {v0, v1, v3, v2}, Lcom/ironsource/H5;-><init>(Lcom/ironsource/z1;Ljava/lang/String;Lcom/ironsource/Zd;)V

    invoke-virtual {v0}, Lcom/ironsource/H5;->a()V

    iget-object v1, p0, Lcom/ironsource/L5;->d:Lcom/ironsource/mediationsdk/logger/IronSourceError;

    invoke-virtual {v0, v1}, Lcom/ironsource/H5;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    iget-object v0, p0, Lcom/ironsource/L5;->b:Lcom/ironsource/T9;

    iget-object v1, p0, Lcom/ironsource/L5;->d:Lcom/ironsource/mediationsdk/logger/IronSourceError;

    invoke-virtual {v0, v1}, Lcom/ironsource/T9;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method
