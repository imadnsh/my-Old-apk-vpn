.class public final Lku2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPN0;


# instance fields
.field public final synthetic a:LuF;

.field public final synthetic b:Lmb;

.field public final synthetic c:LVD1;

.field public final synthetic d:LYE1;

.field public final synthetic e:Landroid/view/View;


# direct methods
.method public constructor <init>(LuF;Lmb;LVD1;LYE1;Landroid/view/View;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lku2;->a:LuF;

    iput-object p2, p0, Lku2;->b:Lmb;

    iput-object p3, p0, Lku2;->c:LVD1;

    iput-object p4, p0, Lku2;->d:LYE1;

    iput-object p5, p0, Lku2;->e:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public final onStateChanged(LXN0;LEN0;)V
    .locals 10

    sget-object v0, Lhu2;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v0, p2

    const/4 v0, 0x0

    const/4 v1, 0x1

    packed-switch p2, :pswitch_data_0

    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :pswitch_0
    iget-object p1, p0, Lku2;->c:LVD1;

    invoke-virtual {p1}, LVD1;->x()V

    return-void

    :pswitch_1
    iget-object p1, p0, Lku2;->c:LVD1;

    iget-object p2, p1, LVD1;->d:Ljava/lang/Object;

    monitor-enter p2

    :try_start_0
    iput-boolean v1, p1, LVD1;->u:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    monitor-exit p2

    throw p1

    :pswitch_2
    iget-object p1, p0, Lku2;->b:Lmb;

    const/4 p2, 0x0

    if-eqz p1, :cond_2

    iget-object p1, p1, Lmb;->c:Ljava/lang/Object;

    check-cast p1, Lne0;

    iget-object v2, p1, Lne0;->b:Ljava/lang/Object;

    monitor-enter v2

    :try_start_1
    iget-object v3, p1, Lne0;->b:Ljava/lang/Object;

    monitor-enter v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-boolean v4, p1, Lne0;->a:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-eqz v4, :cond_0

    :goto_0
    monitor-exit v2

    goto :goto_3

    :cond_0
    :try_start_4
    iget-object v3, p1, Lne0;->c:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayList;

    iget-object v4, p1, Lne0;->d:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayList;

    iput-object v4, p1, Lne0;->c:Ljava/lang/Object;

    iput-object v3, p1, Lne0;->d:Ljava/lang/Object;

    iput-boolean v1, p1, Lne0;->a:Z

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result p1

    move v1, p2

    :goto_1
    if-ge v1, p1, :cond_1

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LyF;

    sget-object v5, LTi2;->a:LTi2;

    invoke-interface {v4, v5}, LyF;->resumeWith(Ljava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object p1, v0

    goto :goto_2

    :cond_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    goto :goto_0

    :catchall_2
    move-exception v0

    move-object p1, v0

    monitor-exit v3

    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_2
    monitor-exit v2

    throw p1

    :cond_2
    :goto_3
    iget-object p1, p0, Lku2;->c:LVD1;

    iget-object v1, p1, LVD1;->d:Ljava/lang/Object;

    monitor-enter v1

    :try_start_5
    iget-boolean v2, p1, LVD1;->u:Z

    if-eqz v2, :cond_3

    iput-boolean p2, p1, LVD1;->u:Z

    invoke-virtual {p1}, LVD1;->y()Llu;

    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_4

    :catchall_3
    move-exception v0

    move-object p1, v0

    goto :goto_5

    :cond_3
    :goto_4
    monitor-exit v1

    if-eqz v0, :cond_4

    sget-object p1, LTi2;->a:LTi2;

    check-cast v0, Lnu;

    invoke-virtual {v0, p1}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :cond_4
    :pswitch_3
    return-void

    :goto_5
    monitor-exit v1

    throw p1

    :pswitch_4
    iget-object p2, p0, Lku2;->a:LuF;

    sget-object v2, LVG;->d:LVG;

    new-instance v3, Lju2;

    iget-object v4, p0, Lku2;->d:LYE1;

    iget-object v5, p0, Lku2;->c:LVD1;

    iget-object v8, p0, Lku2;->e:Landroid/view/View;

    const/4 v9, 0x0

    move-object v7, p0

    move-object v6, p1

    invoke-direct/range {v3 .. v9}, Lju2;-><init>(LYE1;LVD1;LXN0;Lku2;Landroid/view/View;LyF;)V

    invoke-static {p2, v0, v2, v3, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch
.end method
