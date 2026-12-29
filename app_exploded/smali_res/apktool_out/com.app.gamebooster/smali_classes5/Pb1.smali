.class public final LPb1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/lang/String;

.field public g:Z

.field public h:I

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Lrb1;

.field public final synthetic m:I


# direct methods
.method public constructor <init>(Ljava/lang/String;ZZLrb1;ILyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "ZZ",
            "Lrb1;",
            "I",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LPb1;->i:Ljava/lang/String;

    iput-boolean p2, p0, LPb1;->j:Z

    iput-boolean p3, p0, LPb1;->k:Z

    iput-object p4, p0, LPb1;->l:Lrb1;

    iput p5, p0, LPb1;->m:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, LPb1;

    iget-object v4, p0, LPb1;->l:Lrb1;

    iget v5, p0, LPb1;->m:I

    iget-object v1, p0, LPb1;->i:Ljava/lang/String;

    iget-boolean v2, p0, LPb1;->j:Z

    iget-boolean v3, p0, LPb1;->k:Z

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LPb1;-><init>(Ljava/lang/String;ZZLrb1;ILyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LPb1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LPb1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LPb1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LPb1;->h:I

    iget-boolean v2, p0, LPb1;->j:Z

    iget-object v3, p0, LPb1;->l:Lrb1;

    const/4 v4, 0x0

    iget-object v5, p0, LPb1;->i:Ljava/lang/String;

    const/4 v6, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v6, :cond_0

    iget-boolean v0, p0, LPb1;->g:Z

    iget-object v1, p0, LPb1;->f:Ljava/lang/String;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const/4 p1, 0x0

    if-eqz v5, :cond_5

    const-string v1, "os_group_undefined"

    invoke-virtual {v5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const-string v7, "group_id IS NULL"

    goto :goto_0

    :cond_2
    new-array p1, v6, [Ljava/lang/String;

    aput-object v5, p1, v4

    const-string v7, "group_id = ?"

    :goto_0
    if-nez v2, :cond_6

    iget-boolean v8, p0, LPb1;->k:Z

    if-nez v8, :cond_6

    iput-object v7, p0, LPb1;->f:Ljava/lang/String;

    iput-boolean v1, p0, LPb1;->g:Z

    iput v6, p0, LPb1;->h:I

    invoke-virtual {v3, v5, v4, p0}, Lrb1;->c(Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    move v0, v1

    move-object v1, v7

    :goto_1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v7, " AND android_notification_id = ?"

    invoke-static {v1, v7}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-eqz v0, :cond_4

    new-array v0, v6, [Ljava/lang/String;

    aput-object p1, v0, v4

    :goto_2
    move-object p1, v0

    goto :goto_3

    :cond_4
    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/String;

    aput-object v5, v0, v4

    aput-object p1, v0, v6

    goto :goto_2

    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "android_notification_id = "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, LPb1;->m:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    :cond_6
    :goto_3
    new-instance v0, Landroid/content/ContentValues;

    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V

    if-eqz v2, :cond_7

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v6}, Ljava/lang/Integer;-><init>(I)V

    const-string v2, "dismissed"

    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    goto :goto_4

    :cond_7
    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v6}, Ljava/lang/Integer;-><init>(I)V

    const-string v2, "opened"

    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    :goto_4
    iget-object v1, v3, Lrb1;->c:Lkm0;

    check-cast v1, LLK;

    invoke-virtual {v1}, LLK;->a()LEc1;

    move-result-object v1

    const-string v2, "notification"

    invoke-virtual {v1, v2, v0, v7, p1}, LEc1;->C(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    iget-object p1, v3, Lrb1;->e:LZl0;

    check-cast p1, LMl;

    invoke-virtual {p1}, LMl;->b()V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
