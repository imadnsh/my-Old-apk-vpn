.class public final LQw2;
.super Ljava/lang/Object;

# interfaces
.implements Lmy2;


# static fields
.field public static final f:LQw2;


# instance fields
.field public a:Le91;

.field public b:Ljava/util/Date;

.field public c:Z

.field public d:Lyy2;

.field public e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LQw2;

    new-instance v1, Lyy2;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lyy2;-><init>(I)V

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v2, Le91;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v2, v0, LQw2;->a:Le91;

    iput-object v1, v0, LQw2;->d:Lyy2;

    sput-object v0, LQw2;->f:LQw2;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 3

    iget-boolean v0, p0, LQw2;->e:Z

    if-nez v0, :cond_2

    if-eqz p1, :cond_2

    iget-object v0, p0, LQw2;->a:Le91;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/util/Date;

    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    iget-object v1, p0, LQw2;->b:Ljava/util/Date;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Ljava/util/Date;->after(Ljava/util/Date;)Z

    move-result v1

    if-eqz v1, :cond_2

    :cond_0
    iput-object v0, p0, LQw2;->b:Ljava/util/Date;

    iget-boolean v0, p0, LQw2;->c:Z

    if-eqz v0, :cond_2

    sget-object v0, LPx2;->c:LPx2;

    iget-object v0, v0, LPx2;->b:Ljava/util/ArrayList;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LXw2;

    iget-object v1, v1, LXw2;->e:LI5;

    iget-object v2, p0, LQw2;->b:Ljava/util/Date;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/util/Date;->clone()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Date;

    goto :goto_1

    :cond_1
    const/4 v2, 0x0

    :goto_1
    invoke-virtual {v1, v2}, LI5;->e(Ljava/util/Date;)V

    goto :goto_0

    :cond_2
    iput-boolean p1, p0, LQw2;->e:Z

    return-void
.end method
