.class public final synthetic LVw1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/tasks/OnCompleteListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/reactnativegooglesignin/RNGoogleSigninModule;

.field public final synthetic c:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public synthetic constructor <init>(Lcom/reactnativegooglesignin/RNGoogleSigninModule;Lcom/facebook/react/bridge/Promise;I)V
    .locals 0

    iput p3, p0, LVw1;->a:I

    iput-object p1, p0, LVw1;->b:Lcom/reactnativegooglesignin/RNGoogleSigninModule;

    iput-object p2, p0, LVw1;->c:Lcom/facebook/react/bridge/Promise;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 2

    iget v0, p0, LVw1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LVw1;->b:Lcom/reactnativegooglesignin/RNGoogleSigninModule;

    iget-object v1, p0, LVw1;->c:Lcom/facebook/react/bridge/Promise;

    invoke-static {v0, v1, p1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->d(Lcom/reactnativegooglesignin/RNGoogleSigninModule;Lcom/facebook/react/bridge/Promise;Lcom/google/android/gms/tasks/Task;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LVw1;->b:Lcom/reactnativegooglesignin/RNGoogleSigninModule;

    iget-object v1, p0, LVw1;->c:Lcom/facebook/react/bridge/Promise;

    invoke-static {v0, v1, p1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->b(Lcom/reactnativegooglesignin/RNGoogleSigninModule;Lcom/facebook/react/bridge/Promise;Lcom/google/android/gms/tasks/Task;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
