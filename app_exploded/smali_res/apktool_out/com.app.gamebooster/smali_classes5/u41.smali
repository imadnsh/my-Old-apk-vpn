.class public final synthetic Lu41;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/facebook/react/bridge/Promise;

.field public final synthetic c:Lcom/facebook/react/bridge/ReactContextBaseJavaModule;


# direct methods
.method public synthetic constructor <init>(Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lu41;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu41;->c:Lcom/facebook/react/bridge/ReactContextBaseJavaModule;

    iput-object p2, p0, Lu41;->b:Lcom/facebook/react/bridge/Promise;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/facebook/react/bridge/Promise;Lcom/app/gamebooster/turbomodule/androidoverlay/NativeAndroidOverlayModule;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lu41;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu41;->b:Lcom/facebook/react/bridge/Promise;

    iput-object p2, p0, Lu41;->c:Lcom/facebook/react/bridge/ReactContextBaseJavaModule;

    return-void
.end method
