.class public final LB10;
.super LKD;
.source "SourceFile"


# instance fields
.field public final b:Lkx;

.field public final c:Lo41;


# direct methods
.method public constructor <init>(Lkx;Lo41;)V
    .locals 1

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {p0, v0}, LKD;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LB10;->b:Lkx;

    iput-object p2, p0, LB10;->c:Lo41;

    return-void
.end method


# virtual methods
.method public final a(Ls11;)LtI0;
    .locals 2

    const-string v0, "module"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LB10;->b:Lkx;

    invoke-static {p1, v0}, Lqh2;->H(Ls11;Lkx;)Ldx;

    move-result-object p1

    if-eqz p1, :cond_1

    sget v1, LGR;->a:I

    sget-object v1, Lmx;->c:Lmx;

    invoke-static {p1, v1}, LGR;->m(LlM;Lmx;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    invoke-interface {p1}, Ldx;->h()LKU1;

    move-result-object p1

    if-eqz p1, :cond_1

    return-object p1

    :cond_1
    sget-object p1, LW10;->A:LW10;

    invoke-virtual {v0}, Lkx;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LB10;->c:Lo41;

    iget-object v1, v1, Lo41;->a:Ljava/lang/String;

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object p1

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LB10;->b:Lkx;

    invoke-virtual {v1}, Lkx;->f()Lo41;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x2e

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, LB10;->c:Lo41;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
