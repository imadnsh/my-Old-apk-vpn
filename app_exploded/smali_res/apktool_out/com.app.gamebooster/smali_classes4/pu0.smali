.class public final Lpu0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Llu0;

.field public final synthetic j:Ljava/util/List;


# direct methods
.method public constructor <init>(Llu0;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llu0;",
            "Ljava/util/List<",
            "LYs0;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lpu0;->i:Llu0;

    iput-object p2, p0, Lpu0;->j:Ljava/util/List;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    check-cast p1, LKK;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LKK;->a:Landroid/database/Cursor;

    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v1

    if-eqz v1, :cond_2

    :cond_0
    const-string v1, "message_id"

    invoke-virtual {p1, v1}, LKK;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v1, "click_ids"

    invoke-virtual {p1, v1}, LKK;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "display_quantity"

    invoke-interface {v0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v2

    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    move-result v2

    const-string v4, "last_display"

    invoke-interface {v0, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v4

    invoke-interface {v0, v4}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v4

    const-string v6, "displayed_in_session"

    invoke-interface {v0, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v6

    invoke-interface {v0, v6}, Landroid/database/Cursor;->getInt(I)I

    move-result v6

    const/4 v7, 0x1

    if-ne v6, v7, :cond_1

    goto :goto_0

    :cond_1
    const/4 v7, 0x0

    :goto_0
    sget-object v6, LNz0;->a:LNz0;

    new-instance v8, Lorg/json/JSONArray;

    invoke-direct {v8, v1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8}, LNz0;->e(Lorg/json/JSONArray;)Ljava/util/LinkedHashSet;

    move-result-object v1

    move v6, v2

    new-instance v2, LYs0;

    move v8, v6

    new-instance v6, Lpt0;

    iget-object v9, p0, Lpu0;->i:Llu0;

    iget-object v10, v9, Llu0;->b:Lkp0;

    invoke-direct {v6, v8, v4, v5, v10}, Lpt0;-><init>(IJLkp0;)V

    iget-object v4, v9, Llu0;->b:Lkp0;

    move v5, v7

    move-object v7, v4

    move-object v4, v1

    invoke-direct/range {v2 .. v7}, LYs0;-><init>(Ljava/lang/String;Ljava/util/Set;ZLpt0;Lkp0;)V

    iget-object v1, p0, Lpu0;->j:Ljava/util/List;

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v1

    if-nez v1, :cond_0

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
