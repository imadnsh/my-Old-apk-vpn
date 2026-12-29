.class public final Lmq;
.super Lcom/facebook/react/bridge/BaseActivityEventListener;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/bridge/ReactContextBaseJavaModule;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/bridge/ReactContextBaseJavaModule;I)V
    .locals 0

    iput p2, p0, Lmq;->a:I

    iput-object p1, p0, Lmq;->b:Lcom/facebook/react/bridge/ReactContextBaseJavaModule;

    invoke-direct {p0}, Lcom/facebook/react/bridge/BaseActivityEventListener;-><init>()V

    return-void
.end method


# virtual methods
.method public final onActivityResult(Landroid/app/Activity;IILandroid/content/Intent;)V
    .locals 4

    iget v0, p0, Lmq;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object p1, p0, Lmq;->b:Lcom/facebook/react/bridge/ReactContextBaseJavaModule;

    check-cast p1, Lcom/reactnativegooglesignin/RNGoogleSigninModule;

    const/16 v0, 0x2329

    if-ne p2, v0, :cond_0

    invoke-static {p4}, Lcom/google/android/gms/auth/api/signin/GoogleSignIn;->getSignedInAccountFromIntent(Landroid/content/Intent;)Lcom/google/android/gms/tasks/Task;

    move-result-object p2

    invoke-static {p1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->f(Lcom/reactnativegooglesignin/RNGoogleSigninModule;)Lmt1;

    move-result-object p3

    invoke-static {p1, p2, p3}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->i(Lcom/reactnativegooglesignin/RNGoogleSigninModule;Lcom/google/android/gms/tasks/Task;Lmt1;)V

    goto :goto_0

    :cond_0
    const p4, 0xd02e

    const/4 v0, 0x0

    const-string v1, "cannot reject promise because it\'s null"

    const-string v2, "RNGoogleSignin"

    const/4 v3, -0x1

    if-ne p2, p4, :cond_3

    if-ne p3, v3, :cond_1

    invoke-static {p1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->j(Lcom/reactnativegooglesignin/RNGoogleSigninModule;)V

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->g(Lcom/reactnativegooglesignin/RNGoogleSigninModule;)Lmt1;

    move-result-object p1

    iget-object p2, p1, Lmt1;->b:Ljava/lang/String;

    iget-object p3, p1, Lmt1;->a:Lcom/facebook/react/bridge/Promise;

    if-nez p3, :cond_2

    invoke-static {v2, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_2
    iput-object v0, p1, Lmt1;->b:Ljava/lang/String;

    iput-object v0, p1, Lmt1;->a:Lcom/facebook/react/bridge/Promise;

    const-string p1, "Failed authentication recovery attempt, probably user-rejected."

    invoke-interface {p3, p2, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    const p4, 0xd02f

    if-ne p2, p4, :cond_6

    if-ne p3, v3, :cond_4

    invoke-static {p1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->f(Lcom/reactnativegooglesignin/RNGoogleSigninModule;)Lmt1;

    move-result-object p1

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, p2}, Lmt1;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    invoke-static {p1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->f(Lcom/reactnativegooglesignin/RNGoogleSigninModule;)Lmt1;

    move-result-object p1

    iget-object p2, p1, Lmt1;->b:Ljava/lang/String;

    iget-object p3, p1, Lmt1;->a:Lcom/facebook/react/bridge/Promise;

    if-nez p3, :cond_5

    invoke-static {v2, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_5
    iput-object v0, p1, Lmt1;->b:Ljava/lang/String;

    iput-object v0, p1, Lmt1;->a:Lcom/facebook/react/bridge/Promise;

    const-string p1, "Failed to add scopes."

    invoke-interface {p3, p2, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    :cond_6
    :goto_0
    return-void

    :pswitch_0
    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lmq;->b:Lcom/facebook/react/bridge/ReactContextBaseJavaModule;

    check-cast p1, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;

    invoke-static {p1}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->access$getActivityResultDispatcher$p(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;)LL4;

    move-result-object p1

    invoke-virtual {p1, p2, p3, p4}, LL4;->a(IILandroid/content/Intent;)V

    return-void

    :pswitch_1
    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lmq;->b:Lcom/facebook/react/bridge/ReactContextBaseJavaModule;

    check-cast p1, Lcom/app/gamebooster/turbomodule/androidoverlay/NativeAndroidOverlayModule;

    invoke-static {p1}, Lcom/app/gamebooster/turbomodule/androidoverlay/NativeAndroidOverlayModule;->access$getActivityResultDispatcher$p(Lcom/app/gamebooster/turbomodule/androidoverlay/NativeAndroidOverlayModule;)LL4;

    move-result-object p1

    invoke-virtual {p1, p2, p3, p4}, LL4;->a(IILandroid/content/Intent;)V

    return-void

    :pswitch_2
    iget-object p1, p0, Lmq;->b:Lcom/facebook/react/bridge/ReactContextBaseJavaModule;

    check-cast p1, Lcom/app/gamebooster/BridgeModule;

    invoke-static {p1}, Lcom/app/gamebooster/BridgeModule;->a(Lcom/app/gamebooster/BridgeModule;)LL4;

    move-result-object p1

    invoke-virtual {p1, p2, p3, p4}, LL4;->a(IILandroid/content/Intent;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
