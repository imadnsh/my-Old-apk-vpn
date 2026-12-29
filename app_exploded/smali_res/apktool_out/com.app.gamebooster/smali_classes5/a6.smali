.class public final synthetic La6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/internal/crossplatform/FileLocationTransformer;
.implements Lcom/adapty/internal/crossplatform/ActivityProvider;


# instance fields
.field public final synthetic a:Lcom/adapty/react/AdaptyReactModule;


# direct methods
.method public synthetic constructor <init>(Lcom/adapty/react/AdaptyReactModule;)V
    .locals 0

    iput-object p1, p0, La6;->a:Lcom/adapty/react/AdaptyReactModule;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public invoke()Landroid/app/Activity;
    .locals 1

    .line 1
    iget-object v0, p0, La6;->a:Lcom/adapty/react/AdaptyReactModule;

    invoke-static {v0}, Lcom/adapty/react/AdaptyReactModule;->a(Lcom/adapty/react/AdaptyReactModule;)Landroid/app/Activity;

    move-result-object v0

    return-object v0
.end method

.method public invoke(Ljava/lang/String;)Lcom/adapty/utils/FileLocation;
    .locals 1

    .line 2
    iget-object v0, p0, La6;->a:Lcom/adapty/react/AdaptyReactModule;

    invoke-static {v0, p1}, Lcom/adapty/react/AdaptyReactModule;->b(Lcom/adapty/react/AdaptyReactModule;Ljava/lang/String;)Lcom/adapty/utils/FileLocation;

    move-result-object p1

    return-object p1
.end method
