.class public final Lcom/ironsource/C1;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LyF;)Landroid/os/OutcomeReceiver;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Landroid/os/OutcomeReceiver;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/ironsource/C1$a;

    invoke-direct {v0, p0}, Lcom/ironsource/C1$a;-><init>(LyF;)V

    return-object v0
.end method
