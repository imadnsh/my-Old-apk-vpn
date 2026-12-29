.class public final Lcom/ironsource/adqualitysdk/sdk/i/Ḭ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/adqualitysdk/sdk/i/ϯ;


# instance fields
.field public final synthetic ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ᴣ;


# direct methods
.method public constructor <init>(Lcom/ironsource/adqualitysdk/sdk/i/ᴣ;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/adqualitysdk/sdk/i/Ḭ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ᴣ;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final ﾒ(Ljava/util/ArrayList;Lcom/ironsource/adqualitysdk/sdk/i/า;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/Ḭ;->ﾒ:Lcom/ironsource/adqualitysdk/sdk/i/ᴣ;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/WeakHashMap;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lcom/ironsource/adqualitysdk/sdk/i/ᵂ;

    invoke-direct {v1, v0, p1, p2}, Lcom/ironsource/adqualitysdk/sdk/i/ᵂ;-><init>(Lcom/ironsource/adqualitysdk/sdk/i/ᴣ;Ljava/util/WeakHashMap;Lcom/ironsource/adqualitysdk/sdk/i/า;)V

    return-object v1
.end method
