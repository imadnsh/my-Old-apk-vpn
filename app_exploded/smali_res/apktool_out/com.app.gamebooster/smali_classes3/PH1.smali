.class public final LPH1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LKL1;
.implements LxJ;
.implements LIO1;
.implements Lgv2;
.implements LNw2;
.implements Lcom/google/android/gms/tasks/OnCompleteListener;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    sparse-switch p1, :sswitch_data_0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LPH1;->a:Ljava/lang/Object;

    .line 5
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LPH1;->b:Ljava/lang/Object;

    return-void

    .line 6
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, LQU1;

    .line 7
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x2

    new-array v0, v0, [I

    iput-object v0, p1, LQU1;->a:Ljava/lang/Object;

    .line 8
    iput-object p1, p0, LPH1;->a:Ljava/lang/Object;

    new-instance v0, LzX1;

    invoke-direct {v0, p1}, LzX1;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, LPH1;->b:Ljava/lang/Object;

    return-void

    .line 9
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance p1, LX31;

    const/16 v0, 0x10

    new-array v0, v0, [Ljava/lang/ref/Reference;

    invoke-direct {p1, v0}, LX31;-><init>([Ljava/lang/Object;)V

    .line 11
    iput-object p1, p0, LPH1;->a:Ljava/lang/Object;

    .line 12
    new-instance p1, Ljava/lang/ref/ReferenceQueue;

    invoke-direct {p1}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    iput-object p1, p0, LPH1;->b:Ljava/lang/Object;

    return-void

    .line 13
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPH1;->a:Ljava/lang/Object;

    .line 15
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LPH1;->b:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x3 -> :sswitch_2
        0x7 -> :sswitch_1
        0x9 -> :sswitch_0
    .end sparse-switch
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LPH1;->a:Ljava/lang/Object;

    iput-object p2, p0, LPH1;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ZLjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 2
    iput-object p2, p0, LPH1;->b:Ljava/lang/Object;

    iput-object p3, p0, LPH1;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/ParsableByteArray;)V
    .locals 10

    .line 2
    iget-object v0, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v0, Laf2;

    iget-object v1, v0, Laf2;->i:Landroid/util/SparseArray;

    iget-object v2, p0, LPH1;->a:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/util/ParsableBitArray;

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_2

    .line 3
    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    and-int/lit16 v3, v3, 0x80

    if-nez v3, :cond_1

    goto :goto_2

    :cond_1
    const/4 v3, 0x6

    .line 4
    invoke-virtual {p1, v3}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    .line 5
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v3

    const/4 v4, 0x4

    div-int/2addr v3, v4

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    if-ge v6, v3, :cond_4

    .line 6
    invoke-virtual {p1, v2, v4}, Landroidx/media3/common/util/ParsableByteArray;->readBytes(Landroidx/media3/common/util/ParsableBitArray;I)V

    const/16 v7, 0x10

    .line 7
    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v7

    const/4 v8, 0x3

    .line 8
    invoke-virtual {v2, v8}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/16 v8, 0xd

    if-nez v7, :cond_2

    .line 9
    invoke-virtual {v2, v8}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_1

    .line 10
    :cond_2
    invoke-virtual {v2, v8}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v7

    .line 11
    invoke-virtual {v1, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v8

    if-nez v8, :cond_3

    .line 12
    new-instance v8, LJO1;

    new-instance v9, LCK0;

    invoke-direct {v9, v0, v7}, LCK0;-><init>(Laf2;I)V

    invoke-direct {v8, v9}, LJO1;-><init>(LIO1;)V

    invoke-virtual {v1, v7, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 13
    iget v7, v0, Laf2;->o:I

    add-int/lit8 v7, v7, 0x1

    iput v7, v0, Laf2;->o:I

    :cond_3
    :goto_1
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    .line 14
    :cond_4
    iget p1, v0, Laf2;->a:I

    const/4 v0, 0x2

    if-eq p1, v0, :cond_5

    .line 15
    invoke-virtual {v1, v5}, Landroid/util/SparseArray;->remove(I)V

    :cond_5
    :goto_2
    return-void
.end method

.method public a(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "@ AkamaiTest::requestPeriodicLocation:onFailed(): "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void
.end method

.method public b(Landroidx/media3/common/util/TimestampAdjuster;Lr50;LUL;)V
    .locals 0

    return-void
.end method

.method public c(Ljava/lang/Exception;)V
    .locals 4

    iget-object v0, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v0, LJX1;

    iget-object v1, p0, LPH1;->a:Ljava/lang/Object;

    check-cast v1, LU01;

    iget-object v0, v0, LJX1;->f:LU01;

    if-eqz v0, :cond_0

    if-ne v0, v1, :cond_0

    iget-object v0, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v0, LJX1;

    iget-object v1, p0, LPH1;->a:Ljava/lang/Object;

    check-cast v1, LU01;

    iget-object v2, v0, LJX1;->b:LyM;

    iget-object v0, v0, LJX1;->g:LvJ;

    iget-object v1, v1, LU01;->c:LyJ;

    invoke-interface {v1}, LyJ;->e()I

    move-result v3

    invoke-virtual {v2, v0, p1, v1, v3}, LyM;->c(LKF0;Ljava/lang/Exception;LyJ;I)V

    :cond_0
    return-void
.end method

.method public d(LLL1;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LPH1;->a:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function2;

    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public f(Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v0, LJX1;

    iget-object v1, p0, LPH1;->a:Ljava/lang/Object;

    check-cast v1, LU01;

    iget-object v0, v0, LJX1;->f:LU01;

    if-eqz v0, :cond_1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v0, LJX1;

    iget-object v1, p0, LPH1;->a:Ljava/lang/Object;

    check-cast v1, LU01;

    iget-object v2, v0, LJX1;->a:LvM;

    iget-object v2, v2, LvM;->p:LnU;

    if-eqz p1, :cond_0

    iget-object v3, v1, LU01;->c:LyJ;

    invoke-interface {v3}, LyJ;->e()I

    move-result v3

    invoke-virtual {v2, v3}, LnU;->a(I)Z

    move-result v2

    if-eqz v2, :cond_0

    iput-object p1, v0, LJX1;->e:Ljava/lang/Object;

    iget-object p1, v0, LJX1;->b:LyM;

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, LyM;->l(I)V

    return-void

    :cond_0
    move-object v2, v1

    iget-object v1, v0, LJX1;->b:LyM;

    move-object v3, v2

    iget-object v2, v3, LU01;->a:LKF0;

    iget-object v4, v3, LU01;->c:LyJ;

    invoke-interface {v4}, LyJ;->e()I

    move-result v5

    iget-object v6, v0, LJX1;->g:LvJ;

    move-object v3, p1

    invoke-virtual/range {v1 .. v6}, LyM;->a(LKF0;Ljava/lang/Object;LyJ;ILKF0;)V

    :cond_1
    return-void
.end method

.method public g(LTu2;)Z
    .locals 2

    iget-object v0, p0, LPH1;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return p1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public declared-synchronized h(Ljava/lang/String;)Ljava/util/List;
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LPH1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LPH1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v0, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public declared-synchronized i(Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/ArrayList;
    .locals 5

    monitor-enter p0

    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, LPH1;->a:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashMap;

    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LOH1;

    iget-object v4, v3, LOH1;->a:Ljava/lang/Class;

    invoke-virtual {v4, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v4

    if-eqz v4, :cond_3

    iget-object v4, v3, LOH1;->b:Ljava/lang/Class;

    invoke-virtual {p2, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v4

    if-eqz v4, :cond_3

    const/4 v4, 0x1

    goto :goto_2

    :cond_3
    const/4 v4, 0x0

    :goto_2
    if-eqz v4, :cond_2

    iget-object v4, v3, LOH1;->b:Ljava/lang/Class;

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    iget-object v3, v3, LOH1;->b:Ljava/lang/Class;

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_4
    monitor-exit p0

    return-object v0

    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public j(LTu2;)LRZ1;
    .locals 2

    iget-object v0, p0, LPH1;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LRZ1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public k(Ljava/lang/String;)Ljava/util/List;
    .locals 5

    const-string v0, "workSpecId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LPH1;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LTu2;

    iget-object v4, v4, LTu2;->a:Ljava/lang/String;

    invoke-static {v4, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LTu2;

    iget-object v3, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    invoke-interface {v3, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p1

    :goto_2
    monitor-exit v0

    throw p1
.end method

.method public l(Landroid/view/MenuItem;Lp52;)V
    .locals 2

    const-string v0, "menuItem"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tabsScreen"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v0, LMp;

    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Ld71;

    invoke-virtual {p2}, Lp52;->getTabBarItemAccessibilityLabel()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v1}, Landroid/view/MenuItem;->setContentDescription(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    invoke-virtual {p2}, Lp52;->getTabBarItemTestID()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    return-void
.end method

.method public m(LTu2;)LRZ1;
    .locals 3

    iget-object v0, p0, LPH1;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    invoke-virtual {v1, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_0

    new-instance v2, LRZ1;

    invoke-direct {v2, p1}, LRZ1;-><init>(LTu2;)V

    invoke-interface {v1, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    check-cast v2, LRZ1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v2

    :goto_1
    monitor-exit v0

    throw p1
.end method

.method public n(Landroid/location/Location;)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, LPH1;->b:Ljava/lang/Object;

    check-cast v2, Lig;

    iput-object v1, v2, Lig;->a:Ljava/lang/Object;

    const/4 v2, 0x1

    if-nez v1, :cond_0

    const-string v1, "AkamaiTest::Can\'t get user location"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v1, v0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Lig;

    invoke-virtual {v1, v2}, Lig;->c(Z)V

    return-void

    :cond_0
    const-string v1, "AkamaiTest::Got location"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v1, v0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Lig;

    iget-object v1, v1, Lig;->h:Ljava/lang/Object;

    check-cast v1, Landroid/os/Bundle;

    const-string v3, "protocol"

    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    iget-object v1, v0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Lig;

    invoke-virtual {v1, v2}, Lig;->c(Z)V

    return-void

    :cond_1
    const-string v3, "UDP"

    invoke-virtual {v1, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v3

    const-string v4, "pingDeadline"

    const-string v6, "pingCount"

    const-string v7, ""

    const-string v8, "city"

    const-string v10, "payloadLength"

    const-string v11, "sleep"

    const-string v12, "testDuration"

    const-string v14, "port"

    const-string v15, "us-east-1.nagatest.name"

    const/16 p1, 0xa

    const-string v5, "host"

    if-eqz v3, :cond_3

    iget-object v1, v0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Lig;

    iget-object v3, v0, LPH1;->a:Ljava/lang/Object;

    check-cast v3, Landroid/content/Context;

    const-string v16, "AkamaiTest::startUDPTest()"

    invoke-static/range {v16 .. v16}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v9, LQy2;

    iget-object v13, v1, Lig;->h:Ljava/lang/Object;

    check-cast v13, Landroid/os/Bundle;

    new-instance v2, LQU1;

    invoke-direct {v2, v1}, LQU1;-><init>(Ljava/lang/Object;)V

    invoke-direct {v9}, Ljava/lang/Thread;-><init>()V

    move-object/from16 v17, v3

    const/4 v3, 0x1

    iput-boolean v3, v9, LQy2;->d:Z

    const/16 v3, 0x2710

    iput v3, v9, LQy2;->j:I

    const/4 v3, 0x0

    iput v3, v9, LQy2;->m:I

    iput v3, v9, LQy2;->n:I

    iput v3, v9, LQy2;->o:I

    iput-object v2, v9, LQy2;->a:LQU1;

    if-eqz v13, :cond_2

    invoke-virtual/range {v17 .. v17}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v13, v5, v15}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v9, LQy2;->f:Ljava/lang/String;

    const/16 v3, 0x270f

    invoke-virtual {v13, v14, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v3

    iput v3, v9, LQy2;->g:I

    const/16 v3, 0x168

    invoke-virtual {v13, v12, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v3

    iput v3, v9, LQy2;->h:I

    const/16 v5, 0x19

    invoke-virtual {v13, v11, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v5

    iput v5, v9, LQy2;->i:I

    const/16 v11, 0x2f

    invoke-virtual {v13, v10, v11}, Landroid/os/Bundle;->getShort(Ljava/lang/String;S)S

    move-result v10

    iput-short v10, v9, LQy2;->e:S

    invoke-virtual {v13, v8, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v9, LQy2;->p:Ljava/lang/String;

    mul-int/lit16 v7, v3, 0x3e8

    div-int v5, v7, v5

    add-int/lit8 v5, v5, 0x64

    new-array v5, v5, [Lry2;

    iput-object v5, v9, LQy2;->q:[Lry2;

    add-int v5, p1, v3

    invoke-virtual {v13, v6, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const/16 v3, 0x2710

    add-int/2addr v7, v3

    invoke-virtual {v13, v4, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    new-instance v3, LIw2;

    invoke-direct {v3, v2, v13}, LIw2;-><init>(Landroid/content/Context;Landroid/os/Bundle;)V

    iput-object v3, v9, LQy2;->b:LIw2;

    :cond_2
    iput-object v9, v1, Lig;->c:Ljava/lang/Object;

    invoke-virtual {v9}, Ljava/lang/Thread;->start()V

    iget-object v1, v0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Lig;

    new-instance v2, Ljava/lang/Thread;

    new-instance v3, LRZ;

    const/4 v4, 0x6

    invoke-direct {v3, v4}, LRZ;-><init>(I)V

    invoke-direct {v2, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v2, v1, Lig;->f:Ljava/lang/Object;

    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    return-void

    :cond_3
    const-string v2, "TCP"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_6

    iget-object v1, v0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Lig;

    iget-object v2, v0, LPH1;->a:Ljava/lang/Object;

    check-cast v2, Landroid/content/Context;

    const-string v3, "AkamaiTest::startTCPTest()"

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v3, Lnx2;

    iget-object v9, v1, Lig;->h:Ljava/lang/Object;

    check-cast v9, Landroid/os/Bundle;

    new-instance v13, LCY1;

    invoke-direct {v13, v1}, LCY1;-><init>(Ljava/lang/Object;)V

    invoke-direct {v3}, Ljava/lang/Thread;-><init>()V

    move-object/from16 v17, v2

    const/4 v2, 0x1

    iput-boolean v2, v3, Lnx2;->d:Z

    const/16 v2, 0x2710

    iput v2, v3, Lnx2;->j:I

    const/4 v2, 0x0

    iput-object v2, v3, Lnx2;->m:Ljava/lang/Boolean;

    const/4 v2, 0x0

    iput v2, v3, Lnx2;->n:I

    iput v2, v3, Lnx2;->o:I

    iput v2, v3, Lnx2;->p:I

    iput-object v13, v3, Lnx2;->a:LCY1;

    if-nez v9, :cond_4

    goto :goto_0

    :cond_4
    invoke-virtual/range {v17 .. v17}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v9, v5, v15}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lnx2;->e:Ljava/lang/String;

    const/16 v5, 0x270f

    invoke-virtual {v9, v14, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v5

    iput v5, v3, Lnx2;->f:I

    const/16 v5, 0x78

    invoke-virtual {v9, v12, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v5

    iput v5, v3, Lnx2;->g:I

    const/16 v12, 0xc8

    invoke-virtual {v9, v11, v12}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v11

    iput v11, v3, Lnx2;->h:I

    const/16 v12, 0x2f

    invoke-virtual {v9, v10, v12}, Landroid/os/Bundle;->getShort(Ljava/lang/String;S)S

    move-result v10

    iput-short v10, v3, Lnx2;->i:S

    const-string v10, "tcpNoDelay"

    invoke-virtual {v9, v10}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_5

    const/4 v12, 0x1

    invoke-virtual {v9, v10, v12}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v10

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    iput-object v10, v3, Lnx2;->m:Ljava/lang/Boolean;

    :cond_5
    invoke-virtual {v9, v8, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    iput-object v7, v3, Lnx2;->q:Ljava/lang/String;

    mul-int/lit16 v7, v5, 0x3e8

    div-int v8, v7, v11

    add-int/lit8 v8, v8, 0x64

    new-array v8, v8, [Lry2;

    iput-object v8, v3, Lnx2;->r:[Lry2;

    add-int v5, p1, v5

    invoke-virtual {v9, v6, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const/16 v5, 0x2710

    add-int/2addr v7, v5

    invoke-virtual {v9, v4, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    new-instance v4, LIw2;

    invoke-direct {v4, v2, v9}, LIw2;-><init>(Landroid/content/Context;Landroid/os/Bundle;)V

    iput-object v4, v3, Lnx2;->b:LIw2;

    :goto_0
    iput-object v3, v1, Lig;->d:Ljava/lang/Object;

    invoke-virtual {v3}, Ljava/lang/Thread;->start()V

    iget-object v1, v0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Lig;

    new-instance v2, Ljava/lang/Thread;

    new-instance v3, LRZ;

    const/4 v4, 0x6

    invoke-direct {v3, v4}, LRZ;-><init>(I)V

    invoke-direct {v2, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v2, v1, Lig;->f:Ljava/lang/Object;

    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    return-void

    :cond_6
    const-string v1, "@ AkamaiTest::Wrong protocol! Exit!"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v1, v0, LPH1;->b:Ljava/lang/Object;

    check-cast v1, Lig;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lig;->c(Z)V

    return-void
.end method

.method public onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 2

    iget-object p1, p0, LPH1;->a:Ljava/lang/Object;

    check-cast p1, LxC2;

    iget-object v0, p0, LPH1;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/gms/tasks/TaskCompletionSource;

    iget-object v1, p1, LxC2;->f:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object p1, p1, LxC2;->e:Ljava/util/HashSet;

    invoke-virtual {p1, v0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    monitor-exit v1

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
