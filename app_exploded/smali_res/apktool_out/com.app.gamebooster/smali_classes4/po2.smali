.class public final Lpo2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/Lazy;


# instance fields
.field public final a:LXD0;

.field public final b:Lcom/onesignal/core/activities/PermissionsActivity$b;

.field public final c:Lcom/onesignal/core/activities/PermissionsActivity$a;

.field public final d:Lcom/onesignal/core/activities/PermissionsActivity$c;

.field public e:Lno2;


# direct methods
.method public constructor <init>(LXD0;Lcom/onesignal/core/activities/PermissionsActivity$b;Lcom/onesignal/core/activities/PermissionsActivity$a;Lcom/onesignal/core/activities/PermissionsActivity$c;)V
    .locals 1

    const-string v0, "viewModelClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lpo2;->a:LXD0;

    iput-object p2, p0, Lpo2;->b:Lcom/onesignal/core/activities/PermissionsActivity$b;

    iput-object p3, p0, Lpo2;->c:Lcom/onesignal/core/activities/PermissionsActivity$a;

    iput-object p4, p0, Lpo2;->d:Lcom/onesignal/core/activities/PermissionsActivity$c;

    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lpo2;->e:Lno2;

    if-nez v0, :cond_1

    iget-object v0, p0, Lpo2;->b:Lcom/onesignal/core/activities/PermissionsActivity$b;

    invoke-virtual {v0}, Lcom/onesignal/core/activities/PermissionsActivity$b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lto2;

    iget-object v1, p0, Lpo2;->c:Lcom/onesignal/core/activities/PermissionsActivity$a;

    invoke-virtual {v1}, Lcom/onesignal/core/activities/PermissionsActivity$a;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lro2;

    iget-object v2, p0, Lpo2;->d:Lcom/onesignal/core/activities/PermissionsActivity$c;

    invoke-virtual {v2}, Lcom/onesignal/core/activities/PermissionsActivity$c;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LtH;

    new-instance v3, LRQ1;

    invoke-direct {v3, v0, v1, v2}, LRQ1;-><init>(Lto2;Lro2;LtH;)V

    const-string v0, "modelClass"

    iget-object v1, p0, Lpo2;->a:LXD0;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1}, LXD0;->h()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0, v1}, LRQ1;->g(Ljava/lang/String;LXD0;)Lno2;

    move-result-object v0

    iput-object v0, p0, Lpo2;->e:Lno2;

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Local and anonymous classes can not be ViewModels"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    return-object v0
.end method

.method public final isInitialized()Z
    .locals 1

    iget-object v0, p0, Lpo2;->e:Lno2;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
