.class public final LlD0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZR;


# instance fields
.field public final a:LYC0;

.field public final b:LYC0;

.field public final c:LEF1;


# direct methods
.method public constructor <init>(LEF1;Lou1;LkD0;ZLYR;)V
    .locals 3

    const-string p4, "kotlinClass"

    invoke-static {p1, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "packageProto"

    invoke-static {p2, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "nameResolver"

    invoke-static {p3, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p4, p1, LEF1;->a:Ljava/lang/Class;

    invoke-static {p4}, LcF1;->a(Ljava/lang/Class;)Lkx;

    move-result-object p4

    new-instance p5, LYC0;

    invoke-static {p4}, LYC0;->e(Lkx;)Ljava/lang/String;

    move-result-object p4

    invoke-direct {p5, p4}, LYC0;-><init>(Ljava/lang/String;)V

    iget-object p4, p1, LEF1;->b:LjI0;

    iget-object v0, p4, LjI0;->f:Ljava/lang/String;

    iget-object p4, p4, LjI0;->a:LiI0;

    sget-object v1, LiI0;->i:LiI0;

    const/4 v2, 0x0

    if-ne p4, v1, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result p4

    if-lez p4, :cond_1

    invoke-static {v0}, LYC0;->c(Ljava/lang/String;)LYC0;

    move-result-object v2

    :cond_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p5, p0, LlD0;->a:LYC0;

    iput-object v2, p0, LlD0;->b:LYC0;

    iput-object p1, p0, LlD0;->c:LEF1;

    sget-object p1, LED0;->m:LRf0;

    const-string p4, "packageModuleName"

    invoke-static {p1, p4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2, p1}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    invoke-virtual {p3, p1}, LkD0;->getString(I)Ljava/lang/String;

    :cond_2
    return-void
.end method


# virtual methods
.method public final a()Lkx;
    .locals 7

    new-instance v0, Lkx;

    iget-object v1, p0, LlD0;->a:LYC0;

    iget-object v2, v1, LYC0;->a:Ljava/lang/String;

    const-string v3, "/"

    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v3

    const/4 v4, -0x1

    const/16 v5, 0x2f

    if-ne v3, v4, :cond_1

    sget-object v2, LRc0;->c:LRc0;

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const/16 v0, 0x9

    invoke-static {v0}, LYC0;->a(I)V

    const/4 v0, 0x0

    throw v0

    :cond_1
    new-instance v4, LRc0;

    const/4 v6, 0x0

    invoke-virtual {v2, v6, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x2e

    invoke-virtual {v2, v5, v3}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v4, v2}, LRc0;-><init>(Ljava/lang/String;)V

    move-object v2, v4

    :goto_0
    invoke-virtual {v1}, LYC0;->d()Ljava/lang/String;

    move-result-object v1

    const-string v3, "getInternalName(...)"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v5, v1, v1}, Lx12;->d1(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v1

    invoke-direct {v0, v2, v1}, Lkx;-><init>(LRc0;Lo41;)V

    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Class \'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LlD0;->a()Lkx;

    move-result-object v1

    invoke-virtual {v1}, Lkx;->a()LRc0;

    move-result-object v1

    iget-object v1, v1, LRc0;->a:LSc0;

    iget-object v1, v1, LSc0;->a:Ljava/lang/String;

    const/16 v2, 0x27

    invoke-static {v0, v1, v2}, LGD0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-class v1, LlD0;

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LlD0;->a:LYC0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
