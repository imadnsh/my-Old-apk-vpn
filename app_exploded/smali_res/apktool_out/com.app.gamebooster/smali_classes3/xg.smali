.class public final synthetic Lxg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

.field public final synthetic c:Lcom/applovin/mediation/MaxAdFormat;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(ILcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V
    .locals 0

    iput p1, p0, Lxg;->a:I

    iput-object p3, p0, Lxg;->b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    iput-object p2, p0, Lxg;->c:Lcom/applovin/mediation/MaxAdFormat;

    iput-object p4, p0, Lxg;->d:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Lxg;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lxg;->c:Lcom/applovin/mediation/MaxAdFormat;

    iget-object v1, p0, Lxg;->d:Ljava/lang/String;

    iget-object v2, p0, Lxg;->b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {v0, v2, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->a(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lxg;->c:Lcom/applovin/mediation/MaxAdFormat;

    iget-object v1, p0, Lxg;->d:Ljava/lang/String;

    iget-object v2, p0, Lxg;->b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {v0, v2, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->k(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lxg;->c:Lcom/applovin/mediation/MaxAdFormat;

    iget-object v1, p0, Lxg;->d:Ljava/lang/String;

    iget-object v2, p0, Lxg;->b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {v0, v2, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->m(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lxg;->c:Lcom/applovin/mediation/MaxAdFormat;

    iget-object v1, p0, Lxg;->d:Ljava/lang/String;

    iget-object v2, p0, Lxg;->b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {v0, v2, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->n(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Lxg;->c:Lcom/applovin/mediation/MaxAdFormat;

    iget-object v1, p0, Lxg;->d:Ljava/lang/String;

    iget-object v2, p0, Lxg;->b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {v0, v2, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->h(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
