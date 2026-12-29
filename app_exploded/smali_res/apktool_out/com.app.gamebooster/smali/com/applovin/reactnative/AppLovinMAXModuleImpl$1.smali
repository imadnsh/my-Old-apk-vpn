.class Lcom/applovin/reactnative/AppLovinMAXModuleImpl$1;
.super Landroid/view/OrientationEventListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->initialize(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;


# direct methods
.method public constructor <init>(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$1;->this$0:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-direct {p0, p2}, Landroid/view/OrientationEventListener;-><init>(Landroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public onOrientationChanged(I)V
    .locals 3

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$1;->this$0:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->t(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;)Landroid/view/WindowManager;

    move-result-object p1

    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Display;->getRotation()I

    move-result p1

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$1;->this$0:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {v0}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->s(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;)I

    move-result v0

    if-eq p1, v0, :cond_0

    iget-object v0, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$1;->this$0:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {v0, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->u(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;I)V

    iget-object p1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$1;->this$0:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->r(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;)Ljava/util/Map;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    iget-object v1, p0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl$1;->this$0:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/applovin/mediation/MaxAdFormat;

    invoke-static {v0, v1, v2}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->v(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    return-void
.end method
