.class public final Lhh1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Loh1;

.field public final synthetic j:Ljava/util/List;


# direct methods
.method public constructor <init>(Loh1;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loh1;",
            "Ljava/util/List<",
            "LQg1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lhh1;->i:Loh1;

    iput-object p2, p0, Lhh1;->j:Ljava/util/List;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    check-cast v2, LKK;

    const-string v0, "cursor"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v2, LKK;->a:Landroid/database/Cursor;

    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v0

    if-eqz v0, :cond_6

    :cond_0
    const-string v0, "notification_influence_type"

    invoke-virtual {v2, v0}, LKK;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v4, Lpv0;->Companion:Lpv0$a;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lpv0$a;->a(Ljava/lang/String;)Lpv0;

    move-result-object v0

    const-string v4, "iam_influence_type"

    invoke-virtual {v2, v4}, LKK;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lpv0$a;->a(Ljava/lang/String;)Lpv0;

    move-result-object v6

    const-string v4, "notification_ids"

    invoke-virtual {v2, v4}, LKK;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "[]"

    if-nez v4, :cond_1

    move-object v4, v5

    :cond_1
    const-string v7, "iam_ids"

    invoke-virtual {v2, v7}, LKK;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_2

    move-object v9, v5

    goto :goto_0

    :cond_2
    move-object v9, v7

    :goto_0
    const-string v5, "name"

    invoke-virtual {v2, v5}, LKK;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const-string v5, "weight"

    invoke-interface {v3, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v5

    invoke-interface {v3, v5}, Landroid/database/Cursor;->getFloat(I)F

    move-result v13

    const-string v5, "timestamp"

    invoke-interface {v3, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v5

    invoke-interface {v3, v5}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v16

    const-string v5, "session_time"

    invoke-interface {v3, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v5

    invoke-interface {v3, v5}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v14

    :try_start_0
    new-instance v7, Lqh1;

    const/4 v5, 0x3

    const/4 v12, 0x0

    invoke-direct {v7, v12, v12, v5, v12}, Lqh1;-><init>(Lorg/json/JSONArray;Lorg/json/JSONArray;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v8, Lqh1;

    invoke-direct {v8, v12, v12, v5, v12}, Lqh1;-><init>(Lorg/json/JSONArray;Lorg/json/JSONArray;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iget-object v5, v1, Lhh1;->i:Loh1;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Ldh1;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v5, v0

    const/4 v5, 0x1

    if-eq v0, v5, :cond_4

    const/4 v5, 0x2

    if-eq v0, v5, :cond_3

    move-object v10, v12

    goto :goto_2

    :cond_3
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0, v4}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    iput-object v0, v8, Lqh1;->a:Lorg/json/JSONArray;

    new-instance v0, Lph1;

    invoke-direct {v0, v12, v8}, Lph1;-><init>(Lqh1;Lqh1;)V

    :goto_1
    move-object v10, v0

    goto :goto_2

    :cond_4
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0, v4}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    iput-object v0, v7, Lqh1;->a:Lorg/json/JSONArray;

    new-instance v0, Lph1;

    invoke-direct {v0, v7, v12}, Lph1;-><init>(Lqh1;Lqh1;)V

    goto :goto_1

    :goto_2
    iget-object v5, v1, Lhh1;->i:Loh1;

    invoke-static/range {v5 .. v10}, Loh1;->a(Loh1;Lpv0;Lqh1;Lqh1;Ljava/lang/String;Lph1;)V

    if-nez v10, :cond_5

    new-instance v10, Lph1;

    invoke-direct {v10, v12, v12}, Lph1;-><init>(Lqh1;Lqh1;)V

    :cond_5
    move-object v12, v10

    goto :goto_3

    :catch_0
    move-exception v0

    goto :goto_4

    :goto_3
    new-instance v10, LQg1;

    invoke-direct/range {v10 .. v17}, LQg1;-><init>(Ljava/lang/String;Lph1;FJJ)V

    iget-object v0, v1, Lhh1;->j:Ljava/util/List;

    invoke-interface {v0, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :goto_4
    const-string v4, "Generating JSONArray from notifications ids outcome:JSON Failed."

    invoke-static {v4, v0}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_5
    invoke-interface {v3}, Landroid/database/Cursor;->moveToNext()Z

    move-result v0

    if-nez v0, :cond_0

    :cond_6
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
