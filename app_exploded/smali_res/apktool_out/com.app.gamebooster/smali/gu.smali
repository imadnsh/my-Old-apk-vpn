.class public final Lgu;
.super Liu;
.source "SourceFile"


# instance fields
.field public final synthetic c:I

.field public final synthetic d:LZu2;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LZu2;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, Lgu;->c:I

    iput-object p1, p0, Lgu;->d:LZu2;

    iput-object p2, p0, Lgu;->e:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Liu;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b()V
    .locals 4

    iget v0, p0, Lgu;->c:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lgu;->d:LZu2;

    iget-object v1, v0, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-virtual {v1}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object v2

    iget-object v3, p0, Lgu;->e:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    check-cast v2, Lsv2;

    invoke-virtual {v2, v3}, Lsv2;->k(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v0, v3}, Liu;->a(LZu2;Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1}, LuJ1;->endTransaction()V

    iget-object v1, v0, LZu2;->b:LsD;

    iget-object v2, v0, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    iget-object v0, v0, LZu2;->e:Ljava/util/List;

    invoke-static {v1, v2, v0}, LmM1;->b(LsD;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    return-void

    :goto_1
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    throw v0

    :pswitch_0
    iget-object v0, p0, Lgu;->d:LZu2;

    iget-object v1, v0, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_1
    iget-object v2, p0, Lgu;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/UUID;

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Liu;->a(LZu2;Ljava/lang/String;)V

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-virtual {v1}, LuJ1;->endTransaction()V

    iget-object v1, v0, LZu2;->b:LsD;

    iget-object v2, v0, LZu2;->c:Landroidx/work/impl/WorkDatabase;

    iget-object v0, v0, LZu2;->e:Ljava/util/List;

    invoke-static {v1, v2, v0}, LmM1;->b(LsD;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    return-void

    :catchall_1
    move-exception v0

    invoke-virtual {v1}, LuJ1;->endTransaction()V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
