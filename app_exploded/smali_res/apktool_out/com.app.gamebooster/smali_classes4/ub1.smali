.class public final Lub1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Z

.field public final synthetic h:I

.field public final synthetic i:Lrb1;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:Z

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:J

.field public final synthetic p:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZILrb1;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "ZI",
            "Lrb1;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "J",
            "Ljava/lang/String;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lub1;->f:Ljava/lang/String;

    iput-boolean p2, p0, Lub1;->g:Z

    iput p3, p0, Lub1;->h:I

    iput-object p4, p0, Lub1;->i:Lrb1;

    iput-object p5, p0, Lub1;->j:Ljava/lang/String;

    iput-object p6, p0, Lub1;->k:Ljava/lang/String;

    iput-boolean p7, p0, Lub1;->l:Z

    iput-object p8, p0, Lub1;->m:Ljava/lang/String;

    iput-object p9, p0, Lub1;->n:Ljava/lang/String;

    iput-wide p10, p0, Lub1;->o:J

    iput-object p12, p0, Lub1;->p:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p13}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 14

    new-instance v0, Lub1;

    iget-wide v10, p0, Lub1;->o:J

    iget-object v12, p0, Lub1;->p:Ljava/lang/String;

    iget-object v1, p0, Lub1;->f:Ljava/lang/String;

    iget-boolean v2, p0, Lub1;->g:Z

    iget v3, p0, Lub1;->h:I

    iget-object v4, p0, Lub1;->i:Lrb1;

    iget-object v5, p0, Lub1;->j:Ljava/lang/String;

    iget-object v6, p0, Lub1;->k:Ljava/lang/String;

    iget-boolean v7, p0, Lub1;->l:Z

    iget-object v8, p0, Lub1;->m:Ljava/lang/String;

    iget-object v9, p0, Lub1;->n:Ljava/lang/String;

    move-object/from16 v13, p2

    invoke-direct/range {v0 .. v13}, Lub1;-><init>(Ljava/lang/String;ZILrb1;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lub1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lub1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lub1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    const-string v0, "notification"

    iget-boolean v1, p0, Lub1;->l:Z

    const-string v2, "Notification saved values: "

    const-string v3, "android_notification_id = "

    sget-object v4, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v4, "Saving Notification id="

    invoke-direct {p1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lub1;->f:Ljava/lang/String;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v5, 0x0

    invoke-static {p1, v5}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    :try_start_0
    iget-boolean p1, p0, Lub1;->g:Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    iget v6, p0, Lub1;->h:I

    iget-object v7, p0, Lub1;->i:Lrb1;

    if-eqz p1, :cond_0

    :try_start_1
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v3, Landroid/content/ContentValues;

    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    const-string v8, "dismissed"

    new-instance v9, Ljava/lang/Integer;

    const/4 v10, 0x1

    invoke-direct {v9, v10}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {v3, v8, v9}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    iget-object v8, v7, Lrb1;->c:Lkm0;

    check-cast v8, LLK;

    invoke-virtual {v8}, LLK;->a()LEc1;

    move-result-object v8

    invoke-virtual {v8, v0, v3, p1, v5}, LEc1;->C(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    iget-object p1, v7, Lrb1;->e:LZl0;

    check-cast p1, LMl;

    invoke-virtual {p1}, LMl;->b()V

    goto :goto_0

    :catch_0
    move-exception p1

    goto/16 :goto_1

    :cond_0
    :goto_0
    new-instance p1, Landroid/content/ContentValues;

    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    const-string v0, "notification_id"

    invoke-virtual {p1, v0, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lub1;->j:Ljava/lang/String;

    if-eqz v0, :cond_1

    const-string v3, "group_id"

    invoke-virtual {p1, v3, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    iget-object v0, p0, Lub1;->k:Ljava/lang/String;

    if-eqz v0, :cond_2

    const-string v3, "collapse_id"

    invoke-virtual {p1, v3, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    const-string v0, "opened"

    new-instance v3, Ljava/lang/Integer;

    invoke-direct {v3, v1}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    if-nez v1, :cond_3

    const-string v0, "android_notification_id"

    new-instance v3, Ljava/lang/Integer;

    invoke-direct {v3, v6}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    :cond_3
    iget-object v0, p0, Lub1;->m:Ljava/lang/String;

    if-eqz v0, :cond_4

    const-string v3, "title"

    invoke-virtual {p1, v3, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    iget-object v0, p0, Lub1;->n:Ljava/lang/String;

    if-eqz v0, :cond_5

    const-string v3, "message"

    invoke-virtual {p1, v3, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    const-string v0, "expire_time"

    iget-wide v3, p0, Lub1;->o:J

    new-instance v6, Ljava/lang/Long;

    invoke-direct {v6, v3, v4}, Ljava/lang/Long;-><init>(J)V

    invoke-virtual {p1, v0, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    const-string v0, "full_data"

    iget-object v3, p0, Lub1;->p:Ljava/lang/String;

    invoke-virtual {p1, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v7, Lrb1;->c:Lkm0;

    check-cast v0, LLK;

    invoke-virtual {v0}, LLK;->a()LEc1;

    move-result-object v0

    invoke-virtual {v0, p1}, LEc1;->i(Landroid/content/ContentValues;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v5}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    if-nez v1, :cond_6

    iget-object p1, v7, Lrb1;->e:LZl0;

    check-cast p1, LMl;

    invoke-virtual {p1}, LMl;->b()V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_6
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
