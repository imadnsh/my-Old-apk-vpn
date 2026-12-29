.class public final synthetic LAg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/applovin/mediation/MaxAdFormat;

.field public final synthetic d:Z

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/util/Map;

.field public final synthetic h:Ljava/util/Map;

.field public final synthetic i:Lcom/facebook/react/bridge/Promise;


# direct methods
.method public synthetic constructor <init>(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;ZLjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LAg;->a:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    iput-object p2, p0, LAg;->b:Ljava/lang/String;

    iput-object p3, p0, LAg;->c:Lcom/applovin/mediation/MaxAdFormat;

    iput-boolean p4, p0, LAg;->d:Z

    iput-object p5, p0, LAg;->e:Ljava/lang/String;

    iput-object p6, p0, LAg;->f:Ljava/lang/String;

    iput-object p7, p0, LAg;->g:Ljava/util/Map;

    iput-object p8, p0, LAg;->h:Ljava/util/Map;

    iput-object p9, p0, LAg;->i:Lcom/facebook/react/bridge/Promise;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    iget-object v7, p0, LAg;->h:Ljava/util/Map;

    iget-object v8, p0, LAg;->i:Lcom/facebook/react/bridge/Promise;

    iget-object v0, p0, LAg;->a:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    iget-object v1, p0, LAg;->b:Ljava/lang/String;

    iget-object v2, p0, LAg;->c:Lcom/applovin/mediation/MaxAdFormat;

    iget-boolean v3, p0, LAg;->d:Z

    iget-object v4, p0, LAg;->e:Ljava/lang/String;

    iget-object v5, p0, LAg;->f:Ljava/lang/String;

    iget-object v6, p0, LAg;->g:Ljava/util/Map;

    invoke-static/range {v0 .. v8}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->d(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method
