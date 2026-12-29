.class public final synthetic Lyg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/applovin/mediation/MaxAdFormat;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, Lyg;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lyg;->b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    iput-object p1, p0, Lyg;->d:Lcom/applovin/mediation/MaxAdFormat;

    iput-object p3, p0, Lyg;->c:Ljava/lang/String;

    iput-object p4, p0, Lyg;->e:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;I)V
    .locals 0

    .line 2
    iput p5, p0, Lyg;->a:I

    iput-object p1, p0, Lyg;->b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    iput-object p2, p0, Lyg;->c:Ljava/lang/String;

    iput-object p3, p0, Lyg;->d:Lcom/applovin/mediation/MaxAdFormat;

    iput-object p4, p0, Lyg;->e:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Lyg;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lyg;->c:Ljava/lang/String;

    iget-object v1, p0, Lyg;->e:Ljava/lang/String;

    iget-object v2, p0, Lyg;->d:Lcom/applovin/mediation/MaxAdFormat;

    iget-object v3, p0, Lyg;->b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    invoke-static {v2, v3, v0, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->p(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lyg;->d:Lcom/applovin/mediation/MaxAdFormat;

    iget-object v1, p0, Lyg;->e:Ljava/lang/String;

    iget-object v2, p0, Lyg;->b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    iget-object v3, p0, Lyg;->c:Ljava/lang/String;

    invoke-static {v0, v2, v3, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->g(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lyg;->d:Lcom/applovin/mediation/MaxAdFormat;

    iget-object v1, p0, Lyg;->e:Ljava/lang/String;

    iget-object v2, p0, Lyg;->b:Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    iget-object v3, p0, Lyg;->c:Ljava/lang/String;

    invoke-static {v0, v2, v3, v1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->b(Lcom/applovin/mediation/MaxAdFormat;Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
