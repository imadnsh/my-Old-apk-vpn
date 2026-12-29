.class public abstract Ldv1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LPM0;


# direct methods
.method public constructor <init>(Lte0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LPM0;

    invoke-direct {v0, p1}, LPM0;-><init>(Lte0;)V

    iput-object v0, p0, Ldv1;->a:LPM0;

    return-void
.end method


# virtual methods
.method public abstract a(Ljava/lang/Object;)Lfv1;
.end method

.method public b()LEl2;
    .locals 1

    iget-object v0, p0, Ldv1;->a:LPM0;

    return-object v0
.end method

.method public final c(Lfv1;LEl2;)LEl2;
    .locals 3

    instance-of v0, p2, LJY;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-boolean v0, p1, Lfv1;->d:Z

    if-eqz v0, :cond_3

    move-object v1, p2

    check-cast v1, LJY;

    iget-object p2, v1, LJY;->a:LOl1;

    invoke-virtual {p1}, Lfv1;->a()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p2, v0}, LOl1;->setValue(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    instance-of v0, p2, LG02;

    if-eqz v0, :cond_2

    iget-boolean v0, p1, Lfv1;->b:Z

    if-nez v0, :cond_1

    iget-object v0, p1, Lfv1;->e:Ljava/lang/Object;

    if-eqz v0, :cond_3

    :cond_1
    iget-boolean v0, p1, Lfv1;->d:Z

    if-nez v0, :cond_3

    invoke-virtual {p1}, Lfv1;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast p2, LG02;

    iget-object v2, p2, LG02;->a:Ljava/lang/Object;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    move-object v1, p2

    goto :goto_0

    :cond_2
    instance-of v0, p2, LZC;

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p2, LZC;

    iget-object p2, p2, LZC;->a:Lkotlin/jvm/functions/Function1;

    :cond_3
    :goto_0
    if-nez v1, :cond_6

    iget-boolean p2, p1, Lfv1;->d:Z

    if-eqz p2, :cond_5

    new-instance p2, LJY;

    iget-object v0, p1, Lfv1;->e:Ljava/lang/Object;

    iget-object p1, p1, Lfv1;->c:LbX1;

    if-nez p1, :cond_4

    sget-object p1, LU81;->l:LU81;

    :cond_4
    new-instance v1, LOl1;

    invoke-direct {v1, v0, p1}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    invoke-direct {p2, v1}, LJY;-><init>(LOl1;)V

    return-object p2

    :cond_5
    new-instance p2, LG02;

    invoke-virtual {p1}, Lfv1;->a()Ljava/lang/Object;

    move-result-object p1

    invoke-direct {p2, p1}, LG02;-><init>(Ljava/lang/Object;)V

    return-object p2

    :cond_6
    return-object v1
.end method
