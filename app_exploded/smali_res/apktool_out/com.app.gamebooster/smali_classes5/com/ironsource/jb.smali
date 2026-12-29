.class public final Lcom/ironsource/jb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/kb;


# instance fields
.field private final a:Lcom/ironsource/fb;

.field private final b:Lcom/ironsource/c3;


# direct methods
.method public constructor <init>(Lcom/ironsource/fb;Lcom/ironsource/c3;)V
    .locals 1

    const-string v0, "strategy"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnit"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/jb;->a:Lcom/ironsource/fb;

    iput-object p2, p0, Lcom/ironsource/jb;->b:Lcom/ironsource/c3;

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/C0;)V
    .locals 2

    const-string v0, "adUnitCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/jb;->a:Lcom/ironsource/fb;

    iget-object v1, p0, Lcom/ironsource/jb;->b:Lcom/ironsource/c3;

    invoke-virtual {v0, p1, v1}, Lcom/ironsource/fb;->a(Lcom/ironsource/C0;Lcom/ironsource/c3;)V

    iget-object p1, p0, Lcom/ironsource/jb;->a:Lcom/ironsource/fb;

    new-instance v0, Lcom/ironsource/ib;

    iget-object v1, p0, Lcom/ironsource/jb;->b:Lcom/ironsource/c3;

    invoke-direct {v0, p1, v1}, Lcom/ironsource/ib;-><init>(Lcom/ironsource/fb;Lcom/ironsource/c3;)V

    invoke-virtual {p1, v0}, Lcom/ironsource/fb;->a(Lcom/ironsource/kb;)V

    return-void
.end method

.method public b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ironsource/jb;->a:Lcom/ironsource/fb;

    const-string v1, "Loading an ad while loading"

    invoke-virtual {v0, v1}, Lcom/ironsource/fb;->a(Ljava/lang/String;)V

    return-void
.end method

.method public b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/jb;->a:Lcom/ironsource/fb;

    invoke-virtual {v0, p1}, Lcom/ironsource/fb;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    .line 3
    iget-object p1, p0, Lcom/ironsource/jb;->b:Lcom/ironsource/c3;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/ironsource/y0;->a(Z)V

    .line 4
    iget-object p1, p0, Lcom/ironsource/jb;->a:Lcom/ironsource/fb;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/ironsource/fb;->a(Lcom/ironsource/c3;)V

    .line 5
    iget-object p1, p0, Lcom/ironsource/jb;->a:Lcom/ironsource/fb;

    new-instance v0, Lcom/ironsource/hb;

    invoke-direct {v0, p1}, Lcom/ironsource/hb;-><init>(Lcom/ironsource/fb;)V

    invoke-virtual {p1, v0}, Lcom/ironsource/fb;->a(Lcom/ironsource/kb;)V

    return-void
.end method

.method public c()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/jb;->b:Lcom/ironsource/c3;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/ironsource/y0;->a(Z)V

    iget-object v0, p0, Lcom/ironsource/jb;->a:Lcom/ironsource/fb;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/ironsource/fb;->a(Lcom/ironsource/c3;)V

    iget-object v0, p0, Lcom/ironsource/jb;->a:Lcom/ironsource/fb;

    new-instance v1, Lcom/ironsource/hb;

    invoke-direct {v1, v0}, Lcom/ironsource/hb;-><init>(Lcom/ironsource/fb;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/fb;->a(Lcom/ironsource/kb;)V

    return-void
.end method
