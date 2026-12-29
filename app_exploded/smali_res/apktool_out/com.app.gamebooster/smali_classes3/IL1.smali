.class public final LIL1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lro2;


# instance fields
.field public final a:Landroid/app/Application;

.field public final b:Lqo2;

.field public final c:Landroid/os/Bundle;

.field public final d:LHN0;

.field public final e:LEL1;


# direct methods
.method public constructor <init>(Landroid/app/Application;LHL1;Landroid/os/Bundle;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-interface {p2}, LHL1;->getSavedStateRegistry()LEL1;

    move-result-object v0

    iput-object v0, p0, LIL1;->e:LEL1;

    invoke-interface {p2}, LXN0;->getLifecycle()LHN0;

    move-result-object p2

    iput-object p2, p0, LIL1;->d:LHN0;

    iput-object p3, p0, LIL1;->c:Landroid/os/Bundle;

    iput-object p1, p0, LIL1;->a:Landroid/app/Application;

    if-eqz p1, :cond_1

    sget-object p2, Lqo2;->c:Lqo2;

    if-nez p2, :cond_0

    new-instance p2, Lqo2;

    invoke-direct {p2, p1}, Lqo2;-><init>(Landroid/app/Application;)V

    sput-object p2, Lqo2;->c:Lqo2;

    :cond_0
    sget-object p1, Lqo2;->c:Lqo2;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    new-instance p1, Lqo2;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Lqo2;-><init>(Landroid/app/Application;)V

    :goto_0
    iput-object p1, p0, LIL1;->b:Lqo2;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;Ljava/lang/String;)Lno2;
    .locals 8

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LIL1;->d:LHN0;

    if-eqz v0, :cond_7

    const-class v1, Lzb;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    iget-object v2, p0, LIL1;->a:Landroid/app/Application;

    if-eqz v1, :cond_0

    if-eqz v2, :cond_0

    sget-object v3, LJL1;->a:Ljava/util/List;

    invoke-static {p1, v3}, LJL1;->a(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    goto :goto_0

    :cond_0
    sget-object v3, LJL1;->b:Ljava/util/List;

    invoke-static {p1, v3}, LJL1;->a(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    move-result-object v3

    :goto_0
    if-nez v3, :cond_3

    if-eqz v2, :cond_1

    iget-object p2, p0, LIL1;->b:Lqo2;

    invoke-virtual {p2, p1}, Lqo2;->create(Ljava/lang/Class;)Lno2;

    move-result-object p1

    return-object p1

    :cond_1
    sget-object p2, Lso2;->a:Lso2;

    if-nez p2, :cond_2

    new-instance p2, Lso2;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    sput-object p2, Lso2;->a:Lso2;

    :cond_2
    sget-object p2, Lso2;->a:Lso2;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p1}, LH02;->s(Ljava/lang/Class;)Lno2;

    move-result-object p1

    return-object p1

    :cond_3
    iget-object v4, p0, LIL1;->e:LEL1;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v5, p0, LIL1;->c:Landroid/os/Bundle;

    invoke-virtual {v4, p2}, LEL1;->a(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v6

    invoke-static {v6, v5}, LGa2;->v(Landroid/os/Bundle;Landroid/os/Bundle;)LxL1;

    move-result-object v5

    new-instance v6, LyL1;

    invoke-direct {v6, p2, v5}, LyL1;-><init>(Ljava/lang/String;LxL1;)V

    invoke-virtual {v6, v0, v4}, LyL1;->c(LHN0;LEL1;)V

    move-object p2, v0

    check-cast p2, LZN0;

    iget-object p2, p2, LZN0;->d:LFN0;

    sget-object v7, LFN0;->b:LFN0;

    if-eq p2, v7, :cond_5

    sget-object v7, LFN0;->d:LFN0;

    invoke-virtual {p2, v7}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result p2

    if-ltz p2, :cond_4

    goto :goto_1

    :cond_4
    new-instance p2, LTO;

    invoke-direct {p2, v0, v4}, LTO;-><init>(LHN0;LEL1;)V

    invoke-virtual {v0, p2}, LHN0;->a(LWN0;)V

    goto :goto_2

    :cond_5
    :goto_1
    invoke-virtual {v4}, LEL1;->d()V

    :goto_2
    if-eqz v1, :cond_6

    if-eqz v2, :cond_6

    filled-new-array {v2, v5}, [Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, v3, p2}, LJL1;->b(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lno2;

    move-result-object p1

    goto :goto_3

    :cond_6
    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, v3, p2}, LJL1;->b(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lno2;

    move-result-object p1

    :goto_3
    const-string p2, "androidx.lifecycle.savedstate.vm.tag"

    invoke-virtual {p1, p2, v6}, Lno2;->addCloseable(Ljava/lang/String;Ljava/lang/AutoCloseable;)V

    return-object p1

    :cond_7
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras)."

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final create(LXD0;LtH;)Lno2;
    .locals 1

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, LIL1;->create(Ljava/lang/Class;LtH;)Lno2;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Class;)Lno2;
    .locals 1

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    invoke-virtual {p1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 24
    invoke-virtual {p0, p1, v0}, LIL1;->a(Ljava/lang/Class;Ljava/lang/String;)Lno2;

    move-result-object p1

    return-object p1

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 26
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 27
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final create(Ljava/lang/Class;LtH;)Lno2;
    .locals 3

    const-string v0, "extras"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Laz0;->e:Lwg1;

    invoke-virtual {p2, v0}, LtH;->a(LsH;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_5

    .line 3
    sget-object v1, Lrh0;->j:La91;

    invoke-virtual {p2, v1}, LtH;->a(LsH;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 4
    sget-object v1, Lrh0;->k:Le91;

    invoke-virtual {p2, v1}, LtH;->a(LsH;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 5
    sget-object v0, Lqo2;->d:LQc1;

    invoke-virtual {p2, v0}, LtH;->a(LsH;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Application;

    .line 6
    const-class v1, Lzb;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_0

    if-eqz v0, :cond_0

    .line 7
    sget-object v2, LJL1;->a:Ljava/util/List;

    .line 8
    invoke-static {p1, v2}, LJL1;->a(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    move-result-object v2

    goto :goto_0

    .line 9
    :cond_0
    sget-object v2, LJL1;->b:Ljava/util/List;

    .line 10
    invoke-static {p1, v2}, LJL1;->a(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;

    move-result-object v2

    :goto_0
    if-nez v2, :cond_1

    .line 11
    iget-object v0, p0, LIL1;->b:Lqo2;

    invoke-virtual {v0, p1, p2}, Lqo2;->create(Ljava/lang/Class;LtH;)Lno2;

    move-result-object p1

    return-object p1

    :cond_1
    if-eqz v1, :cond_2

    if-eqz v0, :cond_2

    .line 12
    invoke-static {p2}, Lrh0;->r(LtH;)LxL1;

    move-result-object p2

    filled-new-array {v0, p2}, [Ljava/lang/Object;

    move-result-object p2

    .line 13
    invoke-static {p1, v2, p2}, LJL1;->b(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lno2;

    move-result-object p1

    return-object p1

    .line 14
    :cond_2
    invoke-static {p2}, Lrh0;->r(LtH;)LxL1;

    move-result-object p2

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, v2, p2}, LJL1;->b(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Lno2;

    move-result-object p1

    return-object p1

    .line 15
    :cond_3
    iget-object p2, p0, LIL1;->d:LHN0;

    if-eqz p2, :cond_4

    .line 16
    invoke-virtual {p0, p1, v0}, LIL1;->a(Ljava/lang/Class;Ljava/lang/String;)Lno2;

    move-result-object p1

    return-object p1

    .line 17
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 18
    const-string p2, "SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel."

    .line 19
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 20
    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 21
    const-string p2, "VIEW_MODEL_KEY must always be provided by ViewModelProvider"

    .line 22
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
