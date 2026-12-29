.class public final synthetic LN9;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic b:LXM0;


# direct methods
.method public constructor <init>(LXM0;)V
    .locals 6

    iput-object p1, p0, LN9;->b:LXM0;

    const-string v4, "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V"

    const/4 v5, 0x0

    const/4 v1, 0x1

    const-class v2, Laz0;

    const-string v3, "localToScreen"

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LVW0;

    iget-object p1, p1, LVW0;->a:[F

    iget-object v0, p0, LN9;->b:LXM0;

    iget-object v0, v0, LXM0;->d:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYI0;

    if-eqz v0, :cond_2

    invoke-interface {v0}, LYI0;->k()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {v0, p1}, LYI0;->K([F)V

    :cond_2
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
