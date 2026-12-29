.class public final Lmb1;
.super Leh;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lcb1;


# direct methods
.method public constructor <init>(Lcb1;)V
    .locals 0

    iput-object p1, p0, Lmb1;->a:Lcb1;

    invoke-direct {p0}, Leh;-><init>()V

    return-void
.end method


# virtual methods
.method public final p(Z)V
    .locals 3

    if-eqz p1, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, Lmb1;->a:Lcb1;

    iget-object v0, p1, Lcb1;->c:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->b:LF20;

    invoke-virtual {v0, p0}, LF20;->e(Ljava/lang/Object;)V

    sget-object v0, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    iget-object v1, p1, Lcb1;->c:LWl0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "android.permission.POST_NOTIFICATIONS"

    const/4 v2, 0x1

    invoke-static {v0, v2, v1}, Lcom/onesignal/common/AndroidUtils;->e(Ljava/lang/String;ZLWl0;)Z

    move-result v0

    invoke-virtual {p1, v0}, Lcb1;->f(Z)V

    return-void
.end method
