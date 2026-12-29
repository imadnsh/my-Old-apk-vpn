.class public final synthetic Lcom/applovin/reactnative/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/applovin/reactnative/AppLovinMAXAdView;

.field public final synthetic b:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;


# direct methods
.method public synthetic constructor <init>(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/applovin/reactnative/a;->a:Lcom/applovin/reactnative/AppLovinMAXAdView;

    iput-object p2, p0, Lcom/applovin/reactnative/a;->b:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lcom/applovin/reactnative/a;->a:Lcom/applovin/reactnative/AppLovinMAXAdView;

    iget-object v1, p0, Lcom/applovin/reactnative/a;->b:Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;

    invoke-static {v0, v1}, Lcom/applovin/reactnative/AppLovinMAXAdView;->l(Lcom/applovin/reactnative/AppLovinMAXAdView;Lcom/applovin/reactnative/AppLovinMAXAdViewUiComponent;)V

    return-void
.end method
