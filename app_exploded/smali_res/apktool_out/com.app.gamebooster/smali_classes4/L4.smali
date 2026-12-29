.class public final LL4;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Ljava/util/concurrent/atomic/AtomicInteger;


# instance fields
.field public final a:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    const/16 v1, 0x7d0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    sput-object v0, LL4;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, LL4;->a:Ljava/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method public static safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # I

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method


# virtual methods
.method public final a(IILandroid/content/Intent;)V
    .locals 1

    iget-object v0, p0, LL4;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lu41;

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget v0, p1, Lu41;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p1, Lu41;->c:Lcom/facebook/react/bridge/ReactContextBaseJavaModule;

    check-cast v0, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;

    iget-object p1, p1, Lu41;->b:Lcom/facebook/react/bridge/Promise;

    invoke-static {v0, p1, p2, p3}, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->a(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/Promise;ILandroid/content/Intent;)V

    goto :goto_0

    :pswitch_0
    iget-object v0, p1, Lu41;->b:Lcom/facebook/react/bridge/Promise;

    iget-object p1, p1, Lu41;->c:Lcom/facebook/react/bridge/ReactContextBaseJavaModule;

    check-cast p1, Lcom/app/gamebooster/turbomodule/androidoverlay/NativeAndroidOverlayModule;

    invoke-static {v0, p1, p2, p3}, Lcom/app/gamebooster/turbomodule/androidoverlay/NativeAndroidOverlayModule;->a(Lcom/facebook/react/bridge/Promise;Lcom/app/gamebooster/turbomodule/androidoverlay/NativeAndroidOverlayModule;ILandroid/content/Intent;)V

    :goto_0
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(I)V
    .locals 1

    iget-object v0, p0, LL4;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final c(ILandroid/app/Activity;Landroid/content/Intent;Lu41;)Z
    .locals 2

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, LL4;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v0, p4}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    :try_start_0
    invoke-static {p2, p3, p1}, LL4;->safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p1, 0x1

    return p1

    :catch_0
    move-exception p2

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v1, p1, p4}, Ljava/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;Ljava/lang/Object;)Z

    throw p2
.end method
