.class public final synthetic Lr61;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/tasks/OnCompleteListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/invertase/firebase/config/NativeRNFBTurboConfig;

.field public final synthetic c:Lcom/facebook/react/bridge/Promise;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lio/invertase/firebase/config/NativeRNFBTurboConfig;Lcom/facebook/react/bridge/Promise;Ljava/lang/String;I)V
    .locals 0

    iput p4, p0, Lr61;->a:I

    iput-object p1, p0, Lr61;->b:Lio/invertase/firebase/config/NativeRNFBTurboConfig;

    iput-object p2, p0, Lr61;->c:Lcom/facebook/react/bridge/Promise;

    iput-object p3, p0, Lr61;->d:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 3

    iget v0, p0, Lr61;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lr61;->c:Lcom/facebook/react/bridge/Promise;

    iget-object v1, p0, Lr61;->d:Ljava/lang/String;

    iget-object v2, p0, Lr61;->b:Lio/invertase/firebase/config/NativeRNFBTurboConfig;

    invoke-static {v2, v0, v1, p1}, Lio/invertase/firebase/config/NativeRNFBTurboConfig;->g(Lio/invertase/firebase/config/NativeRNFBTurboConfig;Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Lcom/google/android/gms/tasks/Task;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lr61;->c:Lcom/facebook/react/bridge/Promise;

    iget-object v1, p0, Lr61;->d:Ljava/lang/String;

    iget-object v2, p0, Lr61;->b:Lio/invertase/firebase/config/NativeRNFBTurboConfig;

    invoke-static {v2, v0, v1, p1}, Lio/invertase/firebase/config/NativeRNFBTurboConfig;->e(Lio/invertase/firebase/config/NativeRNFBTurboConfig;Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Lcom/google/android/gms/tasks/Task;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lr61;->c:Lcom/facebook/react/bridge/Promise;

    iget-object v1, p0, Lr61;->d:Ljava/lang/String;

    iget-object v2, p0, Lr61;->b:Lio/invertase/firebase/config/NativeRNFBTurboConfig;

    invoke-static {v2, v0, v1, p1}, Lio/invertase/firebase/config/NativeRNFBTurboConfig;->c(Lio/invertase/firebase/config/NativeRNFBTurboConfig;Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Lcom/google/android/gms/tasks/Task;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lr61;->c:Lcom/facebook/react/bridge/Promise;

    iget-object v1, p0, Lr61;->d:Ljava/lang/String;

    iget-object v2, p0, Lr61;->b:Lio/invertase/firebase/config/NativeRNFBTurboConfig;

    invoke-static {v2, v0, v1, p1}, Lio/invertase/firebase/config/NativeRNFBTurboConfig;->a(Lio/invertase/firebase/config/NativeRNFBTurboConfig;Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Lcom/google/android/gms/tasks/Task;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Lr61;->c:Lcom/facebook/react/bridge/Promise;

    iget-object v1, p0, Lr61;->d:Ljava/lang/String;

    iget-object v2, p0, Lr61;->b:Lio/invertase/firebase/config/NativeRNFBTurboConfig;

    invoke-static {v2, v0, v1, p1}, Lio/invertase/firebase/config/NativeRNFBTurboConfig;->i(Lio/invertase/firebase/config/NativeRNFBTurboConfig;Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Lcom/google/android/gms/tasks/Task;)V

    return-void

    :pswitch_4
    iget-object v0, p0, Lr61;->c:Lcom/facebook/react/bridge/Promise;

    iget-object v1, p0, Lr61;->d:Ljava/lang/String;

    iget-object v2, p0, Lr61;->b:Lio/invertase/firebase/config/NativeRNFBTurboConfig;

    invoke-static {v2, v0, v1, p1}, Lio/invertase/firebase/config/NativeRNFBTurboConfig;->f(Lio/invertase/firebase/config/NativeRNFBTurboConfig;Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Lcom/google/android/gms/tasks/Task;)V

    return-void

    :pswitch_5
    iget-object v0, p0, Lr61;->c:Lcom/facebook/react/bridge/Promise;

    iget-object v1, p0, Lr61;->d:Ljava/lang/String;

    iget-object v2, p0, Lr61;->b:Lio/invertase/firebase/config/NativeRNFBTurboConfig;

    invoke-static {v2, v0, v1, p1}, Lio/invertase/firebase/config/NativeRNFBTurboConfig;->d(Lio/invertase/firebase/config/NativeRNFBTurboConfig;Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Lcom/google/android/gms/tasks/Task;)V

    return-void

    :pswitch_6
    iget-object v0, p0, Lr61;->c:Lcom/facebook/react/bridge/Promise;

    iget-object v1, p0, Lr61;->d:Ljava/lang/String;

    iget-object v2, p0, Lr61;->b:Lio/invertase/firebase/config/NativeRNFBTurboConfig;

    invoke-static {v2, v0, v1, p1}, Lio/invertase/firebase/config/NativeRNFBTurboConfig;->h(Lio/invertase/firebase/config/NativeRNFBTurboConfig;Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Lcom/google/android/gms/tasks/Task;)V

    return-void

    :pswitch_7
    iget-object v0, p0, Lr61;->c:Lcom/facebook/react/bridge/Promise;

    iget-object v1, p0, Lr61;->d:Ljava/lang/String;

    iget-object v2, p0, Lr61;->b:Lio/invertase/firebase/config/NativeRNFBTurboConfig;

    invoke-static {v2, v0, v1, p1}, Lio/invertase/firebase/config/NativeRNFBTurboConfig;->b(Lio/invertase/firebase/config/NativeRNFBTurboConfig;Lcom/facebook/react/bridge/Promise;Ljava/lang/String;Lcom/google/android/gms/tasks/Task;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
