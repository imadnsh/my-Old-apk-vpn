.class public final synthetic LEH;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/utils/ResultCallback;
.implements Lcom/google/android/gms/tasks/OnCompleteListener;
.implements Lcom/google/android/ump/UserMessagingPlatform$OnConsentFormLoadSuccessListener;
.implements Lcom/applovin/impl/sdk/d$c;
.implements Lcom/applovin/impl/d$b;
.implements Lcom/applovin/impl/w2$a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LEH;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LEH;->b:Ljava/lang/Object;

    iput-object p2, p0, LEH;->e:Ljava/lang/Object;

    iput-object p3, p0, LEH;->c:Ljava/lang/Object;

    iput-object p4, p0, LEH;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p5, p0, LEH;->a:I

    iput-object p1, p0, LEH;->c:Ljava/lang/Object;

    iput-object p2, p0, LEH;->b:Ljava/lang/Object;

    iput-object p3, p0, LEH;->d:Ljava/lang/Object;

    iput-object p4, p0, LEH;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/app/Activity;)V
    .locals 4

    .line 1
    iget-object v0, p0, LEH;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/v2;

    iget-object v1, p0, LEH;->b:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/n;

    iget-object v2, p0, LEH;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/o;

    iget-object v3, p0, LEH;->e:Ljava/lang/Object;

    check-cast v3, Lcom/applovin/impl/sdk/l;

    check-cast p1, Lcom/applovin/mediation/MaxDebuggerAdUnitDetailActivity;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/applovin/impl/l;->b(Lcom/applovin/impl/v2;Lcom/applovin/impl/n;Lcom/applovin/impl/o;Lcom/applovin/impl/sdk/l;Lcom/applovin/mediation/MaxDebuggerAdUnitDetailActivity;)V

    return-void
.end method

.method public a(Lcom/applovin/impl/n2;Lcom/applovin/impl/v2;)V
    .locals 7

    .line 2
    iget-object v0, p0, LEH;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/applovin/impl/l;

    iget-object v0, p0, LEH;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lcom/applovin/impl/sdk/l;

    iget-object v0, p0, LEH;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lcom/applovin/impl/n;

    iget-object v0, p0, LEH;->e:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lcom/applovin/impl/o;

    move-object v5, p1

    move-object v6, p2

    invoke-static/range {v1 .. v6}, Lcom/applovin/impl/l;->d(Lcom/applovin/impl/l;Lcom/applovin/impl/sdk/l;Lcom/applovin/impl/n;Lcom/applovin/impl/o;Lcom/applovin/impl/n2;Lcom/applovin/impl/v2;)V

    return-void
.end method

.method public a(Lcom/applovin/impl/sdk/ad/b;Ljava/lang/String;)V
    .locals 7

    .line 3
    iget-object v0, p0, LEH;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/applovin/impl/sdk/e;

    iget-object v0, p0, LEH;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lcom/applovin/impl/sdk/e$a;

    iget-object v0, p0, LEH;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lcom/applovin/impl/sdk/d$a;

    iget-object v0, p0, LEH;->e:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lcom/applovin/impl/u;

    move-object v5, p1

    move-object v6, p2

    invoke-static/range {v1 .. v6}, Lcom/applovin/impl/sdk/e;->a(Lcom/applovin/impl/sdk/e;Lcom/applovin/impl/sdk/e$a;Lcom/applovin/impl/sdk/d$a;Lcom/applovin/impl/u;Lcom/applovin/impl/sdk/ad/b;Ljava/lang/String;)V

    return-void
.end method

.method public onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 4

    iget-object v0, p0, LEH;->c:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    iget-object v1, p0, LEH;->b:Ljava/lang/Object;

    check-cast v1, Lc01;

    iget-object v2, p0, LEH;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v3, p0, LEH;->e:Ljava/lang/Object;

    check-cast v3, Lcom/facebook/react/bridge/Promise;

    invoke-static {v0, v1, v2, v3, p1}, Lio/invertase/firebase/analytics/NativeRNFBTurboAnalytics;->b(Landroid/os/Handler;Lc01;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/facebook/react/bridge/Promise;Lcom/google/android/gms/tasks/Task;)V

    return-void
.end method

.method public onConsentFormLoadSuccess(Lcom/google/android/ump/ConsentForm;)V
    .locals 4

    iget-object v0, p0, LEH;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/privacy/cmp/a;

    iget-object v1, p0, LEH;->b:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/privacy/cmp/a$a;

    iget-object v2, p0, LEH;->d:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/ump/FormError;

    iget-object v3, p0, LEH;->e:Ljava/lang/Object;

    check-cast v3, Lcom/applovin/impl/m0;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/applovin/impl/privacy/cmp/a;->e(Lcom/applovin/impl/privacy/cmp/a;Lcom/applovin/impl/privacy/cmp/a$a;Lcom/google/android/ump/FormError;Lcom/applovin/impl/m0;Lcom/google/android/ump/ConsentForm;)V

    return-void
.end method

.method public onResult(Ljava/lang/Object;)V
    .locals 4

    iget v0, p0, LEH;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LEH;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    iget-object v1, p0, LEH;->e:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v2, p0, LEH;->c:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    iget-object v3, p0, LEH;->d:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->a(Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LEH;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    iget-object v1, p0, LEH;->b:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;

    iget-object v2, p0, LEH;->d:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;

    iget-object v3, p0, LEH;->e:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;

    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;->g(Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/utils/AdaptyResult;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
