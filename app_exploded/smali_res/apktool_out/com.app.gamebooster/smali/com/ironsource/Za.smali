.class public final Lcom/ironsource/Za;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/eb;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/Va;

.field private final b:Lcom/ironsource/c3;

.field private c:Z


# direct methods
.method public constructor <init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Z)V
    .locals 1

    const-string v0, "strategy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentAdUnit"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Za;->a:Lcom/ironsource/Va;

    iput-object p2, p0, Lcom/ironsource/Za;->b:Lcom/ironsource/c3;

    iput-boolean p3, p0, Lcom/ironsource/Za;->c:Z

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/C0;)V
    .locals 8

    const-string v0, "adUnitCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/ironsource/Za;->a:Lcom/ironsource/Va;

    iget-object v3, p0, Lcom/ironsource/Za;->b:Lcom/ironsource/c3;

    new-instance v5, Lcom/ironsource/w3$a;

    sget-object v0, Lcom/ironsource/w3$b$b;->a:Lcom/ironsource/w3$b$b;

    invoke-direct {v5, v0}, Lcom/ironsource/w3$a;-><init>(Lcom/ironsource/w3$b;)V

    iget-boolean v6, p0, Lcom/ironsource/Za;->c:Z

    const/4 v4, 0x0

    const/4 v7, 0x0

    move-object v2, p1

    invoke-virtual/range {v1 .. v7}, Lcom/ironsource/Va;->a(Lcom/ironsource/C0;Lcom/ironsource/c3;Lcom/ironsource/c3;Lcom/ironsource/w3;ZLjava/lang/Long;)V

    return-void
.end method

.method public b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ironsource/Za;->a:Lcom/ironsource/Va;

    const-string v1, "Loading an ad while loading"

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 7

    .line 2
    iget-object v0, p0, Lcom/ironsource/Za;->a:Lcom/ironsource/Va;

    .line 3
    iget-object v2, p0, Lcom/ironsource/Za;->b:Lcom/ironsource/c3;

    .line 4
    new-instance v3, Lcom/ironsource/w3$a;

    sget-object v1, Lcom/ironsource/w3$b$a;->a:Lcom/ironsource/w3$b$a;

    invoke-direct {v3, v1}, Lcom/ironsource/w3$a;-><init>(Lcom/ironsource/w3$b;)V

    .line 5
    iget-boolean v5, p0, Lcom/ironsource/Za;->c:Z

    const/4 v4, 0x0

    const/4 v6, 0x0

    move-object v1, p1

    .line 6
    invoke-virtual/range {v0 .. v6}, Lcom/ironsource/Va;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/c3;Lcom/ironsource/w3;ZZLjava/lang/Long;)V

    return-void
.end method

.method public c()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/Za;->b:Lcom/ironsource/c3;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/ironsource/y0;->a(Z)V

    iget-object v0, p0, Lcom/ironsource/Za;->a:Lcom/ironsource/Va;

    new-instance v1, Lcom/ironsource/Xa;

    invoke-direct {v1, v0}, Lcom/ironsource/Xa;-><init>(Lcom/ironsource/Va;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    return-void
.end method

.method public d()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/ironsource/Za;->c:Z

    return-void
.end method

.method public f()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ironsource/Za;->c:Z

    return-void
.end method
