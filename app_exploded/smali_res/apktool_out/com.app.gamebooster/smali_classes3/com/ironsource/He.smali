.class public Lcom/ironsource/He;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/Re;


# direct methods
.method public constructor <init>(Lcom/ironsource/He;)V
    .locals 1

    const-string v0, "sdkConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p1, Lcom/ironsource/He;->a:Lcom/ironsource/Re;

    invoke-direct {p0, p1}, Lcom/ironsource/He;-><init>(Lcom/ironsource/Re;)V

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/Re;)V
    .locals 1

    const-string v0, "sdkInitResponse"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/He;->a:Lcom/ironsource/Re;

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/c2;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/He;->a:Lcom/ironsource/Re;

    invoke-virtual {v0}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/e4;->b()Lcom/ironsource/R1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/R1;->d()Lcom/ironsource/c2;

    move-result-object v0

    return-object v0
.end method

.method public final b()Lcom/ironsource/V1;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/He;->a:Lcom/ironsource/Re;

    invoke-virtual {v0}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/e4;->b()Lcom/ironsource/R1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/R1;->b()Lcom/ironsource/V1;

    move-result-object v0

    return-object v0
.end method

.method public final c()Lcom/ironsource/c6;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/He;->a:Lcom/ironsource/Re;

    invoke-virtual {v0}, Lcom/ironsource/Re;->b()Lcom/ironsource/c6;

    move-result-object v0

    return-object v0
.end method

.method public final d()Lcom/ironsource/lf;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/He;->a:Lcom/ironsource/Re;

    invoke-virtual {v0}, Lcom/ironsource/Re;->c()Lcom/ironsource/lf;

    move-result-object v0

    return-object v0
.end method

.method public final e()Lcom/ironsource/Zb;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/He;->a:Lcom/ironsource/Re;

    invoke-virtual {v0}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/e4;->b()Lcom/ironsource/R1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/R1;->f()Lcom/ironsource/Zb;

    move-result-object v0

    return-object v0
.end method

.method public final f()Lcom/ironsource/lf$a;
    .locals 2

    iget-object v0, p0, Lcom/ironsource/He;->a:Lcom/ironsource/Re;

    invoke-virtual {v0}, Lcom/ironsource/Re;->c()Lcom/ironsource/lf;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/lf;->i()Lcom/ironsource/lf$a;

    move-result-object v0

    const-string v1, "getOrigin(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final g()Lcom/ironsource/Re;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/He;->a:Lcom/ironsource/Re;

    return-object v0
.end method
