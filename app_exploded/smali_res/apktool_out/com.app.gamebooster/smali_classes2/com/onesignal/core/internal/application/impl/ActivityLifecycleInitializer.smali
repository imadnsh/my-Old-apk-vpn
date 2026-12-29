.class public final Lcom/onesignal/core/internal/application/impl/ActivityLifecycleInitializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lnw0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnw0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/onesignal/core/internal/application/impl/ActivityLifecycleInitializer;",
        "Lnw0;",
        "LWl0;",
        "<init>",
        "()V",
        "com.onesignal.core"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final create(Landroid/content/Context;)Ljava/lang/Object;
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LAe1;->a:LAe1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LAe1;->d()V

    sget-object v0, Lcom/onesignal/core/internal/application/impl/a;->m:Lcom/onesignal/core/internal/application/impl/a$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lcom/onesignal/core/internal/application/impl/a;->n:Lcom/onesignal/core/internal/application/impl/a;

    if-nez v1, :cond_1

    monitor-enter v0

    :try_start_0
    sget-object v1, Lcom/onesignal/core/internal/application/impl/a;->n:Lcom/onesignal/core/internal/application/impl/a;

    if-nez v1, :cond_0

    new-instance v1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-direct {v1}, Lcom/onesignal/core/internal/application/impl/a;-><init>()V

    sput-object v1, Lcom/onesignal/core/internal/application/impl/a;->n:Lcom/onesignal/core/internal/application/impl/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0

    throw p1

    :cond_1
    :goto_2
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    instance-of v0, p1, Landroid/app/Application;

    if-eqz v0, :cond_2

    check-cast p1, Landroid/app/Application;

    goto :goto_3

    :cond_2
    const/4 p1, 0x0

    :goto_3
    if-eqz p1, :cond_5

    iget-boolean v0, v1, Lcom/onesignal/core/internal/application/impl/a;->k:Z

    if-eqz v0, :cond_3

    goto :goto_4

    :cond_3
    const/4 v0, 0x1

    iput-boolean v0, v1, Lcom/onesignal/core/internal/application/impl/a;->k:Z

    iget-object v0, v1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    if-nez v0, :cond_4

    iput-object p1, v1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    :cond_4
    invoke-virtual {p1, v1}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    iget-object v0, v1, Lcom/onesignal/core/internal/application/impl/a;->l:Lcom/onesignal/core/internal/application/impl/a$b;

    invoke-virtual {p1, v0}, Landroid/app/Application;->registerComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    :cond_5
    :goto_4
    return-object v1
.end method

.method public final dependencies()Ljava/util/List;
    .locals 1

    sget-object v0, Ls00;->a:Ls00;

    return-object v0
.end method
