.class public final Llh;
.super LA4;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lcom/onesignal/core/internal/application/impl/a;

.field public final synthetic b:Ljava/lang/Runnable;

.field public final synthetic c:Lcom/onesignal/core/internal/application/impl/a;


# direct methods
.method public constructor <init>(Lcom/onesignal/core/internal/application/impl/a;Ljava/lang/Runnable;Lcom/onesignal/core/internal/application/impl/a;)V
    .locals 0

    iput-object p1, p0, Llh;->a:Lcom/onesignal/core/internal/application/impl/a;

    iput-object p2, p0, Llh;->b:Ljava/lang/Runnable;

    iput-object p3, p0, Llh;->c:Lcom/onesignal/core/internal/application/impl/a;

    invoke-direct {p0}, LA4;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/app/Activity;)V
    .locals 4

    const-string v0, "currentActivity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Llh;->a:Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v0, p0}, Lcom/onesignal/core/internal/application/impl/a;->f(LTl0;)V

    sget-object v0, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lcom/onesignal/common/AndroidUtils;->f(Landroid/app/Activity;)Z

    move-result v0

    iget-object v1, p0, Llh;->b:Ljava/lang/Runnable;

    if-eqz v0, :cond_0

    invoke-interface {v1}, Ljava/lang/Runnable;->run()V

    return-void

    :cond_0
    iget-object v0, p0, Llh;->c:Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "runnable"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    new-instance v2, LG7;

    const/4 v3, 0x5

    invoke-direct {v2, v0, v1, v0, v3}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
