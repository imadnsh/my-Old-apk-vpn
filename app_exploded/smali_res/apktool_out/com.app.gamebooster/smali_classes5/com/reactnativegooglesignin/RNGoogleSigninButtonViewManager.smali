.class public Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;
.super Lcom/facebook/react/uimanager/SimpleViewManager;
.source "SourceFile"

# interfaces
.implements LUw1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/SimpleViewManager<",
        "Lcom/google/android/gms/common/SignInButton;",
        ">;",
        "LUw1;"
    }
.end annotation


# static fields
.field public static final MODULE_NAME:Ljava/lang/String; = "RNGoogleSigninButton"

.field private static final mOnClickListener:Landroid/view/View$OnClickListener;


# instance fields
.field private final mDelegate:LUn2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUn2;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LDw1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LDw1;-><init>(I)V

    sput-object v0, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;->mOnClickListener:Landroid/view/View$OnClickListener;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/facebook/react/uimanager/SimpleViewManager;-><init>()V

    new-instance v0, Ln9;

    const/16 v1, 0xd

    invoke-direct {v0, p0, v1}, Ln9;-><init>(Lcom/facebook/react/uimanager/BaseViewManager;I)V

    iput-object v0, p0, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;->mDelegate:LUn2;

    return-void
.end method

.method public static synthetic a(Landroid/view/View;)V
    .locals 0

    invoke-static {p0}, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;->lambda$static$0(Landroid/view/View;)V

    return-void
.end method

.method private static lambda$static$0(Landroid/view/View;)V
    .locals 4

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p0

    invoke-static {v0, p0}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object v1

    new-instance v2, Lr52;

    invoke-static {v0}, LLV1;->E(Landroid/content/Context;)I

    move-result v0

    const/16 v3, 0x18

    invoke-direct {v2, v0, p0, v3}, Lr52;-><init>(III)V

    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic addEventEmitters(LS92;Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/google/android/gms/common/SignInButton;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;->addEventEmitters(LS92;Lcom/google/android/gms/common/SignInButton;)V

    return-void
.end method

.method public addEventEmitters(LS92;Lcom/google/android/gms/common/SignInButton;)V
    .locals 0

    .line 2
    sget-object p1, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;->mOnClickListener:Landroid/view/View$OnClickListener;

    invoke-virtual {p2, p1}, Lcom/google/android/gms/common/SignInButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public bridge synthetic createViewInstance(LS92;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;->createViewInstance(LS92;)Lcom/google/android/gms/common/SignInButton;

    move-result-object p1

    return-object p1
.end method

.method public createViewInstance(LS92;)Lcom/google/android/gms/common/SignInButton;
    .locals 1

    .line 2
    new-instance v0, Lcom/google/android/gms/common/SignInButton;

    invoke-direct {v0, p1}, Lcom/google/android/gms/common/SignInButton;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method public getDelegate()LUn2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUn2;"
        }
    .end annotation

    iget-object v0, p0, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;->mDelegate:LUn2;

    return-object v0
.end method

.method public getExportedCustomBubblingEventTypeConstants()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    invoke-super {p0}, Lcom/facebook/react/uimanager/BaseViewManager;->getExportedCustomBubblingEventTypeConstants()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    :cond_0
    const-string v1, "bubbled"

    const-string v2, "onPress"

    invoke-static {v1, v2}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v2, "phasedRegistrationNames"

    invoke-static {v2, v1}, Lbv2;->B(Ljava/lang/String;Ljava/io/Serializable;)Ljava/util/HashMap;

    move-result-object v1

    const-string v2, "topPress"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNGoogleSigninButton"

    return-object v0
.end method

.method public bridge synthetic setColor(Landroid/view/View;Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "color"
    .end annotation

    .line 1
    check-cast p1, Lcom/google/android/gms/common/SignInButton;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;->setColor(Lcom/google/android/gms/common/SignInButton;Ljava/lang/String;)V

    return-void
.end method

.method public setColor(Lcom/google/android/gms/common/SignInButton;Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "color"
    .end annotation

    if-nez p2, :cond_0

    const/4 p2, 0x2

    .line 2
    invoke-virtual {p1, p2}, Lcom/google/android/gms/common/SignInButton;->setColorScheme(I)V

    return-void

    .line 3
    :cond_0
    const-string v0, "dark"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    xor-int/lit8 p2, p2, 0x1

    .line 4
    invoke-virtual {p1, p2}, Lcom/google/android/gms/common/SignInButton;->setColorScheme(I)V

    return-void
.end method

.method public bridge synthetic setDisabled(Landroid/view/View;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "disabled"
    .end annotation

    .line 1
    check-cast p1, Lcom/google/android/gms/common/SignInButton;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;->setDisabled(Lcom/google/android/gms/common/SignInButton;Z)V

    return-void
.end method

.method public setDisabled(Lcom/google/android/gms/common/SignInButton;Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "disabled"
    .end annotation

    xor-int/lit8 p2, p2, 0x1

    .line 2
    invoke-virtual {p1, p2}, Lcom/google/android/gms/common/SignInButton;->setEnabled(Z)V

    return-void
.end method

.method public bridge synthetic setSize(Landroid/view/View;I)V
    .locals 0
    .annotation runtime LwB1;
        name = "size"
    .end annotation

    .line 1
    check-cast p1, Lcom/google/android/gms/common/SignInButton;

    invoke-virtual {p0, p1, p2}, Lcom/reactnativegooglesignin/RNGoogleSigninButtonViewManager;->setSize(Lcom/google/android/gms/common/SignInButton;I)V

    return-void
.end method

.method public setSize(Lcom/google/android/gms/common/SignInButton;I)V
    .locals 0
    .annotation runtime LwB1;
        name = "size"
    .end annotation

    .line 2
    invoke-virtual {p1, p2}, Lcom/google/android/gms/common/SignInButton;->setSize(I)V

    return-void
.end method
