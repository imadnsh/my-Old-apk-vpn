.class public final Lcom/ironsource/adqualitysdk/sdk/i/ג;
.super Lcom/ironsource/adqualitysdk/sdk/i/ᒥ;
.source "SourceFile"


# instance fields
.field public final synthetic ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;

.field public final synthetic ﾒ:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;Ljava/util/ArrayList;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;

    iput-object p2, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ:Ljava/util/ArrayList;

    invoke-direct {p0}, Lcom/ironsource/adqualitysdk/sdk/i/ᒥ;-><init>()V

    return-void
.end method


# virtual methods
.method public final onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;

    iget-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ:Ljava/util/ArrayList;

    invoke-static {v0, p1, v1}, Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;->ﾒ(Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;Landroid/app/Activity;Ljava/util/ArrayList;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "eEIxTWaLeQhjVTNcd4N7BHM=\n"

    const-string v1, "FyxwLhLiD2E=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ(Ljava/lang/String;Ljava/util/List;)V

    :cond_0
    return-void
.end method

.method public final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;

    iget-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ:Ljava/util/ArrayList;

    invoke-static {v0, p1, v1}, Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;->ﾒ(Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;Landroid/app/Activity;Ljava/util/ArrayList;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "adWsxFsvPSZywqnCXDI5IH/eiQ==\n"

    const-string v1, "Brvtpy9GS08=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ(Ljava/lang/String;Ljava/util/List;)V

    :cond_0
    return-void
.end method

.method public final onActivityPaused(Landroid/app/Activity;)V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;

    iget-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ:Ljava/util/ArrayList;

    invoke-static {v0, p1, v1}, Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;->ﾒ(Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;Landroid/app/Activity;Ljava/util/ArrayList;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "bPEEPQVMPwB35hU/BFYsDQ==\n"

    const-string v1, "A59FXnElSWk=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ(Ljava/lang/String;Ljava/util/List;)V

    :cond_0
    return-void
.end method

.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;

    iget-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ:Ljava/util/ArrayList;

    invoke-static {v0, p1, v1}, Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;->ﾒ(Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;Landroid/app/Activity;Ljava/util/ArrayList;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "Dfh8AKQG9oQW728GoxrtiAY=\n"

    const-string v1, "YpY9Y9BvgO0=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ(Ljava/lang/String;Ljava/util/List;)V

    :cond_0
    return-void
.end method

.method public final onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;

    iget-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ:Ljava/util/ArrayList;

    invoke-static {v0, p1, v1}, Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;->ﾒ(Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;Landroid/app/Activity;Ljava/util/ArrayList;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "kgf1SImQCa2JEOdKi5w2qo4d1UWenCywnB3R\n"

    const-string v1, "/Wm0K/35f8Q=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ(Ljava/lang/String;Ljava/util/List;)V

    :cond_0
    return-void
.end method

.method public final onActivityStarted(Landroid/app/Activity;)V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;

    iget-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ:Ljava/util/ArrayList;

    invoke-static {v0, p1, v1}, Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;->ﾒ(Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;Landroid/app/Activity;Ljava/util/ArrayList;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "cwTtCtOp3FhoE/8dxrLeVHg=\n"

    const-string v1, "HGqsaafAqjE=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ(Ljava/lang/String;Ljava/util/List;)V

    :cond_0
    return-void
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;

    iget-object v1, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ:Ljava/util/ArrayList;

    invoke-static {v0, p1, v1}, Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;->ﾒ(Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;Landroid/app/Activity;Ljava/util/ArrayList;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "caWI0PMKaF1qsprH6BNuUXo=\n"

    const-string v1, "HsvJs4djHjQ=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ(Ljava/lang/String;Ljava/util/List;)V

    :cond_0
    return-void
.end method

.method public final ﾇ(Landroid/app/Activity;)V
    .locals 2

    const-string v0, "1tLK2GDgwibMzuXNdObIFNbO7s9i3dI83Q==\n"

    const-string v1, "ubyLqBCyp1I=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public final ﾒ(Landroid/app/Activity;)V
    .locals 2

    .line 1
    const-string v0, "AK0cTNcBAXkblzJ+xjEPcB2sKFLD\n"

    const-string v1, "b8NdPKdSZBc=\n"

    invoke-static {v0, v1}, Lcom/ironsource/adqualitysdk/sdk/StringFog;->decrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, v0, p1}, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾒ(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public final ﾒ(Ljava/lang/String;Ljava/util/List;)V
    .locals 4

    .line 3
    iget-object v0, p0, Lcom/ironsource/adqualitysdk/sdk/i/ג;->ﾇ:Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;

    .line 4
    const-string v1, "EMy2be4PE9sdxqRh+x8EzjSB\n"

    const-string v2, "Ua/CBJhmZ6I=\n"

    .line 5
    invoke-static {v1, v2, p1}, LMA2;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 6
    invoke-static {v0, v1, v3, v2, p2}, Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;->ﾒ(Lcom/ironsource/adqualitysdk/sdk/i/ﭔ;Ljava/lang/String;ZZLjava/util/List;)V

    .line 7
    new-instance v0, Lcom/ironsource/adqualitysdk/sdk/i/ז;

    invoke-direct {v0, p0, p1, p2}, Lcom/ironsource/adqualitysdk/sdk/i/ז;-><init>(Lcom/ironsource/adqualitysdk/sdk/i/ג;Ljava/lang/String;Ljava/util/List;)V

    invoke-static {v0}, Lcom/ironsource/adqualitysdk/sdk/i/n;->ｋ(Lcom/ironsource/adqualitysdk/sdk/i/ι;)V

    return-void
.end method
