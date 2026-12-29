.class public final Ljx2;
.super Lyy2;


# static fields
.field public static final e:Ljx2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljx2;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lyy2;-><init>(I)V

    sput-object v0, Ljx2;->e:Ljx2;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 5

    sget-object v0, LVx2;->c:LVx2;

    iget-object v0, v0, LVx2;->a:Ljava/util/ArrayList;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWw2;

    iget-object v1, v1, LWw2;->e:LI5;

    iget-object v2, v1, LI5;->e:Ljava/lang/Object;

    check-cast v2, Lkr2;

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_0

    if-eqz p1, :cond_1

    const-string v2, "foregrounded"

    goto :goto_1

    :cond_1
    const-string v2, "backgrounded"

    :goto_1
    sget-object v3, LwN;->n:LwN;

    invoke-virtual {v1}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v4

    iget-object v1, v1, LI5;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    filled-new-array {v2, v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "setState"

    invoke-virtual {v3, v4, v2, v1}, LwN;->j(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final d()Z
    .locals 2

    sget-object v0, LVx2;->c:LVx2;

    iget-object v0, v0, LVx2;->b:Ljava/util/ArrayList;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWw2;

    iget-object v1, v1, LWw2;->d:Lkr2;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroid/view/View;->hasWindowFocus()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method
