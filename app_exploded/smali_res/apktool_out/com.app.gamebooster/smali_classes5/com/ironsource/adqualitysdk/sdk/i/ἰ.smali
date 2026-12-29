.class public final Lcom/ironsource/adqualitysdk/sdk/i/ἰ;
.super Lcom/ironsource/adqualitysdk/sdk/i/ι;
.source "SourceFile"


# instance fields
.field public final synthetic ｋ:Lcom/ironsource/adqualitysdk/sdk/i/ԇ;

.field public final synthetic ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ᓹ;


# direct methods
.method public constructor <init>(Lcom/ironsource/adqualitysdk/sdk/i/ᓹ;Lcom/ironsource/adqualitysdk/sdk/i/ԇ;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ἰ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ᓹ;

    iput-object p2, p0, Lcom/ironsource/adqualitysdk/sdk/i/ἰ;->ｋ:Lcom/ironsource/adqualitysdk/sdk/i/ԇ;

    invoke-direct {p0}, Lcom/ironsource/adqualitysdk/sdk/i/ι;-><init>()V

    return-void
.end method


# virtual methods
.method public final ﾒ()V
    .locals 6

    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ἰ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ᓹ;

    if-eqz v0, :cond_0

    iget-object v1, v0, Lcom/ironsource/adqualitysdk/sdk/i/ᓹ;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ᓼ;

    iget v1, v1, Lcom/ironsource/adqualitysdk/sdk/i/ᓼ;->ﾒ:I

    goto :goto_0

    :cond_0
    const/4 v1, -0x1

    :goto_0
    iget-object v2, p0, Lcom/ironsource/adqualitysdk/sdk/i/ἰ;->ｋ:Lcom/ironsource/adqualitysdk/sdk/i/ԇ;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "8uz/r2F5Uc3H9e79IDxQ2trxq+ByeVHc1Pf+/CA6TczQo+/mZj9H2tDt/690MUPGlbG7vyA2UIjb\n7Kv9ZSpSx9vw7rUg\n"

    const-string v5, "tYOLjwBZIqg=\n"

    invoke-static {v4, v5}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v0, v1}, Lcom/ironsource/adqualitysdk/sdk/i/ԇ;->ﾒ(Lcom/ironsource/adqualitysdk/sdk/i/ᓹ;Ljava/lang/String;)V

    return-void
.end method
