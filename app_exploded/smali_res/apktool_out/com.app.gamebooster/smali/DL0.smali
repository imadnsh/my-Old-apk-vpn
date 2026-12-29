.class public final LDL0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LqL1;

.field public final b:Lab;

.field public final c:LO31;


# direct methods
.method public constructor <init>(LqL1;Lab;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LDL0;->a:LqL1;

    iput-object p2, p0, LDL0;->b:Lab;

    sget-object p1, LXL1;->a:[J

    new-instance p1, LO31;

    invoke-direct {p1}, LO31;-><init>()V

    iput-object p1, p0, LDL0;->c:LO31;

    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/Object;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;
    .locals 5

    iget-object v0, p0, LDL0;->c:LO31;

    invoke-virtual {v0, p2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LCL0;

    const/4 v2, 0x1

    const v3, 0x30c58c04

    if-eqz v1, :cond_1

    iget v4, v1, LCL0;->c:I

    if-ne v4, p1, :cond_1

    iget-object v4, v1, LCL0;->b:Ljava/lang/Object;

    invoke-static {v4, p3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object p1, v1, LCL0;->d:LwB;

    if-nez p1, :cond_0

    iget-object p1, v1, LCL0;->e:LDL0;

    new-instance p2, Lhq;

    const/16 p3, 0x8

    invoke-direct {p2, p3, p1, v1}, Lhq;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, LwB;

    invoke-direct {p1, p2, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    iput-object p1, v1, LCL0;->d:LwB;

    :cond_0
    return-object p1

    :cond_1
    new-instance v1, LCL0;

    invoke-direct {v1, p0, p1, p2, p3}, LCL0;-><init>(LDL0;ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, p2, v1}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, v1, LCL0;->d:LwB;

    if-nez p1, :cond_2

    new-instance p1, Lhq;

    const/16 p2, 0x8

    invoke-direct {p1, p2, p0, v1}, Lhq;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance p2, LwB;

    invoke-direct {p2, p1, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    iput-object p2, v1, LCL0;->d:LwB;

    return-object p2

    :cond_2
    return-object p1
.end method

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LDL0;->c:LO31;

    invoke-virtual {v0, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LCL0;

    if-eqz v0, :cond_1

    iget-object p1, v0, LCL0;->b:Ljava/lang/Object;

    return-object p1

    :cond_1
    iget-object v0, p0, LDL0;->b:Lab;

    invoke-virtual {v0}, Lab;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LEL0;

    invoke-interface {v0, p1}, LEL0;->d(Ljava/lang/Object;)I

    move-result p1

    const/4 v1, -0x1

    if-eq p1, v1, :cond_2

    invoke-interface {v0, p1}, LEL0;->c(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method
