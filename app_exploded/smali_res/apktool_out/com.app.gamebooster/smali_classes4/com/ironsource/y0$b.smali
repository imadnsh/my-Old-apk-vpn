.class public final Lcom/ironsource/y0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/gh;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/y0;->c()Lcom/ironsource/y0$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/y0;


# direct methods
.method public constructor <init>(Lcom/ironsource/y0;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/y0$b;->a:Lcom/ironsource/y0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ILjava/lang/String;)V
    .locals 1

    const-string v0, "errorReason"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/y0$b;->a:Lcom/ironsource/y0;

    invoke-virtual {v0, p1, p2}, Lcom/ironsource/y0;->a(ILjava/lang/String;)V

    return-void
.end method

.method public a(Lcom/ironsource/A;)V
    .locals 3

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/y0$b;->a:Lcom/ironsource/y0;

    invoke-virtual {v0}, Lcom/ironsource/y0;->f()Lcom/ironsource/b1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->a()Lcom/ironsource/N;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/y0$b;->a:Lcom/ironsource/y0;

    invoke-virtual {v1}, Lcom/ironsource/y0;->h()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/N;->e(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/y0$b;->a:Lcom/ironsource/y0;

    invoke-virtual {v0}, Lcom/ironsource/y0;->j()Lcom/ironsource/T0;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lcom/ironsource/C0;

    iget-object v2, p0, Lcom/ironsource/y0$b;->a:Lcom/ironsource/y0;

    invoke-virtual {p1}, Lcom/ironsource/A;->e()LoN0;

    move-result-object p1

    invoke-direct {v1, v2, p1}, Lcom/ironsource/C0;-><init>(Lcom/ironsource/y0;LoN0;)V

    invoke-interface {v0, v1}, Lcom/ironsource/T0;->b(Lcom/ironsource/C0;)V

    :cond_0
    return-void
.end method

.method public b(Lcom/ironsource/A;)V
    .locals 4

    const-string v0, "instance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/y0$b;->a:Lcom/ironsource/y0;

    invoke-static {v0}, Lcom/ironsource/y0;->c(Lcom/ironsource/y0;)Lcom/ironsource/w5;

    move-result-object v0

    invoke-static {v0}, Lcom/ironsource/w5;->a(Lcom/ironsource/w5;)J

    move-result-wide v0

    iget-object v2, p0, Lcom/ironsource/y0$b;->a:Lcom/ironsource/y0;

    invoke-static {v2}, Lcom/ironsource/y0;->a(Lcom/ironsource/y0;)Lcom/ironsource/P5;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/P5;->e()Lcom/ironsource/Pb;

    move-result-object v2

    iget-object v3, p0, Lcom/ironsource/y0$b;->a:Lcom/ironsource/y0;

    invoke-virtual {v3}, Lcom/ironsource/y0;->e()Lcom/ironsource/F0;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ironsource/F0;->v()Z

    move-result v3

    invoke-virtual {v2, v0, v1, v3}, Lcom/ironsource/Pb;->a(JZ)V

    iget-object v0, p0, Lcom/ironsource/y0$b;->a:Lcom/ironsource/y0;

    invoke-virtual {v0}, Lcom/ironsource/y0;->j()Lcom/ironsource/T0;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lcom/ironsource/C0;

    iget-object v2, p0, Lcom/ironsource/y0$b;->a:Lcom/ironsource/y0;

    invoke-virtual {p1}, Lcom/ironsource/A;->e()LoN0;

    move-result-object p1

    invoke-direct {v1, v2, p1}, Lcom/ironsource/C0;-><init>(Lcom/ironsource/y0;LoN0;)V

    invoke-interface {v0, v1}, Lcom/ironsource/T0;->a(Lcom/ironsource/C0;)V

    :cond_0
    return-void
.end method
