.class public final Lcom/ironsource/O1;
.super Lcom/ironsource/B3;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/ironsource/B3;-><init>()V

    const-string v0, "outcome"

    iput-object v0, p0, Lcom/ironsource/B3;->H:Ljava/lang/String;

    const/4 v0, 0x4

    iput v0, p0, Lcom/ironsource/B3;->G:I

    const-string v0, "APP"

    iput-object v0, p0, Lcom/ironsource/B3;->I:Ljava/lang/String;

    invoke-virtual {p0}, Lcom/ironsource/B3;->e()V

    return-void
.end method


# virtual methods
.method public c(Lcom/ironsource/N5;)I
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public d()V
    .locals 0

    .line 1
    return-void
.end method

.method public d(Lcom/ironsource/N5;)Z
    .locals 1

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/ironsource/N5;->c()I

    move-result p1

    .line 3
    sget-object v0, Lcom/ironsource/O5;->b:Lcom/ironsource/O5;

    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    .line 4
    sget-object v0, Lcom/ironsource/O5;->Q:Lcom/ironsource/O5;

    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    .line 5
    sget-object v0, Lcom/ironsource/O5;->R:Lcom/ironsource/O5;

    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-eq p1, v0, :cond_1

    .line 6
    sget-object v0, Lcom/ironsource/O5;->S:Lcom/ironsource/O5;

    invoke-virtual {v0}, Lcom/ironsource/O5;->c()I

    move-result v0

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public e(I)Ljava/lang/String;
    .locals 0

    const-string p1, ""

    return-object p1
.end method

.method public f(Lcom/ironsource/N5;)V
    .locals 0

    return-void
.end method

.method public h(Lcom/ironsource/N5;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public j(Lcom/ironsource/N5;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method
