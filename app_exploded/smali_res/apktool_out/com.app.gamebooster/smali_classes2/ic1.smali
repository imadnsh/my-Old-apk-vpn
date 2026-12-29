.class public final Lic1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Lgc1;


# direct methods
.method public constructor <init>(Lgc1;)V
    .locals 0

    iput-object p1, p0, Lic1;->i:Lgc1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lic1;->i:Lgc1;

    iget-object v1, v0, Lgc1;->c:LRn0;

    iget-object v2, v0, Lgc1;->a:LWl0;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v3, v2, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v4, 0x0

    check-cast v1, Lcom/onesignal/notifications/internal/restoration/impl/NotificationRestoreWorkManager;

    invoke-virtual {v1, v3, v4}, Lcom/onesignal/notifications/internal/restoration/impl/NotificationRestoreWorkManager;->a(Landroid/content/Context;Z)V

    sget-object v1, Lta1;->a:Lta1;

    iget-object v2, v2, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-static {v2, v1}, Lta1;->a(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v1

    invoke-virtual {v0, v1}, Lgc1;->n(Z)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
