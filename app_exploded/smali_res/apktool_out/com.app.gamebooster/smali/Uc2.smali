.class public final LUc2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field public final synthetic a:LTc2;


# direct methods
.method public constructor <init>(LTc2;)V
    .locals 0

    iput-object p1, p0, LUc2;->a:LTc2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 9

    iget-object v0, p0, LUc2;->a:LTc2;

    const-string v1, "name"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "service"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    const-string p1, "com.android.vending.billing.IInAppBillingService$Stub"

    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    sget-object v1, LTc2;->m:LTc2$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    move-result-object p1

    const-string v1, "getMethods(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v1, p1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ge v3, v1, :cond_1

    aget-object v6, p1, v3

    invoke-virtual {v6}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v7

    array-length v8, v7

    if-ne v8, v5, :cond_0

    aget-object v7, v7, v2

    const-class v8, Landroid/os/IBinder;

    invoke-static {v7, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    move-object v6, v4

    :goto_1
    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v6, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v6, v4, p1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, v0, LTc2;->g:Ljava/lang/Object;

    iget-boolean p1, v0, LTc2;->l:Z

    if-eqz p1, :cond_2

    return-void

    :cond_2
    new-instance p1, Ljava/lang/Thread;

    new-instance p2, LeA1;

    const/16 v1, 0x19

    invoke-direct {p2, v0, v1}, LeA1;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p1, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return-void
.end method

.method public final onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 p1, -0x63

    sput p1, LTc2;->n:I

    iget-object p1, p0, LUc2;->a:LTc2;

    const/4 v0, 0x0

    iput-object v0, p1, LTc2;->g:Ljava/lang/Object;

    return-void
.end method
