.class public final LcR0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LTo0;
.implements Lep0;
.implements Lom0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LcR0$a;
    }
.end annotation


# instance fields
.field public final a:LUo0;

.field public final b:LWl0;

.field public final c:LUq2;

.field public final d:LF20;

.field public e:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LcR0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LcR0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LUo0;LWl0;)V
    .locals 1

    const-string v0, "_requestPermission"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_applicationService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LcR0;->a:LUo0;

    iput-object p2, p0, LcR0;->b:LWl0;

    new-instance p1, LUq2;

    invoke-direct {p1}, LUq2;-><init>()V

    iput-object p1, p0, LcR0;->c:LUq2;

    new-instance p1, LF20;

    invoke-direct {p1}, LF20;-><init>()V

    iput-object p1, p0, LcR0;->d:LF20;

    const-string p1, ""

    iput-object p1, p0, LcR0;->e:Ljava/lang/String;

    return-void
.end method

.method public static final c(LcR0;Landroid/app/Activity;)V
    .locals 4

    sget-object v0, Li7;->a:Li7;

    const v1, 0x7f130132

    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    const-string v2, "getString(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const v3, 0x7f130133

    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LjR0;

    invoke-direct {v2, p0, p1}, LjR0;-><init>(LcR0;Landroid/app/Activity;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v1, v3, v2}, Li7;->a(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lh7;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, LcR0;->c:LUq2;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, LUq2;->a(Ljava/lang/Object;)V

    iget-object v0, p0, LcR0;->d:LF20;

    sget-object v1, LdR0;->i:LdR0;

    invoke-virtual {v0, v1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final b(Z)V
    .locals 2

    if-eqz p1, :cond_1

    iget-object p1, p0, LcR0;->b:LWl0;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, p1, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    if-eqz v0, :cond_0

    instance-of v1, v0, Lcom/onesignal/core/activities/PermissionsActivity;

    if-nez v1, :cond_0

    invoke-static {p0, v0}, LcR0;->c(LcR0;Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    new-instance v0, LfR0;

    invoke-direct {v0, p0}, LfR0;-><init>(LcR0;)V

    invoke-virtual {p1, v0}, Lcom/onesignal/core/internal/application/impl/a;->a(LTl0;)V

    :goto_0
    return-void

    :cond_1
    iget-object p1, p0, LcR0;->c:LUq2;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p1, v0}, LUq2;->a(Ljava/lang/Object;)V

    iget-object p1, p0, LcR0;->d:LF20;

    sget-object v0, LeR0;->i:LeR0;

    invoke-virtual {p1, v0}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final start()V
    .locals 2

    iget-object v0, p0, LcR0;->a:LUo0;

    check-cast v0, LzH1;

    iget-object v0, v0, LzH1;->d:Ljava/util/HashMap;

    const-string v1, "LOCATION"

    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
