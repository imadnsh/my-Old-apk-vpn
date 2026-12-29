.class public final Lcom/ironsource/ab;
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


# direct methods
.method public constructor <init>(Lcom/ironsource/Va;Lcom/ironsource/c3;)V
    .locals 1

    const-string v0, "strategy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentAdUnit"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/ab;->a:Lcom/ironsource/Va;

    iput-object p2, p0, Lcom/ironsource/ab;->b:Lcom/ironsource/c3;

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/C0;)V
    .locals 1

    const-string v0, "adUnitCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/ab;->a:Lcom/ironsource/Va;

    const-string v0, "Received load success while paused"

    invoke-virtual {p1, v0}, Lcom/ironsource/Va;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ironsource/ab;->a:Lcom/ironsource/Va;

    const-string v1, "Loading a loaded ad"

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    .line 2
    iget-object p1, p0, Lcom/ironsource/ab;->a:Lcom/ironsource/Va;

    const-string v0, "Received load failed while paused"

    invoke-virtual {p1, v0}, Lcom/ironsource/Va;->a(Ljava/lang/String;)V

    return-void
.end method

.method public c()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/ab;->b:Lcom/ironsource/c3;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/ironsource/y0;->a(Z)V

    iget-object v0, p0, Lcom/ironsource/ab;->a:Lcom/ironsource/Va;

    new-instance v1, Lcom/ironsource/Xa;

    invoke-direct {v1, v0}, Lcom/ironsource/Xa;-><init>(Lcom/ironsource/Va;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    return-void
.end method

.method public d()V
    .locals 0

    return-void
.end method

.method public f()V
    .locals 6

    iget-object v0, p0, Lcom/ironsource/ab;->a:Lcom/ironsource/Va;

    iget-object v1, p0, Lcom/ironsource/ab;->b:Lcom/ironsource/c3;

    new-instance v2, Lcom/ironsource/w3$a;

    sget-object v3, Lcom/ironsource/w3$b$c;->a:Lcom/ironsource/w3$b$c;

    invoke-direct {v2, v3}, Lcom/ironsource/w3$a;-><init>(Lcom/ironsource/w3$b;)V

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Lcom/ironsource/Va;->a(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;ZILjava/lang/Object;)V

    return-void
.end method
