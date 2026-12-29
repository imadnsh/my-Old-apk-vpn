.class public final synthetic Lky;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ClipboardManager$OnPrimaryClipChangedListener;


# instance fields
.field public final synthetic a:Lry;

.field public final synthetic b:Lly;


# direct methods
.method public synthetic constructor <init>(Lry;Lly;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lky;->a:Lry;

    iput-object p2, p0, Lky;->b:Lly;

    return-void
.end method


# virtual methods
.method public final onPrimaryClipChanged()V
    .locals 10

    iget-object v0, p0, Lky;->a:Lry;

    invoke-virtual {v0}, Ln11;->b()Lhg;

    move-result-object v1

    iget-object v1, v1, Lhg;->b:LqK1;

    iget-object v1, v1, LqK1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/bridge/ReactApplicationContext;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->hasActiveReactInstance()Z

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    if-nez v1, :cond_1

    goto/16 :goto_5

    :cond_1
    iget-object v1, p0, Lky;->b:Lly;

    iget-object v3, v1, Lly;->d:Landroid/content/ClipboardManager;

    iget-boolean v4, v1, Lly;->a:Z

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    goto :goto_1

    :cond_2
    move-object v3, v5

    :goto_1
    if-eqz v3, :cond_a

    invoke-virtual {v3}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    move-result-object v3

    if-eqz v3, :cond_a

    iget-wide v6, v1, Lly;->b:J

    invoke-virtual {v3}, Landroid/content/ClipDescription;->getTimestamp()J

    move-result-wide v8

    cmp-long v4, v6, v8

    if-nez v4, :cond_3

    goto/16 :goto_5

    :cond_3
    invoke-virtual {v3}, Landroid/content/ClipDescription;->getTimestamp()J

    move-result-wide v6

    iput-wide v6, v1, Lly;->b:J

    sget-object v1, LhF;->b:LhF;

    sget-object v4, Lsy;->a:Ljava/lang/String;

    const-string v4, "text/plain"

    invoke-virtual {v3, v4}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    move-result v4

    const-string v6, "text/html"

    if-nez v4, :cond_4

    invoke-virtual {v3, v6}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_5

    :cond_4
    const/4 v2, 0x1

    :cond_5
    if-eqz v2, :cond_6

    goto :goto_2

    :cond_6
    move-object v1, v5

    :goto_2
    sget-object v2, LhF;->c:LhF;

    invoke-virtual {v3, v6}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_7

    goto :goto_3

    :cond_7
    move-object v2, v5

    :goto_3
    sget-object v4, LhF;->d:LhF;

    const-string v6, "image/*"

    invoke-virtual {v3, v6}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_8

    move-object v5, v4

    :cond_8
    filled-new-array {v1, v2, v5}, [LhF;

    move-result-object v1

    invoke-static {v1}, Lli;->u0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LhF;

    iget-object v3, v3, LhF;->a:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_9
    new-instance v1, Lkotlin/Pair;

    const-string v3, "contentTypes"

    invoke-direct {v1, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, Lfk0;->i([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object v1

    const-string v2, "onClipboardChanged"

    invoke-virtual {v0, v1, v2}, Ln11;->c(Landroid/os/Bundle;Ljava/lang/String;)V

    :cond_a
    :goto_5
    return-void
.end method
