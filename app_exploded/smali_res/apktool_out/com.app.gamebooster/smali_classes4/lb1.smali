.class public final Llb1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LTl0;


# instance fields
.field public final synthetic a:Lcb1;


# direct methods
.method public constructor <init>(Lcb1;)V
    .locals 0

    iput-object p1, p0, Llb1;->a:Lcb1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroid/app/Activity;)V
    .locals 2

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lcom/onesignal/core/activities/PermissionsActivity;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Llb1;->a:Lcb1;

    iget-object v1, v0, Lcb1;->a:LWl0;

    check-cast v1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v1, p0}, Lcom/onesignal/core/internal/application/impl/a;->f(LTl0;)V

    invoke-static {v0, p1}, Lcb1;->h(Lcb1;Landroid/app/Activity;)V

    return-void
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
