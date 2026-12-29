.class public final LE7;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LF7;

.field public final synthetic h:F

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LF7;FZLyF;)V
    .locals 0

    iput-object p1, p0, LE7;->g:LF7;

    iput p2, p0, LE7;->h:F

    iput-boolean p3, p0, LE7;->i:Z

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 4

    new-instance v0, LE7;

    iget v1, p0, LE7;->h:F

    iget-boolean v2, p0, LE7;->i:Z

    iget-object v3, p0, LE7;->g:LF7;

    invoke-direct {v0, v3, v1, v2, p1}, LE7;-><init>(LF7;FZLyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LE7;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LE7;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LE7;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    iget-object v0, p0, LE7;->g:LF7;

    iget-object v1, v0, LF7;->a:Lxb2;

    sget-object v2, LTG;->a:LTG;

    iget v3, p0, LE7;->f:I

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v3, :cond_2

    if-eq v3, v5, :cond_1

    if-ne v3, v4, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-interface {v1}, Lxb2;->c()I

    move-result p1

    const-wide v6, 0x3ff921fb54442d18L    # 1.5707963267948966

    iget v3, p0, LE7;->h:F

    if-nez p1, :cond_4

    const p1, 0x3e860a92

    float-to-double v8, p1

    add-double/2addr v8, v6

    float-to-double v6, v3

    add-double/2addr v6, v8

    const p1, 0x3f060a92

    float-to-double v10, p1

    div-double/2addr v6, v10

    double-to-int v6, v6

    const/16 v7, 0xc

    rem-int/2addr v6, v7

    rem-int/2addr v6, v7

    int-to-float v6, v6

    mul-float/2addr v6, p1

    iput v6, v0, LF7;->b:F

    float-to-double v12, v6

    add-double/2addr v12, v8

    div-double/2addr v12, v10

    double-to-int p1, v12

    rem-int/2addr p1, v7

    rem-int/2addr p1, v7

    invoke-interface {v1}, Lxb2;->i()Z

    move-result v6

    if-eqz v6, :cond_3

    goto :goto_0

    :cond_3
    const/4 v7, 0x0

    :goto_0
    add-int/2addr p1, v7

    invoke-interface {v1, p1}, Lxb2;->d(I)V

    goto :goto_1

    :cond_4
    const p1, 0x3d567750

    float-to-double v8, p1

    add-double/2addr v8, v6

    float-to-double v6, v3

    add-double/2addr v6, v8

    const p1, 0x3dd67750

    float-to-double v10, p1

    div-double/2addr v6, v10

    double-to-int v6, v6

    rem-int/lit8 v6, v6, 0x3c

    int-to-float v6, v6

    mul-float/2addr v6, p1

    iput v6, v0, LF7;->c:F

    float-to-double v6, v6

    add-double/2addr v6, v8

    div-double/2addr v6, v10

    double-to-int p1, v6

    rem-int/lit8 p1, p1, 0x3c

    invoke-interface {v1, p1}, Lxb2;->e(I)V

    :goto_1
    iget-boolean p1, p0, LE7;->i:Z

    const v1, 0x40c90fdb

    const/4 v6, 0x0

    const v7, 0x3fc90fdb

    if-nez p1, :cond_7

    iget-object p1, v0, LF7;->d:LMb;

    add-float/2addr v3, v7

    cmpg-float v0, v3, v6

    if-gez v0, :cond_5

    add-float/2addr v3, v1

    :cond_5
    new-instance v0, Ljava/lang/Float;

    invoke-direct {v0, v3}, Ljava/lang/Float;-><init>(F)V

    iput v5, p0, LE7;->f:I

    invoke-virtual {p1, p0, v0}, LMb;->e(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_6

    goto :goto_3

    :cond_6
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_7
    add-float/2addr v3, v7

    cmpg-float p1, v3, v6

    if-gez p1, :cond_8

    add-float/2addr v3, v1

    :cond_8
    invoke-virtual {v0, v3}, LF7;->j(F)F

    move-result p1

    iget-object v0, v0, LF7;->d:LMb;

    new-instance v1, Ljava/lang/Float;

    invoke-direct {v1, p1}, Ljava/lang/Float;-><init>(F)V

    const/high16 p1, 0x442f0000    # 700.0f

    const/4 v3, 0x4

    const/4 v5, 0x0

    invoke-static {p1, v3, v5}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object p1

    iput v4, p0, LE7;->f:I

    invoke-static {v0, v1, p1, p0}, LMb;->c(LMb;Ljava/lang/Object;Lid;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_9

    :goto_3
    return-object v2

    :cond_9
    return-object p1
.end method
