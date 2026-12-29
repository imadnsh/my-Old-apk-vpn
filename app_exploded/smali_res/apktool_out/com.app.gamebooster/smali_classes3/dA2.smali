.class public final LdA2;
.super Ljava/lang/Object;


# static fields
.field public static final d:LdA2;


# instance fields
.field public a:Ljava/lang/ref/WeakReference;

.field public b:Z

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LdA2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput-boolean v1, v0, LdA2;->b:Z

    iput-boolean v1, v0, LdA2;->c:Z

    sput-object v0, LdA2;->d:LdA2;

    return-void
.end method


# virtual methods
.method public final a(ZZ)V
    .locals 7

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-nez p2, :cond_1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    move v2, v1

    goto :goto_1

    :cond_1
    :goto_0
    move v2, v0

    :goto_1
    iget-boolean v3, p0, LdA2;->c:Z

    if-nez v3, :cond_3

    iget-boolean v3, p0, LdA2;->b:Z

    if-eqz v3, :cond_2

    goto :goto_2

    :cond_2
    move v3, v1

    goto :goto_3

    :cond_3
    :goto_2
    move v3, v0

    :goto_3
    if-ne v2, v3, :cond_4

    goto :goto_8

    :cond_4
    sget-object v2, LPx2;->c:LPx2;

    iget-object v2, v2, LPx2;->a:Ljava/util/ArrayList;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_5
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_9

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LXw2;

    iget-object v3, v3, LXw2;->e:LI5;

    if-nez p2, :cond_7

    if-eqz p1, :cond_6

    goto :goto_5

    :cond_6
    move v4, v1

    goto :goto_6

    :cond_7
    :goto_5
    move v4, v0

    :goto_6
    iget-object v5, v3, LI5;->e:Ljava/lang/Object;

    check-cast v5, Lkr2;

    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_5

    if-eqz v4, :cond_8

    const-string v4, "locked"

    goto :goto_7

    :cond_8
    const-string v4, "unlocked"

    :goto_7
    sget-object v5, LeZ;->k:LeZ;

    invoke-virtual {v3}, LI5;->h()Landroid/webkit/WebView;

    move-result-object v3

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    const-string v6, "setDeviceLockState"

    invoke-virtual {v5, v3, v6, v4}, LeZ;->r(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_4

    :cond_9
    :goto_8
    return-void
.end method
