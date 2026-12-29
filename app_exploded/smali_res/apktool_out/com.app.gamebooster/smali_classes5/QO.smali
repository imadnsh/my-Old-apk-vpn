.class public final LQO;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:Z

.field public c:I

.field public d:F

.field public e:Ljava/lang/Object;


# direct methods
.method public static a(LwK0;Z)I
    .locals 0

    if-eqz p1, :cond_0

    iget-object p0, p0, LwK0;->m:Ljava/lang/Object;

    invoke-static {p0}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LxK0;

    iget p0, p0, LxK0;->a:I

    add-int/lit8 p0, p0, 0x1

    return p0

    :cond_0
    iget-object p0, p0, LwK0;->m:Ljava/lang/Object;

    invoke-static {p0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LxK0;

    iget p0, p0, LxK0;->a:I

    add-int/lit8 p0, p0, -0x1

    return p0
.end method

.method public static b(LoM0;Z)I
    .locals 0

    if-eqz p1, :cond_0

    iget-object p0, p0, LoM0;->k:Ljava/lang/Object;

    invoke-static {p0}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LpM0;

    iget p0, p0, LpM0;->a:I

    add-int/lit8 p0, p0, 0x1

    return p0

    :cond_0
    iget-object p0, p0, LoM0;->k:Ljava/lang/Object;

    invoke-static {p0}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LpM0;

    iget p0, p0, LpM0;->a:I

    add-int/lit8 p0, p0, -0x1

    return p0
.end method

.method public static c(LwK0;Z)I
    .locals 1

    if-eqz p1, :cond_1

    iget-object p1, p0, LwK0;->m:Ljava/lang/Object;

    invoke-static {p1}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LxK0;

    iget-object p0, p0, LwK0;->q:LFg1;

    sget-object v0, LFg1;->a:LFg1;

    if-ne p0, v0, :cond_0

    iget p0, p1, LxK0;->p:I

    goto :goto_0

    :cond_0
    iget p0, p1, LxK0;->q:I

    :goto_0
    add-int/lit8 p0, p0, 0x1

    return p0

    :cond_1
    iget-object p1, p0, LwK0;->m:Ljava/lang/Object;

    invoke-static {p1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LxK0;

    iget-object p0, p0, LwK0;->q:LFg1;

    sget-object v0, LFg1;->a:LFg1;

    if-ne p0, v0, :cond_2

    iget p0, p1, LxK0;->p:I

    goto :goto_1

    :cond_2
    iget p0, p1, LxK0;->q:I

    :goto_1
    add-int/lit8 p0, p0, -0x1

    return p0
.end method
