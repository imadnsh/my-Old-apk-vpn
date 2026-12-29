.class public abstract LLv2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Landroid/view/ViewGroup$LayoutParams;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroid/view/ViewGroup$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    sput-object v0, LLv2;->a:Landroid/view/ViewGroup$LayoutParams;

    return-void
.end method

.method public static final a(Lo0;LFC;LwB;)LGv2;
    .locals 6

    sget-object v0, LLh0;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    const/4 v0, 0x6

    invoke-static {v2, v0, v3}, Luh0;->a(IILcr;)Ljr;

    move-result-object v0

    sget-object v2, Lkb;->l:Lv42;

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LHG;

    invoke-static {v2}, LZI;->b(LHG;)LuF;

    move-result-object v2

    new-instance v4, LKh0;

    invoke-direct {v4, v0, v3}, LKh0;-><init>(Ljr;LyF;)V

    const/4 v5, 0x3

    invoke-static {v2, v3, v3, v4, v5}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    new-instance v2, Lt7;

    const/16 v4, 0x16

    invoke-direct {v2, v0, v4}, Lt7;-><init>(Ljava/lang/Object;I)V

    sget-object v0, LVW1;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v4, LVW1;->i:Ljava/lang/Object;

    check-cast v4, Ljava/util/Collection;

    invoke-static {v4, v2}, Ltz;->g1(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v2

    sput-object v2, LVW1;->i:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    invoke-static {}, LVW1;->a()V

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0

    :cond_0
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    if-lez v0, :cond_2

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    instance-of v1, v0, Landroidx/compose/ui/platform/AndroidComposeView;

    if-eqz v1, :cond_1

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    goto :goto_2

    :cond_1
    :goto_1
    move-object v0, v3

    goto :goto_2

    :cond_2
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    goto :goto_1

    :goto_2
    if-nez v0, :cond_3

    new-instance v0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p1}, LFC;->j()LHG;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/platform/AndroidComposeView;-><init>(Landroid/content/Context;LHG;)V

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getView()Landroid/view/View;

    move-result-object v1

    sget-object v2, LLv2;->a:Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {p0, v1, v2}, Lo0;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :cond_3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getView()Landroid/view/View;

    move-result-object p0

    const v1, 0x7f0a036b

    invoke-virtual {p0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object p0

    instance-of v2, p0, LGv2;

    if-eqz v2, :cond_4

    move-object v3, p0

    check-cast v3, LGv2;

    :cond_4
    if-nez v3, :cond_5

    new-instance v3, LGv2;

    new-instance p0, Lwi2;

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v2

    invoke-direct {p0, v2}, LG;-><init>(Ljava/lang/Object;)V

    new-instance v2, LLC;

    invoke-direct {v2, p1, p0}, LLC;-><init>(LFC;LG;)V

    invoke-direct {v3, v0, v2}, LGv2;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;LLC;)V

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getView()Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0, v1, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    :cond_5
    invoke-virtual {v3, p2}, LGv2;->a(Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getCoroutineContext()LHG;

    move-result-object p0

    invoke-virtual {p1}, LFC;->j()LHG;

    move-result-object p2

    invoke-static {p0, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    invoke-virtual {p1}, LFC;->j()LHG;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroidx/compose/ui/platform/AndroidComposeView;->setCoroutineContext(LHG;)V

    :cond_6
    new-instance p0, LKv2;

    invoke-direct {p0, p1}, LKv2;-><init>(LFC;)V

    invoke-virtual {v0, p0}, Landroidx/compose/ui/platform/AndroidComposeView;->setFrameEndScheduler$ui(LbO0;)V

    return-object v3
.end method
